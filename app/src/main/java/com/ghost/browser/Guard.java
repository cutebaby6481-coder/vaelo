package com.ghost.browser;

import android.app.Activity;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Color;
import android.os.Build;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;

/**
 * Checks that this APK is still signed with Vaelo's own release key.
 * A copy that was changed and re-signed with a different key will show a notice instead of opening.
 * This is a basic integrity check, not unbreakable protection: someone determined enough to read and
 * edit the app's compiled code can remove this check too. It stops casual repackaging, not an expert.
 */
final class Guard {
    /** SHA-256 of the Vaelo release certificate, generated once and kept the same for every release build. */
    private static final String EXPECTED = "9808bb0b13a55705d7b246b3bf1b08d8caa4e54d78d4934d72e4518a1abdf436";

    private Guard() {
    }

    private static String sha256Hex(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] d = md.digest(data);
            StringBuilder sb = new StringBuilder(d.length * 2);
            for (byte b : d) {
                sb.append(String.format(Locale.US, "%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    private static boolean signedCorrectly(Activity act) {
        try {
            PackageManager pm = act.getPackageManager();
            String pkg = act.getPackageName();
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo info = pm.getPackageInfo(pkg, PackageManager.GET_SIGNING_CERTIFICATES);
                android.content.pm.SigningInfo si = info.signingInfo;
                if (si == null) {
                    return false;
                }
                Signature[] sigs = si.hasMultipleSigners() ? si.getApkContentsSigners() : si.getSigningCertificateHistory();
                for (Signature s : sigs) {
                    if (certMatches(s)) {
                        return true;
                    }
                }
                return false;
            } else {
                PackageInfo info = pm.getPackageInfo(pkg, PackageManager.GET_SIGNATURES);
                for (Signature s : info.signatures) {
                    if (certMatches(s)) {
                        return true;
                    }
                }
                return false;
            }
        } catch (Throwable t) {
            // If the check itself fails we do not assume tampering: that would lock the owner out too.
            return true;
        }
    }

    private static boolean certMatches(Signature s) {
        try {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            X509Certificate cert = (X509Certificate) cf.generateCertificate(new java.io.ByteArrayInputStream(s.toByteArray()));
            return sha256Hex(cert.getEncoded()).equalsIgnoreCase(EXPECTED);
        } catch (Throwable t) {
            return false;
        }
    }

    /** Returns true when the app may continue starting up. On false, the caller should stop right away. */
    static boolean check(Activity act) {
        if (signedCorrectly(act)) {
            return true;
        }
        try {
            block(act);
        } catch (Throwable t) {
            // Showing the notice failed too (should not happen, but never leave the app half-started): just close it.
            try {
                act.finishAffinity();
            } catch (Throwable t2) {
                act.finish();
            }
        }
        return false;
    }

    private static void block(Activity act) {
        LinearLayout box = new LinearLayout(act);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setBackgroundColor(Color.BLACK);
        box.setPadding(64, 64, 64, 64);
        TextView tv = new TextView(act);
        tv.setText("This copy of Vaelo has been modified and can't be opened.\n\nInstall the original build to continue.");
        tv.setTextColor(Color.WHITE);
        tv.setTextSize(16.0f);
        tv.setGravity(Gravity.CENTER);
        box.addView(tv);
        act.setContentView(box);
    }
}

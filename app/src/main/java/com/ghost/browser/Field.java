package com.ghost.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Profile.kt */
/* loaded from: classes3.dex */
public final /* data */ class Field {
    private final String def;
    private final String group;
    private final String key;
    private final String label;

    public static /* synthetic */ Field copy$default(Field field, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = field.key;
        }
        if ((i & 2) != 0) {
            str2 = field.label;
        }
        if ((i & 4) != 0) {
            str3 = field.group;
        }
        if ((i & 8) != 0) {
            str4 = field.def;
        }
        return field.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDef() {
        return this.def;
    }

    public final Field copy(String key, String label, String group, String def) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(def, "def");
        return new Field(key, label, group, def);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Field)) {
            return false;
        }
        Field field = (Field) other;
        return Intrinsics.areEqual(this.key, field.key) && Intrinsics.areEqual(this.label, field.label) && Intrinsics.areEqual(this.group, field.group) && Intrinsics.areEqual(this.def, field.def);
    }

    public int hashCode() {
        return (((((this.key.hashCode() * 31) + this.label.hashCode()) * 31) + this.group.hashCode()) * 31) + this.def.hashCode();
    }

    public String toString() {
        return "Field(key=" + this.key + ", label=" + this.label + ", group=" + this.group + ", def=" + this.def + ")";
    }

    public Field(String key, String label, String group, String def) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(def, "def");
        this.key = key;
        this.label = label;
        this.group = group;
        this.def = def;
    }
}

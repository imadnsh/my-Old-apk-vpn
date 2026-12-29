package p000;

import kotlin.enums.EnumEntries;

/* renamed from: lt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11992lt0 {

    /* renamed from: a */
    public boolean f51923a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: lt0$a */
    public static final class EnumC7639a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC7639a[] $VALUES;
        public static final EnumC7639a ERROR;
        public static final EnumC7639a LOCATION_PERMISSIONS_MISSING_MANIFEST;
        public static final EnumC7639a PERMISSION_DENIED;
        public static final EnumC7639a PERMISSION_GRANTED;

        static {
            EnumC7639a enumC7639a = new EnumC7639a("PERMISSION_GRANTED", 0);
            PERMISSION_GRANTED = enumC7639a;
            EnumC7639a enumC7639a2 = new EnumC7639a("PERMISSION_DENIED", 1);
            PERMISSION_DENIED = enumC7639a2;
            EnumC7639a enumC7639a3 = new EnumC7639a("LOCATION_PERMISSIONS_MISSING_MANIFEST", 2);
            LOCATION_PERMISSIONS_MISSING_MANIFEST = enumC7639a3;
            EnumC7639a enumC7639a4 = new EnumC7639a("ERROR", 3);
            ERROR = enumC7639a4;
            EnumC7639a[] enumC7639aArr = {enumC7639a, enumC7639a2, enumC7639a3, enumC7639a4};
            $VALUES = enumC7639aArr;
            $ENTRIES = LV1.m4405s(enumC7639aArr);
        }

        private EnumC7639a(String str, int i) {
        }

        public static EnumC7639a valueOf(String str) {
            return (EnumC7639a) Enum.valueOf(EnumC7639a.class, str);
        }

        public static EnumC7639a[] values() {
            return (EnumC7639a[]) $VALUES.clone();
        }
    }

    /* renamed from: a */
    public abstract String mo29653a();

    /* renamed from: b */
    public abstract Enum mo29654b(AbstractC0017AF abstractC0017AF);

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSInAppMessagePrompt{key=");
        sb.append(mo29653a());
        sb.append(" prompted=");
        return GD0.m2532n(sb, this.f51923a, '}');
    }
}

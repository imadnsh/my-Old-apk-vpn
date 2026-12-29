package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: cr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC6392cr {

    /* renamed from: a */
    public static final EnumC6392cr f42842a;

    /* renamed from: b */
    public static final EnumC6392cr f42843b;

    /* renamed from: c */
    public static final EnumC6392cr f42844c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC6392cr[] f42845d;

    static {
        EnumC6392cr enumC6392cr = new EnumC6392cr("SUSPEND", 0);
        f42842a = enumC6392cr;
        EnumC6392cr enumC6392cr2 = new EnumC6392cr("DROP_OLDEST", 1);
        f42843b = enumC6392cr2;
        EnumC6392cr enumC6392cr3 = new EnumC6392cr("DROP_LATEST", 2);
        f42844c = enumC6392cr3;
        EnumC6392cr[] enumC6392crArr = {enumC6392cr, enumC6392cr2, enumC6392cr3};
        f42845d = enumC6392crArr;
        LV1.m4405s(enumC6392crArr);
    }

    public static EnumC6392cr valueOf(String str) {
        return (EnumC6392cr) Enum.valueOf(EnumC6392cr.class, str);
    }

    public static EnumC6392cr[] values() {
        return (EnumC6392cr[]) f42845d.clone();
    }
}

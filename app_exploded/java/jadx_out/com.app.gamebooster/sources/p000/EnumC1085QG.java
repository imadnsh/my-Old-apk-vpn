package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: QG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1085QG {

    /* renamed from: a */
    public static final EnumC1085QG f12360a;

    /* renamed from: b */
    public static final EnumC1085QG f12361b;

    /* renamed from: c */
    public static final EnumC1085QG f12362c;

    /* renamed from: d */
    public static final EnumC1085QG f12363d;

    /* renamed from: e */
    public static final EnumC1085QG f12364e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC1085QG[] f12365f;

    static {
        EnumC1085QG enumC1085QG = new EnumC1085QG("CPU_ACQUIRED", 0);
        f12360a = enumC1085QG;
        EnumC1085QG enumC1085QG2 = new EnumC1085QG("BLOCKING", 1);
        f12361b = enumC1085QG2;
        EnumC1085QG enumC1085QG3 = new EnumC1085QG("PARKING", 2);
        f12362c = enumC1085QG3;
        EnumC1085QG enumC1085QG4 = new EnumC1085QG("DORMANT", 3);
        f12363d = enumC1085QG4;
        EnumC1085QG enumC1085QG5 = new EnumC1085QG("TERMINATED", 4);
        f12364e = enumC1085QG5;
        EnumC1085QG[] enumC1085QGArr = {enumC1085QG, enumC1085QG2, enumC1085QG3, enumC1085QG4, enumC1085QG5};
        f12365f = enumC1085QGArr;
        LV1.m4405s(enumC1085QGArr);
    }

    public static EnumC1085QG valueOf(String str) {
        return (EnumC1085QG) Enum.valueOf(EnumC1085QG.class, str);
    }

    public static EnumC1085QG[] values() {
        return (EnumC1085QG[]) f12365f.clone();
    }
}

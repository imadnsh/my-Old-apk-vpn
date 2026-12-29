package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: TG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1281TG {

    /* renamed from: a */
    public static final EnumC1281TG f14601a;

    /* renamed from: b */
    public static final EnumC1281TG f14602b;

    /* renamed from: c */
    public static final EnumC1281TG f14603c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC1281TG[] f14604d;

    static {
        EnumC1281TG enumC1281TG = new EnumC1281TG("COROUTINE_SUSPENDED", 0);
        f14601a = enumC1281TG;
        EnumC1281TG enumC1281TG2 = new EnumC1281TG("UNDECIDED", 1);
        f14602b = enumC1281TG2;
        EnumC1281TG enumC1281TG3 = new EnumC1281TG("RESUMED", 2);
        f14603c = enumC1281TG3;
        EnumC1281TG[] enumC1281TGArr = {enumC1281TG, enumC1281TG2, enumC1281TG3};
        f14604d = enumC1281TGArr;
        LV1.m4405s(enumC1281TGArr);
    }

    public static EnumC1281TG valueOf(String str) {
        return (EnumC1281TG) Enum.valueOf(EnumC1281TG.class, str);
    }

    public static EnumC1281TG[] values() {
        return (EnumC1281TG[]) f14604d.clone();
    }
}

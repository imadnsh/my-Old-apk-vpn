package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC11822kq2 {

    /* renamed from: a */
    public static final EnumC11822kq2 f51182a;

    /* renamed from: b */
    public static final EnumC11822kq2 f51183b;

    /* renamed from: c */
    public static final EnumC11822kq2 f51184c;

    /* renamed from: d */
    public static final EnumC11822kq2 f51185d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC11822kq2[] f51186e;

    static {
        EnumC11822kq2 enumC11822kq2 = new EnumC11822kq2("NONE", 0);
        f51182a = enumC11822kq2;
        EnumC11822kq2 enumC11822kq22 = new EnumC11822kq2("CONNECTING", 1);
        f51183b = enumC11822kq22;
        EnumC11822kq2 enumC11822kq23 = new EnumC11822kq2("STARTED", 2);
        f51184c = enumC11822kq23;
        EnumC11822kq2 enumC11822kq24 = new EnumC11822kq2("DISCONNECTING", 3);
        f51185d = enumC11822kq24;
        EnumC11822kq2[] enumC11822kq2Arr = {enumC11822kq2, enumC11822kq22, enumC11822kq23, enumC11822kq24};
        f51186e = enumC11822kq2Arr;
        LV1.m4405s(enumC11822kq2Arr);
    }

    public static EnumC11822kq2 valueOf(String str) {
        return (EnumC11822kq2) Enum.valueOf(EnumC11822kq2.class, str);
    }

    public static EnumC11822kq2[] values() {
        return (EnumC11822kq2[]) f51186e.clone();
    }
}

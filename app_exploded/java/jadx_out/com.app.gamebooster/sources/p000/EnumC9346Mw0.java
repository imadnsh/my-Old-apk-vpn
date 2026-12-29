package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Mw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC9346Mw0 {

    /* renamed from: a */
    public static final EnumC9346Mw0 f9752a;

    /* renamed from: b */
    public static final EnumC9346Mw0 f9753b;

    /* renamed from: c */
    public static final EnumC9346Mw0 f9754c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC9346Mw0[] f9755d;

    static {
        EnumC9346Mw0 enumC9346Mw0 = new EnumC9346Mw0("Focused", 0);
        f9752a = enumC9346Mw0;
        EnumC9346Mw0 enumC9346Mw02 = new EnumC9346Mw0("UnfocusedEmpty", 1);
        f9753b = enumC9346Mw02;
        EnumC9346Mw0 enumC9346Mw03 = new EnumC9346Mw0("UnfocusedNotEmpty", 2);
        f9754c = enumC9346Mw03;
        f9755d = new EnumC9346Mw0[]{enumC9346Mw0, enumC9346Mw02, enumC9346Mw03};
    }

    public static EnumC9346Mw0 valueOf(String str) {
        return (EnumC9346Mw0) Enum.valueOf(EnumC9346Mw0.class, str);
    }

    public static EnumC9346Mw0[] values() {
        return (EnumC9346Mw0[]) f9755d.clone();
    }
}

package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC10621dV0 {

    /* renamed from: a */
    public static final EnumC10621dV0 f43399a;

    /* renamed from: b */
    public static final EnumC10621dV0 f43400b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC10621dV0[] f43401c;

    static {
        EnumC10621dV0 enumC10621dV0 = new EnumC10621dV0("OnErrorDiscard", 0);
        f43399a = enumC10621dV0;
        EnumC10621dV0 enumC10621dV02 = new EnumC10621dV0("OnErrorRecover", 1);
        f43400b = enumC10621dV02;
        f43401c = new EnumC10621dV0[]{enumC10621dV0, enumC10621dV02};
    }

    public static EnumC10621dV0 valueOf(String str) {
        return (EnumC10621dV0) Enum.valueOf(EnumC10621dV0.class, str);
    }

    public static EnumC10621dV0[] values() {
        return (EnumC10621dV0[]) f43401c.clone();
    }
}

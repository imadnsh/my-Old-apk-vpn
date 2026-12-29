package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: oq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC12475oq0 {

    /* renamed from: b */
    public static final EnumC12475oq0 f54307b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC12475oq0[] f54308c;

    /* renamed from: a */
    public final byte f54309a;

    static {
        EnumC12475oq0 enumC12475oq0 = new EnumC12475oq0("DESTINATION_UNREACHABLE", 0, (byte) 1);
        EnumC12475oq0 enumC12475oq02 = new EnumC12475oq0("PACKET_TOO_BIG", 1, (byte) 2);
        EnumC12475oq0 enumC12475oq03 = new EnumC12475oq0("TIME_EXCEEDED", 2, (byte) 3);
        EnumC12475oq0 enumC12475oq04 = new EnumC12475oq0("PARAMETER_PROBLEM", 3, (byte) 4);
        EnumC12475oq0 enumC12475oq05 = new EnumC12475oq0("ECHO", 4, Byte.MIN_VALUE);
        f54307b = enumC12475oq05;
        EnumC12475oq0[] enumC12475oq0Arr = {enumC12475oq0, enumC12475oq02, enumC12475oq03, enumC12475oq04, enumC12475oq05, new EnumC12475oq0("ECHO_REPLY", 5, (byte) -127)};
        f54308c = enumC12475oq0Arr;
        LV1.m4405s(enumC12475oq0Arr);
    }

    public EnumC12475oq0(String str, int i, byte b) {
        this.f54309a = b;
    }

    public static EnumC12475oq0 valueOf(String str) {
        return (EnumC12475oq0) Enum.valueOf(EnumC12475oq0.class, str);
    }

    public static EnumC12475oq0[] values() {
        return (EnumC12475oq0[]) f54308c.clone();
    }
}

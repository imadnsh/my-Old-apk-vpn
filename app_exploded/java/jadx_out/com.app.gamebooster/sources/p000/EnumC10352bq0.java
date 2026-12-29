package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC10352bq0 {

    /* renamed from: b */
    public static final EnumC10352bq0 f22046b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC10352bq0[] f22047c;

    /* renamed from: a */
    public final byte f22048a;

    static {
        EnumC10352bq0 enumC10352bq0 = new EnumC10352bq0("ECHO_REPLY", 0, (byte) 0);
        EnumC10352bq0 enumC10352bq02 = new EnumC10352bq0("DESTINATION_UNREACHABLE", 1, (byte) 3);
        EnumC10352bq0 enumC10352bq03 = new EnumC10352bq0("SOURCE_QUENCH", 2, (byte) 4);
        EnumC10352bq0 enumC10352bq04 = new EnumC10352bq0("REDIRECT", 3, (byte) 5);
        EnumC10352bq0 enumC10352bq05 = new EnumC10352bq0("ECHO", 4, (byte) 8);
        f22046b = enumC10352bq05;
        EnumC10352bq0[] enumC10352bq0Arr = {enumC10352bq0, enumC10352bq02, enumC10352bq03, enumC10352bq04, enumC10352bq05, new EnumC10352bq0("TIME_EXCEEDED", 5, (byte) 11), new EnumC10352bq0("PARAMETER_PROBLEM", 6, (byte) 12)};
        f22047c = enumC10352bq0Arr;
        LV1.m4405s(enumC10352bq0Arr);
    }

    public EnumC10352bq0(String str, int i, byte b) {
        this.f22048a = b;
    }

    public static EnumC10352bq0 valueOf(String str) {
        return (EnumC10352bq0) Enum.valueOf(EnumC10352bq0.class, str);
    }

    public static EnumC10352bq0[] values() {
        return (EnumC10352bq0[]) f22047c.clone();
    }
}

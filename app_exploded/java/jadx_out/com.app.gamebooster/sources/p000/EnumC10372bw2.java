package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC10372bw2 {

    /* renamed from: a */
    public static final EnumC10372bw2 f22164a;

    /* renamed from: b */
    public static final EnumC10372bw2 f22165b;

    /* renamed from: c */
    public static final EnumC10372bw2 f22166c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC10372bw2[] f22167d;

    static {
        EnumC10372bw2 enumC10372bw2 = new EnumC10372bw2("UNDEFINED", 0);
        f22164a = enumC10372bw2;
        EnumC10372bw2 enumC10372bw22 = new EnumC10372bw2("EXACTLY", 1);
        f22165b = enumC10372bw22;
        EnumC10372bw2 enumC10372bw23 = new EnumC10372bw2("AT_MOST", 2);
        f22166c = enumC10372bw23;
        f22167d = new EnumC10372bw2[]{enumC10372bw2, enumC10372bw22, enumC10372bw23};
    }

    /* renamed from: a */
    public static EnumC10372bw2 m10807a(int i) {
        if (i == 0) {
            return f22164a;
        }
        if (i == 1) {
            return f22165b;
        }
        if (i == 2) {
            return f22166c;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown enum value: "));
    }

    public static EnumC10372bw2 valueOf(String str) {
        return (EnumC10372bw2) Enum.valueOf(EnumC10372bw2.class, str);
    }

    public static EnumC10372bw2[] values() {
        return (EnumC10372bw2[]) f22167d.clone();
    }
}

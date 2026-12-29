package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC13876xR0 {

    /* renamed from: a */
    public static final EnumC13876xR0 f60372a;

    /* renamed from: b */
    public static final EnumC13876xR0 f60373b;

    /* renamed from: c */
    public static final EnumC13876xR0 f60374c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC13876xR0[] f60375d;

    static {
        EnumC13876xR0 enumC13876xR0 = new EnumC13876xR0("NOT_COMPUTED", 0);
        f60372a = enumC13876xR0;
        EnumC13876xR0 enumC13876xR02 = new EnumC13876xR0("COMPUTING", 1);
        f60373b = enumC13876xR02;
        EnumC13876xR0 enumC13876xR03 = new EnumC13876xR0("RECURSION_WAS_DETECTED", 2);
        f60374c = enumC13876xR03;
        f60375d = new EnumC13876xR0[]{enumC13876xR0, enumC13876xR02, enumC13876xR03};
    }

    public static EnumC13876xR0 valueOf(String str) {
        return (EnumC13876xR0) Enum.valueOf(EnumC13876xR0.class, str);
    }

    public static EnumC13876xR0[] values() {
        return (EnumC13876xR0[]) f60375d.clone();
    }
}

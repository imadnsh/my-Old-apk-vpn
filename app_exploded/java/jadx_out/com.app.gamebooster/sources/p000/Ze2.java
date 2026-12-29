package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Ze2 {

    /* renamed from: a */
    public static final Ze2 f19466a;

    /* renamed from: b */
    public static final Ze2 f19467b;

    /* renamed from: c */
    public static final Ze2 f19468c;

    /* renamed from: d */
    public static final Ze2 f19469d;

    /* renamed from: e */
    public static final /* synthetic */ Ze2[] f19470e;

    static {
        Ze2 ze2 = new Ze2("SUCCESSFUL", 0);
        f19466a = ze2;
        Ze2 ze22 = new Ze2("REREGISTER", 1);
        f19467b = ze22;
        Ze2 ze23 = new Ze2("CANCELLED", 2);
        f19468c = ze23;
        Ze2 ze24 = new Ze2("ALREADY_SELECTED", 3);
        f19469d = ze24;
        Ze2[] ze2Arr = {ze2, ze22, ze23, ze24};
        f19470e = ze2Arr;
        LV1.m4405s(ze2Arr);
    }

    public static Ze2 valueOf(String str) {
        return (Ze2) Enum.valueOf(Ze2.class, str);
    }

    public static Ze2[] values() {
        return (Ze2[]) f19470e.clone();
    }
}

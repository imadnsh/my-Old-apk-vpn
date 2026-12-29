package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PD1 {

    /* renamed from: a */
    public static final PD1 f11414a;

    /* renamed from: b */
    public static final PD1 f11415b;

    /* renamed from: c */
    public static final PD1 f11416c;

    /* renamed from: d */
    public static final PD1 f11417d;

    /* renamed from: e */
    public static final PD1 f11418e;

    /* renamed from: f */
    public static final PD1 f11419f;

    /* renamed from: g */
    public static final /* synthetic */ PD1[] f11420g;

    static {
        PD1 pd1 = new PD1("ShutDown", 0);
        f11414a = pd1;
        PD1 pd12 = new PD1("ShuttingDown", 1);
        f11415b = pd12;
        PD1 pd13 = new PD1("Inactive", 2);
        f11416c = pd13;
        PD1 pd14 = new PD1("InactivePendingWork", 3);
        f11417d = pd14;
        PD1 pd15 = new PD1("Idle", 4);
        f11418e = pd15;
        PD1 pd16 = new PD1("PendingWork", 5);
        f11419f = pd16;
        PD1[] pd1Arr = {pd1, pd12, pd13, pd14, pd15, pd16};
        f11420g = pd1Arr;
        LV1.m4405s(pd1Arr);
    }

    public static PD1 valueOf(String str) {
        return (PD1) Enum.valueOf(PD1.class, str);
    }

    public static PD1[] values() {
        return (PD1[]) f11420g.clone();
    }
}

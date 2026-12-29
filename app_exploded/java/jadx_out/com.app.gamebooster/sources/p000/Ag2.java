package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Ag2 {

    /* renamed from: a */
    public static final C14076yg2 f438a;

    /* renamed from: b */
    public static final C13751wg2 f439b;

    /* renamed from: c */
    public static final C14238zg2 f440c;

    /* renamed from: d */
    public static final C13914xg2 f441d;

    /* renamed from: e */
    public static final /* synthetic */ Ag2[] f442e;

    static {
        C14076yg2 c14076yg2 = new C14076yg2();
        f438a = c14076yg2;
        C13751wg2 c13751wg2 = new C13751wg2();
        f439b = c13751wg2;
        C14238zg2 c14238zg2 = new C14238zg2();
        f440c = c14238zg2;
        C13914xg2 c13914xg2 = new C13914xg2();
        f441d = c13914xg2;
        Ag2[] ag2Arr = {c14076yg2, c13751wg2, c14238zg2, c13914xg2};
        f442e = ag2Arr;
        LV1.m4405s(ag2Arr);
    }

    /* renamed from: b */
    public static Ag2 m267b(AbstractC11967lk2 abstractC11967lk2) {
        AbstractC10379bz0.m10865q(abstractC11967lk2, "<this>");
        if (abstractC11967lk2.mo363t0()) {
            return f439b;
        }
        if (abstractC11967lk2 instanceof C8568zQ) {
        }
        return AbstractC10369bv2.m10802x(C13557vU1.f59082a.m35140q0(), AbstractC14007yB2.m36010N(abstractC11967lk2), C10977fg2.f45118g) ? f441d : f440c;
    }

    public static Ag2 valueOf(String str) {
        return (Ag2) Enum.valueOf(Ag2.class, str);
    }

    public static Ag2[] values() {
        return (Ag2[]) f442e.clone();
    }

    /* renamed from: a */
    public abstract Ag2 mo268a(AbstractC11967lk2 abstractC11967lk2);
}

package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Pz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1067Pz {

    /* renamed from: a */
    public static final float[] f12088a;

    /* renamed from: b */
    public static final float[] f12089b;

    /* renamed from: c */
    public static final C13579vd2 f12090c;

    /* renamed from: d */
    public static final C13579vd2 f12091d;

    /* renamed from: e */
    public static final XI1 f12092e;

    /* renamed from: f */
    public static final XI1 f12093f;

    /* renamed from: g */
    public static final XI1 f12094g;

    /* renamed from: h */
    public static final XI1 f12095h;

    /* renamed from: i */
    public static final XI1 f12096i;

    /* renamed from: j */
    public static final XI1 f12097j;

    /* renamed from: k */
    public static final XI1 f12098k;

    /* renamed from: l */
    public static final XI1 f12099l;

    /* renamed from: m */
    public static final XI1 f12100m;

    /* renamed from: n */
    public static final XI1 f12101n;

    /* renamed from: o */
    public static final XI1 f12102o;

    /* renamed from: p */
    public static final XI1 f12103p;

    /* renamed from: q */
    public static final XI1 f12104q;

    /* renamed from: r */
    public static final XI1 f12105r;

    /* renamed from: s */
    public static final DI0 f12106s;

    /* renamed from: t */
    public static final DI0 f12107t;

    /* renamed from: u */
    public static final XI1 f12108u;

    /* renamed from: v */
    public static final XI1 f12109v;

    /* renamed from: w */
    public static final XI1 f12110w;

    /* renamed from: x */
    public static final C9093Id1 f12111x;

    /* renamed from: y */
    public static final AbstractC0934Nz[] f12112y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f12088a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f12089b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        C13579vd2 c13579vd2 = new C13579vd2(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C13579vd2 c13579vd22 = new C13579vd2(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C13579vd2 c13579vd23 = new C13579vd2(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f12090c = c13579vd23;
        C13579vd2 c13579vd24 = new C13579vd2(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f12091d = c13579vd24;
        Gs2 gs2 = AbstractC10369bv2.f22155f;
        XI1 xi1 = new XI1("sRGB IEC61966-2.1", fArr, gs2, c13579vd2, 0);
        f12092e = xi1;
        XI1 xi12 = new XI1("sRGB IEC61966-2.1 (Linear)", fArr, gs2, 1.0d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1);
        f12093f = xi12;
        XI1 xi13 = new XI1("scRGB-nl IEC 61966-2-2:2003", fArr, gs2, null, new C1058Ps(17), new C1058Ps(18), -0.799f, 2.399f, c13579vd2, 2);
        f12094g = xi13;
        XI1 xi14 = new XI1("scRGB IEC 61966-2-2:2003", fArr, gs2, 1.0d, -0.5f, 7.499f, 3);
        f12095h = xi14;
        XI1 xi15 = new XI1("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, gs2, new C13579vd2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f12096i = xi15;
        XI1 xi16 = new XI1("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, gs2, new C13579vd2(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f12097j = xi16;
        XI1 xi17 = new XI1("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new Gs2(0.314f, 0.351f), 2.6d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 6);
        f12098k = xi17;
        XI1 xi18 = new XI1("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, gs2, c13579vd2, 7);
        f12099l = xi18;
        XI1 xi19 = new XI1("NTSC (1953)", fArr2, AbstractC10369bv2.f22152c, new C13579vd2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f12100m = xi19;
        XI1 xi110 = new XI1("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, gs2, new C13579vd2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f12101n = xi110;
        XI1 xi111 = new XI1("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, gs2, 2.2d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 10);
        f12102o = xi111;
        XI1 xi112 = new XI1("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC10369bv2.f22153d, new C13579vd2(1.8d, 1.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0.0625d, 0.031248d), 11);
        f12103p = xi112;
        float[] fArr4 = {0.7347f, 0.2653f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0E-4f, -0.077f};
        Gs2 gs22 = AbstractC10369bv2.f22154e;
        XI1 xi113 = new XI1("SMPTE ST 2065-1:2012 ACES", fArr4, gs22, 1.0d, -65504.0f, 65504.0f, 12);
        f12104q = xi113;
        XI1 xi114 = new XI1("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, gs22, 1.0d, -65504.0f, 65504.0f, 13);
        f12105r = xi114;
        DI0 di0 = new DI0(14, 1, "Generic XYZ", AbstractC0462Gz.f5399b);
        f12106s = di0;
        long j = AbstractC0462Gz.f5400c;
        DI0 di02 = new DI0(15, 0, "Generic L*a*b*", j);
        f12107t = di02;
        XI1 xi115 = new XI1("None", fArr, gs2, c13579vd22, 16);
        f12108u = xi115;
        XI1 xi116 = new XI1("Hybrid Log Gamma encoding", fArr3, gs2, null, new C1058Ps(19), new C1058Ps(20), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, c13579vd23, 17);
        f12109v = xi116;
        XI1 xi117 = new XI1("Perceptual Quantizer encoding", fArr3, gs2, null, new C1058Ps(21), new C1058Ps(22), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, c13579vd24, 18);
        f12110w = xi117;
        C9093Id1 c9093Id1 = new C9093Id1("Oklab", j, 19);
        f12111x = c9093Id1;
        f12112y = new AbstractC0934Nz[]{xi1, xi12, xi13, xi14, xi15, xi16, xi17, xi18, xi19, xi110, xi111, xi112, xi113, xi114, di0, di02, xi115, xi116, xi117, c9093Id1};
    }

    /* renamed from: a */
    public static double m5794a(C13579vd2 c13579vd2, double d) {
        double d2 = d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d3 = d * d2;
        double d4 = c13579vd2.f59225b;
        double d5 = c13579vd2.f59226c;
        double d6 = c13579vd2.f59227d;
        double d7 = c13579vd2.f59228e;
        double d8 = c13579vd2.f59229f;
        double d9 = d4 * d3;
        return (c13579vd2.f59230g + 1.0d) * d2 * (d9 <= 1.0d ? Math.pow(d9, d5) : Math.exp((d3 - d8) * d6) + d7);
    }

    /* renamed from: b */
    public static double m5795b(C13579vd2 c13579vd2, double d) {
        double d2 = d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d3 = 1.0d / c13579vd2.f59225b;
        double d4 = 1.0d / c13579vd2.f59226c;
        double d5 = 1.0d / c13579vd2.f59227d;
        double d6 = c13579vd2.f59228e;
        double d7 = c13579vd2.f59229f;
        double d8 = (d * d2) / (c13579vd2.f59230g + 1.0d);
        return d2 * (d8 <= 1.0d ? Math.pow(d8, d4) * d3 : (Math.log(d8 - d6) * d5) + d7);
    }

    /* renamed from: c */
    public static double m5796c(C13579vd2 c13579vd2, double d) {
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d3 = d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d4 = d * d3;
        double d5 = c13579vd2.f59225b;
        double d6 = c13579vd2.f59227d;
        double pow = (Math.pow(d4, d6) * c13579vd2.f59226c) + d5;
        if (pow >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = pow;
        }
        return Math.pow(d2 / ((Math.pow(d4, d6) * c13579vd2.f59229f) + c13579vd2.f59228e), c13579vd2.f59230g) * d3;
    }

    /* renamed from: d */
    public static double m5797d(C13579vd2 c13579vd2, double d) {
        double d2 = d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d3 = d * d2;
        double d4 = -c13579vd2.f59225b;
        double d5 = c13579vd2.f59228e;
        double d6 = 1.0d / c13579vd2.f59230g;
        return Math.pow(Math.max((Math.pow(d3, d6) * d5) + d4, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) / ((Math.pow(d3, d6) * (-c13579vd2.f59229f)) + c13579vd2.f59226c), 1.0d / c13579vd2.f59227d) * d2;
    }
}

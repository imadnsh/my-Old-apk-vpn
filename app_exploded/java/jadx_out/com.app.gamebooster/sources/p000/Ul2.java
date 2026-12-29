package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ul2 {

    /* renamed from: d */
    public static final Ul2 f15701d = new Ul2(-1.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);

    /* renamed from: e */
    public static final Ul2 f15702e = new Ul2(1.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);

    /* renamed from: f */
    public static final Ul2 f15703f = new Ul2(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, -1.0d);

    /* renamed from: g */
    public static final Ul2 f15704g = new Ul2(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d);

    /* renamed from: h */
    public static final Ul2 f15705h = new Ul2(1.0d, -1.0d);

    /* renamed from: i */
    public static final Ul2 f15706i = new Ul2(1.0d, 1.0d);

    /* renamed from: j */
    public static final Ul2 f15707j = new Ul2(-1.0d, -1.0d);

    /* renamed from: k */
    public static final Ul2 f15708k = new Ul2(-1.0d, 1.0d);

    /* renamed from: l */
    public static final Ul2 f15709l = new Ul2(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);

    /* renamed from: a */
    public final double f15710a;

    /* renamed from: b */
    public final double f15711b;

    /* renamed from: c */
    public final double f15712c;

    public Ul2(double d, double d2) {
        double hypot = Math.hypot(d, d2);
        this.f15712c = hypot;
        boolean z = hypot > 0.1d;
        double d3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f15710a = z ? d / hypot : 0.0d;
        this.f15711b = z ? d2 / hypot : d3;
    }
}

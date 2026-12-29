package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: vd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13579vd2 {

    /* renamed from: a */
    public final double f59224a;

    /* renamed from: b */
    public final double f59225b;

    /* renamed from: c */
    public final double f59226c;

    /* renamed from: d */
    public final double f59227d;

    /* renamed from: e */
    public final double f59228e;

    /* renamed from: f */
    public final double f59229f;

    /* renamed from: g */
    public final double f59230g;

    public C13579vd2(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.f59224a = d;
        this.f59225b = d2;
        this.f59226c = d3;
        this.f59227d = d4;
        this.f59228e = d5;
        this.f59229f = d6;
        this.f59230g = d7;
        if (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d == -2.0d || d == -3.0d) {
            return;
        }
        if (d5 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d5 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d5);
        }
        if (d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d5 >= 1.0d && d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) && d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d4 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13579vd2)) {
            return false;
        }
        C13579vd2 c13579vd2 = (C13579vd2) obj;
        return Double.compare(this.f59224a, c13579vd2.f59224a) == 0 && Double.compare(this.f59225b, c13579vd2.f59225b) == 0 && Double.compare(this.f59226c, c13579vd2.f59226c) == 0 && Double.compare(this.f59227d, c13579vd2.f59227d) == 0 && Double.compare(this.f59228e, c13579vd2.f59228e) == 0 && Double.compare(this.f59229f, c13579vd2.f59229f) == 0 && Double.compare(this.f59230g, c13579vd2.f59230g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f59230g) + AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(Double.hashCode(this.f59224a) * 31, 31, this.f59225b), 31, this.f59226c), 31, this.f59227d), 31, this.f59228e), 31, this.f59229f);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f59224a + ", a=" + this.f59225b + ", b=" + this.f59226c + ", c=" + this.f59227d + ", d=" + this.f59228e + ", e=" + this.f59229f + ", f=" + this.f59230g + ')';
    }

    public /* synthetic */ C13579vd2(double d, double d2, double d3, double d4, double d5) {
        this(d, d2, d3, d4, d5, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }
}

package p000;

import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: tI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13207tI1 {

    /* renamed from: a */
    public final int f57643a;

    /* renamed from: b */
    public final long f57644b;

    /* renamed from: c */
    public final long f57645c;

    /* renamed from: d */
    public final double f57646d;

    /* renamed from: e */
    public final double f57647e;

    /* renamed from: f */
    public final long f57648f;

    public C13207tI1() {
        this(0, 0L, 0L, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0L, 63, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13207tI1)) {
            return false;
        }
        C13207tI1 c13207tI1 = (C13207tI1) obj;
        return this.f57643a == c13207tI1.f57643a && this.f57644b == c13207tI1.f57644b && this.f57645c == c13207tI1.f57645c && Double.compare(this.f57646d, c13207tI1.f57646d) == 0 && Double.compare(this.f57647e, c13207tI1.f57647e) == 0 && this.f57648f == c13207tI1.f57648f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f57648f) + AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Integer.hashCode(this.f57643a) * 31, 31, this.f57644b), 31, this.f57645c), 31, this.f57646d), 31, this.f57647e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RetryPolicy(maxAttempts=");
        sb.append(this.f57643a);
        sb.append(", initialBackoffMillis=");
        sb.append(this.f57644b);
        sb.append(", maxBackoffMillis=");
        sb.append(this.f57645c);
        sb.append(", backoffMultiplier=");
        sb.append(this.f57646d);
        sb.append(", jitterFactor=");
        sb.append(this.f57647e);
        sb.append(", maxTotalBackoffMillis=");
        return AbstractC8432xM.m35721g(sb, this.f57648f, ')');
    }

    public C13207tI1(int i, long j, long j2, double d, double d2, long j3) {
        this.f57643a = i;
        this.f57644b = j;
        this.f57645c = j2;
        this.f57646d = d;
        this.f57647e = d2;
        this.f57648f = j3;
    }

    public /* synthetic */ C13207tI1(int i, long j, long j2, double d, double d2, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i, (i2 & 2) != 0 ? 1000L : j, (i2 & 4) != 0 ? C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS : j2, (i2 & 8) != 0 ? 1.6d : d, (i2 & 16) != 0 ? 0.2d : d2, (i2 & 32) != 0 ? C1848C.DEFAULT_SEEK_FORWARD_INCREMENT_MS : j3);
    }
}

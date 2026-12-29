package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: sS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13064sS1 {

    /* renamed from: d */
    public static final C13064sS1 f57001d = new C13064sS1();

    /* renamed from: a */
    public final long f57002a;

    /* renamed from: b */
    public final long f57003b;

    /* renamed from: c */
    public final float f57004c;

    public C13064sS1(long j, long j2, float f) {
        this.f57002a = j;
        this.f57003b = j2;
        this.f57004c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13064sS1)) {
            return false;
        }
        C13064sS1 c13064sS1 = (C13064sS1) obj;
        return C8604zz.m36409c(this.f57002a, c13064sS1.f57002a) && C13089sd1.m34277b(this.f57003b, c13064sS1.f57003b) && this.f57004c == c13064sS1.f57004c;
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Float.hashCode(this.f57004c) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f57002a) * 31, 31, this.f57003b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        GD0.m2536r(this.f57002a, ", offset=", sb);
        sb.append((Object) C13089sd1.m34284i(this.f57003b));
        sb.append(", blurRadius=");
        return AbstractC0804Lz.m4596m(sb, this.f57004c, ')');
    }

    public /* synthetic */ C13064sS1() {
        this(AbstractC14007yB2.m36029f(4278190080L), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}

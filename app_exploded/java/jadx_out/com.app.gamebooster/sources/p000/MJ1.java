package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MJ1 {

    /* renamed from: a */
    public final float f9277a;

    /* renamed from: b */
    public final float f9278b;

    /* renamed from: c */
    public final float f9279c;

    /* renamed from: d */
    public final float f9280d;

    /* renamed from: e */
    public final long f9281e;

    /* renamed from: f */
    public final long f9282f;

    /* renamed from: g */
    public final long f9283g;

    /* renamed from: h */
    public final long f9284h;

    static {
        U51.m7246e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L);
    }

    public MJ1(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.f9277a = f;
        this.f9278b = f2;
        this.f9279c = f3;
        this.f9280d = f4;
        this.f9281e = j;
        this.f9282f = j2;
        this.f9283g = j3;
        this.f9284h = j4;
    }

    /* renamed from: a */
    public final float m4714a() {
        return this.f9280d - this.f9278b;
    }

    /* renamed from: b */
    public final float m4715b() {
        return this.f9279c - this.f9277a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MJ1)) {
            return false;
        }
        MJ1 mj1 = (MJ1) obj;
        return Float.compare(this.f9277a, mj1.f9277a) == 0 && Float.compare(this.f9278b, mj1.f9278b) == 0 && Float.compare(this.f9279c, mj1.f9279c) == 0 && Float.compare(this.f9280d, mj1.f9280d) == 0 && AbstractC12776qh2.m33612F(this.f9281e, mj1.f9281e) && AbstractC12776qh2.m33612F(this.f9282f, mj1.f9282f) && AbstractC12776qh2.m33612F(this.f9283g, mj1.f9283g) && AbstractC12776qh2.m33612F(this.f9284h, mj1.f9284h);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9284h) + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC8432xM.m35716b(this.f9280d, AbstractC8432xM.m35716b(this.f9279c, AbstractC8432xM.m35716b(this.f9278b, Float.hashCode(this.f9277a) * 31, 31), 31), 31), 31, this.f9281e), 31, this.f9282f), 31, this.f9283g);
    }

    public final String toString() {
        String str = Uv2.m7529s0(this.f9277a) + ", " + Uv2.m7529s0(this.f9278b) + ", " + Uv2.m7529s0(this.f9279c) + ", " + Uv2.m7529s0(this.f9280d);
        long j = this.f9281e;
        long j2 = this.f9282f;
        boolean m33612F = AbstractC12776qh2.m33612F(j, j2);
        long j3 = this.f9283g;
        long j4 = this.f9284h;
        if (!m33612F || !AbstractC12776qh2.m33612F(j2, j3) || !AbstractC12776qh2.m33612F(j3, j4)) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("RoundRect(rect=", str, ", topLeft=");
            m4597n.append((Object) AbstractC12776qh2.m33661t0(j));
            m4597n.append(", topRight=");
            m4597n.append((Object) AbstractC12776qh2.m33661t0(j2));
            m4597n.append(", bottomRight=");
            m4597n.append((Object) AbstractC12776qh2.m33661t0(j3));
            m4597n.append(", bottomLeft=");
            m4597n.append((Object) AbstractC12776qh2.m33661t0(j4));
            m4597n.append(')');
            return m4597n.toString();
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            StringBuilder m4597n2 = AbstractC0804Lz.m4597n("RoundRect(rect=", str, ", radius=");
            m4597n2.append(Uv2.m7529s0(Float.intBitsToFloat(i)));
            m4597n2.append(')');
            return m4597n2.toString();
        }
        StringBuilder m4597n3 = AbstractC0804Lz.m4597n("RoundRect(rect=", str, ", x=");
        m4597n3.append(Uv2.m7529s0(Float.intBitsToFloat(i)));
        m4597n3.append(", y=");
        m4597n3.append(Uv2.m7529s0(Float.intBitsToFloat(i2)));
        m4597n3.append(')');
        return m4597n3.toString();
    }
}

package p000;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: s9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8083s9 {

    /* renamed from: a */
    public final InterfaceC2015cR f56728a;

    /* renamed from: b */
    public long f56729b = 9205357640488583168L;

    /* renamed from: c */
    public final C1299TY f56730c;

    /* renamed from: d */
    public final C9433Ol1 f56731d;

    /* renamed from: e */
    public final boolean f56732e;

    /* renamed from: f */
    public boolean f56733f;

    /* renamed from: g */
    public long f56734g;

    /* renamed from: h */
    public long f56735h;

    /* renamed from: i */
    public final AbstractC0766LQ f56736i;

    public C8083s9(Context context, InterfaceC2015cR interfaceC2015cR, long j, InterfaceC12947rk1 interfaceC12947rk1) {
        this.f56728a = interfaceC2015cR;
        C1299TY c1299ty = new C1299TY(context, AbstractC14007yB2.m36023a0(j));
        this.f56730c = c1299ty;
        this.f56731d = new C9433Ol1(Ti2.f14964a, Y81.f18282g);
        this.f56732e = true;
        this.f56734g = 0L;
        this.f56735h = -1L;
        C8006r9 c8006r9 = new C8006r9(this, 0);
        C9279Lp1 c9279Lp1 = S32.f13612a;
        Z32 z32 = new Z32(null, null, c8006r9);
        this.f56736i = Build.VERSION.SDK_INT >= 31 ? new C9424Oh0(z32, this, c1299ty) : new C9424Oh0(z32, this, c1299ty, interfaceC12947rk1);
    }

    /* renamed from: a */
    public final void m34126a() {
        boolean z;
        C1299TY c1299ty = this.f56730c;
        EdgeEffect edgeEffect = c1299ty.f14779d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = c1299ty.f14780e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = c1299ty.f14781f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = c1299ty.f14782g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            m34129d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0138, code lost:
    
        if (r4 == r6) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m34127b(long r19, p000.C11586jO1 r21, p000.AbstractC0017AF r22) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8083s9.m34127b(long, jO1, AF):java.lang.Object");
    }

    /* renamed from: c */
    public final long m34128c() {
        long j = this.f56729b;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            j = AbstractC14007yB2.m36044u(this.f56734g);
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / Float.intBitsToFloat((int) (this.f56734g >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / Float.intBitsToFloat((int) (this.f56734g & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: d */
    public final void m34129d() {
        if (this.f56732e) {
            this.f56731d.setValue(Ti2.f14964a);
        }
    }

    /* renamed from: e */
    public final float m34130e(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (m34128c() >> 32));
        int i = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f56734g & 4294967295L));
        EdgeEffect m7019b = this.f56730c.m7019b();
        float f = -intBitsToFloat2;
        float f2 = 1 - intBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            f = AbstractC8381we.m35488d(m7019b, f, f2);
        } else {
            m7019b.onPull(f, f2);
        }
        return (i2 >= 31 ? AbstractC8381we.m35487c(m7019b) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Float.intBitsToFloat((int) (4294967295L & this.f56734g)) * (-f) : Float.intBitsToFloat(i);
    }

    /* renamed from: f */
    public final float m34131f(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (m34128c() & 4294967295L));
        int i = (int) (j >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f56734g >> 32));
        EdgeEffect m7020c = this.f56730c.m7020c();
        float f = 1 - intBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            intBitsToFloat2 = AbstractC8381we.m35488d(m7020c, intBitsToFloat2, f);
        } else {
            m7020c.onPull(intBitsToFloat2, f);
        }
        return (i2 >= 31 ? AbstractC8381we.m35487c(m7020c) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Float.intBitsToFloat((int) (this.f56734g >> 32)) * intBitsToFloat2 : Float.intBitsToFloat(i);
    }

    /* renamed from: g */
    public final float m34132g(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (m34128c() & 4294967295L));
        int i = (int) (j >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f56734g >> 32));
        EdgeEffect m7021d = this.f56730c.m7021d();
        float f = -intBitsToFloat2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            f = AbstractC8381we.m35488d(m7021d, f, intBitsToFloat);
        } else {
            m7021d.onPull(f, intBitsToFloat);
        }
        return (i2 >= 31 ? AbstractC8381we.m35487c(m7021d) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Float.intBitsToFloat((int) (this.f56734g >> 32)) * (-f) : Float.intBitsToFloat(i);
    }

    /* renamed from: h */
    public final float m34133h(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (m34128c() >> 32));
        int i = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.f56734g & 4294967295L));
        EdgeEffect m7022e = this.f56730c.m7022e();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            intBitsToFloat2 = AbstractC8381we.m35488d(m7022e, intBitsToFloat2, intBitsToFloat);
        } else {
            m7022e.onPull(intBitsToFloat2, intBitsToFloat);
        }
        return (i2 >= 31 ? AbstractC8381we.m35487c(m7022e) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Float.intBitsToFloat((int) (this.f56734g & 4294967295L)) * intBitsToFloat2 : Float.intBitsToFloat(i);
    }

    /* renamed from: i */
    public final void m34134i(long j) {
        boolean m33002a = C12417oV1.m33002a(this.f56734g, 0L);
        boolean m33002a2 = C12417oV1.m33002a(j, this.f56734g);
        this.f56734g = j;
        if (!m33002a2) {
            long m29576l0 = (C10987fk0.m29576l0(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (C10987fk0.m29576l0(Float.intBitsToFloat((int) (j >> 32))) << 32);
            C1299TY c1299ty = this.f56730c;
            c1299ty.f14778c = m29576l0;
            EdgeEffect edgeEffect = c1299ty.f14779d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (m29576l0 >> 32), (int) (m29576l0 & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c1299ty.f14780e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (m29576l0 >> 32), (int) (m29576l0 & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c1299ty.f14781f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (m29576l0 & 4294967295L), (int) (m29576l0 >> 32));
            }
            EdgeEffect edgeEffect4 = c1299ty.f14782g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (m29576l0 & 4294967295L), (int) (m29576l0 >> 32));
            }
            EdgeEffect edgeEffect5 = c1299ty.f14783h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (m29576l0 >> 32), (int) (m29576l0 & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c1299ty.f14784i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (m29576l0 >> 32), (int) (m29576l0 & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c1299ty.f14785j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (m29576l0 & 4294967295L), (int) (m29576l0 >> 32));
            }
            EdgeEffect edgeEffect8 = c1299ty.f14786k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & m29576l0), (int) (m29576l0 >> 32));
            }
        }
        if (m33002a || m33002a2) {
            return;
        }
        m34126a();
    }
}

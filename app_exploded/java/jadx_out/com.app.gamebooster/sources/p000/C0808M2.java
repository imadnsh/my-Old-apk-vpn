package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: M2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0808M2 extends AbstractC0595J2 {

    /* renamed from: e */
    public static C0808M2 f9134e;

    /* renamed from: f */
    public static final IH1 f9135f = IH1.f6271b;

    /* renamed from: g */
    public static final IH1 f9136g = IH1.f6270a;

    /* renamed from: c */
    public C10738e92 f9137c;

    /* renamed from: d */
    public QP1 f9138d;

    @Override // p000.AbstractC0595J2
    /* renamed from: e */
    public final int[] mo3727e(int i) {
        int i2;
        if (m3731i().length() <= 0 || i >= m3731i().length()) {
            return null;
        }
        try {
            QP1 qp1 = this.f9138d;
            if (qp1 == null) {
                AbstractC10379bz0.m10851d0("node");
                throw null;
            }
            C11403iE1 m6022g = qp1.m6022g();
            int round = Math.round(m6022g.f47008d - m6022g.f47006b);
            if (i <= 0) {
                i = 0;
            }
            C10738e92 c10738e92 = this.f9137c;
            if (c10738e92 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            int m6609d = c10738e92.f43866b.m6609d(i);
            C10738e92 c10738e922 = this.f9137c;
            if (c10738e922 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            float m6611f = c10738e922.f43866b.m6611f(m6609d) + round;
            C10738e92 c10738e923 = this.f9137c;
            if (c10738e923 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            if (c10738e923 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            if (m6611f < c10738e923.f43866b.m6611f(r0.f13602f - 1)) {
                C10738e92 c10738e924 = this.f9137c;
                if (c10738e924 == null) {
                    AbstractC10379bz0.m10851d0("layoutResult");
                    throw null;
                }
                i2 = c10738e924.f43866b.m6610e(m6611f);
            } else {
                C10738e92 c10738e925 = this.f9137c;
                if (c10738e925 == null) {
                    AbstractC10379bz0.m10851d0("layoutResult");
                    throw null;
                }
                i2 = c10738e925.f43866b.f13602f;
            }
            return m3730h(i, m4614m(i2 - 1, f9136g) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p000.AbstractC0595J2
    /* renamed from: k */
    public final int[] mo3733k(int i) {
        int i2;
        if (m3731i().length() <= 0 || i <= 0) {
            return null;
        }
        try {
            QP1 qp1 = this.f9138d;
            if (qp1 == null) {
                AbstractC10379bz0.m10851d0("node");
                throw null;
            }
            C11403iE1 m6022g = qp1.m6022g();
            int round = Math.round(m6022g.f47008d - m6022g.f47006b);
            int length = m3731i().length();
            if (length <= i) {
                i = length;
            }
            C10738e92 c10738e92 = this.f9137c;
            if (c10738e92 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            int m6609d = c10738e92.f43866b.m6609d(i);
            C10738e92 c10738e922 = this.f9137c;
            if (c10738e922 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            float m6611f = c10738e922.f43866b.m6611f(m6609d) - round;
            if (m6611f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                C10738e92 c10738e923 = this.f9137c;
                if (c10738e923 == null) {
                    AbstractC10379bz0.m10851d0("layoutResult");
                    throw null;
                }
                i2 = c10738e923.f43866b.m6610e(m6611f);
            } else {
                i2 = 0;
            }
            if (i == m3731i().length() && i2 < m6609d) {
                i2++;
            }
            return m3730h(m4614m(i2, f9135f), i);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public final int m4614m(int i, IH1 ih1) {
        C10738e92 c10738e92 = this.f9137c;
        if (c10738e92 == null) {
            AbstractC10379bz0.m10851d0("layoutResult");
            throw null;
        }
        int m29016g = c10738e92.m29016g(i);
        C10738e92 c10738e922 = this.f9137c;
        if (c10738e922 == null) {
            AbstractC10379bz0.m10851d0("layoutResult");
            throw null;
        }
        if (ih1 != c10738e922.m29017h(m29016g)) {
            C10738e92 c10738e923 = this.f9137c;
            if (c10738e923 != null) {
                return c10738e923.m29016g(i);
            }
            AbstractC10379bz0.m10851d0("layoutResult");
            throw null;
        }
        if (this.f9137c != null) {
            return r6.f43866b.m6608c(i, false) - 1;
        }
        AbstractC10379bz0.m10851d0("layoutResult");
        throw null;
    }
}

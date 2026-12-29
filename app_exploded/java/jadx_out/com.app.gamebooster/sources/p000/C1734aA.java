package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: aA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1734aA implements InterfaceC12255nX0, InterfaceC10600dK1 {

    /* renamed from: a */
    public final InterfaceC0719Kh f19865a;

    /* renamed from: b */
    public final InterfaceC7587l7 f19866b;

    public C1734aA(InterfaceC0719Kh interfaceC0719Kh, InterfaceC7587l7 interfaceC7587l7) {
        this.f19865a = interfaceC0719Kh;
        this.f19866b = interfaceC7587l7;
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: a */
    public final void mo9225a(int i, int[] iArr, int[] iArr2, InterfaceC12584pX0 interfaceC12584pX0) {
        this.f19865a.mo3276f(interfaceC12584pX0, i, iArr, iArr2);
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: b */
    public final int mo9226b(AbstractC10837eo1 abstractC10837eo1) {
        return abstractC10837eo1.f44409a;
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: c */
    public final int mo9227c(AbstractC10837eo1 abstractC10837eo1) {
        return abstractC10837eo1.f44410b;
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: d */
    public final long mo9228d(int i, int i2, int i3, boolean z) {
        return !z ? AbstractC8158tE.m34611a(0, i3, i, i2) : Y51.m8441z(0, i3, i, i2);
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: e */
    public final InterfaceC12420oX0 mo9229e(AbstractC10837eo1[] abstractC10837eo1Arr, InterfaceC12584pX0 interfaceC12584pX0, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return interfaceC12584pX0.mo3059R(i2, i, C13157t00.f57499a, new C1721Zz(i2, 0, abstractC10837eo1Arr, this, interfaceC12584pX0, iArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1734aA)) {
            return false;
        }
        C1734aA c1734aA = (C1734aA) obj;
        return AbstractC10379bz0.m10859k(this.f19865a, c1734aA.f19865a) && AbstractC10379bz0.m10859k(this.f19866b, c1734aA.f19866b);
    }

    public final int hashCode() {
        return this.f19866b.hashCode() + (this.f19865a.hashCode() * 31);
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f19865a.mo3274d());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            InterfaceC9674Sy0 interfaceC9674Sy0 = (InterfaceC9674Sy0) list.get(i4);
            float m8398E = Y51.m8398E(Y51.m8397D(interfaceC9674Sy0));
            int mo937c = interfaceC9674Sy0.mo937c(i);
            if (m8398E == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                i3 += mo937c;
            } else if (m8398E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f += m8398E;
                i2 = Math.max(i2, Math.round(mo937c / m8398E));
            }
        }
        return ((list.size() - 1) * mo1649G) + Math.round(i2 * f) + i3;
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f19865a.mo3274d());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * mo1649G, i);
        List list2 = list;
        int size = list2.size();
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC9674Sy0 interfaceC9674Sy0 = (InterfaceC9674Sy0) list.get(i3);
            float m8398E = Y51.m8398E(Y51.m8397D(interfaceC9674Sy0));
            if (m8398E == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                int min2 = Math.min(interfaceC9674Sy0.mo937c(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, interfaceC9674Sy0.mo935N(min2));
            } else if (m8398E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f += m8398E;
            }
        }
        int round = f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            InterfaceC9674Sy0 interfaceC9674Sy02 = (InterfaceC9674Sy0) list.get(i4);
            float m8398E2 = Y51.m8398E(Y51.m8397D(interfaceC9674Sy02));
            if (m8398E2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                i2 = Math.max(i2, interfaceC9674Sy02.mo935N(round != Integer.MAX_VALUE ? Math.round(round * m8398E2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        return AbstractC10075a61.m9202t0(this, C7945qE.m33514i(j), C7945qE.m33515j(j), C7945qE.m33512g(j), C7945qE.m33513h(j), interfaceC12584pX0.mo1649G(this.f19865a.mo3274d()), interfaceC12584pX0, list, new AbstractC10837eo1[list.size()], 0, list.size(), null, 0);
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f19865a.mo3274d());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            InterfaceC9674Sy0 interfaceC9674Sy0 = (InterfaceC9674Sy0) list.get(i4);
            float m8398E = Y51.m8398E(Y51.m8397D(interfaceC9674Sy0));
            int mo932E = interfaceC9674Sy0.mo932E(i);
            if (m8398E == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                i3 += mo932E;
            } else if (m8398E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f += m8398E;
                i2 = Math.max(i2, Math.round(mo932E / m8398E));
            }
        }
        return ((list.size() - 1) * mo1649G) + Math.round(i2 * f) + i3;
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f19865a.mo3274d());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * mo1649G, i);
        List list2 = list;
        int size = list2.size();
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC9674Sy0 interfaceC9674Sy0 = (InterfaceC9674Sy0) list.get(i3);
            float m8398E = Y51.m8398E(Y51.m8397D(interfaceC9674Sy0));
            if (m8398E == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                int min2 = Math.min(interfaceC9674Sy0.mo937c(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, interfaceC9674Sy0.mo934L(min2));
            } else if (m8398E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f += m8398E;
            }
        }
        int round = f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            InterfaceC9674Sy0 interfaceC9674Sy02 = (InterfaceC9674Sy0) list.get(i4);
            float m8398E2 = Y51.m8398E(Y51.m8397D(interfaceC9674Sy02));
            if (m8398E2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                i2 = Math.max(i2, interfaceC9674Sy02.mo934L(round != Integer.MAX_VALUE ? Math.round(round * m8398E2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f19865a + ", horizontalAlignment=" + this.f19866b + ')';
    }
}

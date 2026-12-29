package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: jK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11578jK1 implements InterfaceC12255nX0, InterfaceC10600dK1 {

    /* renamed from: a */
    public final InterfaceC0573Ih f49940a;

    /* renamed from: b */
    public final InterfaceC7718n7 f49941b;

    public C11578jK1(InterfaceC0573Ih interfaceC0573Ih, InterfaceC7718n7 interfaceC7718n7) {
        this.f49940a = interfaceC0573Ih;
        this.f49941b = interfaceC7718n7;
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: a */
    public final void mo9225a(int i, int[] iArr, int[] iArr2, InterfaceC12584pX0 interfaceC12584pX0) {
        this.f49940a.mo3275e(interfaceC12584pX0, i, iArr, interfaceC12584pX0.getLayoutDirection(), iArr2);
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: b */
    public final int mo9226b(AbstractC10837eo1 abstractC10837eo1) {
        return abstractC10837eo1.f44410b;
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: c */
    public final int mo9227c(AbstractC10837eo1 abstractC10837eo1) {
        return abstractC10837eo1.f44409a;
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: d */
    public final long mo9228d(int i, int i2, int i3, boolean z) {
        return !z ? AbstractC8158tE.m34611a(i, i2, 0, i3) : Y51.m8394A(i, i2, 0, i3);
    }

    @Override // p000.InterfaceC10600dK1
    /* renamed from: e */
    public final InterfaceC12420oX0 mo9229e(AbstractC10837eo1[] abstractC10837eo1Arr, InterfaceC12584pX0 interfaceC12584pX0, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return interfaceC12584pX0.mo3059R(i, i2, C13157t00.f57499a, new C7889pR(abstractC10837eo1Arr, this, i2, iArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11578jK1)) {
            return false;
        }
        C11578jK1 c11578jK1 = (C11578jK1) obj;
        return AbstractC10379bz0.m10859k(this.f49940a, c11578jK1.f49940a) && AbstractC10379bz0.m10859k(this.f49941b, c11578jK1.f49941b);
    }

    public final int hashCode() {
        return this.f49941b.hashCode() + (this.f49940a.hashCode() * 31);
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f49940a.mo3274d());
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
                int min2 = Math.min(interfaceC9674Sy0.mo935N(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, interfaceC9674Sy0.mo937c(min2));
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
                i2 = Math.max(i2, interfaceC9674Sy02.mo937c(round != Integer.MAX_VALUE ? Math.round(round * m8398E2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f49940a.mo3274d());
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
            int mo935N = interfaceC9674Sy0.mo935N(i);
            if (m8398E == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                i3 += mo935N;
            } else if (m8398E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f += m8398E;
                i2 = Math.max(i2, Math.round(mo935N / m8398E));
            }
        }
        return ((list.size() - 1) * mo1649G) + Math.round(i2 * f) + i3;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        return AbstractC10075a61.m9202t0(this, C7945qE.m33515j(j), C7945qE.m33514i(j), C7945qE.m33513h(j), C7945qE.m33512g(j), interfaceC12584pX0.mo1649G(this.f49940a.mo3274d()), interfaceC12584pX0, list, new AbstractC10837eo1[list.size()], 0, list.size(), null, 0);
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f49940a.mo3274d());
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
                int min2 = Math.min(interfaceC9674Sy0.mo935N(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, interfaceC9674Sy0.mo932E(min2));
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
                i2 = Math.max(i2, interfaceC9674Sy02.mo932E(round != Integer.MAX_VALUE ? Math.round(round * m8398E2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        int mo1649G = interfaceC9728Ty0.mo1649G(this.f49940a.mo3274d());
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
            int mo934L = interfaceC9674Sy0.mo934L(i);
            if (m8398E == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                i3 += mo934L;
            } else if (m8398E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f += m8398E;
                i2 = Math.max(i2, Math.round(mo934L / m8398E));
            }
        }
        return ((list.size() - 1) * mo1649G) + Math.round(i2 * f) + i3;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f49940a + ", verticalAlignment=" + this.f49941b + ')';
    }
}

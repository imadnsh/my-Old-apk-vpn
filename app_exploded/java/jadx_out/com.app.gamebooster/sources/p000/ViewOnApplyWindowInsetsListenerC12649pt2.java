package p000;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;
import java.util.WeakHashMap;

/* renamed from: pt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnApplyWindowInsetsListenerC12649pt2 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public final AbstractC12320nt2 f55168a;

    /* renamed from: b */
    public Qt2 f55169b;

    public ViewOnApplyWindowInsetsListenerC12649pt2(View view, AbstractC12320nt2 abstractC12320nt2) {
        Qt2 qt2;
        this.f55168a = abstractC12320nt2;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(view);
        if (m33688a != null) {
            int i = Build.VERSION.SDK_INT;
            qt2 = (i >= 34 ? new Dt2(m33688a) : i >= 31 ? new Ct2(m33688a) : i >= 30 ? new Bt2(m33688a) : i >= 29 ? new At2(m33688a) : new C14115yt2(m33688a)).mo353b();
        } else {
            qt2 = null;
        }
        this.f55169b = qt2;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.f55169b = Qt2.m6113g(view, windowInsets);
            return C12812qt2.m33721j(view, windowInsets);
        }
        Qt2 m6113g = Qt2.m6113g(view, windowInsets);
        Mt2 mt2 = m6113g.f12764a;
        if (this.f55169b == null) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            this.f55169b = AbstractC12794qn2.m33688a(view);
        }
        if (this.f55169b == null) {
            this.f55169b = m6113g;
            return C12812qt2.m33721j(view, windowInsets);
        }
        AbstractC12320nt2 m33722k = C12812qt2.m33722k(view);
        if (m33722k != null && Objects.equals(m33722k.mDispachedInsets, m6113g)) {
            return C12812qt2.m33721j(view, windowInsets);
        }
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        Qt2 qt2 = this.f55169b;
        int i = 1;
        while (i <= 512) {
            C9670Sw0 mo2445g = mt2.mo2445g(i);
            C9670Sw0 mo2445g2 = qt2.f12764a.mo2445g(i);
            int i2 = mo2445g.f14252a;
            int i3 = mo2445g.f14255d;
            int i4 = mo2445g.f14254c;
            int i5 = mo2445g.f14253b;
            int i6 = mo2445g2.f14252a;
            int i7 = mo2445g2.f14255d;
            int i8 = mo2445g2.f14254c;
            int i9 = mo2445g2.f14253b;
            if (i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7) {
                iArr = iArr2;
                z = true;
            } else {
                iArr = iArr2;
                z = false;
            }
            if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                if (z) {
                    iArr[0] = iArr[0] | i;
                } else {
                    iArr3[0] = iArr3[0] | i;
                }
            }
            i <<= 1;
            iArr2 = iArr;
        }
        int i10 = iArr2[0];
        int i11 = iArr3[0];
        int i12 = i10 | i11;
        if (i12 == 0) {
            this.f55169b = m6113g;
            return C12812qt2.m33721j(view, windowInsets);
        }
        Qt2 qt22 = this.f55169b;
        C13464ut2 c13464ut2 = new C13464ut2(i12, (i10 & 8) != 0 ? C12812qt2.f55837e : (i11 & 8) != 0 ? C12812qt2.f55838f : (i10 & 519) != 0 ? C12812qt2.f55839g : (i11 & 519) != 0 ? C12812qt2.f55840h : null, (i12 & 8) != 0 ? 160L : 250L);
        c13464ut2.f58704a.mo34465e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ValueAnimator duration = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f).setDuration(c13464ut2.f58704a.mo34462b());
        C9670Sw0 mo2445g3 = mt2.mo2445g(i12);
        C9670Sw0 mo2445g4 = qt22.f12764a.mo2445g(i12);
        int min = Math.min(mo2445g3.f14252a, mo2445g4.f14252a);
        int i13 = mo2445g3.f14253b;
        int i14 = mo2445g4.f14253b;
        int min2 = Math.min(i13, i14);
        int i15 = mo2445g3.f14254c;
        int i16 = mo2445g4.f14254c;
        int min3 = Math.min(i15, i16);
        int i17 = mo2445g3.f14255d;
        int i18 = mo2445g4.f14255d;
        C12157mt2 c12157mt2 = new C12157mt2(C9670Sw0.m6813c(min, min2, min3, Math.min(i17, i18)), C9670Sw0.m6813c(Math.max(mo2445g3.f14252a, mo2445g4.f14252a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)));
        C12812qt2.m33718g(view, c13464ut2, m6113g, false);
        duration.addUpdateListener(new C12486ot2(c13464ut2, m6113g, qt22, i12, view));
        duration.addListener(new Sd2(c13464ut2, view, 2));
        ViewTreeObserverOnPreDrawListenerC12766qe1.m33564a(view, new RunnableC0863Mu(3, view, c13464ut2, c12157mt2, duration, false));
        this.f55169b = m6113g;
        return C12812qt2.m33721j(view, windowInsets);
    }
}

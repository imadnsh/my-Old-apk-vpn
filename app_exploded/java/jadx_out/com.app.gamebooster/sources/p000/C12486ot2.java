package p000;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* renamed from: ot2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12486ot2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C13464ut2 f54379a;

    /* renamed from: b */
    public final /* synthetic */ Qt2 f54380b;

    /* renamed from: c */
    public final /* synthetic */ Qt2 f54381c;

    /* renamed from: d */
    public final /* synthetic */ int f54382d;

    /* renamed from: e */
    public final /* synthetic */ View f54383e;

    public C12486ot2(C13464ut2 c13464ut2, Qt2 qt2, Qt2 qt22, int i, View view) {
        this.f54379a = c13464ut2;
        this.f54380b = qt2;
        this.f54381c = qt22;
        this.f54382d = i;
        this.f54383e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C13464ut2 c13464ut2 = this.f54379a;
        c13464ut2.f58704a.mo34465e(animatedFraction);
        Qt2 qt2 = this.f54380b;
        Mt2 mt2 = qt2.f12764a;
        float mo34463c = c13464ut2.f58704a.mo34463c();
        PathInterpolator pathInterpolator = C12812qt2.f55837e;
        int i = Build.VERSION.SDK_INT;
        Et2 dt2 = i >= 34 ? new Dt2(qt2) : i >= 31 ? new Ct2(qt2) : i >= 30 ? new Bt2(qt2) : i >= 29 ? new At2(qt2) : new C14115yt2(qt2);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((this.f54382d & i2) == 0) {
                dt2.mo920c(i2, mt2.mo2445g(i2));
            } else {
                C9670Sw0 mo2445g = mt2.mo2445g(i2);
                C9670Sw0 mo2445g2 = this.f54381c.f12764a.mo2445g(i2);
                float f = 1.0f - mo34463c;
                dt2.mo920c(i2, Qt2.m6112e(mo2445g, (int) (((mo2445g.f14252a - mo2445g2.f14252a) * f) + 0.5d), (int) (((mo2445g.f14253b - mo2445g2.f14253b) * f) + 0.5d), (int) (((mo2445g.f14254c - mo2445g2.f14254c) * f) + 0.5d), (int) (((mo2445g.f14255d - mo2445g2.f14255d) * f) + 0.5d)));
            }
        }
        C12812qt2.m33719h(this.f54383e, dt2.mo353b(), Collections.singletonList(c13464ut2));
    }
}

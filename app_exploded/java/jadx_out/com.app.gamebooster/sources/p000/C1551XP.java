package p000;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.Window;

/* renamed from: XP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1551XP implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f17641a;

    /* renamed from: b */
    public final /* synthetic */ Object f17642b;

    public /* synthetic */ C1551XP(Object obj, int i) {
        this.f17641a = i;
        this.f17642b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.f17641a;
        Object obj = this.f17642b;
        switch (i) {
            case 0:
                C1616YP c1616yp = (C1616YP) obj;
                c1616yp.getClass();
                c1616yp.f18526F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c1616yp.invalidate(c1616yp.f18536a);
                break;
            case 1:
                AbstractC10379bz0.m10865q(valueAnimator, "it");
                View view = ((C1166RT) obj).f13131b;
                Object animatedValue = valueAnimator.getAnimatedValue();
                AbstractC10379bz0.m10863o(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                view.setAlpha(((Float) animatedValue).floatValue());
                break;
            case 2:
                C1102QX c1102qx = (C1102QX) obj;
                c1102qx.getClass();
                c1102qx.f12848d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                IU0 iu0 = (IU0) obj;
                EnumC0916Ni enumC0916Ni = iu0.f6394N;
                if (enumC0916Ni == null) {
                    enumC0916Ni = EnumC0916Ni.f10390a;
                }
                if (enumC0916Ni != EnumC0916Ni.f10391b) {
                    C0819MC c0819mc = iu0.f6415q;
                    if (c0819mc != null) {
                        c0819mc.mo4678r(iu0.f6400b.m6727a());
                        break;
                    }
                } else {
                    iu0.invalidateSelf();
                    break;
                }
                break;
            case 4:
                View view2 = (View) obj;
                C13092se1 c13092se1 = C13092se1.f57117a;
                AbstractC10379bz0.m10865q(view2, "$view");
                AbstractC10379bz0.m10865q(valueAnimator, "valueAnimator");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                AbstractC10379bz0.m10863o(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                view2.setBackgroundColor(((Integer) animatedValue2).intValue());
                break;
            case 5:
                C1231ST c1231st = (C1231ST) obj;
                AbstractC10379bz0.m10865q(valueAnimator, "animator");
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Float f = animatedValue3 instanceof Float ? (Float) animatedValue3 : null;
                if (f != null) {
                    c1231st.f13901a.setAlpha(f.floatValue());
                    break;
                }
                break;
            default:
                AbstractC10379bz0.m10865q(valueAnimator, "animator");
                Window window = ((Activity) obj).getWindow();
                if (window != null) {
                    Object animatedValue4 = valueAnimator.getAnimatedValue();
                    AbstractC10379bz0.m10863o(animatedValue4, "null cannot be cast to non-null type kotlin.Int");
                    window.setStatusBarColor(((Integer) animatedValue4).intValue());
                    break;
                }
                break;
        }
    }
}

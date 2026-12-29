package p000;

import android.animation.ValueAnimator;
import com.qmdeve.blurview.widget.BlurSwitchButtonView;

/* renamed from: ep */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6521ep implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f44417a;

    /* renamed from: b */
    public final /* synthetic */ BlurSwitchButtonView f44418b;

    public /* synthetic */ C6521ep(BlurSwitchButtonView blurSwitchButtonView, int i) {
        this.f44417a = i;
        this.f44418b = blurSwitchButtonView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f44417a) {
            case 0:
                this.f44418b.lambda$createSpringAnimator$3(valueAnimator);
                break;
            case 1:
                this.f44418b.lambda$startSwitchAnimation$0(valueAnimator);
                break;
            case 2:
                this.f44418b.lambda$startSwitchAnimation$1(valueAnimator);
                break;
            default:
                this.f44418b.lambda$startSwitchAnimation$2(valueAnimator);
                break;
        }
    }
}

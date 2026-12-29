package p000;

import android.animation.ValueAnimator;
import com.qmdeve.blurview.widget.BlurTitlebarView;

/* renamed from: gp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6653gp implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f45852a;

    /* renamed from: b */
    public final /* synthetic */ BlurTitlebarView f45853b;

    public /* synthetic */ C6653gp(BlurTitlebarView blurTitlebarView, int i) {
        this.f45852a = i;
        this.f45853b = blurTitlebarView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f45852a) {
            case 0:
                this.f45853b.lambda$animateTitleToCenter$2(valueAnimator);
                break;
            default:
                this.f45853b.lambda$animateSubtitleToCenter$3(valueAnimator);
                break;
        }
    }
}

package p000;

import com.qmdeve.blurview.widget.BlurFloatingButtonView;

/* renamed from: bp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC1976bp implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22041a;

    /* renamed from: b */
    public final /* synthetic */ BlurFloatingButtonView f22042b;

    public /* synthetic */ RunnableC1976bp(BlurFloatingButtonView blurFloatingButtonView, int i) {
        this.f22041a = i;
        this.f22042b = blurFloatingButtonView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22041a) {
            case 0:
                this.f22042b.applyRippleEffect();
                break;
            default:
                this.f22042b.lambda$onAttachedToWindow$1();
                break;
        }
    }
}

package p000;

import com.qmdeve.blurview.widget.BlurTitlebarView;

/* renamed from: fp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC6588fp implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f45214a;

    /* renamed from: b */
    public final /* synthetic */ BlurTitlebarView f45215b;

    public /* synthetic */ RunnableC6588fp(BlurTitlebarView blurTitlebarView, int i) {
        this.f45214a = i;
        this.f45215b = blurTitlebarView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45214a) {
            case 0:
                this.f45215b.lambda$initAttrs$0();
                break;
            case 1:
                this.f45215b.lambda$initAttrs$1();
                break;
            default:
                this.f45215b.adjustForStatusBar();
                break;
        }
    }
}

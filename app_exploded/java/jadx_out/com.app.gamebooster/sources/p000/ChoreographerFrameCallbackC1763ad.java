package p000;

import android.view.Choreographer;

/* renamed from: ad */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class ChoreographerFrameCallbackC1763ad implements Choreographer.FrameCallback {

    /* renamed from: a */
    public final /* synthetic */ int f20181a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f20182b;

    public /* synthetic */ ChoreographerFrameCallbackC1763ad(Runnable runnable, int i) {
        this.f20181a = i;
        this.f20182b = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.f20181a) {
            case 0:
                this.f20182b.run();
                break;
            default:
                this.f20182b.run();
                break;
        }
    }
}

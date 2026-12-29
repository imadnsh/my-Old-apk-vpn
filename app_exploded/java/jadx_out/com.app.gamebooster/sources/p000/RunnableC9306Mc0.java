package p000;

import android.view.Choreographer;

/* renamed from: Mc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC9306Mc0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f9435a;

    /* renamed from: b */
    public final /* synthetic */ ChoreographerFrameCallbackC9360Nc0 f9436b;

    public /* synthetic */ RunnableC9306Mc0(ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc0, int i) {
        this.f9435a = i;
        this.f9436b = choreographerFrameCallbackC9360Nc0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9435a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc0 = this.f9436b;
                choreographerFrameCallbackC9360Nc0.f10291b = choreographer;
                if (choreographer != null) {
                    choreographer.postFrameCallback(choreographerFrameCallbackC9360Nc0);
                    break;
                }
                break;
            default:
                Choreographer choreographer2 = Choreographer.getInstance();
                ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc02 = this.f9436b;
                choreographerFrameCallbackC9360Nc02.f10291b = choreographer2;
                if (choreographer2 != null) {
                    choreographer2.removeFrameCallback(choreographerFrameCallbackC9360Nc02);
                    break;
                }
                break;
        }
    }
}

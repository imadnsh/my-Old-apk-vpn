package p000;

import android.os.Trace;
import android.view.MotionEvent;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: j8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7451j8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f49817a;

    /* renamed from: b */
    public final /* synthetic */ AndroidComposeView f49818b;

    public /* synthetic */ RunnableC7451j8(AndroidComposeView androidComposeView, int i) {
        this.f49817a = i;
        this.f49818b = androidComposeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f49817a;
        AndroidComposeView androidComposeView = this.f49818b;
        switch (i) {
            case 0:
                Class cls = AndroidComposeView.f20689K0;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!androidComposeView.f20742h.isEmpty()) {
                    try {
                        ((InterfaceC13254te0) androidComposeView.f20742h.removeLast()).invoke();
                    } finally {
                        Trace.endSection();
                    }
                }
                return;
            default:
                androidComposeView.f20700C0 = false;
                MotionEvent motionEvent = androidComposeView.f20769u0;
                AbstractC10379bz0.m10862n(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                androidComposeView.m9527F(motionEvent);
                return;
        }
    }
}

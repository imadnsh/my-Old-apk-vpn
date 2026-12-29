package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.util.C7096d;
import p000.C0834MR;

/* renamed from: io.sentry.android.replay.screenshot.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC7084d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48478a;

    /* renamed from: b */
    public final /* synthetic */ C0834MR f48479b;

    public /* synthetic */ RunnableC7084d(C0834MR c0834mr, int i) {
        this.f48478a = i;
        this.f48479b = c0834mr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48478a) {
            case 0:
                C0834MR c0834mr = this.f48479b;
                if (!((Bitmap) c0834mr.f9340g).isRecycled()) {
                    synchronized (((Bitmap) c0834mr.f9340g)) {
                        if (!((Bitmap) c0834mr.f9340g).isRecycled()) {
                            ((Bitmap) c0834mr.f9340g).recycle();
                        }
                    }
                }
                ((C7096d) c0834mr.f9343j).close();
                return;
            default:
                C0834MR c0834mr2 = this.f48479b;
                try {
                    ((ReplayIntegration) c0834mr2.f9334a).m30908h0((Bitmap) c0834mr2.f9340g);
                    return;
                } finally {
                    c0834mr2.m4729j();
                }
        }
    }
}

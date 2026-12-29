package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.view.PixelCopy;
import android.view.Surface;
import io.sentry.EnumC7361t2;
import io.sentry.android.replay.C7115y;
import io.sentry.util.C7385a;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;
import p000.IK1;

/* renamed from: io.sentry.android.replay.screenshot.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC7081a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48461a;

    /* renamed from: b */
    public final /* synthetic */ C7083c f48462b;

    public /* synthetic */ RunnableC7081a(C7083c c7083c, int i) {
        this.f48461a = i;
        this.f48462b = c7083c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48461a) {
            case 0:
                final C7083c c7083c = this.f48462b;
                if (c7083c.f48474k.get()) {
                    c7083c.f48466c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Canvas Strategy already closed, skipping picture render", new Object[0]);
                    return;
                }
                Picture picture = (Picture) c7083c.f48469f.getAndSet(null);
                if (picture == null) {
                    return;
                }
                try {
                    Canvas lockHardwareCanvas = c7083c.f48476m.lockHardwareCanvas();
                    try {
                        lockHardwareCanvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
                        picture.draw(lockHardwareCanvas);
                        c7083c.f48476m.unlockCanvasAndPost(lockHardwareCanvas);
                        if (c7083c.f48468e == null) {
                            C7385a c7385a = c7083c.f48470g;
                            c7385a.m31259c();
                            try {
                                if (c7083c.f48468e == null) {
                                    C7115y c7115y = c7083c.f48467d;
                                    c7083c.f48468e = Bitmap.createBitmap(c7115y.f48567a, c7115y.f48568b, Bitmap.Config.RGB_565);
                                }
                                IK1.m3472U(c7385a, null);
                            } finally {
                            }
                        }
                        if (c7083c.f48474k.get()) {
                            c7083c.f48466c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", new Object[0]);
                            return;
                        }
                        Surface surface = c7083c.f48476m;
                        Bitmap bitmap = c7083c.f48468e;
                        AbstractC10379bz0.m10862n(bitmap);
                        PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.b
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i) {
                                C7083c c7083c2 = C7083c.this;
                                if (c7083c2.f48474k.get()) {
                                    c7083c2.f48466c.getLogger().mo30505i(EnumC7361t2.DEBUG, "CanvasStrategy is closed, ignoring capture result", new Object[0]);
                                    return;
                                }
                                if (i != 0) {
                                    c7083c2.f48466c.getLogger().mo30505i(EnumC7361t2.ERROR, AbstractC9327Mm1.m4805l(i, "Canvas Strategy: PixelCopy failed with code "), new Object[0]);
                                    c7083c2.f48472i.set(false);
                                    return;
                                }
                                c7083c2.f48472i.set(true);
                                Bitmap bitmap2 = c7083c2.f48468e;
                                if (bitmap2 == null || bitmap2.isRecycled()) {
                                    return;
                                }
                                c7083c2.f48465b.m30908h0(bitmap2);
                            }
                        }, c7083c.f48464a.m30901g());
                        return;
                    } catch (Throwable th) {
                        c7083c.f48476m.unlockCanvasAndPost(lockHardwareCanvas);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c7083c.f48466c.getLogger().mo30504f(EnumC7361t2.ERROR, "Canvas Strategy: picture render failed", th2);
                    c7083c.f48472i.set(false);
                    return;
                }
            default:
                C7083c c7083c2 = this.f48462b;
                Bitmap bitmap2 = c7083c2.f48468e;
                if (bitmap2 != null) {
                    synchronized (bitmap2) {
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    }
                }
                c7083c2.f48476m.release();
                c7083c2.f48475l.release();
                return;
        }
    }
}

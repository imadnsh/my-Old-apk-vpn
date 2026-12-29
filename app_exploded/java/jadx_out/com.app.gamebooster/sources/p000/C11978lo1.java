package p000;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.GlUtil;

/* renamed from: lo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11978lo1 extends Surface {

    /* renamed from: d */
    public static int f51840d;

    /* renamed from: e */
    public static boolean f51841e;

    /* renamed from: a */
    public final boolean f51842a;

    /* renamed from: b */
    public final HandlerThreadC11815ko1 f51843b;

    /* renamed from: c */
    public boolean f51844c;

    public C11978lo1(HandlerThreadC11815ko1 handlerThreadC11815ko1, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f51843b = handlerThreadC11815ko1;
        this.f51842a = z;
    }

    /* renamed from: a */
    public static synchronized boolean m32319a(Context context) {
        boolean z;
        synchronized (C11978lo1.class) {
            try {
                if (!f51841e) {
                    f51840d = GlUtil.isProtectedContentExtensionSupported(context) ? GlUtil.isSurfacelessContextExtensionSupported() ? 1 : 2 : 0;
                    f51841e = true;
                }
                z = f51840d != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* renamed from: b */
    public static C11978lo1 m32320b(Context context, boolean z) {
        boolean z2 = false;
        Assertions.checkState(!z || m32319a(context));
        HandlerThreadC11815ko1 handlerThreadC11815ko1 = new HandlerThreadC11815ko1("ExoPlayer:PlaceholderSurface");
        int i = z ? f51840d : 0;
        handlerThreadC11815ko1.start();
        Handler handler = new Handler(handlerThreadC11815ko1.getLooper(), handlerThreadC11815ko1);
        handlerThreadC11815ko1.f51152b = handler;
        handlerThreadC11815ko1.f51151a = new EGLSurfaceTexture(handler);
        synchronized (handlerThreadC11815ko1) {
            handlerThreadC11815ko1.f51152b.obtainMessage(1, i, 0).sendToTarget();
            while (handlerThreadC11815ko1.f51155e == null && handlerThreadC11815ko1.f51154d == null && handlerThreadC11815ko1.f51153c == null) {
                try {
                    handlerThreadC11815ko1.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = handlerThreadC11815ko1.f51154d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = handlerThreadC11815ko1.f51153c;
        if (error == null) {
            return (C11978lo1) Assertions.checkNotNull(handlerThreadC11815ko1.f51155e);
        }
        throw error;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f51843b) {
            try {
                if (!this.f51844c) {
                    HandlerThreadC11815ko1 handlerThreadC11815ko1 = this.f51843b;
                    Assertions.checkNotNull(handlerThreadC11815ko1.f51152b);
                    handlerThreadC11815ko1.f51152b.sendEmptyMessage(2);
                    this.f51844c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

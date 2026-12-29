package p000;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.EGLSurfaceTexture;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;

/* renamed from: ko1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class HandlerThreadC11815ko1 extends HandlerThread implements Handler.Callback {

    /* renamed from: a */
    public EGLSurfaceTexture f51151a;

    /* renamed from: b */
    public Handler f51152b;

    /* renamed from: c */
    public Error f51153c;

    /* renamed from: d */
    public RuntimeException f51154d;

    /* renamed from: e */
    public C11978lo1 f51155e;

    /* renamed from: a */
    public final void m32047a(int i) {
        Assertions.checkNotNull(this.f51151a);
        this.f51151a.init(i);
        this.f51155e = new C11978lo1(this, this.f51151a.getSurfaceTexture(), i != 0);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i == 1) {
                try {
                    try {
                        try {
                            m32047a(message.arg1);
                            synchronized (this) {
                                notify();
                            }
                            return true;
                        } catch (Error e) {
                            Log.m10129e("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                            this.f51153c = e;
                            synchronized (this) {
                                notify();
                            }
                        }
                    } catch (GlUtil.GlException e2) {
                        Log.m10129e("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                        this.f51154d = new IllegalStateException(e2);
                        synchronized (this) {
                            notify();
                        }
                    }
                } catch (RuntimeException e3) {
                    Log.m10129e("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f51154d = e3;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i == 2) {
                try {
                    Assertions.checkNotNull(this.f51151a);
                    this.f51151a.release();
                    return true;
                } catch (Throwable th) {
                    try {
                        Log.m10129e("PlaceholderSurface", "Failed to release placeholder surface", th);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}

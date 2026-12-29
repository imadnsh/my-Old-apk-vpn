package p000;

import android.os.SystemClock;
import androidx.media3.common.PlaybackException;
import com.facebook.react.modules.core.JavaTimerManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GA0 implements Runnable {

    /* renamed from: a */
    public final long f4812a;

    /* renamed from: b */
    public volatile boolean f4813b;

    /* renamed from: c */
    public final /* synthetic */ JavaTimerManager f4814c;

    public GA0(JavaTimerManager javaTimerManager, long j) {
        this.f4814c = javaTimerManager;
        this.f4812a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if (this.f4813b) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis() - (this.f4812a / PlaybackException.CUSTOM_ERROR_CODE_BASE);
        long currentTimeMillis = System.currentTimeMillis() - uptimeMillis;
        if (16.666666f - uptimeMillis < 1.0f) {
            return;
        }
        JavaTimerManager javaTimerManager = this.f4814c;
        synchronized (javaTimerManager.f26791f) {
            z = javaTimerManager.f26800o;
        }
        if (z) {
            this.f4814c.f26787b.callIdleCallbacks(currentTimeMillis);
        }
        this.f4814c.f26797l = null;
    }
}

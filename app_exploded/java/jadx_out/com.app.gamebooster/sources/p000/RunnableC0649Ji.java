package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Ji */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0649Ji implements Runnable {

    /* renamed from: g */
    public static Handler f7353g;

    /* renamed from: e */
    public boolean f7358e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC0720Ki f7359f;

    /* renamed from: b */
    public volatile int f7355b = 1;

    /* renamed from: c */
    public final AtomicBoolean f7356c = new AtomicBoolean();

    /* renamed from: d */
    public final AtomicBoolean f7357d = new AtomicBoolean();

    /* renamed from: a */
    public final PU0 f7354a = new PU0(this, new CallableC8239uU(this, 1));

    public RunnableC0649Ji(AbstractC0720Ki abstractC0720Ki) {
        this.f7359f = abstractC0720Ki;
    }

    /* renamed from: a */
    public final void m3872a(Object obj) {
        Handler handler;
        synchronized (RunnableC0649Ji.class) {
            try {
                if (f7353g == null) {
                    f7353g = new Handler(Looper.getMainLooper());
                }
                handler = f7353g;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new RunnableC12529p80(3, this, obj));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7358e = false;
        this.f7359f.executePendingTask();
    }
}

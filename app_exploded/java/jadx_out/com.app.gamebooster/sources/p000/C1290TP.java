package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: TP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1290TP extends AbstractC13263th0 {

    /* renamed from: p */
    public final Object f14687p = new Object();

    /* renamed from: q */
    public final ExecutorService f14688q = Executors.newFixedThreadPool(4, new ThreadFactoryC1227SP());

    /* renamed from: r */
    public volatile Handler f14689r;

    /* renamed from: e0 */
    public static Handler m6997e0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC7595lF.m32165a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}

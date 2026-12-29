package p000;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import androidx.core.os.OperationCanceledException;
import com.adjust.sdk.AdjustFactory;
import com.adjust.sdk.Reflection;
import java.util.concurrent.Callable;

/* renamed from: uU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CallableC8239uU implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f58464a;

    /* renamed from: b */
    public final /* synthetic */ Object f58465b;

    public /* synthetic */ CallableC8239uU(Object obj, int i) {
        this.f58464a = i;
        this.f58465b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f58464a) {
            case 0:
                synchronized (((C8440xU) this.f58465b)) {
                    try {
                        C8440xU c8440xU = (C8440xU) this.f58465b;
                        if (c8440xU.f60407i == null) {
                            return null;
                        }
                        c8440xU.m35764Q();
                        if (((C8440xU) this.f58465b).m35759A()) {
                            ((C8440xU) this.f58465b).m35763I();
                            ((C8440xU) this.f58465b).f60409k = 0;
                        }
                        return null;
                    } finally {
                    }
                }
            case 1:
                RunnableC0649Ji runnableC0649Ji = (RunnableC0649Ji) this.f58465b;
                runnableC0649Ji.f7357d.set(true);
                Object obj = null;
                try {
                    Process.setThreadPriority(10);
                    runnableC0649Ji.getClass();
                    try {
                        obj = runnableC0649Ji.f7359f.onLoadInBackground();
                    } catch (OperationCanceledException e) {
                        if (!runnableC0649Ji.f7356c.get()) {
                            throw e;
                        }
                    }
                    Binder.flushPendingCommands();
                    return obj;
                } catch (Throwable th) {
                    try {
                        runnableC0649Ji.f7356c.set(true);
                        throw th;
                    } finally {
                        runnableC0649Ji.m3872a(null);
                    }
                }
            case 2:
                try {
                    return ((Callable) this.f58465b).call();
                } catch (Throwable th2) {
                    AdjustFactory.getLogger().error("Callable error [%s] of type [%s]", th2.getMessage(), th2.getClass().getCanonicalName());
                    return null;
                }
            default:
                try {
                    return Reflection.getAdvertisingInfoObject((Context) this.f58465b);
                } catch (Exception unused) {
                    return null;
                }
        }
    }
}

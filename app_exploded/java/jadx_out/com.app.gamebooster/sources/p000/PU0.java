package p000;

import android.util.Log;
import io.sentry.EnumC7361t2;
import io.sentry.EnumC7421x2;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PU0 extends FutureTask {

    /* renamed from: a */
    public final /* synthetic */ int f11594a = 1;

    /* renamed from: b */
    public Object f11595b;

    public /* synthetic */ PU0(Callable callable) {
        super(callable);
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        switch (this.f11594a) {
            case 0:
                try {
                    if (!isCancelled()) {
                        try {
                            ((QU0) this.f11595b).m6042d((OU0) get());
                        } catch (InterruptedException | ExecutionException e) {
                            ((QU0) this.f11595b).m6042d(new OU0(e));
                        }
                    }
                    return;
                } finally {
                    this.f11595b = null;
                }
            default:
                RunnableC0649Ji runnableC0649Ji = (RunnableC0649Ji) this.f11595b;
                AtomicBoolean atomicBoolean = runnableC0649Ji.f7357d;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    runnableC0649Ji.m3872a(obj);
                    return;
                } catch (InterruptedException e2) {
                    AbstractC6925S.m30744a("AsyncTask", EnumC7361t2.WARNING, null, e2);
                    AbstractC6925S.m30745b(EnumC7421x2.WARN, null, e2);
                    Log.w("AsyncTask", e2);
                    return;
                } catch (CancellationException unused) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    runnableC0649Ji.m3872a(null);
                    return;
                } catch (ExecutionException e3) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", e3.getCause());
                } catch (Throwable th) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", th);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PU0(RunnableC0649Ji runnableC0649Ji, CallableC8239uU callableC8239uU) {
        super(callableC8239uU);
        this.f11595b = runnableC0649Ji;
    }
}

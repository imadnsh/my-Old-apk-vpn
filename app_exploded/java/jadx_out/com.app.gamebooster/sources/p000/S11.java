package p000;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S11 implements Executor {

    /* renamed from: a */
    public final /* synthetic */ Executor f13589a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC8760Ca0 f13590b;

    public S11(Executor executor, AbstractC8760Ca0 abstractC8760Ca0) {
        this.f13589a = executor;
        this.f13590b = abstractC8760Ca0;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f13589a.execute(runnable);
        } catch (RejectedExecutionException e) {
            this.f13590b.setException(e);
        }
    }
}

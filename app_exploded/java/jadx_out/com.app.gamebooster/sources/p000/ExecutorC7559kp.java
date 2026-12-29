package p000;

import java.util.concurrent.Executor;

/* renamed from: kp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ExecutorC7559kp implements Executor {

    /* renamed from: a */
    public final /* synthetic */ int f51166a;

    /* renamed from: b */
    public Object f51167b;

    /* renamed from: a */
    public void m32059a() {
        ThreadLocal threadLocal = (ThreadLocal) this.f51167b;
        Integer num = (Integer) threadLocal.get();
        if (num == null) {
            num = 0;
        }
        int intValue = num.intValue() - 1;
        if (intValue == 0) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(intValue));
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f51166a) {
            case 0:
                ThreadLocal threadLocal = (ThreadLocal) this.f51167b;
                Integer num = (Integer) threadLocal.get();
                if (num == null) {
                    num = 0;
                }
                int intValue = num.intValue() + 1;
                threadLocal.set(Integer.valueOf(intValue));
                try {
                    if (intValue <= 15) {
                        runnable.run();
                    } else {
                        C7633lp.f51853d.f51854a.execute(runnable);
                    }
                    m32059a();
                    return;
                } catch (Throwable th) {
                    m32059a();
                    throw th;
                }
            case 1:
                ((Executor) this.f51167b).execute(new RunnableC1332U3(runnable, 1));
                return;
            default:
                ((C10859ev2) this.f51167b).f44478c.post(runnable);
                return;
        }
    }

    public /* synthetic */ ExecutorC7559kp(Object obj, int i) {
        this.f51166a = i;
        this.f51167b = obj;
    }
}

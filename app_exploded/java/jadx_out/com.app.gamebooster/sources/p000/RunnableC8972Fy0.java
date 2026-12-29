package p000;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* renamed from: Fy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC8972Fy0 extends AbstractOwnableSynchronizer implements Runnable {

    /* renamed from: a */
    public final AbstractRunnableC9026Gy0 f4666a;

    public RunnableC8972Fy0(AbstractRunnableC9026Gy0 abstractRunnableC9026Gy0) {
        this.f4666a = abstractRunnableC9026Gy0;
    }

    /* renamed from: a */
    public static void m2468a(RunnableC8972Fy0 runnableC8972Fy0, Thread thread) {
        runnableC8972Fy0.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.f4666a.toString();
    }
}

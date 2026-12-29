package p000;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: GQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0419GQ extends TimerTask {

    /* renamed from: a */
    public final /* synthetic */ C1401V9 f4966a;

    /* renamed from: b */
    public final /* synthetic */ C0493HQ f4967b;

    /* renamed from: c */
    public final /* synthetic */ Timer f4968c;

    public C0419GQ(C1401V9 c1401v9, C0493HQ c0493hq, Timer timer) {
        this.f4966a = c1401v9;
        this.f4967b = c0493hq;
        this.f4968c = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        Timer timer = this.f4968c;
        C0493HQ c0493hq = this.f4967b;
        try {
            this.f4966a.invoke();
            AtomicReference atomicReference = c0493hq.f5768a;
            while (!atomicReference.compareAndSet(timer, null) && atomicReference.get() == timer) {
            }
        } catch (Throwable th) {
            AtomicReference atomicReference2 = c0493hq.f5768a;
            while (!atomicReference2.compareAndSet(timer, null) && atomicReference2.get() == timer) {
            }
            throw th;
        }
    }
}

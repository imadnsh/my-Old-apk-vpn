package p000;

/* renamed from: wv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC13796wv2 implements Runnable {

    /* renamed from: a */
    public final C13959xv2 f60022a;

    /* renamed from: b */
    public final Tu2 f60023b;

    public RunnableC13796wv2(C13959xv2 c13959xv2, Tu2 tu2) {
        this.f60022a = c13959xv2;
        this.f60023b = tu2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f60022a.f60754d) {
            try {
                if (((RunnableC13796wv2) this.f60022a.f60752b.remove(this.f60023b)) != null) {
                    InterfaceC13633vv2 interfaceC13633vv2 = (InterfaceC13633vv2) this.f60022a.f60753c.remove(this.f60023b);
                    if (interfaceC13633vv2 != null) {
                        Tu2 tu2 = this.f60023b;
                        C0355FQ c0355fq = (C0355FQ) interfaceC13633vv2;
                        C13996y80.m35989h().m35991e(C0355FQ.f4214o, "Exceeded time limits on execution for " + tu2);
                        c0355fq.f4222h.execute(new RunnableC0290EQ(c0355fq, 0));
                    }
                } else {
                    C13996y80.m35989h().m35991e("WrkTimerRunnable", "Timer with " + this.f60023b + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

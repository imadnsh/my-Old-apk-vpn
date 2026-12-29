package p000;

import java.util.concurrent.locks.LockSupport;

/* renamed from: Yo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1643Yo extends AbstractC7931q0 {

    /* renamed from: d */
    public final Thread f18822d;

    /* renamed from: e */
    public final AbstractC13815x20 f18823e;

    public C1643Yo(InterfaceC0481HG interfaceC0481HG, Thread thread, AbstractC13815x20 abstractC13815x20) {
        super(interfaceC0481HG, true);
        this.f18822d = thread;
        this.f18823e = abstractC13815x20;
    }

    @Override // p000.C12209nB0
    /* renamed from: p */
    public final void mo1891p(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f18822d;
        if (AbstractC10379bz0.m10859k(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}

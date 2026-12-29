package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: jO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11585jO0 extends AbstractC0685KG implements InterfaceC0160CQ {

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f49975g = AtomicIntegerFieldUpdater.newUpdater(C11585jO0.class, "runningWorkers$volatile");

    /* renamed from: b */
    public final /* synthetic */ InterfaceC0160CQ f49976b;

    /* renamed from: c */
    public final AbstractC0685KG f49977c;

    /* renamed from: d */
    public final int f49978d;

    /* renamed from: e */
    public final AR0 f49979e;

    /* renamed from: f */
    public final Object f49980f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public C11585jO0(AbstractC0685KG abstractC0685KG, int i) {
        InterfaceC0160CQ interfaceC0160CQ = abstractC0685KG instanceof InterfaceC0160CQ ? (InterfaceC0160CQ) abstractC0685KG : null;
        this.f49976b = interfaceC0160CQ == null ? AbstractC6691hO.f46244a : interfaceC0160CQ;
        this.f49977c = abstractC0685KG;
        this.f49978d = i;
        this.f49979e = new AR0();
        this.f49980f = new Object();
    }

    @Override // p000.InterfaceC0160CQ
    /* renamed from: M */
    public final InterfaceC1167RU mo1180M(long j, Runnable runnable, InterfaceC0481HG interfaceC0481HG) {
        return this.f49976b.mo1180M(j, runnable, interfaceC0481HG);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        Runnable m31483k0;
        this.f49979e.m172a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f49975g;
        if (atomicIntegerFieldUpdater.get(this) >= this.f49978d || !m31484l0() || (m31483k0 = m31483k0()) == null) {
            return;
        }
        try {
            AbstractC12602pe0.m33346U(this.f49977c, this, new RunnableC12529p80(2, this, m31483k0));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: h0 */
    public final void mo3537h0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        Runnable m31483k0;
        this.f49979e.m172a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f49975g;
        if (atomicIntegerFieldUpdater.get(this) >= this.f49978d || !m31484l0() || (m31483k0 = m31483k0()) == null) {
            return;
        }
        try {
            this.f49977c.mo3537h0(this, new RunnableC12529p80(2, this, m31483k0));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    /* renamed from: k0 */
    public final Runnable m31483k0() {
        while (true) {
            Runnable runnable = (Runnable) this.f49979e.m175d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f49980f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f49975g;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f49979e.m174c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* renamed from: l0 */
    public final boolean m31484l0() {
        synchronized (this.f49980f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f49975g;
            if (atomicIntegerFieldUpdater.get(this) >= this.f49978d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p000.InterfaceC0160CQ
    /* renamed from: p */
    public final void mo1181p(long j, C7770nu c7770nu) {
        this.f49976b.mo1181p(j, c7770nu);
    }

    @Override // p000.AbstractC0685KG
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f49977c);
        sb.append(".limitedParallelism(");
        return AbstractC8323vk.m35204o(sb, this.f49978d, ')');
    }
}

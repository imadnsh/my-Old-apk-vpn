package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: ba2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10306ba2 extends AbstractC10579dB0 {

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f21867g = AtomicIntegerFieldUpdater.newUpdater(C10306ba2.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* renamed from: e */
    public final Thread f21868e = Thread.currentThread();

    /* renamed from: f */
    public InterfaceC1167RU f21869f;

    /* renamed from: l */
    public static void m10671l(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: i */
    public final boolean mo7316i() {
        return true;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: j */
    public final void mo7317j(Throwable th) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = f21867g;
            i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1 || i == 2 || i == 3) {
                    return;
                }
                m10671l(i);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 2));
        this.f21868e.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    /* renamed from: k */
    public final void m10672k() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f21867g;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 2) {
                    if (i == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m10671l(i);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i, 1)) {
                InterfaceC1167RU interfaceC1167RU = this.f21869f;
                if (interfaceC1167RU != null) {
                    interfaceC1167RU.dispose();
                    return;
                }
                return;
            }
        }
    }
}

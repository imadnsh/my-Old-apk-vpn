package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: oz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12502oz0 extends AbstractC10579dB0 {

    /* renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f54512f = AtomicIntegerFieldUpdater.newUpdater(C12502oz0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e */
    public final C1391V f54513e;

    public C12502oz0(C1391V c1391v) {
        this.f54513e = c1391v;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: i */
    public final boolean mo7316i() {
        return true;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: j */
    public final void mo7317j(Throwable th) {
        if (f54512f.compareAndSet(this, 0, 1)) {
            this.f54513e.invoke(th);
        }
    }
}

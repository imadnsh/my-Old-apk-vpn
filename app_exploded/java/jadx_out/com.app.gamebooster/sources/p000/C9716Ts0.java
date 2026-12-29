package p000;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Ts0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9716Ts0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C9500Ps0 f15042i;

    /* renamed from: j */
    public final /* synthetic */ Vr2 f15043j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9716Ts0(C9500Ps0 c9500Ps0, Vr2 vr2) {
        super(0);
        this.f15042i = c9500Ps0;
        this.f15043j = vr2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Vr2 vr2;
        AtomicReference atomicReference = this.f15042i.f11947i;
        do {
            vr2 = this.f15043j;
            if (atomicReference.compareAndSet(vr2, null)) {
                break;
            }
        } while (atomicReference.get() == vr2);
        return Ti2.f14964a;
    }
}

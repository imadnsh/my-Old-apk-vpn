package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: EU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0294EU extends C13215tM1 {

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3417e = AtomicIntegerFieldUpdater.newUpdater(C0294EU.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p000.C13215tM1, p000.C12209nB0
    /* renamed from: p */
    public final void mo1891p(Object obj) {
        mo1892r(obj);
    }

    @Override // p000.C13215tM1, p000.C12209nB0
    /* renamed from: r */
    public final void mo1892r(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f3417e;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC12602pe0.m33343R(AbstractC10369bv2.m10803y(this.f57676d), AbstractC11621je0.m31652M(obj));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}

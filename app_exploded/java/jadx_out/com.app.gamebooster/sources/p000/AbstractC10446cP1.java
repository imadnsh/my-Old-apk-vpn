package p000;

import androidx.media3.common.C1848C;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: cP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10446cP1 extends AbstractC6549fD implements InterfaceC13674w91 {

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f22494d = AtomicIntegerFieldUpdater.newUpdater(AbstractC10446cP1.class, "cleanedAndPointers$volatile");

    /* renamed from: c */
    public final long f22495c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC10446cP1(long j, AbstractC10446cP1 abstractC10446cP1, int i) {
        super(abstractC10446cP1);
        this.f22495c = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // p000.AbstractC6549fD
    /* renamed from: d */
    public final boolean mo11035d() {
        return f22494d.get(this) == mo5435g() && m29400c() != null;
    }

    /* renamed from: f */
    public final boolean m11036f() {
        return f22494d.addAndGet(this, -65536) == mo5435g() && m29400c() != null;
    }

    /* renamed from: g */
    public abstract int mo5435g();

    /* renamed from: h */
    public abstract void mo5436h(int i, InterfaceC0481HG interfaceC0481HG);

    /* renamed from: i */
    public final void m11037i() {
        if (f22494d.incrementAndGet(this) == mo5435g()) {
            m29401e();
        }
    }

    /* renamed from: j */
    public final boolean m11038j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = f22494d;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == mo5435g() && m29400c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE + i));
        return true;
    }
}

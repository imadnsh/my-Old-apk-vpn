package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: dB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10579dB0 extends C14200zR0 implements InterfaceC1167RU, InterfaceC13791wu0 {

    /* renamed from: d */
    public C12209nB0 f43209d;

    @Override // p000.InterfaceC13791wu0
    /* renamed from: b */
    public final C12204n91 mo28790b() {
        return null;
    }

    @Override // p000.InterfaceC1167RU
    public final void dispose() {
        C12209nB0 m28791h = m28791h();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C12209nB0.f53001a;
            Object obj = atomicReferenceFieldUpdater.get(m28791h);
            if (obj instanceof AbstractC10579dB0) {
                if (obj != this) {
                    return;
                }
                C11361i00 c11361i00 = AbstractC0677K8.f7683l;
                while (!atomicReferenceFieldUpdater.compareAndSet(m28791h, obj, c11361i00)) {
                    if (atomicReferenceFieldUpdater.get(m28791h) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC13791wu0) || ((InterfaceC13791wu0) obj).mo28790b() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C14200zR0.f61832a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof NG1) {
                    C14200zR0 c14200zR0 = ((NG1) obj2).f10048a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                C14200zR0 c14200zR02 = (C14200zR0) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C14200zR0.f61834c;
                NG1 ng1 = (NG1) atomicReferenceFieldUpdater3.get(c14200zR02);
                if (ng1 == null) {
                    ng1 = new NG1(c14200zR02);
                    atomicReferenceFieldUpdater3.set(c14200zR02, ng1);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, ng1)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                c14200zR02.m36312d();
                return;
            }
        }
    }

    public ZA0 getParent() {
        return m28791h();
    }

    /* renamed from: h */
    public final C12209nB0 m28791h() {
        C12209nB0 c12209nB0 = this.f43209d;
        if (c12209nB0 != null) {
            return c12209nB0;
        }
        AbstractC10379bz0.m10851d0("job");
        throw null;
    }

    /* renamed from: i */
    public abstract boolean mo7316i();

    @Override // p000.InterfaceC13791wu0
    public final boolean isActive() {
        return true;
    }

    /* renamed from: j */
    public abstract void mo7317j(Throwable th);

    @Override // p000.C14200zR0
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC6490eM.m29044M(this) + "[job@" + AbstractC6490eM.m29044M(m28791h()) + ']';
    }
}

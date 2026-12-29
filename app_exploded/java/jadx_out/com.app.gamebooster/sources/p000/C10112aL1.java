package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: aL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10112aL1 implements InterfaceC8489yF, InterfaceC1345UG {

    /* renamed from: b */
    public static final AtomicReferenceFieldUpdater f19968b = AtomicReferenceFieldUpdater.newUpdater(C10112aL1.class, Object.class, "result");

    /* renamed from: a */
    public final InterfaceC8489yF f19969a;
    private volatile Object result;

    public C10112aL1(InterfaceC8489yF interfaceC8489yF, EnumC1281TG enumC1281TG) {
        this.f19969a = interfaceC8489yF;
        this.result = enumC1281TG;
    }

    /* renamed from: b */
    public final Object m9239b() {
        Object obj = this.result;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14602b;
        if (obj == enumC1281TG) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19968b;
            EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC1281TG, enumC1281TG2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC1281TG) {
                    obj = this.result;
                }
            }
            return EnumC1281TG.f14601a;
        }
        if (obj == EnumC1281TG.f14603c) {
            return EnumC1281TG.f14601a;
        }
        if (obj instanceof C11411iI1) {
            throw ((C11411iI1) obj).f47040a;
        }
        return obj;
    }

    @Override // p000.InterfaceC1345UG
    public final InterfaceC1345UG getCallerFrame() {
        InterfaceC8489yF interfaceC8489yF = this.f19969a;
        if (interfaceC8489yF instanceof InterfaceC1345UG) {
            return (InterfaceC1345UG) interfaceC8489yF;
        }
        return null;
    }

    @Override // p000.InterfaceC8489yF
    public final InterfaceC0481HG getContext() {
        return this.f19969a.getContext();
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14602b;
            if (obj2 == enumC1281TG) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19968b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC1281TG, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC1281TG) {
                        break;
                    }
                }
                return;
            }
            EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
            if (obj2 != enumC1281TG2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f19968b;
            EnumC1281TG enumC1281TG3 = EnumC1281TG.f14603c;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, enumC1281TG2, enumC1281TG3)) {
                if (atomicReferenceFieldUpdater2.get(this) != enumC1281TG2) {
                    break;
                }
            }
            this.f19969a.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f19969a;
    }

    public C10112aL1(InterfaceC8489yF interfaceC8489yF) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14602b;
        this.f19969a = interfaceC8489yF;
        this.result = enumC1281TG;
    }
}

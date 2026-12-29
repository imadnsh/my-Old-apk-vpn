package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: DU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0231DU extends AbstractC0360FU implements InterfaceC1345UG, InterfaceC8489yF {

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2697h = AtomicReferenceFieldUpdater.newUpdater(C0231DU.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: d */
    public final AbstractC0685KG f2698d;

    /* renamed from: e */
    public final AbstractC0017AF f2699e;

    /* renamed from: f */
    public Object f2700f;

    /* renamed from: g */
    public final Object f2701g;

    public C0231DU(AbstractC0685KG abstractC0685KG, AbstractC0017AF abstractC0017AF) {
        super(-1);
        this.f2698d = abstractC0685KG;
        this.f2699e = abstractC0017AF;
        this.f2700f = AbstractC12602pe0.f54945b;
        this.f2701g = AbstractC0492HP.m3115S(abstractC0017AF.get$context());
    }

    @Override // p000.AbstractC0360FU
    /* renamed from: d */
    public final InterfaceC8489yF mo1520d() {
        return this;
    }

    @Override // p000.InterfaceC1345UG
    public final InterfaceC1345UG getCallerFrame() {
        return this.f2699e;
    }

    @Override // p000.InterfaceC8489yF
    /* renamed from: getContext */
    public final InterfaceC0481HG get$context() {
        return this.f2699e.get$context();
    }

    @Override // p000.AbstractC0360FU
    /* renamed from: i */
    public final Object mo1521i() {
        Object obj = this.f2700f;
        this.f2700f = AbstractC12602pe0.f54945b;
        return obj;
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        Object c1339ua = m31478a == null ? obj : new C1339UA(false, m31478a);
        AbstractC0017AF abstractC0017AF = this.f2699e;
        InterfaceC0481HG interfaceC0481HG = abstractC0017AF.get$context();
        AbstractC0685KG abstractC0685KG = this.f2698d;
        if (AbstractC12602pe0.m33347V(abstractC0685KG, interfaceC0481HG)) {
            this.f2700f = c1339ua;
            this.f4274c = 0;
            AbstractC12602pe0.m33346U(abstractC0685KG, abstractC0017AF.get$context(), this);
            return;
        }
        AbstractC13815x20 m8152a = X92.m8152a();
        if (m8152a.f60072b >= 4294967296L) {
            this.f2700f = c1339ua;
            this.f4274c = 0;
            m8152a.m35636l0(this);
            return;
        }
        m8152a.m35637n0(true);
        try {
            InterfaceC0481HG interfaceC0481HG2 = abstractC0017AF.get$context();
            Object m3118V = AbstractC0492HP.m3118V(interfaceC0481HG2, this.f2701g);
            try {
                abstractC0017AF.resumeWith(obj);
                while (m8152a.m35638p0()) {
                }
            } finally {
                AbstractC0492HP.m3111O(interfaceC0481HG2, m3118V);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f2698d + ", " + AbstractC6490eM.m29085r0(this.f2699e) + ']';
    }
}

package p000;

import androidx.media3.common.C1848C;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletionHandlerException;

/* renamed from: nu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C7770nu extends AbstractC0360FU implements InterfaceC7640lu, InterfaceC1345UG, Rq2 {

    /* renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53600f = AtomicIntegerFieldUpdater.newUpdater(C7770nu.class, "_decisionAndIndex$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53601g = AtomicReferenceFieldUpdater.newUpdater(C7770nu.class, Object.class, "_state$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53602h = AtomicReferenceFieldUpdater.newUpdater(C7770nu.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d */
    public final InterfaceC8489yF f53603d;

    /* renamed from: e */
    public final InterfaceC0481HG f53604e;

    public C7770nu(int i, InterfaceC8489yF interfaceC8489yF) {
        super(i);
        this.f53603d = interfaceC8489yF;
        this.f53604e = interfaceC8489yF.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C1268T3.f14358a;
    }

    /* renamed from: D */
    public static Object m32851D(InterfaceC13674w91 interfaceC13674w91, Object obj, int i, InterfaceC9040He0 interfaceC9040He0) {
        if (obj instanceof C1339UA) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (interfaceC9040He0 != null || (interfaceC13674w91 instanceof InterfaceC6526eu)) {
            return new C1212SA(obj, interfaceC13674w91 instanceof InterfaceC6526eu ? (InterfaceC6526eu) interfaceC13674w91 : null, interfaceC9040He0, (Throwable) null, 16);
        }
        return obj;
    }

    /* renamed from: y */
    public static void m32852y(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* renamed from: A */
    public final void m32853A() {
        InterfaceC8489yF interfaceC8489yF = this.f53603d;
        Throwable th = null;
        C0231DU c0231du = interfaceC8489yF instanceof C0231DU ? (C0231DU) interfaceC8489yF : null;
        if (c0231du != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0231DU.f2697h;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(c0231du);
                C7894pV c7894pV = AbstractC12602pe0.f54946c;
                if (obj == c7894pV) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0231du, c7894pV, this)) {
                        if (atomicReferenceFieldUpdater.get(c0231du) != c7894pV) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0231du, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c0231du) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            m32860n();
            mo30169j(th);
        }
    }

    /* renamed from: B */
    public final void m32854B(Object obj, int i, InterfaceC9040He0 interfaceC9040He0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53601g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC13674w91) {
                Object m32851D = m32851D((InterfaceC13674w91) obj2, obj, i, interfaceC9040He0);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m32851D)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!m32867x()) {
                    m32860n();
                }
                m32861p(i);
                return;
            }
            if (obj2 instanceof C8067ru) {
                C8067ru c8067ru = (C8067ru) obj2;
                c8067ru.getClass();
                if (C8067ru.f56520c.compareAndSet(c8067ru, 0, 1)) {
                    if (interfaceC9040He0 != null) {
                        m32858l(interfaceC9040He0, c8067ru.f15266a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    /* renamed from: C */
    public final void m32855C(AbstractC0685KG abstractC0685KG) {
        InterfaceC8489yF interfaceC8489yF = this.f53603d;
        C0231DU c0231du = interfaceC8489yF instanceof C0231DU ? (C0231DU) interfaceC8489yF : null;
        m32854B(Ti2.f14964a, (c0231du != null ? c0231du.f2698d : null) == abstractC0685KG ? 4 : this.f4274c, null);
    }

    /* renamed from: E */
    public final C7894pV m32856E(Object obj, InterfaceC9040He0 interfaceC9040He0) {
        C7894pV c7894pV = AbstractC12586pY0.f54870a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53601g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC13674w91)) {
                return null;
            }
            Object m32851D = m32851D((InterfaceC13674w91) obj2, obj, this.f4274c, interfaceC9040He0);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m32851D)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!m32867x()) {
                m32860n();
            }
            return c7894pV;
        }
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: a */
    public final C7894pV mo30167a(Object obj, InterfaceC9040He0 interfaceC9040He0) {
        return m32856E(obj, interfaceC9040He0);
    }

    @Override // p000.Rq2
    /* renamed from: b */
    public final void mo6479b(AbstractC10446cP1 abstractC10446cP1, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f53600f;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        m32866w(abstractC10446cP1);
    }

    @Override // p000.AbstractC0360FU
    /* renamed from: c */
    public final void mo2288c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53601g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC13674w91) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C1339UA) {
                return;
            }
            if (!(obj instanceof C1212SA)) {
                cancellationException2 = cancellationException;
                C1212SA c1212sa = new C1212SA(obj, (InterfaceC6526eu) null, (InterfaceC9040He0) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1212sa)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C1212SA c1212sa2 = (C1212SA) obj;
            if (c1212sa2.f13725e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C1212SA m6669a = C1212SA.m6669a(c1212sa2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m6669a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    cancellationException2 = cancellationException;
                }
            }
            InterfaceC6526eu interfaceC6526eu = c1212sa2.f13722b;
            if (interfaceC6526eu != null) {
                m32857k(interfaceC6526eu, cancellationException);
            }
            InterfaceC9040He0 interfaceC9040He0 = c1212sa2.f13723c;
            if (interfaceC9040He0 != null) {
                m32858l(interfaceC9040He0, cancellationException, c1212sa2.f13721a);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // p000.AbstractC0360FU
    /* renamed from: d */
    public final InterfaceC8489yF mo1520d() {
        return this.f53603d;
    }

    @Override // p000.AbstractC0360FU
    /* renamed from: e */
    public final Throwable mo2289e(Object obj) {
        Throwable mo2289e = super.mo2289e(obj);
        if (mo2289e != null) {
            return mo2289e;
        }
        return null;
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: f */
    public final void mo30168f(Object obj, Function1 function1) {
        m32854B(obj, this.f4274c, function1 != null ? new C7704mu(function1, 0) : null);
    }

    @Override // p000.AbstractC0360FU
    /* renamed from: g */
    public final Object mo2290g(Object obj) {
        return obj instanceof C1212SA ? ((C1212SA) obj).f13721a : obj;
    }

    @Override // p000.InterfaceC1345UG
    public final InterfaceC1345UG getCallerFrame() {
        InterfaceC8489yF interfaceC8489yF = this.f53603d;
        if (interfaceC8489yF instanceof InterfaceC1345UG) {
            return (InterfaceC1345UG) interfaceC8489yF;
        }
        return null;
    }

    @Override // p000.InterfaceC8489yF
    public final InterfaceC0481HG getContext() {
        return this.f53604e;
    }

    @Override // p000.AbstractC0360FU
    /* renamed from: i */
    public final Object mo1521i() {
        return f53601g.get(this);
    }

    @Override // p000.InterfaceC7640lu
    public final boolean isActive() {
        return f53601g.get(this) instanceof InterfaceC13674w91;
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: j */
    public final boolean mo30169j(Throwable th) {
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53601g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC13674w91)) {
                return false;
            }
            boolean z = (obj instanceof InterfaceC6526eu) || (obj instanceof AbstractC10446cP1);
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            C8067ru c8067ru = new C8067ru(z, th2);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c8067ru)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            InterfaceC13674w91 interfaceC13674w91 = (InterfaceC13674w91) obj;
            if (interfaceC13674w91 instanceof InterfaceC6526eu) {
                m32857k((InterfaceC6526eu) obj, th);
            } else if (interfaceC13674w91 instanceof AbstractC10446cP1) {
                m32859m((AbstractC10446cP1) obj, th);
            }
            if (!m32867x()) {
                m32860n();
            }
            m32861p(this.f4274c);
            return true;
        }
    }

    /* renamed from: k */
    public final void m32857k(InterfaceC6526eu interfaceC6526eu, Throwable th) {
        try {
            interfaceC6526eu.mo28933a(th);
        } catch (Throwable th2) {
            AbstractC1609YI.m8535q(this.f53604e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* renamed from: l */
    public final void m32858l(InterfaceC9040He0 interfaceC9040He0, Throwable th, Object obj) {
        InterfaceC0481HG interfaceC0481HG = this.f53604e;
        try {
            interfaceC9040He0.invoke(th, obj, interfaceC0481HG);
        } catch (Throwable th2) {
            AbstractC1609YI.m8535q(interfaceC0481HG, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* renamed from: m */
    public final void m32859m(AbstractC10446cP1 abstractC10446cP1, Throwable th) {
        InterfaceC0481HG interfaceC0481HG = this.f53604e;
        int i = f53600f.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC10446cP1.mo5436h(i, interfaceC0481HG);
        } catch (Throwable th2) {
            AbstractC1609YI.m8535q(interfaceC0481HG, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* renamed from: n */
    public final void m32860n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53602h;
        InterfaceC1167RU interfaceC1167RU = (InterfaceC1167RU) atomicReferenceFieldUpdater.get(this);
        if (interfaceC1167RU == null) {
            return;
        }
        interfaceC1167RU.dispose();
        atomicReferenceFieldUpdater.set(this, C13022s91.f56737a);
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: o */
    public final void mo30170o(Object obj, InterfaceC9040He0 interfaceC9040He0) {
        m32854B(obj, this.f4274c, interfaceC9040He0);
    }

    /* renamed from: p */
    public final void m32861p(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f53600f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z = i == 4;
                InterfaceC8489yF interfaceC8489yF = this.f53603d;
                if (!z && (interfaceC8489yF instanceof C0231DU)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.f4274c;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        C0231DU c0231du = (C0231DU) interfaceC8489yF;
                        AbstractC0685KG abstractC0685KG = c0231du.f2698d;
                        InterfaceC0481HG context = c0231du.f2699e.getContext();
                        if (AbstractC12602pe0.m33347V(abstractC0685KG, context)) {
                            AbstractC12602pe0.m33346U(abstractC0685KG, context, this);
                            return;
                        }
                        AbstractC13815x20 m8152a = X92.m8152a();
                        if (m8152a.f60072b >= 4294967296L) {
                            m8152a.m35636l0(this);
                            return;
                        }
                        m8152a.m35637n0(true);
                        try {
                            AbstractC1609YI.m8502K(this, interfaceC8489yF, true);
                            do {
                            } while (m8152a.m35638p0());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                AbstractC1609YI.m8502K(this, interfaceC8489yF, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: q */
    public final void mo30171q(Object obj) {
        m32861p(this.f4274c);
    }

    /* renamed from: r */
    public Throwable mo29988r(C12209nB0 c12209nB0) {
        return c12209nB0.mo8855g();
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a != null) {
            obj = new C1339UA(false, m31478a);
        }
        m32854B(obj, this.f4274c, null);
    }

    /* renamed from: s */
    public final Object m32862s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        ZA0 za0;
        boolean m32867x = m32867x();
        do {
            atomicIntegerFieldUpdater = f53600f;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (m32867x) {
                    m32853A();
                }
                Object obj = f53601g.get(this);
                if (obj instanceof C1339UA) {
                    throw ((C1339UA) obj).f15266a;
                }
                int i3 = this.f4274c;
                if ((i3 != 1 && i3 != 2) || (za0 = (ZA0) this.f53604e.get(V81.f16067h)) == null || za0.isActive()) {
                    return mo2290g(obj);
                }
                CancellationException mo8855g = za0.mo8855g();
                mo2288c(mo8855g);
                throw mo8855g;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, C1848C.BUFFER_FLAG_LAST_SAMPLE + (536870911 & i)));
        if (((InterfaceC1167RU) f53602h.get(this)) == null) {
            m32864u();
        }
        if (m32867x) {
            m32853A();
        }
        return EnumC1281TG.f14601a;
    }

    /* renamed from: t */
    public final void m32863t() {
        InterfaceC1167RU m32864u = m32864u();
        if (m32864u == null || (f53601g.get(this) instanceof InterfaceC13674w91)) {
            return;
        }
        m32864u.dispose();
        f53602h.set(this, C13022s91.f56737a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo29989z());
        sb.append('(');
        sb.append(AbstractC6490eM.m29085r0(this.f53603d));
        sb.append("){");
        Object obj = f53601g.get(this);
        sb.append(obj instanceof InterfaceC13674w91 ? "Active" : obj instanceof C8067ru ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC6490eM.m29044M(this));
        return sb.toString();
    }

    /* renamed from: u */
    public final InterfaceC1167RU m32864u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ZA0 za0 = (ZA0) this.f53604e.get(V81.f16067h);
        if (za0 == null) {
            return null;
        }
        InterfaceC1167RU m34938B = AbstractC13426uh0.m34938B(za0, true, new C7857ow(this, 0));
        do {
            atomicReferenceFieldUpdater = f53602h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, m34938B)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return m34938B;
    }

    /* renamed from: v */
    public final void m32865v(Function1 function1) {
        m32866w(new C6461du(function1, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00b7, code lost:
    
        m32852y(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ba, code lost:
    
        throw null;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32866w(p000.InterfaceC13674w91 r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p000.C7770nu.f53601g
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof p000.C1268T3
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto Lae
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof p000.InterfaceC6526eu
            r3 = 0
            if (r1 != 0) goto Lb7
            boolean r1 = r2 instanceof p000.AbstractC10446cP1
            if (r1 != 0) goto Lb7
            boolean r1 = r2 instanceof p000.C1339UA
            if (r1 == 0) goto L5b
            r0 = r2
            UA r0 = (p000.C1339UA) r0
            r0.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = p000.C1339UA.f15265b
            r4 = 0
            r5 = 1
            boolean r1 = r1.compareAndSet(r0, r4, r5)
            if (r1 == 0) goto L57
            boolean r1 = r2 instanceof p000.C8067ru
            if (r1 == 0) goto Lae
            if (r2 == 0) goto L3d
            goto L3e
        L3d:
            r0 = r3
        L3e:
            if (r0 == 0) goto L42
            java.lang.Throwable r3 = r0.f15266a
        L42:
            boolean r0 = r8 instanceof p000.InterfaceC6526eu
            if (r0 == 0) goto L4c
            eu r8 = (p000.InterfaceC6526eu) r8
            r7.m32857k(r8, r3)
            return
        L4c:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>"
            p000.AbstractC10379bz0.m10863o(r8, r0)
            cP1 r8 = (p000.AbstractC10446cP1) r8
            r7.m32859m(r8, r3)
            return
        L57:
            m32852y(r8, r2)
            throw r3
        L5b:
            boolean r1 = r2 instanceof p000.C1212SA
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler"
            if (r1 == 0) goto L94
            r1 = r2
            SA r1 = (p000.C1212SA) r1
            eu r5 = r1.f13722b
            if (r5 != 0) goto L90
            boolean r5 = r8 instanceof p000.AbstractC10446cP1
            if (r5 == 0) goto L6d
            return
        L6d:
            p000.AbstractC10379bz0.m10863o(r8, r4)
            r4 = r8
            eu r4 = (p000.InterfaceC6526eu) r4
            java.lang.Throwable r5 = r1.f13725e
            if (r5 == 0) goto L7b
            r7.m32857k(r4, r5)
            return
        L7b:
            r5 = 29
            SA r1 = p000.C1212SA.m6669a(r1, r4, r3, r5)
        L81:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L88
            goto Lae
        L88:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L81
            goto L0
        L90:
            m32852y(r8, r2)
            throw r3
        L94:
            boolean r1 = r8 instanceof p000.AbstractC10446cP1
            if (r1 == 0) goto L99
            return
        L99:
            p000.AbstractC10379bz0.m10863o(r8, r4)
            r3 = r8
            eu r3 = (p000.InterfaceC6526eu) r3
            SA r1 = new SA
            r5 = 0
            r6 = 28
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
        La8:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto Laf
        Lae:
            return
        Laf:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto La8
            goto L0
        Lb7:
            m32852y(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7770nu.m32866w(w91):void");
    }

    /* renamed from: x */
    public final boolean m32867x() {
        if (this.f4274c != 2) {
            return false;
        }
        InterfaceC8489yF interfaceC8489yF = this.f53603d;
        AbstractC10379bz0.m10863o(interfaceC8489yF, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return C0231DU.f2697h.get((C0231DU) interfaceC8489yF) != null;
    }

    /* renamed from: z */
    public String mo29989z() {
        return "CancellableContinuation";
    }
}

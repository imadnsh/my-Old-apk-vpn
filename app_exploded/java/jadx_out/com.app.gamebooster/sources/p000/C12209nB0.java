package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;

/* renamed from: nB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12209nB0 implements ZA0, InterfaceC9649Sl1 {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53001a = AtomicReferenceFieldUpdater.newUpdater(C12209nB0.class, Object.class, "_state$volatile");

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53002b = AtomicReferenceFieldUpdater.newUpdater(C12209nB0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C12209nB0(boolean z) {
        this._state$volatile = z ? AbstractC0677K8.f7683l : AbstractC0677K8.f7682k;
    }

    /* renamed from: W */
    public static C7992qw m32611W(C14200zR0 c14200zR0) {
        while (c14200zR0.mo32596g()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C14200zR0.f61833b;
            C14200zR0 m36312d = c14200zR0.m36312d();
            if (m36312d == null) {
                Object obj = atomicReferenceFieldUpdater.get(c14200zR0);
                while (true) {
                    c14200zR0 = (C14200zR0) obj;
                    if (!c14200zR0.mo32596g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c14200zR0);
                }
            } else {
                c14200zR0 = m36312d;
            }
        }
        while (true) {
            c14200zR0 = c14200zR0.m36314f();
            if (!c14200zR0.mo32596g()) {
                if (c14200zR0 instanceof C7992qw) {
                    return (C7992qw) c14200zR0;
                }
                if (c14200zR0 instanceof C12204n91) {
                    return null;
                }
            }
        }
    }

    /* renamed from: d0 */
    public static String m32612d0(Object obj) {
        if (!(obj instanceof C11557jB0)) {
            return obj instanceof InterfaceC13791wu0 ? ((InterfaceC13791wu0) obj).isActive() ? "Active" : "New" : obj instanceof C1339UA ? "Cancelled" : "Completed";
        }
        C11557jB0 c11557jB0 = (C11557jB0) obj;
        return c11557jB0.m31449d() ? "Cancelling" : C11557jB0.f49858b.get(c11557jB0) == 1 ? "Completing" : "Active";
    }

    @Override // p000.ZA0
    /* renamed from: A */
    public final InterfaceC1167RU mo8849A(Function1 function1) {
        return m32620P(true, new C1359UU(function1, 1));
    }

    /* renamed from: B */
    public final Object m32613B(C11557jB0 c11557jB0, Object obj) {
        Throwable m32615F;
        C1339UA c1339ua = obj instanceof C1339UA ? (C1339UA) obj : null;
        Throwable th = c1339ua != null ? c1339ua.f15266a : null;
        synchronized (c11557jB0) {
            c11557jB0.m31449d();
            ArrayList<Throwable> m31450e = c11557jB0.m31450e(th);
            m32615F = m32615F(c11557jB0, m31450e);
            if (m32615F != null && m31450e.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(m31450e.size()));
                for (Throwable th2 : m31450e) {
                    if (th2 != m32615F && th2 != m32615F && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        C90.m1089h(m32615F, th2);
                    }
                }
            }
        }
        if (m32615F != null && m32615F != th) {
            obj = new C1339UA(false, m32615F);
        }
        if (m32615F != null && (m32636v(m32615F) || mo32617M(m32615F))) {
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C1339UA.f15265b.compareAndSet((C1339UA) obj, 0, 1);
        }
        mo32626Y(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53001a;
        Object c13954xu0 = obj instanceof InterfaceC13791wu0 ? new C13954xu0((InterfaceC13791wu0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c11557jB0, c13954xu0) && atomicReferenceFieldUpdater.get(this) == c11557jB0) {
        }
        m32638y(c11557jB0, obj);
        return obj;
    }

    @Override // p000.ZA0
    /* renamed from: C */
    public final Object mo8850C(AbstractC0017AF abstractC0017AF) {
        Object obj;
        Ti2 ti2;
        do {
            obj = f53001a.get(this);
            boolean z = obj instanceof InterfaceC13791wu0;
            ti2 = Ti2.f14964a;
            if (!z) {
                AbstractC13426uh0.m34977v(abstractC0017AF.getContext());
                return ti2;
            }
        } while (m32629c0(obj) < 0);
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(abstractC0017AF));
        c7770nu.m32863t();
        c7770nu.m32866w(new C6461du(AbstractC13426uh0.m34938B(this, true, new C7857ow(c7770nu, 1)), 2));
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (m32862s != enumC1281TG) {
            m32862s = ti2;
        }
        return m32862s == enumC1281TG ? m32862s : ti2;
    }

    @Override // p000.ZA0
    /* renamed from: D */
    public final InterfaceC1167RU mo8851D(boolean z, boolean z2, C1391V c1391v) {
        return m32620P(z2, z ? new C12502oz0(c1391v) : new C1359UU(c1391v, 1));
    }

    /* renamed from: E */
    public final Object m32614E() {
        Object obj = f53001a.get(this);
        if (obj instanceof InterfaceC13791wu0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C1339UA) {
            throw ((C1339UA) obj).f15266a;
        }
        return AbstractC0677K8.m4006C0(obj);
    }

    /* renamed from: F */
    public final Throwable m32615F(C11557jB0 c11557jB0, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c11557jB0.m31449d()) {
                return new JobCancellationException(mo32637w(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // p000.ZA0
    /* renamed from: I */
    public final InterfaceC7926pw mo8852I(C12209nB0 c12209nB0) {
        C7992qw c7992qw = new C7992qw(c12209nB0);
        c7992qw.f43209d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53001a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C11361i00) {
                C11361i00 c11361i00 = (C11361i00) obj;
                if (c11361i00.f46761a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c7992qw)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                m32627a0(c11361i00);
            } else {
                boolean z = obj instanceof InterfaceC13791wu0;
                C13022s91 c13022s91 = C13022s91.f56737a;
                if (!z) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C1339UA c1339ua = obj2 instanceof C1339UA ? (C1339UA) obj2 : null;
                    c7992qw.mo7317j(c1339ua != null ? c1339ua.f15266a : null);
                    return c13022s91;
                }
                C12204n91 mo28790b = ((InterfaceC13791wu0) obj).mo28790b();
                if (mo28790b == null) {
                    AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m32628b0((AbstractC10579dB0) obj);
                } else if (!mo28790b.m36311c(c7992qw, 7)) {
                    boolean m36311c = mo28790b.m36311c(c7992qw, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof C11557jB0) {
                        r4 = ((C11557jB0) obj3).m31448c();
                    } else {
                        C1339UA c1339ua2 = obj3 instanceof C1339UA ? (C1339UA) obj3 : null;
                        if (c1339ua2 != null) {
                            r4 = c1339ua2.f15266a;
                        }
                    }
                    c7992qw.mo7317j(r4);
                    if (m36311c) {
                        break loop0;
                    }
                    return c13022s91;
                }
            }
        }
        return c7992qw;
    }

    /* renamed from: J */
    public boolean mo9232J() {
        return true;
    }

    /* renamed from: K */
    public boolean mo9233K() {
        return this instanceof C1079QA;
    }

    /* renamed from: L */
    public final C12204n91 m32616L(InterfaceC13791wu0 interfaceC13791wu0) {
        C12204n91 mo28790b = interfaceC13791wu0.mo28790b();
        if (mo28790b != null) {
            return mo28790b;
        }
        if (interfaceC13791wu0 instanceof C11361i00) {
            return new C12204n91();
        }
        if (interfaceC13791wu0 instanceof AbstractC10579dB0) {
            m32628b0((AbstractC10579dB0) interfaceC13791wu0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC13791wu0).toString());
    }

    /* renamed from: M */
    public boolean mo32617M(Throwable th) {
        return false;
    }

    /* renamed from: N */
    public void mo32618N(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    /* renamed from: O */
    public final void m32619O(ZA0 za0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53002b;
        C13022s91 c13022s91 = C13022s91.f56737a;
        if (za0 == null) {
            atomicReferenceFieldUpdater.set(this, c13022s91);
            return;
        }
        za0.start();
        InterfaceC7926pw mo8852I = za0.mo8852I(this);
        atomicReferenceFieldUpdater.set(this, mo8852I);
        if (m32621R()) {
            mo8852I.dispose();
            atomicReferenceFieldUpdater.set(this, c13022s91);
        }
    }

    /* renamed from: P */
    public final InterfaceC1167RU m32620P(boolean z, AbstractC10579dB0 abstractC10579dB0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C13022s91 c13022s91;
        boolean z2;
        boolean m36311c;
        abstractC10579dB0.f43209d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f53001a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj instanceof C11361i00;
            c13022s91 = C13022s91.f56737a;
            z2 = true;
            if (!z3) {
                if (!(obj instanceof InterfaceC13791wu0)) {
                    z2 = false;
                    break;
                }
                InterfaceC13791wu0 interfaceC13791wu0 = (InterfaceC13791wu0) obj;
                C12204n91 mo28790b = interfaceC13791wu0.mo28790b();
                if (mo28790b == null) {
                    AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m32628b0((AbstractC10579dB0) obj);
                } else {
                    if (abstractC10579dB0.mo7316i()) {
                        C11557jB0 c11557jB0 = interfaceC13791wu0 instanceof C11557jB0 ? (C11557jB0) interfaceC13791wu0 : null;
                        Throwable m31448c = c11557jB0 != null ? c11557jB0.m31448c() : null;
                        if (m31448c == null) {
                            m36311c = mo28790b.m36311c(abstractC10579dB0, 5);
                        } else if (z) {
                            abstractC10579dB0.mo7317j(m31448c);
                            return c13022s91;
                        }
                    } else {
                        m36311c = mo28790b.m36311c(abstractC10579dB0, 1);
                    }
                    if (m36311c) {
                        break;
                    }
                }
            } else {
                C11361i00 c11361i00 = (C11361i00) obj;
                if (c11361i00.f46761a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC10579dB0)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                m32627a0(c11361i00);
            }
        }
        if (z2) {
            return abstractC10579dB0;
        }
        if (z) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C1339UA c1339ua = obj2 instanceof C1339UA ? (C1339UA) obj2 : null;
            abstractC10579dB0.mo7317j(c1339ua != null ? c1339ua.f15266a : null);
        }
        return c13022s91;
    }

    @Override // p000.ZA0
    /* renamed from: Q */
    public final boolean mo8853Q() {
        Object obj = f53001a.get(this);
        if (obj instanceof C1339UA) {
            return true;
        }
        return (obj instanceof C11557jB0) && ((C11557jB0) obj).m31449d();
    }

    /* renamed from: R */
    public final boolean m32621R() {
        return !(f53001a.get(this) instanceof InterfaceC13791wu0);
    }

    /* renamed from: S */
    public boolean mo32622S() {
        return this instanceof C1643Yo;
    }

    /* renamed from: T */
    public final boolean m32623T(Object obj) {
        Object m32631e0;
        do {
            m32631e0 = m32631e0(f53001a.get(this), obj);
            if (m32631e0 == AbstractC0677K8.f7677f) {
                return false;
            }
            if (m32631e0 == AbstractC0677K8.f7678g) {
                return true;
            }
        } while (m32631e0 == AbstractC0677K8.f7679h);
        mo1891p(m32631e0);
        return true;
    }

    /* renamed from: U */
    public final Object m32624U(Object obj) {
        Object m32631e0;
        do {
            m32631e0 = m32631e0(f53001a.get(this), obj);
            if (m32631e0 == AbstractC0677K8.f7677f) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C1339UA c1339ua = obj instanceof C1339UA ? (C1339UA) obj : null;
                throw new IllegalStateException(str, c1339ua != null ? c1339ua.f15266a : null);
            }
        } while (m32631e0 == AbstractC0677K8.f7679h);
        return m32631e0;
    }

    /* renamed from: V */
    public String mo3836V() {
        return getClass().getSimpleName();
    }

    /* renamed from: X */
    public final void m32625X(C12204n91 c12204n91, Throwable th) {
        c12204n91.m36311c(new ZO0(4), 4);
        Object obj = C14200zR0.f61832a.get(c12204n91);
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (C14200zR0 c14200zR0 = (C14200zR0) obj; !c14200zR0.equals(c12204n91); c14200zR0 = c14200zR0.m36314f()) {
            if ((c14200zR0 instanceof AbstractC10579dB0) && ((AbstractC10579dB0) c14200zR0).mo7316i()) {
                try {
                    ((AbstractC10579dB0) c14200zR0).mo7317j(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        C90.m1089h(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + c14200zR0 + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            mo32618N(completionHandlerException);
        }
        m32636v(th);
    }

    /* renamed from: Y */
    public void mo32626Y(Object obj) {
    }

    /* renamed from: Z */
    public void mo2257Z() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [tu0] */
    /* renamed from: a0 */
    public final void m32627a0(C11361i00 c11361i00) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C12204n91 c12204n91 = new C12204n91();
        if (!c11361i00.f46761a) {
            c12204n91 = new C13302tu0(c12204n91);
        }
        do {
            atomicReferenceFieldUpdater = f53001a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c11361i00, c12204n91)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == c11361i00);
    }

    /* renamed from: b0 */
    public final void m32628b0(AbstractC10579dB0 abstractC10579dB0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C12204n91 c12204n91 = new C12204n91();
        abstractC10579dB0.getClass();
        C14200zR0.f61833b.set(c12204n91, abstractC10579dB0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C14200zR0.f61832a;
        atomicReferenceFieldUpdater2.set(c12204n91, abstractC10579dB0);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(abstractC10579dB0) == abstractC10579dB0) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC10579dB0, abstractC10579dB0, c12204n91)) {
                    if (atomicReferenceFieldUpdater2.get(abstractC10579dB0) != abstractC10579dB0) {
                        break;
                    }
                }
                c12204n91.m36313e(abstractC10579dB0);
                break loop0;
            }
            break;
        }
        C14200zR0 m36314f = abstractC10579dB0.m36314f();
        do {
            atomicReferenceFieldUpdater = f53001a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC10579dB0, m36314f)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC10579dB0);
    }

    @Override // p000.ZA0
    /* renamed from: c */
    public void mo8854c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(mo32637w(), null, this);
        }
        mo32635u(cancellationException);
    }

    /* renamed from: c0 */
    public final int m32629c0(Object obj) {
        boolean z = obj instanceof C11361i00;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53001a;
        if (z) {
            if (((C11361i00) obj).f46761a) {
                return 0;
            }
            C11361i00 c11361i00 = AbstractC0677K8.f7683l;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c11361i00)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            mo2257Z();
            return 1;
        }
        if (!(obj instanceof C13302tu0)) {
            return 0;
        }
        C12204n91 c12204n91 = ((C13302tu0) obj).f58063a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c12204n91)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        mo2257Z();
        return 1;
    }

    /* renamed from: e */
    public Object m32630e() {
        return m32614E();
    }

    /* renamed from: e0 */
    public final Object m32631e0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC13791wu0)) {
            return AbstractC0677K8.f7677f;
        }
        if (((obj instanceof C11361i00) || (obj instanceof AbstractC10579dB0)) && !(obj instanceof C7992qw) && !(obj2 instanceof C1339UA)) {
            InterfaceC13791wu0 interfaceC13791wu0 = (InterfaceC13791wu0) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53001a;
            Object c13954xu0 = obj2 instanceof InterfaceC13791wu0 ? new C13954xu0((InterfaceC13791wu0) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, interfaceC13791wu0, c13954xu0)) {
                if (atomicReferenceFieldUpdater.get(this) != interfaceC13791wu0) {
                    return AbstractC0677K8.f7679h;
                }
            }
            mo32626Y(obj2);
            m32638y(interfaceC13791wu0, obj2);
            return obj2;
        }
        InterfaceC13791wu0 interfaceC13791wu02 = (InterfaceC13791wu0) obj;
        C12204n91 m32616L = m32616L(interfaceC13791wu02);
        if (m32616L == null) {
            return AbstractC0677K8.f7679h;
        }
        C11557jB0 c11557jB0 = interfaceC13791wu02 instanceof C11557jB0 ? (C11557jB0) interfaceC13791wu02 : null;
        if (c11557jB0 == null) {
            c11557jB0 = new C11557jB0(m32616L, null);
        }
        synchronized (c11557jB0) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C11557jB0.f49858b;
            if (atomicIntegerFieldUpdater.get(c11557jB0) == 1) {
                return AbstractC0677K8.f7677f;
            }
            atomicIntegerFieldUpdater.set(c11557jB0, 1);
            if (c11557jB0 != interfaceC13791wu02) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f53001a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC13791wu02, c11557jB0)) {
                    if (atomicReferenceFieldUpdater2.get(this) != interfaceC13791wu02) {
                        return AbstractC0677K8.f7679h;
                    }
                }
            }
            boolean m31449d = c11557jB0.m31449d();
            C1339UA c1339ua = obj2 instanceof C1339UA ? (C1339UA) obj2 : null;
            if (c1339ua != null) {
                c11557jB0.m31447a(c1339ua.f15266a);
            }
            Throwable m31448c = m31449d ? null : c11557jB0.m31448c();
            if (m31448c != null) {
                m32625X(m32616L, m31448c);
            }
            C7992qw m32611W = m32611W(m32616L);
            if (m32611W != null && m32632f0(c11557jB0, m32611W, obj2)) {
                return AbstractC0677K8.f7678g;
            }
            m32616L.m36311c(new ZO0(2), 2);
            C7992qw m32611W2 = m32611W(m32616L);
            return (m32611W2 == null || !m32632f0(c11557jB0, m32611W2, obj2)) ? m32613B(c11557jB0, obj2) : AbstractC0677K8.f7678g;
        }
    }

    /* renamed from: f0 */
    public final boolean m32632f0(C11557jB0 c11557jB0, C7992qw c7992qw, Object obj) {
        while (AbstractC13426uh0.m34938B(c7992qw.f55858e, false, new C11394iB0(this, c11557jB0, c7992qw, obj)) == C13022s91.f56737a) {
            c7992qw = m32611W(c7992qw);
            if (c7992qw == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000.ZA0
    /* renamed from: g */
    public final CancellationException mo8855g() {
        CancellationException cancellationException;
        Object obj = f53001a.get(this);
        if (!(obj instanceof C11557jB0)) {
            if (obj instanceof InterfaceC13791wu0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C1339UA)) {
                return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C1339UA) obj).f15266a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new JobCancellationException(mo32637w(), th, this) : cancellationException;
        }
        Throwable m31448c = ((C11557jB0) obj).m31448c();
        if (m31448c == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = m31448c instanceof CancellationException ? (CancellationException) m31448c : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (concat == null) {
            concat = mo32637w();
        }
        return new JobCancellationException(concat, m31448c, this);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public final InterfaceC0409GG getKey() {
        return V81.f16067h;
    }

    @Override // p000.ZA0
    public boolean isActive() {
        Object obj = f53001a.get(this);
        return (obj instanceof InterfaceC13791wu0) && ((InterfaceC13791wu0) obj).isActive();
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    /* renamed from: p */
    public void mo1891p(Object obj) {
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }

    /* renamed from: r */
    public void mo1892r(Object obj) {
        mo1891p(obj);
    }

    /* renamed from: s */
    public final Object m32633s(InterfaceC8489yF interfaceC8489yF) {
        Object obj;
        do {
            obj = f53001a.get(this);
            if (!(obj instanceof InterfaceC13791wu0)) {
                if (obj instanceof C1339UA) {
                    throw ((C1339UA) obj).f15266a;
                }
                return AbstractC0677K8.m4006C0(obj);
            }
        } while (m32629c0(obj) < 0);
        C11231hB0 c11231hB0 = new C11231hB0(AbstractC10369bv2.m10803y(interfaceC8489yF), this);
        c11231hB0.m32863t();
        int i = 2;
        c11231hB0.m32866w(new C6461du(AbstractC13426uh0.m34938B(this, true, new C1359UU(c11231hB0, i)), i));
        Object m32862s = c11231hB0.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    @Override // p000.ZA0
    public final boolean start() {
        int m32629c0;
        do {
            m32629c0 = m32629c0(f53001a.get(this));
            if (m32629c0 == 0) {
                return false;
            }
        } while (m32629c0 != 1);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r0 == p000.AbstractC0677K8.f7678g) goto L75;
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m32634t(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12209nB0.m32634t(java.lang.Object):boolean");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo3836V() + '{' + m32612d0(f53001a.get(this)) + '}');
        sb.append('@');
        sb.append(AbstractC6490eM.m29044M(this));
        return sb.toString();
    }

    /* renamed from: u */
    public void mo32635u(CancellationException cancellationException) {
        m32634t(cancellationException);
    }

    /* renamed from: v */
    public final boolean m32636v(Throwable th) {
        if (mo32622S()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        InterfaceC7926pw interfaceC7926pw = (InterfaceC7926pw) f53002b.get(this);
        return (interfaceC7926pw == null || interfaceC7926pw == C13022s91.f56737a) ? z : interfaceC7926pw.mo33449a(th) || z;
    }

    /* renamed from: w */
    public String mo32637w() {
        return "Job was cancelled";
    }

    /* renamed from: x */
    public boolean mo457x(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m32634t(th) && mo9232J();
    }

    /* renamed from: y */
    public final void m32638y(InterfaceC13791wu0 interfaceC13791wu0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53002b;
        InterfaceC7926pw interfaceC7926pw = (InterfaceC7926pw) atomicReferenceFieldUpdater.get(this);
        if (interfaceC7926pw != null) {
            interfaceC7926pw.dispose();
            atomicReferenceFieldUpdater.set(this, C13022s91.f56737a);
        }
        CompletionHandlerException completionHandlerException = null;
        C1339UA c1339ua = obj instanceof C1339UA ? (C1339UA) obj : null;
        Throwable th = c1339ua != null ? c1339ua.f15266a : null;
        if (interfaceC13791wu0 instanceof AbstractC10579dB0) {
            try {
                ((AbstractC10579dB0) interfaceC13791wu0).mo7317j(th);
                return;
            } catch (Throwable th2) {
                mo32618N(new CompletionHandlerException("Exception in completion handler " + interfaceC13791wu0 + " for " + this, th2));
                return;
            }
        }
        C12204n91 mo28790b = interfaceC13791wu0.mo28790b();
        if (mo28790b != null) {
            mo28790b.m36311c(new ZO0(1), 1);
            Object obj2 = C14200zR0.f61832a.get(mo28790b);
            AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (C14200zR0 c14200zR0 = (C14200zR0) obj2; !c14200zR0.equals(mo28790b); c14200zR0 = c14200zR0.m36314f()) {
                if (c14200zR0 instanceof AbstractC10579dB0) {
                    try {
                        ((AbstractC10579dB0) c14200zR0).mo7317j(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            C90.m1089h(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + c14200zR0 + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                mo32618N(completionHandlerException);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* renamed from: z */
    public final Throwable m32639z(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C12209nB0 c12209nB0 = (C12209nB0) ((InterfaceC9649Sl1) obj);
        Object obj2 = f53001a.get(c12209nB0);
        if (obj2 instanceof C11557jB0) {
            cancellationException = ((C11557jB0) obj2).m31448c();
        } else if (obj2 instanceof C1339UA) {
            cancellationException = ((C1339UA) obj2).f15266a;
        } else {
            if (obj2 instanceof InterfaceC13791wu0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new JobCancellationException("Parent job is ".concat(m32612d0(obj2)), cancellationException, c12209nB0) : cancellationException2;
    }
}

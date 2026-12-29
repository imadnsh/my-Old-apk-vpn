package p000;

import androidx.compose.runtime.ComposeRuntimeError;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VD1 extends AbstractC0340FC {

    /* renamed from: A */
    public static final C11037g02 f16131A = AbstractC8978Ga2.m2690d(C8735Bn1.f1294d);

    /* renamed from: B */
    public static final AtomicReference f16132B = new AtomicReference(Boolean.FALSE);

    /* renamed from: a */
    public long f16133a;

    /* renamed from: b */
    public final C7685mb f16134b;

    /* renamed from: c */
    public final C7473jU f16135c;

    /* renamed from: d */
    public final Object f16136d;

    /* renamed from: e */
    public ZA0 f16137e;

    /* renamed from: f */
    public Throwable f16138f;

    /* renamed from: g */
    public final ArrayList f16139g;

    /* renamed from: h */
    public Object f16140h;

    /* renamed from: i */
    public P31 f16141i;

    /* renamed from: j */
    public final X31 f16142j;

    /* renamed from: k */
    public final ArrayList f16143k;

    /* renamed from: l */
    public final ArrayList f16144l;

    /* renamed from: m */
    public final O31 f16145m;

    /* renamed from: n */
    public final C9076Hw0 f16146n;

    /* renamed from: o */
    public final O31 f16147o;

    /* renamed from: p */
    public final O31 f16148p;

    /* renamed from: q */
    public ArrayList f16149q;

    /* renamed from: r */
    public LinkedHashSet f16150r;

    /* renamed from: s */
    public C7770nu f16151s;

    /* renamed from: t */
    public C0941O5 f16152t;

    /* renamed from: u */
    public boolean f16153u;

    /* renamed from: v */
    public final C11037g02 f16154v;

    /* renamed from: w */
    public final C12555pI1 f16155w;

    /* renamed from: x */
    public final C10089aB0 f16156x;

    /* renamed from: y */
    public final InterfaceC0481HG f16157y;

    /* renamed from: z */
    public final C10900f91 f16158z;

    public VD1(InterfaceC0481HG interfaceC0481HG) {
        C7685mb c7685mb = new C7685mb(new OD1(this, 0));
        this.f16134b = c7685mb;
        this.f16135c = new C7473jU(new OD1(this, 1));
        this.f16136d = new Object();
        this.f16139g = new ArrayList();
        this.f16141i = new P31();
        this.f16142j = new X31(new C0752LC[16]);
        this.f16143k = new ArrayList();
        this.f16144l = new ArrayList();
        this.f16145m = new O31();
        this.f16146n = new C9076Hw0(25);
        this.f16147o = new O31();
        this.f16148p = new O31();
        this.f16154v = AbstractC8978Ga2.m2690d(PD1.f11416c);
        this.f16155w = new C12555pI1(5);
        C10089aB0 c10089aB0 = new C10089aB0((ZA0) interfaceC0481HG.get(V81.f16067h));
        c10089aB0.mo8849A(new C11599jV0(this, 21));
        this.f16156x = c10089aB0;
        this.f16157y = interfaceC0481HG.plus(c7685mb).plus(c10089aB0);
        this.f16158z = new C10900f91();
    }

    /* renamed from: G */
    public static final void m7602G(ArrayList arrayList, VD1 vd1, C0752LC c0752lc) {
        arrayList.clear();
        synchronized (vd1.f16136d) {
            Iterator it = vd1.f16144l.iterator();
            if (it.hasNext()) {
                ((AbstractC13327u21) it.next()).getClass();
                throw null;
            }
        }
    }

    /* renamed from: w */
    public static void m7603w(T31 t31) {
        try {
            if (t31.mo3871w() instanceof PW1) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            t31.mo3866c();
        }
    }

    /* renamed from: A */
    public final boolean m7604A() {
        return this.f16142j.f17380c != 0 || m7618z() || m7605B() || this.f16145m.m5138j();
    }

    /* renamed from: B */
    public final boolean m7605B() {
        return !this.f16153u && (((C6451dj) ((C8500yQ) this.f16135c.f50021c).f61105d).get() & 134217727) > 0;
    }

    /* renamed from: C */
    public final boolean m7606C() {
        boolean z;
        synchronized (this.f16136d) {
            if (!this.f16141i.m5526h() && this.f16142j.f17380c == 0 && !m7618z()) {
                z = m7605B();
            }
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: D */
    public final List m7607D() {
        ?? r0 = this.f16140h;
        if (r0 != 0) {
            return r0;
        }
        ArrayList arrayList = this.f16139g;
        List arrayList2 = arrayList.isEmpty() ? C12994s00.f56619a : new ArrayList(arrayList);
        this.f16140h = arrayList2;
        return arrayList2;
    }

    /* renamed from: E */
    public final void m7608E() {
        InterfaceC7640lu m7617y;
        synchronized (this.f16136d) {
            m7617y = m7617y();
            if (((PD1) this.f16154v.getValue()).compareTo(PD1.f11415b) <= 0) {
                throw AbstractC0492HP.m3120b("Recomposer shutdown; frame clock awaiter will never resume", this.f16138f);
            }
        }
        if (m7617y != null) {
            ((C7770nu) m7617y).resumeWith(Ti2.f14964a);
        }
    }

    /* renamed from: F */
    public final void m7609F(C0752LC c0752lc) {
        synchronized (this.f16136d) {
            ArrayList arrayList = this.f16144l;
            if (arrayList.size() > 0) {
                ((AbstractC13327u21) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0141, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0146, code lost:
    
        if (r4 >= r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0150, code lost:
    
        if (((kotlin.Pair) r10.get(r4)).f51158b == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0152, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0155, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0163, code lost:
    
        if (r8 >= r4) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0165, code lost:
    
        r11 = (kotlin.Pair) r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016d, code lost:
    
        if (r11.f51158b != null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016f, code lost:
    
        r11 = (p000.AbstractC13327u21) r11.f51157a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0176, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0179, code lost:
    
        r4 = r17.f16136d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017b, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017c, code lost:
    
        p000.AbstractC8539yz.m36252x0(r3, r17.f16144l);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0181, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0182, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0190, code lost:
    
        if (r8 >= r4) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0192, code lost:
    
        r11 = r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x019b, code lost:
    
        if (((kotlin.Pair) r11).f51158b == null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019d, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a0, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a3, code lost:
    
        r10 = r3;
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List m7610H(java.util.List r18, p000.P31 r19) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.VD1.m7610H(java.util.List, P31):java.util.List");
    }

    /* renamed from: I */
    public final C0752LC m7611I(C0752LC c0752lc, P31 p31) {
        T31 mo3865C;
        if (c0752lc.f8502v.f44749F || c0752lc.f8503w == 3) {
            return null;
        }
        LinkedHashSet linkedHashSet = this.f16150r;
        if (linkedHashSet == null || !linkedHashSet.contains(c0752lc)) {
            C11599jV0 c11599jV0 = new C11599jV0(c0752lc, 20);
            C1201S c1201s = new C1201S(27, c0752lc, p31);
            OW1 m7650j = VW1.m7650j();
            T31 t31 = m7650j instanceof T31 ? (T31) m7650j : null;
            if (t31 == null || (mo3865C = t31.mo3865C(c11599jV0, c1201s)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                OW1 m5222j = mo3865C.m5222j();
                if (p31 != null) {
                    try {
                        if (p31.m5526h()) {
                            C1401V9 c1401v9 = new C1401V9(28, p31, c0752lc);
                            C6548fC c6548fC = c0752lc.f8502v;
                            if (c6548fC.f44749F) {
                                AbstractC6613gC.m29747a("Preparing a composition while composing is not supported");
                            }
                            c6548fC.f44749F = true;
                            try {
                                c1401v9.invoke();
                                c6548fC.f44749F = false;
                            } catch (Throwable th) {
                                c6548fC.f44749F = false;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        OW1.m5213q(m5222j);
                        throw th2;
                    }
                }
                boolean m4310w = c0752lc.m4310w();
                OW1.m5213q(m5222j);
                if (m4310w) {
                    return c0752lc;
                }
            } finally {
                m7603w(mo3865C);
            }
        }
        return null;
    }

    /* renamed from: J */
    public final void m7612J(Throwable th, C0752LC c0752lc) {
        if (!((Boolean) f16132B.get()).booleanValue() || (th instanceof ComposeRuntimeError)) {
            synchronized (this.f16136d) {
                AbstractC6925S.m30752i("ComposeInternal", "Error was captured in composition.", th);
                C0941O5 c0941o5 = this.f16152t;
                if (c0941o5 != null) {
                    throw ((Throwable) c0941o5.f10640b);
                }
                this.f16152t = new C0941O5(th, 26);
            }
            throw th;
        }
        synchronized (this.f16136d) {
            try {
                AbstractC6925S.m30752i("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                this.f16143k.clear();
                this.f16142j.m8112h();
                this.f16141i = new P31();
                this.f16144l.clear();
                this.f16145m.m5129a();
                this.f16147o.m5129a();
                this.f16152t = new C0941O5(th, 26);
                if (c0752lc != null) {
                    m7614L(c0752lc);
                }
                m7617y();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: K */
    public final boolean m7613K() {
        boolean m7604A;
        synchronized (this.f16136d) {
            if (this.f16141i.m5525g()) {
                return m7604A();
            }
            List m7607D = m7607D();
            C10114aM1 c10114aM1 = new C10114aM1(this.f16141i);
            this.f16141i = new P31();
            try {
                int size = m7607D.size();
                for (int i = 0; i < size; i++) {
                    ((C0752LC) m7607D.get(i)).m4311x(c10114aM1);
                    if (((PD1) this.f16154v.getValue()).compareTo(PD1.f11415b) <= 0) {
                        break;
                    }
                }
                synchronized (this.f16136d) {
                    if (m7617y() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    m7604A = m7604A();
                }
                return m7604A;
            } catch (Throwable th) {
                synchronized (this.f16136d) {
                    P31 p31 = this.f16141i;
                    p31.getClass();
                    Iterator<E> it = c10114aM1.iterator();
                    while (it.hasNext()) {
                        p31.m5529k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    /* renamed from: L */
    public final void m7614L(C0752LC c0752lc) {
        ArrayList arrayList = this.f16149q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f16149q = arrayList;
        }
        if (!arrayList.contains(c0752lc)) {
            arrayList.add(c0752lc);
        }
        if (this.f16139g.remove(c0752lc)) {
            this.f16140h = null;
        }
    }

    /* renamed from: M */
    public final Object m7615M(P32 p32) {
        Object m34711c0 = AbstractC13263th0.m34711c0(this.f16134b, new SD1(this, new UD1(this, null), IK1.m3480e0(p32.get$context()), null), p32);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        Ti2 ti2 = Ti2.f14964a;
        if (m34711c0 != enumC1281TG) {
            m34711c0 = ti2;
        }
        return m34711c0 == enumC1281TG ? m34711c0 : ti2;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: a */
    public final void mo2210a(C0752LC c0752lc, Function2 function2) {
        PD1 pd1;
        boolean contains;
        T31 mo3865C;
        boolean z = c0752lc.f8502v.f44749F;
        synchronized (this.f16136d) {
            PD1 pd12 = (PD1) this.f16154v.getValue();
            pd1 = PD1.f11415b;
            contains = pd12.compareTo(pd1) > 0 ? true ^ m7607D().contains(c0752lc) : true;
        }
        try {
            C11599jV0 c11599jV0 = new C11599jV0(c0752lc, 20);
            C1201S c1201s = new C1201S(27, c0752lc, null);
            OW1 m7650j = VW1.m7650j();
            T31 t31 = m7650j instanceof T31 ? (T31) m7650j : null;
            if (t31 == null || (mo3865C = t31.mo3865C(c11599jV0, c1201s)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                OW1 m5222j = mo3865C.m5222j();
                try {
                    c0752lc.m4297j(function2);
                    synchronized (this.f16136d) {
                        if (((PD1) this.f16154v.getValue()).compareTo(pd1) > 0 && !m7607D().contains(c0752lc)) {
                            this.f16139g.add(c0752lc);
                            this.f16140h = null;
                        }
                    }
                    if (!z) {
                        VW1.m7650j().mo3869m();
                    }
                    try {
                        m7609F(c0752lc);
                        try {
                            c0752lc.m4291d();
                            c0752lc.m4293f();
                            if (z) {
                                return;
                            }
                            VW1.m7650j().mo3869m();
                        } catch (Throwable th) {
                            m7612J(th, null);
                        }
                    } catch (Throwable th2) {
                        m7612J(th2, c0752lc);
                    }
                } finally {
                    OW1.m5213q(m5222j);
                }
            } finally {
                m7603w(mo3865C);
            }
        } catch (Throwable th3) {
            if (contains) {
                synchronized (this.f16136d) {
                }
            }
            m7612J(th3, c0752lc);
        }
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: b */
    public final P31 mo2211b(C0752LC c0752lc, C0496HT c0496ht, Function2 function2) {
        C12555pI1 c12555pI1 = this.f16155w;
        try {
            C0496HT c0496ht2 = c0752lc.f8496p;
            c0752lc.f8496p = c0496ht;
            try {
                mo2210a(c0752lc, function2);
                P31 p31 = (P31) c12555pI1.get();
                if (p31 == null) {
                    p31 = YL1.f18506a;
                    AbstractC10379bz0.m10863o(p31, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                return p31;
            } finally {
                c0752lc.f8496p = c0496ht2;
            }
        } finally {
            c12555pI1.m33205q(null);
        }
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: d */
    public final boolean mo2213d() {
        return ((Boolean) f16132B.get()).booleanValue();
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: e */
    public final boolean mo2214e() {
        return false;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: f */
    public final boolean mo2215f() {
        return false;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: g */
    public final long mo2216g() {
        return 1000;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: h */
    public final InterfaceC0276EC mo2217h() {
        return null;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: j */
    public final InterfaceC0481HG mo2219j() {
        return this.f16157y;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: k */
    public final boolean mo2220k() {
        return false;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: l */
    public final void mo2221l(C0752LC c0752lc) {
        InterfaceC7640lu interfaceC7640lu;
        synchronized (this.f16136d) {
            if (this.f16142j.m8113i(c0752lc)) {
                interfaceC7640lu = null;
            } else {
                this.f16142j.m8107b(c0752lc);
                interfaceC7640lu = m7617y();
            }
        }
        if (interfaceC7640lu != null) {
            ((C7770nu) interfaceC7640lu).resumeWith(Ti2.f14964a);
        }
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: m */
    public final AbstractC13164t21 mo2222m(AbstractC13327u21 abstractC13327u21) {
        AbstractC13164t21 abstractC13164t21;
        synchronized (this.f16136d) {
            abstractC13164t21 = (AbstractC13164t21) this.f16147o.m5139k(abstractC13327u21);
        }
        return abstractC13164t21;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: n */
    public final P31 mo2223n(C0752LC c0752lc, C0496HT c0496ht, P31 p31) {
        C12555pI1 c12555pI1 = this.f16155w;
        try {
            m7613K();
            c0752lc.m4311x(new C10114aM1(p31));
            C0496HT c0496ht2 = c0752lc.f8496p;
            c0752lc.f8496p = c0496ht;
            try {
                C0752LC m7611I = m7611I(c0752lc, null);
                if (m7611I != null) {
                    m7609F(c0752lc);
                    m7611I.m4291d();
                    m7611I.m4293f();
                }
                P31 p312 = (P31) c12555pI1.get();
                if (p312 == null) {
                    p312 = YL1.f18506a;
                    AbstractC10379bz0.m10863o(p312, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                return p312;
            } finally {
                c0752lc.f8496p = c0496ht2;
            }
        } finally {
            c12555pI1.m33205q(null);
        }
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: o */
    public final void mo2224o(Set set) {
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: q */
    public final void mo2226q(ND1 nd1) {
        C12555pI1 c12555pI1 = this.f16155w;
        P31 p31 = (P31) c12555pI1.get();
        if (p31 == null) {
            P31 p312 = YL1.f18506a;
            p31 = new P31();
            c12555pI1.m33205q(p31);
        }
        p31.m5519a(nd1);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: r */
    public final void mo2227r(C0752LC c0752lc) {
        synchronized (this.f16136d) {
            try {
                LinkedHashSet linkedHashSet = this.f16150r;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f16150r = linkedHashSet;
                }
                linkedHashSet.add(c0752lc);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: s */
    public final InterfaceC7855ou mo2228s(C7684ma c7684ma) {
        C7473jU c7473jU = this.f16135c;
        C8500yQ c8500yQ = (C8500yQ) c7473jU.f50021c;
        N81 n81 = new N81();
        n81.f9936a = c7684ma;
        return c8500yQ.m36083a(n81, (C1401V9) c7473jU.f50022d);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: v */
    public final void mo2231v(C0752LC c0752lc) {
        synchronized (this.f16136d) {
            if (this.f16139g.remove(c0752lc)) {
                this.f16140h = null;
            }
            this.f16142j.m8115k(c0752lc);
            this.f16143k.remove(c0752lc);
        }
    }

    /* renamed from: x */
    public final void m7616x() {
        synchronized (this.f16136d) {
            if (((PD1) this.f16154v.getValue()).compareTo(PD1.f11418e) >= 0) {
                C11037g02 c11037g02 = this.f16154v;
                PD1 pd1 = PD1.f11415b;
                c11037g02.getClass();
                c11037g02.m29682k(null, pd1);
            }
        }
        this.f16156x.mo8854c(null);
    }

    /* renamed from: y */
    public final InterfaceC7640lu m7617y() {
        PD1 pd1;
        C11037g02 c11037g02 = this.f16154v;
        int compareTo = ((PD1) c11037g02.getValue()).compareTo(PD1.f11415b);
        ArrayList arrayList = this.f16144l;
        ArrayList arrayList2 = this.f16143k;
        X31 x31 = this.f16142j;
        if (compareTo > 0) {
            if (this.f16152t != null) {
                pd1 = PD1.f11416c;
            } else if (this.f16137e == null) {
                this.f16141i = new P31();
                x31.m8112h();
                pd1 = (m7618z() || m7605B()) ? PD1.f11417d : PD1.f11416c;
            } else {
                pd1 = (x31.f17380c != 0 || this.f16141i.m5526h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || m7618z() || m7605B() || this.f16145m.m5138j()) ? PD1.f11419f : PD1.f11418e;
            }
            c11037g02.getClass();
            c11037g02.m29682k(null, pd1);
            if (pd1 != PD1.f11419f) {
                return null;
            }
            C7770nu c7770nu = this.f16151s;
            this.f16151s = null;
            return c7770nu;
        }
        List m7607D = m7607D();
        int size = m7607D.size();
        for (int i = 0; i < size; i++) {
        }
        this.f16139g.clear();
        this.f16140h = C12994s00.f56619a;
        this.f16141i = new P31();
        x31.m8112h();
        arrayList2.clear();
        arrayList.clear();
        this.f16149q = null;
        C7770nu c7770nu2 = this.f16151s;
        if (c7770nu2 != null) {
            c7770nu2.mo30169j(null);
        }
        this.f16151s = null;
        this.f16152t = null;
        return null;
    }

    /* renamed from: z */
    public final boolean m7618z() {
        return !this.f16153u && (((C6451dj) ((C8500yQ) this.f16134b.f52588c).f61105d).get() & 134217727) > 0;
    }
}

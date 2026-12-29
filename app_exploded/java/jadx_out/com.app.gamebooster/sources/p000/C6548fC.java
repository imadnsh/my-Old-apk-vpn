package p000;

import android.os.Trace;
import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: fC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6548fC implements InterfaceC1537XB {

    /* renamed from: A */
    public int f44744A;

    /* renamed from: B */
    public int f44745B;

    /* renamed from: C */
    public boolean f44746C;

    /* renamed from: D */
    public final C6480eC f44747D;

    /* renamed from: E */
    public final ArrayList f44748E;

    /* renamed from: F */
    public boolean f44749F;

    /* renamed from: G */
    public C10950fW1 f44750G;

    /* renamed from: H */
    public C11113gW1 f44751H;

    /* renamed from: I */
    public C11602jW1 f44752I;

    /* renamed from: J */
    public boolean f44753J;

    /* renamed from: K */
    public InterfaceC13119sn1 f44754K;

    /* renamed from: L */
    public C7990qv f44755L;

    /* renamed from: M */
    public final C1601YB f44756M;

    /* renamed from: N */
    public C1009P7 f44757N;

    /* renamed from: O */
    public B80 f44758O;

    /* renamed from: P */
    public C0496HT f44759P;

    /* renamed from: Q */
    public final C0606JC f44760Q;

    /* renamed from: R */
    public final InterfaceC0481HG f44761R;

    /* renamed from: S */
    public boolean f44762S;

    /* renamed from: T */
    public long f44763T;

    /* renamed from: U */
    public C0542IC f44764U;

    /* renamed from: a */
    public final AbstractC0392G f44765a;

    /* renamed from: b */
    public final AbstractC0340FC f44766b;

    /* renamed from: c */
    public final C11113gW1 f44767c;

    /* renamed from: d */
    public final R31 f44768d;

    /* renamed from: e */
    public final C7990qv f44769e;

    /* renamed from: f */
    public final C7990qv f44770f;

    /* renamed from: g */
    public final Ow2 f44771g;

    /* renamed from: h */
    public final C0752LC f44772h;

    /* renamed from: j */
    public C9759Um1 f44774j;

    /* renamed from: k */
    public int f44775k;

    /* renamed from: l */
    public int f44776l;

    /* renamed from: m */
    public int f44777m;

    /* renamed from: o */
    public int[] f44779o;

    /* renamed from: p */
    public C12186n31 f44780p;

    /* renamed from: q */
    public boolean f44781q;

    /* renamed from: r */
    public boolean f44782r;

    /* renamed from: v */
    public C12515p31 f44786v;

    /* renamed from: w */
    public boolean f44787w;

    /* renamed from: y */
    public boolean f44789y;

    /* renamed from: i */
    public final ArrayList f44773i = new ArrayList();

    /* renamed from: n */
    public final C9078Hx0 f44778n = new C9078Hx0();

    /* renamed from: s */
    public final ArrayList f44783s = new ArrayList();

    /* renamed from: t */
    public final C9078Hx0 f44784t = new C9078Hx0();

    /* renamed from: u */
    public InterfaceC13119sn1 f44785u = C12956rn1.f56457d;

    /* renamed from: x */
    public final C9078Hx0 f44788x = new C9078Hx0();

    /* renamed from: z */
    public int f44790z = -1;

    public C6548fC(AbstractC0392G abstractC0392G, AbstractC0340FC abstractC0340FC, C11113gW1 c11113gW1, R31 r31, C7990qv c7990qv, C7990qv c7990qv2, Ow2 ow2, C0752LC c0752lc) {
        this.f44765a = abstractC0392G;
        this.f44766b = abstractC0340FC;
        this.f44767c = c11113gW1;
        this.f44768d = r31;
        this.f44769e = c7990qv;
        this.f44770f = c7990qv2;
        this.f44771g = ow2;
        this.f44772h = c0752lc;
        this.f44746C = abstractC0340FC.mo2215f() || abstractC0340FC.mo2213d();
        this.f44747D = new C6480eC(this, 0);
        this.f44748E = new ArrayList();
        C10950fW1 m29791d = c11113gW1.m29791d();
        m29791d.m29453c();
        this.f44750G = m29791d;
        C11113gW1 c11113gW12 = new C11113gW1();
        if (abstractC0340FC.mo2215f()) {
            c11113gW12.m29790b();
        }
        if (abstractC0340FC.mo2213d()) {
            c11113gW12.f45637k = new C12515p31();
        }
        this.f44751H = c11113gW12;
        C11602jW1 m29792f = c11113gW12.m29792f();
        m29792f.m31566e(true);
        this.f44752I = m29792f;
        this.f44756M = new C1601YB(this, c7990qv);
        C10950fW1 m29791d2 = this.f44751H.m29791d();
        try {
            C1009P7 m29451a = m29791d2.m29451a(0);
            m29791d2.m29453c();
            this.f44757N = m29451a;
            this.f44758O = new B80();
            this.f44760Q = new C0606JC(this);
            InterfaceC0481HG mo2219j = abstractC0340FC.mo2219j();
            InterfaceC0481HG m29377z = m29377z();
            this.f44761R = mo2219j.plus(m29377z == null ? C12505p00.f54523a : m29377z);
        } catch (Throwable th) {
            m29791d2.m29453c();
            throw th;
        }
    }

    /* renamed from: N */
    public static final int m29313N(C6548fC c6548fC, int i, boolean z, int i2) {
        C10950fW1 c10950fW1 = c6548fC.f44750G;
        if (c10950fW1.m29460j(i)) {
            int m29459i = c10950fW1.m29459i(i);
            Object m29466p = c10950fW1.m29466p(i, c10950fW1.f45014b);
            if (m29459i == 206 && AbstractC10379bz0.m10859k(m29466p, AbstractC6613gC.f45432e)) {
                Object m29458h = c10950fW1.m29458h(i, 0);
                C13692wG1 c13692wG1 = m29458h instanceof C13692wG1 ? (C13692wG1) m29458h : null;
                Object obj = c13692wG1 != null ? c13692wG1.f59620a : null;
                C2000cC c2000cC = obj instanceof C2000cC ? (C2000cC) obj : null;
                if (c2000cC != null) {
                    for (C6548fC c6548fC2 : c2000cC.f22311a.f43234e) {
                        C11113gW1 c11113gW1 = c6548fC2.f44767c;
                        if (c11113gW1.f45628b > 0 && (c11113gW1.f45627a[1] & 67108864) != 0) {
                            C0752LC c0752lc = c6548fC2.f44772h;
                            synchronized (c0752lc.f8484d) {
                                c0752lc.m4302o();
                                O31 o31 = c0752lc.f8494n;
                                c0752lc.f8494n = AbstractC11188gw2.m29909k();
                                try {
                                    c0752lc.f8502v.m29350f0(o31);
                                } finally {
                                }
                            }
                            C7990qv c7990qv = new C7990qv();
                            c6548fC2.f44755L = c7990qv;
                            C10950fW1 m29791d = c6548fC2.f44767c.m29791d();
                            try {
                                c6548fC2.f44750G = m29791d;
                                C1601YB c1601yb = c6548fC2.f44756M;
                                C7990qv c7990qv2 = c1601yb.f18325b;
                                try {
                                    c1601yb.f18325b = c7990qv;
                                    c6548fC2.m29326M(0);
                                    C1601YB c1601yb2 = c6548fC2.f44756M;
                                    c1601yb2.m8467b();
                                    if (c1601yb2.f18326c) {
                                        c1601yb2.f18325b.f55853f.m31730a0(C9043Hf1.f5928d);
                                        if (c1601yb2.f18326c) {
                                            c1601yb2.m8469d(false);
                                            c1601yb2.m8469d(false);
                                            c1601yb2.f18325b.f55853f.m31730a0(C12932rf1.f56314d);
                                            c1601yb2.f18326c = false;
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                                m29791d.m29453c();
                            }
                        }
                        c6548fC.f44766b.mo2227r(c6548fC2.f44772h);
                    }
                }
                return c10950fW1.m29465o(i);
            }
            if (!c10950fW1.m29462l(i)) {
                return c10950fW1.m29465o(i);
            }
        } else if (c10950fW1.m29454d(i)) {
            int i3 = c10950fW1.f45014b[(i * 5) + 3] + i;
            int i4 = 0;
            for (int i5 = i + 1; i5 < i3; i5 += c10950fW1.f45014b[(i5 * 5) + 3]) {
                boolean m29462l = c10950fW1.m29462l(i5);
                if (m29462l) {
                    c6548fC.f44756M.m8468c();
                    C1601YB c1601yb3 = c6548fC.f44756M;
                    Object m29464n = c10950fW1.m29464n(i5);
                    c1601yb3.m8468c();
                    c1601yb3.f18331h.add(m29464n);
                }
                i4 += m29313N(c6548fC, i5, m29462l || z, m29462l ? 0 : i2 + i4);
                if (m29462l) {
                    c6548fC.f44756M.m8468c();
                    c6548fC.f44756M.m8466a();
                }
            }
            if (!c10950fW1.m29462l(i)) {
                return i4;
            }
        } else if (!c10950fW1.m29462l(i)) {
            return c10950fW1.m29465o(i);
        }
        return 1;
    }

    /* renamed from: A */
    public final boolean m29314A() {
        ND1 m29375x;
        return (this.f44762S || this.f44789y || this.f44787w || (m29375x = m29375x()) == null || (m29375x.f9983b & 8) != 0) ? false : true;
    }

    /* renamed from: B */
    public final void m29315B(ArrayList arrayList) {
        C7990qv c7990qv = this.f44770f;
        C1601YB c1601yb = this.f44756M;
        C7990qv c7990qv2 = c1601yb.f18325b;
        try {
            c1601yb.f18325b = c7990qv;
            c7990qv.f55853f.m31730a0(C8935Ff1.f4448d);
            if (arrayList.size() <= 0) {
                c1601yb.m8467b();
                c1601yb.f18325b.f55853f.m31730a0(C13095sf1.f57132d);
                c1601yb.f18329f = 0;
            } else {
                Pair pair = (Pair) arrayList.get(0);
                AbstractC13327u21 abstractC13327u21 = (AbstractC13327u21) pair.f51157a;
                abstractC13327u21.getClass();
                throw null;
            }
        } finally {
            c1601yb.f18325b = c7990qv2;
        }
    }

    /* renamed from: C */
    public final void m29316C(InterfaceC13119sn1 interfaceC13119sn1, Object obj) {
        m29334V(126665345, null);
        m29317D();
        m29360k0(obj);
        long j = this.f44763T;
        try {
            this.f44763T = 126665345;
            if (this.f44762S) {
                C11602jW1.m31540z(this.f44752I);
            }
            boolean z = (this.f44762S || AbstractC10379bz0.m10859k(this.f44750G.m29456f(), interfaceC13119sn1)) ? false : true;
            if (z) {
                m29323J(interfaceC13119sn1);
            }
            m29331S(AbstractC6613gC.f45430c, 202, 0, interfaceC13119sn1);
            this.f44754K = null;
            this.f44787w = z;
            throw null;
        } finally {
        }
    }

    /* renamed from: D */
    public final Object m29317D() {
        boolean z = this.f44762S;
        Z81 z81 = C1472WB.f16785a;
        if (!z) {
            Object m29463m = this.f44750G.m29463m();
            if (!this.f44789y || (m29463m instanceof CI1)) {
                return m29463m;
            }
        } else if (this.f44782r) {
            AbstractC6613gC.m29747a("A call to createNode(), emitNode() or useNode() expected");
            return z81;
        }
        return z81;
    }

    /* renamed from: E */
    public final List m29318E() {
        AbstractC0340FC abstractC0340FC = this.f44766b;
        InterfaceC0276EC mo2217h = abstractC0340FC.mo2217h();
        C0752LC c0752lc = mo2217h != null ? (C0752LC) mo2217h : null;
        if (c0752lc != null) {
            C11113gW1 c11113gW1 = c0752lc.f8486f;
            C10950fW1 m29791d = c11113gW1.m29791d();
            try {
                Integer m34326B = AbstractC13100sh0.m34326B(m29791d, abstractC0340FC, 0, m29791d.f45015c);
                if (m34326B != null) {
                    m29791d = c11113gW1.m29791d();
                    try {
                        ArrayList m34350a0 = AbstractC13100sh0.m34350a0(m29791d, m34326B.intValue(), 0);
                        m29791d.m29453c();
                        return AbstractC8207tz.m34810f1(c0752lc.f8502v.m29318E(), m34350a0);
                    } finally {
                    }
                }
            } finally {
            }
        }
        return C12994s00.f56619a;
    }

    /* renamed from: F */
    public final int m29319F(int i) {
        int m29467q = this.f44750G.m29467q(i) + 1;
        int i2 = 0;
        while (m29467q < i) {
            if (!this.f44750G.m29461k(m29467q)) {
                i2++;
            }
            m29467q += AbstractC11439iW1.m30309a(m29467q, this.f44750G.f45014b);
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r10 == null) goto L29;
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m29320G(p000.C0752LC r9, p000.C0752LC r10, java.lang.Integer r11, java.util.List r12, p000.InterfaceC13254te0 r13) {
        /*
            r8 = this;
            boolean r0 = r8.f44749F
            int r1 = r8.f44775k
            r2 = 1
            r8.f44749F = r2     // Catch: java.lang.Throwable -> L27
            r2 = 0
            r8.f44775k = r2     // Catch: java.lang.Throwable -> L27
            r3 = r12
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L27
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L27
            r4 = r2
        L12:
            r5 = 0
            if (r4 >= r3) goto L2f
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L27
            kotlin.Pair r6 = (kotlin.Pair) r6     // Catch: java.lang.Throwable -> L27
            java.lang.Object r7 = r6.f51157a     // Catch: java.lang.Throwable -> L27
            ND1 r7 = (p000.ND1) r7     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r6.f51158b     // Catch: java.lang.Throwable -> L27
            if (r6 == 0) goto L29
            r8.m29348e0(r7, r6)     // Catch: java.lang.Throwable -> L27
            goto L2c
        L27:
            r9 = move-exception
            goto L65
        L29:
            r8.m29348e0(r7, r5)     // Catch: java.lang.Throwable -> L27
        L2c:
            int r4 = r4 + 1
            goto L12
        L2f:
            if (r9 == 0) goto L5c
            if (r11 == 0) goto L38
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L27
            goto L39
        L38:
            r11 = -1
        L39:
            if (r10 == 0) goto L56
            boolean r12 = r10.equals(r9)     // Catch: java.lang.Throwable -> L27
            if (r12 != 0) goto L56
            if (r11 < 0) goto L56
            r9.f8498r = r10     // Catch: java.lang.Throwable -> L27
            r9.f8499s = r11     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L50
            r9.f8498r = r5     // Catch: java.lang.Throwable -> L27
            r9.f8499s = r2     // Catch: java.lang.Throwable -> L27
            goto L5a
        L50:
            r10 = move-exception
            r9.f8498r = r5     // Catch: java.lang.Throwable -> L27
            r9.f8499s = r2     // Catch: java.lang.Throwable -> L27
            throw r10     // Catch: java.lang.Throwable -> L27
        L56:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L27
        L5a:
            if (r10 != 0) goto L60
        L5c:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L27
        L60:
            r8.f44749F = r0
            r8.f44775k = r1
            return r10
        L65:
            r8.f44749F = r0
            r8.f44775k = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6548fC.m29320G(LC, LC, java.lang.Integer, java.util.List, te0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (r3.f51293b < r5) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x032c  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29321H() {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6548fC.m29321H():void");
    }

    /* renamed from: I */
    public final void m29322I() {
        int i;
        m29326M(this.f44750G.f45019g);
        C1601YB c1601yb = this.f44756M;
        c1601yb.m8469d(false);
        C9078Hx0 c9078Hx0 = c1601yb.f18327d;
        C6548fC c6548fC = c1601yb.f18324a;
        C10950fW1 c10950fW1 = c6548fC.f44750G;
        if (c10950fW1.f45015c > 0 && c9078Hx0.m3382a(-2) != (i = c10950fW1.f45021i)) {
            if (!c1601yb.f18326c && c1601yb.f18328e) {
                c1601yb.m8469d(false);
                c1601yb.f18325b.f55853f.m31730a0(C13584vf1.f59240d);
                c1601yb.f18326c = true;
            }
            if (i > 0) {
                C1009P7 m29451a = c10950fW1.m29451a(i);
                c9078Hx0.m3384c(i);
                c1601yb.m8469d(false);
                C11628jg1 c11628jg1 = c1601yb.f18325b.f55853f;
                c11628jg1.m31730a0(C13421uf1.f58580d);
                AbstractC9028Gz0.m2867Y(c11628jg1, 0, m29451a);
                c1601yb.f18326c = true;
            }
        }
        c1601yb.f18325b.f55853f.m31730a0(C8827Df1.f2810d);
        int i2 = c1601yb.f18329f;
        C10950fW1 c10950fW12 = c6548fC.f44750G;
        c1601yb.f18329f = c10950fW12.f45014b[(c10950fW12.f45019g * 5) + 3] + i2;
    }

    /* renamed from: J */
    public final void m29323J(InterfaceC13119sn1 interfaceC13119sn1) {
        C12515p31 c12515p31 = this.f44786v;
        if (c12515p31 == null) {
            c12515p31 = new C12515p31();
            this.f44786v = c12515p31;
        }
        c12515p31.m33137i(this.f44750G.f45019g, interfaceC13119sn1);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a A[SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29324K(int r7, int r8, int r9) {
        /*
            r6 = this;
            fW1 r0 = r6.f44750G
            if (r7 != r8) goto L5
            goto L1a
        L5:
            if (r7 == r9) goto L6b
            if (r8 != r9) goto Lb
            goto L6b
        Lb:
            int r1 = r0.m29467q(r7)
            if (r1 != r8) goto L14
            r9 = r8
            goto L6b
        L14:
            int r1 = r0.m29467q(r8)
            if (r1 != r7) goto L1c
        L1a:
            r9 = r7
            goto L6b
        L1c:
            int r1 = r0.m29467q(r7)
            int r2 = r0.m29467q(r8)
            if (r1 != r2) goto L2b
            int r9 = r0.m29467q(r7)
            goto L6b
        L2b:
            r1 = 0
            r2 = r7
            r3 = r1
        L2e:
            if (r2 <= 0) goto L39
            if (r2 == r9) goto L39
            int r2 = r0.m29467q(r2)
            int r3 = r3 + 1
            goto L2e
        L39:
            r2 = r8
            r4 = r1
        L3b:
            if (r2 <= 0) goto L46
            if (r2 == r9) goto L46
            int r2 = r0.m29467q(r2)
            int r4 = r4 + 1
            goto L3b
        L46:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4a:
            if (r2 >= r9) goto L53
            int r5 = r0.m29467q(r5)
            int r2 = r2 + 1
            goto L4a
        L53:
            int r4 = r4 - r3
            r9 = r8
        L55:
            if (r1 >= r4) goto L5e
            int r9 = r0.m29467q(r9)
            int r1 = r1 + 1
            goto L55
        L5e:
            r1 = r9
            r9 = r5
        L60:
            if (r9 == r1) goto L6b
            int r9 = r0.m29467q(r9)
            int r1 = r0.m29467q(r1)
            goto L60
        L6b:
            if (r7 <= 0) goto L7f
            if (r7 == r9) goto L7f
            boolean r1 = r0.m29462l(r7)
            if (r1 == 0) goto L7a
            YB r1 = r6.f44756M
            r1.m8466a()
        L7a:
            int r7 = r0.m29467q(r7)
            goto L6b
        L7f:
            r6.m29366o(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6548fC.m29324K(int, int, int):void");
    }

    /* renamed from: L */
    public final Object m29325L() {
        boolean z = this.f44762S;
        Z81 z81 = C1472WB.f16785a;
        if (!z) {
            Object m29463m = this.f44750G.m29463m();
            if (!this.f44789y || (m29463m instanceof CI1)) {
                return m29463m instanceof C13692wG1 ? ((C13692wG1) m29463m).f59620a : m29463m;
            }
        } else if (this.f44782r) {
            AbstractC6613gC.m29747a("A call to createNode(), emitNode() or useNode() expected");
            return z81;
        }
        return z81;
    }

    /* renamed from: M */
    public final void m29326M(int i) {
        boolean m29462l = this.f44750G.m29462l(i);
        C1601YB c1601yb = this.f44756M;
        if (m29462l) {
            c1601yb.m8468c();
            Object m29464n = this.f44750G.m29464n(i);
            c1601yb.m8468c();
            c1601yb.f18331h.add(m29464n);
        }
        m29313N(this, i, m29462l, 0);
        c1601yb.m8468c();
        if (m29462l) {
            c1601yb.m8466a();
        }
    }

    /* renamed from: O */
    public final boolean m29327O(int i, boolean z) {
        if ((i & 1) == 0 && (this.f44762S || this.f44789y)) {
            C0496HT c0496ht = this.f44759P;
            if (c0496ht != null && m29375x() != null) {
                c0496ht.getClass();
            }
        } else if (!z && m29314A()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29328P() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6548fC.m29328P():void");
    }

    /* renamed from: Q */
    public final void m29329Q() {
        C10950fW1 c10950fW1 = this.f44750G;
        int i = c10950fW1.f45021i;
        this.f44776l = i >= 0 ? c10950fW1.f45014b[(i * 5) + 1] & 67108863 : 0;
        c10950fW1.m29470t();
    }

    /* renamed from: R */
    public final void m29330R() {
        if (this.f44776l != 0) {
            AbstractC6613gC.m29747a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.f44762S) {
            return;
        }
        ND1 m29375x = m29375x();
        if (m29375x != null) {
            int i = m29375x.f9983b;
            if ((i & 128) == 0) {
                m29375x.f9983b = i | 16;
            }
        }
        if (this.f44783s.isEmpty()) {
            m29329Q();
        } else {
            m29321H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29331S(java.lang.Object r27, int r28, int r29, java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6548fC.m29331S(java.lang.Object, int, int, java.lang.Object):void");
    }

    /* renamed from: T */
    public final void m29332T() {
        m29331S(null, -127, 0, null);
    }

    /* renamed from: U */
    public final void m29333U(int i, C11299hf1 c11299hf1) {
        m29331S(c11299hf1, i, 0, null);
    }

    /* renamed from: V */
    public final void m29334V(int i, Object obj) {
        m29331S(obj, i, 0, null);
    }

    /* renamed from: W */
    public final void m29335W() {
        m29331S(null, 125, 1, null);
        this.f44782r = true;
    }

    /* renamed from: X */
    public final void m29336X(Object obj, boolean z) {
        if (z) {
            C10950fW1 c10950fW1 = this.f44750G;
            if (c10950fW1.f45023k <= 0) {
                if ((c10950fW1.f45014b[(c10950fW1.f45019g * 5) + 1] & 1073741824) == 0) {
                    AbstractC9119Iq1.m3678a("Expected a node group");
                }
                c10950fW1.m29471u();
                return;
            }
            return;
        }
        if (obj != null && this.f44750G.m29456f() != obj) {
            C1601YB c1601yb = this.f44756M;
            c1601yb.getClass();
            c1601yb.m8469d(false);
            C11628jg1 c11628jg1 = c1601yb.f18325b.f55853f;
            c11628jg1.m31730a0(C9421Of1.f11041d);
            AbstractC9028Gz0.m2867Y(c11628jg1, 0, obj);
        }
        this.f44750G.m29471u();
    }

    /* renamed from: Y */
    public final void m29337Y(int i) {
        int i2;
        int i3;
        if (this.f44774j != null) {
            m29331S(null, i, 0, null);
            return;
        }
        if (this.f44782r) {
            AbstractC6613gC.m29747a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.f44763T = Long.rotateLeft(Long.rotateLeft(this.f44763T, 3) ^ i, 3) ^ this.f44777m;
        this.f44777m++;
        C10950fW1 c10950fW1 = this.f44750G;
        boolean z = this.f44762S;
        Z81 z81 = C1472WB.f16785a;
        if (z) {
            c10950fW1.f45023k++;
            this.f44752I.m31557Q(z81, false, z81, i);
            m29372u(false, null);
            return;
        }
        if (c10950fW1.m29457g() == i && ((i3 = c10950fW1.f45019g) >= c10950fW1.f45020h || (c10950fW1.f45014b[(i3 * 5) + 1] & C1848C.BUFFER_FLAG_LAST_SAMPLE) == 0)) {
            c10950fW1.m29471u();
            m29372u(false, null);
            return;
        }
        if (c10950fW1.f45023k <= 0 && (i2 = c10950fW1.f45019g) != c10950fW1.f45020h) {
            int i4 = this.f44775k;
            m29322I();
            this.f44756M.m8470e(i4, c10950fW1.m29469s());
            AbstractC11188gw2.m29898e(i2, c10950fW1.f45019g, this.f44783s);
        }
        c10950fW1.f45023k++;
        this.f44762S = true;
        this.f44754K = null;
        if (this.f44752I.f50066w) {
            C11602jW1 m29792f = this.f44751H.m29792f();
            this.f44752I = m29792f;
            m29792f.m31553M();
            this.f44753J = false;
            this.f44754K = null;
        }
        C11602jW1 c11602jW1 = this.f44752I;
        c11602jW1.m31565d();
        int i5 = c11602jW1.f50063t;
        c11602jW1.m31557Q(z81, false, z81, i);
        this.f44757N = c11602jW1.m31563b(i5);
        m29372u(false, null);
    }

    /* renamed from: Z */
    public final void m29338Z(int i) {
        m29331S(null, i, 0, null);
    }

    /* renamed from: a */
    public final void m29339a() {
        m29355i();
        this.f44773i.clear();
        this.f44778n.f6110b = 0;
        this.f44784t.f6110b = 0;
        this.f44788x.f6110b = 0;
        this.f44786v = null;
        B80 b80 = this.f44758O;
        b80.f874g.m31726W();
        b80.f873f.m31726W();
        this.f44763T = 0;
        this.f44744A = 0;
        this.f44782r = false;
        this.f44762S = false;
        this.f44789y = false;
        this.f44749F = false;
        this.f44790z = -1;
        C10950fW1 c10950fW1 = this.f44750G;
        if (!c10950fW1.f45018f) {
            c10950fW1.m29453c();
        }
        if (this.f44752I.f50066w) {
            return;
        }
        m29373v();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C6548fC m29340a0(int r7) {
        /*
            r6 = this;
            r6.m29337Y(r7)
            boolean r7 = r6.f44762S
            Ow2 r0 = r6.f44771g
            java.util.ArrayList r1 = r6.f44748E
            LC r2 = r6.f44772h
            if (r7 == 0) goto L26
            ND1 r7 = new ND1
            r7.<init>(r2)
            r1.add(r7)
            r6.m29360k0(r7)
            int r1 = r6.f44745B
            r7.f9986e = r1
            int r1 = r7.f9983b
            r1 = r1 & (-17)
            r7.f9983b = r1
            r0.m5459j()
            return r6
        L26:
            fW1 r7 = r6.f44750G
            int r7 = r7.f45021i
            java.util.ArrayList r3 = r6.f44783s
            int r7 = p000.AbstractC11188gw2.m29914r(r7, r3)
            if (r7 < 0) goto L39
            java.lang.Object r7 = r3.remove(r7)
            kz0 r7 = (p000.C11847kz0) r7
            goto L3a
        L39:
            r7 = 0
        L3a:
            fW1 r3 = r6.f44750G
            java.lang.Object r3 = r3.m29463m()
            Z81 r4 = p000.C1472WB.f16785a
            boolean r4 = p000.AbstractC10379bz0.m10859k(r3, r4)
            if (r4 == 0) goto L51
            ND1 r3 = new ND1
            r3.<init>(r2)
            r6.m29360k0(r3)
            goto L58
        L51:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            p000.AbstractC10379bz0.m10863o(r3, r2)
            ND1 r3 = (p000.ND1) r3
        L58:
            r2 = 0
            r4 = 1
            if (r7 != 0) goto L70
            int r7 = r3.f9983b
            r5 = r7 & 64
            if (r5 == 0) goto L64
            r5 = r4
            goto L65
        L64:
            r5 = r2
        L65:
            if (r5 == 0) goto L6b
            r7 = r7 & (-65)
            r3.f9983b = r7
        L6b:
            if (r5 == 0) goto L6e
            goto L70
        L6e:
            r7 = r2
            goto L71
        L70:
            r7 = r4
        L71:
            int r5 = r3.f9983b
            if (r7 == 0) goto L78
            r7 = r5 | 8
            goto L7a
        L78:
            r7 = r5 & (-9)
        L7a:
            r3.f9983b = r7
            r1.add(r3)
            int r7 = r6.f44745B
            r3.f9986e = r7
            int r7 = r3.f9983b
            r7 = r7 & (-17)
            r3.f9983b = r7
            r0.m5459j()
            int r7 = r3.f9983b
            r0 = r7 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lbc
            r7 = r7 & (-257(0xfffffffffffffeff, float:NaN))
            r7 = r7 | 512(0x200, float:7.175E-43)
            r3.f9983b = r7
            YB r7 = r6.f44756M
            qv r7 = r7.f18325b
            jg1 r7 = r7.f55853f
            If1 r0 = p000.C9097If1.f6519d
            r7.m31730a0(r0)
            p000.AbstractC9028Gz0.m2867Y(r7, r2, r3)
            boolean r7 = r6.f44789y
            if (r7 != 0) goto Lbc
            int r7 = r3.f9983b
            r0 = r7 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto Lbc
            r6.f44789y = r4
            fW1 r0 = r6.f44750G
            int r0 = r0.f45021i
            r6.f44790z = r0
            r7 = r7 | 1024(0x400, float:1.435E-42)
            r3.f9983b = r7
        Lbc:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6548fC.m29340a0(int):fC");
    }

    /* renamed from: b */
    public final void m29341b(Object obj, Function2 function2) {
        if (this.f44762S) {
            C11628jg1 c11628jg1 = this.f44758O.f873f;
            c11628jg1.m31730a0(C9475Pf1.f11742d);
            AbstractC9028Gz0.m2867Y(c11628jg1, 0, obj);
            AbstractC10379bz0.m10863o(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            Cg2.m1340p(2, function2);
            AbstractC9028Gz0.m2867Y(c11628jg1, 1, function2);
            return;
        }
        C1601YB c1601yb = this.f44756M;
        c1601yb.m8467b();
        C11628jg1 c11628jg12 = c1601yb.f18325b.f55853f;
        c11628jg12.m31730a0(C9475Pf1.f11742d);
        AbstractC10379bz0.m10863o(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        Cg2.m1340p(2, function2);
        AbstractC9028Gz0.m2868Z(c11628jg12, 0, obj, 1, function2);
    }

    /* renamed from: b0 */
    public final void m29342b0(Object obj) {
        if (!this.f44762S && this.f44750G.m29457g() == 207 && !AbstractC10379bz0.m10859k(this.f44750G.m29456f(), obj) && this.f44790z < 0) {
            this.f44790z = this.f44750G.f45019g;
            this.f44789y = true;
        }
        m29331S(null, 207, 0, obj);
    }

    /* renamed from: c */
    public final boolean m29343c(float f) {
        Object m29317D = m29317D();
        if ((m29317D instanceof Float) && f == ((Number) m29317D).floatValue()) {
            return false;
        }
        m29360k0(Float.valueOf(f));
        return true;
    }

    /* renamed from: c0 */
    public final void m29344c0() {
        m29331S(null, 125, 2, null);
        this.f44782r = true;
    }

    /* renamed from: d */
    public final boolean m29345d(int i) {
        Object m29317D = m29317D();
        if ((m29317D instanceof Integer) && i == ((Number) m29317D).intValue()) {
            return false;
        }
        m29360k0(Integer.valueOf(i));
        return true;
    }

    /* renamed from: d0 */
    public final void m29346d0() {
        this.f44777m = 0;
        this.f44750G = this.f44767c.m29791d();
        m29331S(null, 100, 0, null);
        AbstractC0340FC abstractC0340FC = this.f44766b;
        abstractC0340FC.mo2229t();
        InterfaceC13119sn1 mo2218i = abstractC0340FC.mo2218i();
        this.f44788x.m3384c(this.f44787w ? 1 : 0);
        this.f44787w = m29349f(mo2218i);
        this.f44754K = null;
        if (!this.f44781q) {
            this.f44781q = abstractC0340FC.mo2214e();
        }
        if (!this.f44746C) {
            this.f44746C = abstractC0340FC.mo2215f();
        }
        if (this.f44746C) {
            D02 d02 = AbstractC0681KC.f7768a;
            AbstractC10379bz0.m10863o(d02, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            mo2218i = ((C12956rn1) mo2218i).m33959b(d02, new G02(m29377z()));
        }
        this.f44785u = mo2218i;
        Set set = (Set) QF0.m5961O(mo2218i, AbstractC10373bx0.f22174a);
        if (set != null) {
            set.add(m29374w());
            abstractC0340FC.mo2224o(set);
        }
        m29331S(null, Long.hashCode(abstractC0340FC.mo2216g()), 0, null);
    }

    /* renamed from: e */
    public final boolean m29347e(long j) {
        Object m29317D = m29317D();
        if ((m29317D instanceof Long) && j == ((Number) m29317D).longValue()) {
            return false;
        }
        m29360k0(Long.valueOf(j));
        return true;
    }

    /* renamed from: e0 */
    public final boolean m29348e0(ND1 nd1, Object obj) {
        C1009P7 c1009p7 = nd1.f9984c;
        if (c1009p7 == null) {
            return false;
        }
        int m29789a = this.f44750G.f45013a.m29789a(c1009p7);
        if (!this.f44749F || m29789a < this.f44750G.f45019g) {
            return false;
        }
        ArrayList arrayList = this.f44783s;
        int m29914r = AbstractC11188gw2.m29914r(m29789a, arrayList);
        if (m29914r < 0) {
            int i = -(m29914r + 1);
            if (!(obj instanceof C8024rR)) {
                obj = null;
            }
            arrayList.add(i, new C11847kz0(nd1, m29789a, obj));
            return true;
        }
        C11847kz0 c11847kz0 = (C11847kz0) arrayList.get(m29914r);
        if (!(obj instanceof C8024rR)) {
            c11847kz0.f51294c = null;
            return true;
        }
        Object obj2 = c11847kz0.f51294c;
        if (obj2 == null) {
            c11847kz0.f51294c = obj;
            return true;
        }
        if (obj2 instanceof P31) {
            ((P31) obj2).m5519a(obj);
            return true;
        }
        P31 p31 = YL1.f18506a;
        P31 p312 = new P31(2);
        p312.m5529k(obj2);
        p312.m5529k(obj);
        c11847kz0.f51294c = p312;
        return true;
    }

    /* renamed from: f */
    public final boolean m29349f(Object obj) {
        if (AbstractC10379bz0.m10859k(m29317D(), obj)) {
            return false;
        }
        m29360k0(obj);
        return true;
    }

    /* renamed from: f0 */
    public final void m29350f0(O31 o31) {
        ArrayList arrayList = this.f44783s;
        for (int m7475H = Uv2.m7475H(arrayList); -1 < m7475H; m7475H--) {
            C11847kz0 c11847kz0 = (C11847kz0) arrayList.get(m7475H);
            C1009P7 c1009p7 = c11847kz0.f51292a.f9984c;
            if (c1009p7 == null || !c1009p7.m5540a()) {
                arrayList.remove(m7475H);
            } else {
                int i = c11847kz0.f51293b;
                int i2 = c1009p7.f11348a;
                if (i != i2) {
                    c11847kz0.f51293b = i2;
                }
            }
        }
        Object[] objArr = o31.f10619b;
        Object[] objArr2 = o31.f10620c;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            ND1 nd1 = (ND1) obj;
                            C1009P7 c1009p72 = nd1.f9984c;
                            if (c1009p72 != null) {
                                int i7 = c1009p72.f11348a;
                                if (obj2 == W81.f16757i) {
                                    obj2 = null;
                                }
                                arrayList.add(new C11847kz0(nd1, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        AbstractC8471xz.m35964w0(arrayList, AbstractC11188gw2.f45937a);
    }

    /* renamed from: g */
    public final boolean m29351g(boolean z) {
        Object m29317D = m29317D();
        if ((m29317D instanceof Boolean) && z == ((Boolean) m29317D).booleanValue()) {
            return false;
        }
        m29360k0(Boolean.valueOf(z));
        return true;
    }

    /* renamed from: g0 */
    public final void m29352g0(int i, int i2) {
        if (m29362l0(i) != i2) {
            if (i < 0) {
                C12186n31 c12186n31 = this.f44780p;
                if (c12186n31 == null) {
                    c12186n31 = new C12186n31();
                    this.f44780p = c12186n31;
                }
                c12186n31.m32580f(i, i2);
                return;
            }
            int[] iArr = this.f44779o;
            if (iArr == null) {
                iArr = new int[this.f44750G.f45015c];
                AbstractC7626li.m32299r0(-1, iArr);
                this.f44779o = iArr;
            }
            iArr[i] = i2;
        }
    }

    /* renamed from: h */
    public final boolean m29353h(Object obj) {
        if (m29317D() == obj) {
            return false;
        }
        m29360k0(obj);
        return true;
    }

    /* renamed from: h0 */
    public final void m29354h0(int i, int i2) {
        int m29362l0 = m29362l0(i);
        if (m29362l0 != i2) {
            int i3 = i2 - m29362l0;
            ArrayList arrayList = this.f44773i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int m29362l02 = m29362l0(i) + i3;
                m29352g0(i, m29362l02);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        C9759Um1 c9759Um1 = (C9759Um1) arrayList.get(i4);
                        if (c9759Um1 != null && c9759Um1.m7409a(i, m29362l02)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.f44750G.f45021i;
                } else if (this.f44750G.m29462l(i)) {
                    return;
                } else {
                    i = this.f44750G.m29467q(i);
                }
            }
        }
    }

    /* renamed from: i */
    public final void m29355i() {
        this.f44774j = null;
        this.f44775k = 0;
        this.f44776l = 0;
        this.f44763T = 0L;
        this.f44782r = false;
        C1601YB c1601yb = this.f44756M;
        c1601yb.f18326c = false;
        c1601yb.f18327d.f6110b = 0;
        c1601yb.f18329f = 0;
        c1601yb.f18328e = true;
        c1601yb.f18330g = 0;
        c1601yb.f18331h.clear();
        c1601yb.f18332i = -1;
        c1601yb.f18333j = -1;
        c1601yb.f18334k = -1;
        c1601yb.f18335l = 0;
        this.f44748E.clear();
        this.f44779o = null;
        this.f44780p = null;
    }

    /* renamed from: i0 */
    public final C12956rn1 m29356i0(InterfaceC13119sn1 interfaceC13119sn1, C12956rn1 c12956rn1) {
        C12956rn1 c12956rn12 = (C12956rn1) interfaceC13119sn1;
        c12956rn12.getClass();
        C12793qn1 c12793qn1 = new C12793qn1(c12956rn12);
        c12793qn1.putAll(c12956rn1);
        C12956rn1 m33683a = c12793qn1.m33683a();
        m29333U(204, AbstractC6613gC.f45431d);
        m29317D();
        m29360k0(m33683a);
        m29317D();
        m29360k0(c12956rn1);
        m29367p(false);
        return m33683a;
    }

    /* renamed from: j */
    public final Object m29357j(AbstractC10695dv1 abstractC10695dv1) {
        return QF0.m5961O(m29361l(), abstractC10695dv1);
    }

    /* renamed from: j0 */
    public final void m29358j0(Object obj) {
        if (obj instanceof InterfaceC13529vG1) {
            C13692wG1 c13692wG1 = new C13692wG1((InterfaceC13529vG1) obj, this.f44777m - 1);
            if (this.f44762S) {
                C11628jg1 c11628jg1 = this.f44756M.f18325b.f55853f;
                c11628jg1.m31730a0(C8719Bf1.f1197d);
                AbstractC9028Gz0.m2867Y(c11628jg1, 0, c13692wG1);
            }
            this.f44768d.add(obj);
            obj = c13692wG1;
        }
        m29360k0(obj);
    }

    /* renamed from: k */
    public final void m29359k(InterfaceC13254te0 interfaceC13254te0) {
        if (!this.f44782r) {
            AbstractC6613gC.m29747a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f44782r = false;
        if (!this.f44762S) {
            AbstractC6613gC.m29747a("createNode() can only be called when inserting");
        }
        C9078Hx0 c9078Hx0 = this.f44778n;
        int i = c9078Hx0.f6109a[c9078Hx0.f6110b - 1];
        C11602jW1 c11602jW1 = this.f44752I;
        C1009P7 m31563b = c11602jW1.m31563b(c11602jW1.f50065v);
        this.f44776l++;
        B80 b80 = this.f44758O;
        C11628jg1 c11628jg1 = b80.f873f;
        c11628jg1.m31730a0(C13747wf1.f59853e);
        AbstractC9028Gz0.m2867Y(c11628jg1, 0, interfaceC13254te0);
        c11628jg1.f50228h[c11628jg1.f50229i - c11628jg1.f50226f[c11628jg1.f50227g - 1].f13696b] = i;
        AbstractC9028Gz0.m2867Y(c11628jg1, 1, m31563b);
        C11628jg1 c11628jg12 = b80.f874g;
        c11628jg12.m31730a0(C13747wf1.f59854f);
        c11628jg12.f50228h[c11628jg12.f50229i - c11628jg12.f50226f[c11628jg12.f50227g - 1].f13696b] = i;
        AbstractC9028Gz0.m2867Y(c11628jg12, 0, m31563b);
    }

    /* renamed from: k0 */
    public final void m29360k0(Object obj) {
        if (this.f44762S) {
            C11602jW1 c11602jW1 = this.f44752I;
            if (c11602jW1.f50057n <= 0 || c11602jW1.f50052i == c11602jW1.f50054k) {
                c11602jW1.m31546F(obj);
                return;
            }
            C12515p31 c12515p31 = c11602jW1.f50062s;
            if (c12515p31 == null) {
                c12515p31 = new C12515p31();
            }
            c11602jW1.f50062s = c12515p31;
            int i = c11602jW1.f50065v;
            Object m35548b = c12515p31.m35548b(i);
            if (m35548b == null) {
                m35548b = new E31();
                c12515p31.m33137i(i, m35548b);
            }
            ((E31) m35548b).m1768a(obj);
            return;
        }
        C10950fW1 c10950fW1 = this.f44750G;
        boolean z = c10950fW1.f45026n;
        C1601YB c1601yb = this.f44756M;
        if (!z) {
            C1009P7 m29451a = c10950fW1.m29451a(c10950fW1.f45021i);
            C11628jg1 c11628jg1 = c1601yb.f18325b.f55853f;
            c11628jg1.m31730a0(C11625jf1.f50183d);
            AbstractC9028Gz0.m2868Z(c11628jg1, 0, m29451a, 1, obj);
            return;
        }
        int m30311c = (c10950fW1.f45024l - AbstractC11439iW1.m30311c(c10950fW1.f45021i, c10950fW1.f45014b)) - 1;
        if (c1601yb.f18324a.f44750G.f45021i - c1601yb.f18329f >= 0) {
            c1601yb.m8469d(true);
            C11628jg1 c11628jg12 = c1601yb.f18325b.f55853f;
            c11628jg12.m31730a0(C13747wf1.f59856h);
            AbstractC9028Gz0.m2867Y(c11628jg12, 0, obj);
            c11628jg12.f50228h[c11628jg12.f50229i - c11628jg12.f50226f[c11628jg12.f50227g - 1].f13696b] = m30311c;
            return;
        }
        C10950fW1 c10950fW12 = this.f44750G;
        C1009P7 m29451a2 = c10950fW12.m29451a(c10950fW12.f45021i);
        C11628jg1 c11628jg13 = c1601yb.f18325b.f55853f;
        c11628jg13.m31730a0(C13747wf1.f59855g);
        AbstractC9028Gz0.m2868Z(c11628jg13, 0, obj, 1, m29451a2);
        c11628jg13.f50228h[c11628jg13.f50229i - c11628jg13.f50226f[c11628jg13.f50227g - 1].f13696b] = m30311c;
    }

    /* renamed from: l */
    public final InterfaceC13119sn1 m29361l() {
        InterfaceC13119sn1 interfaceC13119sn1;
        InterfaceC13119sn1 interfaceC13119sn12 = this.f44754K;
        if (interfaceC13119sn12 != null) {
            return interfaceC13119sn12;
        }
        int i = this.f44750G.f45021i;
        boolean z = this.f44762S;
        C11299hf1 c11299hf1 = AbstractC6613gC.f45430c;
        if (z && this.f44753J) {
            int i2 = this.f44752I.f50065v;
            while (i2 > 0) {
                if (this.f44752I.m31579s(i2) == 202 && AbstractC10379bz0.m10859k(this.f44752I.m31580t(i2), c11299hf1)) {
                    Object m31577q = this.f44752I.m31577q(i2);
                    AbstractC10379bz0.m10863o(m31577q, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    InterfaceC13119sn1 interfaceC13119sn13 = (InterfaceC13119sn1) m31577q;
                    this.f44754K = interfaceC13119sn13;
                    return interfaceC13119sn13;
                }
                C11602jW1 c11602jW1 = this.f44752I;
                i2 = c11602jW1.m31545E(i2, c11602jW1.f50045b);
            }
        }
        if (this.f44750G.f45015c > 0) {
            while (i > 0) {
                if (this.f44750G.m29459i(i) == 202) {
                    C10950fW1 c10950fW1 = this.f44750G;
                    if (AbstractC10379bz0.m10859k(c10950fW1.m29466p(i, c10950fW1.f45014b), c11299hf1)) {
                        C12515p31 c12515p31 = this.f44786v;
                        if (c12515p31 == null || (interfaceC13119sn1 = (InterfaceC13119sn1) c12515p31.m35548b(i)) == null) {
                            C10950fW1 c10950fW12 = this.f44750G;
                            Object m29452b = c10950fW12.m29452b(i, c10950fW12.f45014b);
                            AbstractC10379bz0.m10863o(m29452b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                            interfaceC13119sn1 = (InterfaceC13119sn1) m29452b;
                        }
                        this.f44754K = interfaceC13119sn1;
                        return interfaceC13119sn1;
                    }
                }
                i = this.f44750G.m29467q(i);
            }
        }
        InterfaceC13119sn1 interfaceC13119sn14 = this.f44785u;
        this.f44754K = interfaceC13119sn14;
        return interfaceC13119sn14;
    }

    /* renamed from: l0 */
    public final int m29362l0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.f44779o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.f44750G.m29465o(i) : i2;
        }
        C12186n31 c12186n31 = this.f44780p;
        if (c12186n31 == null || c12186n31.m32577c(i) < 0) {
            return 0;
        }
        int m32577c = c12186n31.m32577c(i);
        if (m32577c >= 0) {
            return c12186n31.f52900c[m32577c];
        }
        FB1.m2135H0("Cannot find value for key " + i);
        throw null;
    }

    /* renamed from: m */
    public final C1080QB m29363m() {
        Collection collection;
        if (!this.f44766b.mo2220k()) {
            return null;
        }
        XO0 m7534x = Uv2.m7534x();
        C11602jW1 c11602jW1 = this.f44752I;
        m7534x.addAll(AbstractC13100sh0.m34370r(c11602jW1, null, c11602jW1.f50063t, null));
        C10950fW1 c10950fW1 = this.f44750G;
        boolean z = c10950fW1.f45018f;
        int[] iArr = c10950fW1.f45014b;
        if (z || c10950fW1.f45015c == 0) {
            collection = C12994s00.f56619a;
        } else {
            C12708qD1 c12708qD1 = new C12708qD1(c10950fW1);
            int i = c10950fW1.f45021i;
            Object valueOf = Integer.valueOf(c10950fW1.f45024l - AbstractC11439iW1.m30311c(i, iArr));
            while (i >= 0) {
                c12708qD1.m6266d(c10950fW1.m29459i(i), c10950fW1.m29461k(i) ? c10950fW1.m29466p(i, iArr) : C1472WB.f16785a, c10950fW1.f45013a.m29794l(i), valueOf);
                valueOf = c10950fW1.m29451a(i);
                i = c10950fW1.m29467q(i);
            }
            collection = c12708qD1.f12937a;
        }
        m7534x.addAll(collection);
        m7534x.addAll(m29318E());
        return new C1080QB(Uv2.m7518n(m7534x));
    }

    /* renamed from: m0 */
    public final void m29364m0() {
        if (!this.f44782r) {
            AbstractC6613gC.m29747a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f44782r = false;
        if (this.f44762S) {
            AbstractC6613gC.m29747a("useNode() called while inserting");
        }
        C10950fW1 c10950fW1 = this.f44750G;
        Object m29464n = c10950fW1.m29464n(c10950fW1.f45021i);
        C1601YB c1601yb = this.f44756M;
        c1601yb.m8468c();
        c1601yb.f18331h.add(m29464n);
        if (this.f44789y && (m29464n instanceof InterfaceC0476HB)) {
            c1601yb.m8467b();
            C7990qv c7990qv = c1601yb.f18325b;
            if (m29464n != null) {
                c7990qv.f55853f.m31730a0(C9583Rf1.f13277d);
            } else {
                c7990qv.getClass();
            }
        }
    }

    /* renamed from: n */
    public final void m29365n(O31 o31, Function2 function2) {
        ArrayList arrayList = this.f44783s;
        if (this.f44749F) {
            AbstractC6613gC.m29747a("Reentrant composition is not supported");
        }
        this.f44771g.m5459j();
        Trace.beginSection("Compose:recompose");
        try {
            this.f44745B = Long.hashCode(VW1.m7650j().mo5219g());
            this.f44786v = null;
            m29350f0(o31);
            this.f44775k = 0;
            this.f44749F = true;
            try {
                m29346d0();
                Object m29317D = m29317D();
                if (m29317D != function2 && function2 != null) {
                    m29360k0(function2);
                }
                C6480eC c6480eC = this.f44747D;
                X31 m31690s = AbstractC11621je0.m31690s();
                try {
                    m31690s.m8107b(c6480eC);
                    C11299hf1 c11299hf1 = AbstractC6613gC.f45428a;
                    if (function2 != null) {
                        m29333U(200, c11299hf1);
                        Cg2.m1340p(2, function2);
                        function2.invoke(this, 1);
                        m29367p(false);
                    } else if (!this.f44787w || m29317D == null || m29317D.equals(C1472WB.f16785a)) {
                        m29328P();
                    } else {
                        m29333U(200, c11299hf1);
                        Cg2.m1340p(2, m29317D);
                        Function2 function22 = (Function2) m29317D;
                        Cg2.m1340p(2, function22);
                        function22.invoke(this, 1);
                        m29367p(false);
                    }
                    m31690s.m8116l(m31690s.f17380c - 1);
                    m29371t();
                    this.f44749F = false;
                    arrayList.clear();
                    if (!this.f44752I.f50066w) {
                        AbstractC6613gC.m29747a("Check failed");
                    }
                    m29373v();
                } catch (Throwable th) {
                    m31690s.m8116l(m31690s.f17380c - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: o */
    public final void m29366o(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        m29366o(this.f44750G.m29467q(i), i2);
        if (this.f44750G.m29462l(i)) {
            Object m29464n = this.f44750G.m29464n(i);
            C1601YB c1601yb = this.f44756M;
            c1601yb.m8468c();
            c1601yb.f18331h.add(m29464n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05ba  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29367p(boolean r43) {
        /*
            Method dump skipped, instructions count: 1616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6548fC.m29367p(boolean):void");
    }

    /* renamed from: q */
    public final void m29368q() {
        m29367p(false);
        ND1 m29375x = m29375x();
        if (m29375x != null) {
            int i = m29375x.f9983b;
            if ((i & 1) != 0) {
                m29375x.f9983b = i | 2;
            }
        }
    }

    /* renamed from: r */
    public final ND1 m29369r() {
        ND1 nd1;
        C1009P7 m29451a;
        MD1 md1;
        ArrayList arrayList = this.f44748E;
        ND1 nd12 = !arrayList.isEmpty() ? (ND1) arrayList.remove(arrayList.size() - 1) : null;
        if (nd12 != null) {
            nd12.f9983b &= -9;
            this.f44771g.m5459j();
            int i = this.f44745B;
            A31 a31 = nd12.f9987f;
            if (a31 != null && (nd12.f9983b & 16) == 0) {
                Object[] objArr = a31.f38b;
                int[] iArr = a31.f39c;
                long[] jArr = a31.f37a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    loop0: while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj = objArr[i5];
                                    if (iArr[i5] != i) {
                                        md1 = new MD1(nd12, i, a31, 0);
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            md1 = null;
            C1601YB c1601yb = this.f44756M;
            if (md1 != null) {
                C11628jg1 c11628jg1 = c1601yb.f18325b.f55853f;
                c11628jg1.m31730a0(C12769qf1.f55708d);
                AbstractC9028Gz0.m2868Z(c11628jg1, 0, md1, 1, this.f44772h);
            }
            int i6 = nd12.f9983b;
            if ((i6 & 512) != 0) {
                nd12.f9983b = i6 & (-513);
                C11628jg1 c11628jg12 = c1601yb.f18325b.f55853f;
                c11628jg12.m31730a0(C13258tf1.f57883d);
                AbstractC9028Gz0.m2867Y(c11628jg12, 0, nd12);
                int i7 = nd12.f9983b;
                nd12.f9983b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    nd12.f9983b = i7 & (-1153);
                    if (this.f44790z == this.f44750G.f45021i) {
                        this.f44789y = false;
                        this.f44790z = -1;
                    }
                }
            }
        }
        if (nd12 != null) {
            int i8 = nd12.f9983b;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.f44781q)) {
                if (nd12.f9984c == null) {
                    if (this.f44762S) {
                        C11602jW1 c11602jW1 = this.f44752I;
                        m29451a = c11602jW1.m31563b(c11602jW1.f50065v);
                    } else {
                        C10950fW1 c10950fW1 = this.f44750G;
                        m29451a = c10950fW1.m29451a(c10950fW1.f45021i);
                    }
                    nd12.f9984c = m29451a;
                }
                nd12.f9983b &= -5;
                nd1 = nd12;
                m29367p(false);
                return nd1;
            }
        }
        nd1 = null;
        m29367p(false);
        return nd1;
    }

    /* renamed from: s */
    public final void m29370s() {
        if (this.f44749F || this.f44790z != 0) {
            AbstractC9119Iq1.m3678a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.f44790z = -1;
        this.f44789y = false;
    }

    /* renamed from: t */
    public final void m29371t() {
        m29367p(false);
        this.f44766b.mo2212c();
        m29367p(false);
        C1601YB c1601yb = this.f44756M;
        if (c1601yb.f18326c) {
            c1601yb.m8469d(false);
            c1601yb.m8469d(false);
            c1601yb.f18325b.f55853f.m31730a0(C12932rf1.f56314d);
            c1601yb.f18326c = false;
        }
        c1601yb.m8467b();
        if (c1601yb.f18327d.f6110b != 0) {
            AbstractC6613gC.m29747a("Missed recording an endGroup()");
        }
        if (!this.f44773i.isEmpty()) {
            AbstractC6613gC.m29747a("Start/end imbalance");
        }
        m29355i();
        this.f44750G.m29453c();
        this.f44787w = this.f44788x.m3383b() != 0;
    }

    /* renamed from: u */
    public final void m29372u(boolean z, C9759Um1 c9759Um1) {
        this.f44773i.add(this.f44774j);
        this.f44774j = c9759Um1;
        int i = this.f44776l;
        C9078Hx0 c9078Hx0 = this.f44778n;
        c9078Hx0.m3384c(i);
        c9078Hx0.m3384c(this.f44777m);
        c9078Hx0.m3384c(this.f44775k);
        if (z) {
            this.f44775k = 0;
        }
        this.f44776l = 0;
        this.f44777m = 0;
    }

    /* renamed from: v */
    public final void m29373v() {
        C11113gW1 c11113gW1 = new C11113gW1();
        if (this.f44746C) {
            c11113gW1.m29790b();
        }
        if (this.f44766b.mo2213d()) {
            c11113gW1.f45637k = new C12515p31();
        }
        this.f44751H = c11113gW1;
        C11602jW1 m29792f = c11113gW1.m29792f();
        m29792f.m31566e(true);
        this.f44752I = m29792f;
    }

    /* renamed from: w */
    public final InterfaceC0477HC m29374w() {
        C0542IC c0542ic = this.f44764U;
        if (c0542ic != null) {
            return c0542ic;
        }
        C0542IC c0542ic2 = new C0542IC(this.f44772h);
        this.f44764U = c0542ic2;
        return c0542ic2;
    }

    /* renamed from: x */
    public final ND1 m29375x() {
        if (this.f44744A != 0) {
            return null;
        }
        ArrayList arrayList = this.f44748E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (ND1) AbstractC8323vk.m35196g(1, arrayList);
    }

    /* renamed from: y */
    public final boolean m29376y() {
        if (!m29314A() || this.f44787w) {
            return true;
        }
        ND1 m29375x = m29375x();
        return (m29375x == null || (m29375x.f9983b & 4) == 0) ? false : true;
    }

    /* renamed from: z */
    public final C0606JC m29377z() {
        if (this.f44766b.mo2220k()) {
            return this.f44760Q;
        }
        return null;
    }
}

package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: q82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12694q82 {

    /* renamed from: A */
    public final C11437iV1 f55333A;

    /* renamed from: B */
    public boolean f55334B;

    /* renamed from: a */
    public final Ni2 f55335a;

    /* renamed from: d */
    public C10768eN0 f55338d;

    /* renamed from: g */
    public InterfaceC13254te0 f55341g;

    /* renamed from: h */
    public InterfaceC1921ay f55342h;

    /* renamed from: i */
    public InterfaceC1218SG f55343i;

    /* renamed from: j */
    public C9385No1 f55344j;

    /* renamed from: k */
    public InterfaceC13432uj0 f55345k;

    /* renamed from: l */
    public C10002Za0 f55346l;

    /* renamed from: m */
    public final C9433Ol1 f55347m;

    /* renamed from: n */
    public final C9433Ol1 f55348n;

    /* renamed from: o */
    public long f55349o;

    /* renamed from: p */
    public C13512v92 f55350p;

    /* renamed from: q */
    public long f55351q;

    /* renamed from: r */
    public final C9433Ol1 f55352r;

    /* renamed from: s */
    public final C9433Ol1 f55353s;

    /* renamed from: t */
    public int f55354t;

    /* renamed from: u */
    public B82 f55355u;

    /* renamed from: v */
    public C11437iV1 f55356v;

    /* renamed from: w */
    public C13512v92 f55357w;

    /* renamed from: x */
    public final C9433Ol1 f55358x;

    /* renamed from: y */
    public final C11254hL1 f55359y;

    /* renamed from: z */
    public final C12365o82 f55360z;

    /* renamed from: b */
    public InterfaceC13578vd1 f55336b = AbstractC13603vl2.f59330a;

    /* renamed from: c */
    public Function1 f55337c = new SB0(9);

    /* renamed from: e */
    public final C9433Ol1 f55339e = AbstractC11621je0.m31648I(new B82((String) null, 0, 7));

    /* renamed from: f */
    public Pp2 f55340f = TA1.f14526h;

    public C12694q82(Ni2 ni2) {
        this.f55335a = ni2;
        Boolean bool = Boolean.TRUE;
        this.f55347m = AbstractC11621je0.m31648I(bool);
        this.f55348n = AbstractC11621je0.m31648I(bool);
        this.f55349o = 0L;
        this.f55351q = 0L;
        this.f55352r = AbstractC11621je0.m31648I(null);
        this.f55353s = AbstractC11621je0.m31648I(null);
        this.f55354t = -1;
        this.f55355u = new B82((String) null, 0L, 7);
        this.f55358x = AbstractC11621je0.m31648I(Boolean.FALSE);
        C11254hL1 c11254hL1 = new C11254hL1();
        c11254hL1.f46235b = EnumC13250tc2.f57855a;
        this.f55359y = c11254hL1;
        this.f55360z = new C12365o82(this);
        this.f55333A = new C11437iV1(this);
    }

    /* renamed from: a */
    public static final Pair m33478a(C12694q82 c12694q82) {
        String str;
        C13512v92 c13512v92;
        C8380wd m33490m = c12694q82.m33490m();
        if (m33490m == null || (str = m33490m.f59823b) == null || (c13512v92 = c12694q82.f55357w) == null) {
            return null;
        }
        long j = c13512v92.f58877a;
        return new Pair(str, new C13512v92(AbstractC10369bv2.m10785g(c12694q82.f55336b.mo238N((int) (j >> 32)), c12694q82.f55336b.mo238N((int) (j & 4294967295L)))));
    }

    /* renamed from: b */
    public static final void m33479b(C12694q82 c12694q82, C13512v92 c13512v92) {
        C8380wd m33490m;
        String str;
        InterfaceC1218SG interfaceC1218SG;
        if (c13512v92 == null) {
            return;
        }
        long j = c13512v92.f58877a;
        C9385No1 c9385No1 = c12694q82.f55344j;
        if (c9385No1 == null || (m33490m = c12694q82.m33490m()) == null || (str = m33490m.f59823b) == null) {
            return;
        }
        InterfaceC13578vd1 interfaceC13578vd1 = c12694q82.f55336b;
        long m10785g = AbstractC10369bv2.m10785g(interfaceC13578vd1.mo238N((int) (j >> 32)), interfaceC13578vd1.mo238N((int) (j & 4294967295L)));
        if (str.length() <= 0 || C13512v92.m35088c(m10785g) || (interfaceC1218SG = c12694q82.f55343i) == null) {
            return;
        }
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C12039m82(c9385No1, str, m10785g, c13512v92, c12694q82, interfaceC13578vd1, null), 3);
    }

    /* renamed from: c */
    public static final long m33480c(C12694q82 c12694q82, B82 b82, long j, boolean z, boolean z2, C12732qP1 c12732qP1, boolean z3) {
        C10901f92 m29106d;
        long j2;
        C12569pP1 c12569pP1;
        long j3;
        C8380wd c8380wd;
        C12569pP1 c12569pP12;
        boolean z4;
        boolean z5;
        InterfaceC13432uj0 interfaceC13432uj0;
        C12405oP1 m1087g;
        C12405oP1 c12405oP1;
        C10768eN0 c10768eN0 = c12694q82.f55338d;
        if (c10768eN0 == null || (m29106d = c10768eN0.m29106d()) == null) {
            return C13512v92.f58875b;
        }
        InterfaceC13578vd1 interfaceC13578vd1 = c12694q82.f55336b;
        long j4 = b82.f883b;
        C8380wd c8380wd2 = b82.f882a;
        int i = C13512v92.f58876c;
        long m10785g = AbstractC10369bv2.m10785g(interfaceC13578vd1.mo238N((int) (j4 >> 32)), c12694q82.f55336b.mo238N((int) (j4 & 4294967295L)));
        int m29309b = m29106d.m29309b(j, false);
        int i2 = (z2 || z) ? m29309b : (int) (m10785g >> 32);
        int i3 = (!z2 || z) ? m29309b : (int) (m10785g & 4294967295L);
        C11437iV1 c11437iV1 = c12694q82.f55356v;
        int i4 = -1;
        if (z || c11437iV1 == null) {
            j2 = 4294967295L;
        } else {
            j2 = 4294967295L;
            int i5 = c12694q82.f55354t;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        C10738e92 c10738e92 = m29106d.f44681a;
        if (z) {
            c12569pP1 = null;
            c8380wd = c8380wd2;
            j3 = j4;
        } else {
            int i6 = (int) (m10785g >> 32);
            j3 = j4;
            int i7 = (int) (m10785g & j2);
            c8380wd = c8380wd2;
            c12569pP1 = new C12569pP1(new C12405oP1(AbstractC12937rh0.m33893A(c10738e92, i6), i6, 1L), new C12405oP1(AbstractC12937rh0.m33893A(c10738e92, i7), i7, 1L), C13512v92.m35092g(m10785g));
        }
        C11437iV1 c11437iV12 = new C11437iV1(z2, c12569pP1, new C0997Ow(i2, i3, i4, c10738e92), 10);
        if (c12569pP1 != null && c11437iV1 != null && z2 == c11437iV1.f47147b) {
            C0997Ow c0997Ow = (C0997Ow) c11437iV1.f47149d;
            if (i2 == c0997Ow.f11260b && i3 == c0997Ow.f11261c) {
                return j3;
            }
        }
        c12694q82.f55356v = c11437iV12;
        c12694q82.f55354t = m29309b;
        switch (c12732qP1.f55509a) {
            case 0:
                C0997Ow c0997Ow2 = (C0997Ow) c11437iV12.f47149d;
                c12569pP12 = new C12569pP1(c0997Ow2.m5445b(c0997Ow2.f11260b), c0997Ow2.m5445b(c0997Ow2.f11261c), c11437iV12.m30302j() == EnumC8491yH.f60992a);
                break;
            case 1:
                c12569pP12 = C90.m1085f(c11437iV12, Y81.f18284i);
                break;
            case 2:
                c12569pP12 = C90.m1085f(c11437iV12, X81.f17444j);
                break;
            default:
                c12569pP12 = (C12569pP1) c11437iV12.f47148c;
                if (c12569pP12 != null) {
                    C12405oP1 c12405oP12 = c12569pP12.f54800b;
                    C12405oP1 c12405oP13 = c12569pP12.f54799a;
                    C0997Ow c0997Ow3 = (C0997Ow) c11437iV12.f47149d;
                    if (c11437iV12.f47147b) {
                        c12405oP1 = C90.m1087g(c11437iV12, c0997Ow3, c12405oP13);
                        m1087g = c12405oP12;
                        c12405oP12 = c12405oP13;
                        c12405oP13 = c12405oP1;
                    } else {
                        m1087g = C90.m1087g(c11437iV12, c0997Ow3, c12405oP12);
                        c12405oP1 = m1087g;
                    }
                    if (!AbstractC10379bz0.m10859k(c12405oP1, c12405oP12)) {
                        c12569pP12 = C90.m1111x(new C12569pP1(c12405oP13, m1087g, c11437iV12.m30302j() == EnumC8491yH.f60992a || (c11437iV12.m30302j() == EnumC8491yH.f60994c && c12405oP13.f53972b > m1087g.f53972b)), c11437iV12);
                        break;
                    }
                } else {
                    c12569pP12 = C90.m1085f(c11437iV12, Y81.f18284i);
                    break;
                }
                break;
        }
        long m10785g2 = AbstractC10369bv2.m10785g(c12694q82.f55336b.mo237A(c12569pP12.f54799a.f53972b), c12694q82.f55336b.mo237A(c12569pP12.f54800b.f53972b));
        long j5 = j3;
        if (C13512v92.m35087b(m10785g2, j5)) {
            return j5;
        }
        boolean z6 = C13512v92.m35092g(m10785g2) != C13512v92.m35092g(j5) && C13512v92.m35087b(AbstractC10369bv2.m10785g((int) (m10785g2 & j2), (int) (m10785g2 >> 32)), j5);
        boolean z7 = C13512v92.m35088c(m10785g2) && C13512v92.m35088c(j5);
        if (z3 && c8380wd.f59823b.length() > 0 && !z6 && !z7 && (interfaceC13432uj0 = c12694q82.f55345k) != null) {
            interfaceC13432uj0.mo6663a(9);
        }
        c12694q82.f55337c.invoke(m33481e(c8380wd, m10785g2));
        c12694q82.f55357w = new C13512v92(m10785g2);
        if (!z3) {
            c12694q82.m33497t(!C13512v92.m35088c(m10785g2));
        }
        C10768eN0 c10768eN02 = c12694q82.f55338d;
        if (c10768eN02 != null) {
            c10768eN02.f44063q.setValue(Boolean.valueOf(z3));
        }
        C10768eN0 c10768eN03 = c12694q82.f55338d;
        if (c10768eN03 != null) {
            c10768eN03.f44059m.setValue(Boolean.valueOf(!C13512v92.m35088c(m10785g2) && AbstractC10075a61.m9184k0(c12694q82, true)));
        }
        C10768eN0 c10768eN04 = c12694q82.f55338d;
        if (c10768eN04 != null) {
            if (C13512v92.m35088c(m10785g2)) {
                z4 = false;
            } else {
                z4 = false;
                if (AbstractC10075a61.m9184k0(c12694q82, false)) {
                    z5 = true;
                    c10768eN04.f44060n.setValue(Boolean.valueOf(z5));
                }
            }
            z5 = z4;
            c10768eN04.f44060n.setValue(Boolean.valueOf(z5));
        } else {
            z4 = false;
        }
        C10768eN0 c10768eN05 = c12694q82.f55338d;
        if (c10768eN05 != null) {
            c10768eN05.f44061o.setValue(Boolean.valueOf((C13512v92.m35088c(m10785g2) && AbstractC10075a61.m9184k0(c12694q82, true)) ? true : z4));
        }
        return m10785g2;
    }

    /* renamed from: e */
    public static B82 m33481e(C8380wd c8380wd, long j) {
        return new B82(c8380wd, j, (C13512v92) null);
    }

    /* renamed from: d */
    public final C14217zZ1 m33482d(boolean z) {
        InterfaceC1218SG interfaceC1218SG = this.f55343i;
        if (interfaceC1218SG != null) {
            return AbstractC13263th0.m34687G(interfaceC1218SG, null, EnumC1408VG.f16170d, new C11387i82(this, z, null), 1);
        }
        return null;
    }

    /* renamed from: f */
    public final void m33483f() {
        InterfaceC1218SG interfaceC1218SG = this.f55343i;
        if (interfaceC1218SG != null) {
            AbstractC13263th0.m34687G(interfaceC1218SG, null, EnumC1408VG.f16170d, new C11713k82(this, null), 1);
        }
    }

    /* renamed from: g */
    public final void m33484g(C13089sd1 c13089sd1) {
        if (!C13512v92.m35088c(m33491n().f883b)) {
            C10768eN0 c10768eN0 = this.f55338d;
            C10901f92 m29106d = c10768eN0 != null ? c10768eN0.m29106d() : null;
            int m35090e = (c13089sd1 == null || m29106d == null) ? C13512v92.m35090e(m33491n().f883b) : this.f55336b.mo237A(m29106d.m29309b(c13089sd1.f57104a, true));
            B82 m452a = B82.m452a(m33491n(), null, AbstractC10369bv2.m10785g(m35090e, m35090e), 5);
            this.f55337c.invoke(m452a);
            this.f55357w = new C13512v92(m452a.f883b);
        }
        m33494q((c13089sd1 == null || m33491n().f882a.f59823b.length() <= 0) ? EnumC12453oj0.f54236a : EnumC12453oj0.f54238c);
        m33497t(false);
    }

    /* renamed from: h */
    public final void m33485h(boolean z) {
        C10002Za0 c10002Za0;
        C10768eN0 c10768eN0 = this.f55338d;
        if (c10768eN0 != null && !c10768eN0.m29104b() && (c10002Za0 = this.f55346l) != null) {
            C10002Za0.m9008a(c10002Za0);
        }
        this.f55355u = m33491n();
        m33497t(z);
        m33494q(EnumC12453oj0.f54237b);
    }

    /* renamed from: i */
    public final C13089sd1 m33486i() {
        return (C13089sd1) this.f55353s.getValue();
    }

    /* renamed from: j */
    public final boolean m33487j() {
        return ((Boolean) this.f55347m.getValue()).booleanValue();
    }

    /* renamed from: k */
    public final boolean m33488k() {
        return ((Boolean) this.f55348n.getValue()).booleanValue();
    }

    /* renamed from: l */
    public final long m33489l(boolean z) {
        C10901f92 m29106d;
        long j;
        C10768eN0 c10768eN0 = this.f55338d;
        if (c10768eN0 == null || (m29106d = c10768eN0.m29106d()) == null) {
            return 9205357640488583168L;
        }
        C10738e92 c10738e92 = m29106d.f44681a;
        S21 s21 = c10738e92.f43866b;
        C8380wd m33490m = m33490m();
        if (m33490m == null) {
            return 9205357640488583168L;
        }
        if (!AbstractC10379bz0.m10859k(m33490m.f59823b, c10738e92.f43865a.f19049a.f59823b)) {
            return 9205357640488583168L;
        }
        B82 m33491n = m33491n();
        if (z) {
            long j2 = m33491n.f883b;
            int i = C13512v92.f58876c;
            j = j2 >> 32;
        } else {
            long j3 = m33491n.f883b;
            int i2 = C13512v92.f58876c;
            j = j3 & 4294967295L;
        }
        int mo238N = this.f55336b.mo238N((int) j);
        boolean m35092g = C13512v92.m35092g(m33491n().f883b);
        long j4 = c10738e92.f43867c;
        if (s21.m6609d(mo238N) >= s21.f13602f) {
            return 9205357640488583168L;
        }
        boolean z2 = c10738e92.m29010a(((!z || m35092g) && (z || !m35092g)) ? Math.max(mo238N + (-1), 0) : mo238N) == c10738e92.m29017h(mo238N);
        ArrayList arrayList = s21.f13604h;
        s21.m6615l(mo238N);
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(mo238N == ((C8380wd) s21.f13597a.f56938b).f59823b.length() ? Uv2.m7475H(arrayList) : AbstractC12776qh2.m33618L(mo238N, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int m32530d = c12132ml1.m32530d(mo238N);
        Y82 y82 = c6441da.f43445d;
        return (Float.floatToRawIntBits(C10987fk0.m29585q(s21.m6607b(r9), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (j4 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(C10987fk0.m29585q(z2 ? y82.m8461h(m32530d, false) : y82.m8462i(m32530d, false), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (j4 >> 32))) << 32);
    }

    /* renamed from: m */
    public final C8380wd m33490m() {
        C13995y72 c13995y72;
        C10768eN0 c10768eN0 = this.f55338d;
        if (c10768eN0 == null || (c13995y72 = c10768eN0.f44047a) == null) {
            return null;
        }
        return c13995y72.f60920a;
    }

    /* renamed from: n */
    public final B82 m33491n() {
        return (B82) this.f55339e.getValue();
    }

    /* renamed from: o */
    public final void m33492o() {
        C14217zZ1 c14217zZ1;
        C13343u72 c13343u72 = (C13343u72) this.f55359y.f46234a;
        if (c13343u72 == null || (c14217zZ1 = c13343u72.f58210g) == null) {
            return;
        }
        c14217zZ1.mo8854c(null);
        c13343u72.f58210g = null;
    }

    /* renamed from: p */
    public final void m33493p() {
        InterfaceC1218SG interfaceC1218SG = this.f55343i;
        if (interfaceC1218SG != null) {
            AbstractC13263th0.m34687G(interfaceC1218SG, null, EnumC1408VG.f16170d, new C12202n82(this, null), 1);
        }
    }

    /* renamed from: q */
    public final void m33494q(EnumC12453oj0 enumC12453oj0) {
        C10768eN0 c10768eN0 = this.f55338d;
        if (c10768eN0 != null) {
            if (c10768eN0.m29103a() == enumC12453oj0) {
                c10768eN0 = null;
            }
            if (c10768eN0 != null) {
                c10768eN0.f44057k.setValue(enumC12453oj0);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (((java.lang.Boolean) r4.f44063q.getValue()).booleanValue() == false) goto L34;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m33495r() {
        /*
            r7 = this;
            OW1 r0 = p000.AbstractC6490eM.m29041J()
            r1 = 0
            if (r0 == 0) goto Lc
            kotlin.jvm.functions.Function1 r2 = r0.mo5217e()
            goto Ld
        Lc:
            r2 = r1
        Ld:
            OW1 r3 = p000.AbstractC6490eM.m29059c0(r0)
            boolean r4 = r7.m33488k()     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto L74
            eN0 r4 = r7.f55338d     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto L2a
            Ol1 r4 = r4.f44063q     // Catch: java.lang.Throwable -> L72
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L72
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L72
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L72
            if (r4 != 0) goto L2a
            goto L74
        L2a:
            p000.AbstractC6490eM.m29075m0(r0, r3, r2)
            hL1 r0 = r7.f55359y
            java.lang.Object r2 = r0.f46235b
            tc2 r2 = (p000.EnumC13250tc2) r2
            tc2 r3 = p000.EnumC13250tc2.f57855a
            if (r2 == r3) goto L38
            goto L3d
        L38:
            java.lang.String r2 = "ToolbarRequester is not initialized."
            p000.AbstractC13634vw0.m35246c(r2)
        L3d:
            java.lang.Object r0 = r0.f46234a
            u72 r0 = (p000.C13343u72) r0
            if (r0 == 0) goto L71
            boolean r2 = r0.isAttached()
            if (r2 == 0) goto L71
            zZ1 r2 = r0.f58210g
            r3 = 1
            if (r2 == 0) goto L55
            boolean r2 = r2.isActive()
            if (r2 != r3) goto L55
            goto L71
        L55:
            YC r2 = p000.AbstractC12362o72.f53769b
            java.lang.Object r2 = p000.AbstractC10379bz0.m10819B(r0, r2)
            n72 r2 = (p000.InterfaceC12199n72) r2
            if (r2 != 0) goto L60
            goto L71
        L60:
            SG r4 = r0.getCoroutineScope()
            VG r5 = p000.EnumC1408VG.f16170d
            t72 r6 = new t72
            r6.<init>(r0, r2, r1)
            zZ1 r1 = p000.AbstractC13263th0.m34687G(r4, r1, r5, r6, r3)
            r0.f58210g = r1
        L71:
            return
        L72:
            r1 = move-exception
            goto L78
        L74:
            p000.AbstractC6490eM.m29075m0(r0, r3, r2)
            return
        L78:
            p000.AbstractC6490eM.m29075m0(r0, r3, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12694q82.m33495r():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33496s(p000.AbstractC0017AF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof p000.C12531p82
            if (r0 == 0) goto L13
            r0 = r5
            p82 r0 = (p000.C12531p82) r0
            int r1 = r0.f54605i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54605i = r1
            goto L18
        L13:
            p82 r0 = new p82
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f54603g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f54605i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            q82 r0 = r0.f54602f
            p000.AbstractC13426uh0.m34954S(r5)
            goto L5b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r5)
            ay r5 = r4.f55342h
            if (r5 == 0) goto L65
            r0.f54602f = r4
            r0.f54605i = r3
            g8 r5 = (p000.C6608g8) r5
            h8 r5 = r5.f45387a
            android.content.ClipboardManager r5 = r5.f46121a
            android.content.ClipDescription r5 = r5.getPrimaryClipDescription()
            r0 = 0
            if (r5 == 0) goto L52
            java.lang.String r2 = "text/*"
            boolean r5 = r5.hasMimeType(r2)
            if (r5 != r3) goto L52
            goto L53
        L52:
            r3 = r0
        L53:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            if (r5 != r1) goto L5a
            return r1
        L5a:
            r0 = r4
        L5b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            Ol1 r0 = r0.f55358x
            r0.setValue(r5)
        L65:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12694q82.m33496s(AF):java.lang.Object");
    }

    /* renamed from: t */
    public final void m33497t(boolean z) {
        C10768eN0 c10768eN0 = this.f55338d;
        if (c10768eN0 != null) {
            c10768eN0.f44058l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            m33495r();
        } else {
            m33492o();
        }
    }
}

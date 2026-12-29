package p000;

import androidx.compose.p003ui.node.LayoutNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Xk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC9917Xk1 implements InterfaceC10608dO1 {

    /* renamed from: A */
    public long f17941A;

    /* renamed from: B */
    public final PL0 f17942B;

    /* renamed from: C */
    public final V31 f17943C;

    /* renamed from: D */
    public final V31 f17944D;

    /* renamed from: E */
    public final C9433Ol1 f17945E;

    /* renamed from: F */
    public final C9433Ol1 f17946F;

    /* renamed from: G */
    public final C9433Ol1 f17947G;

    /* renamed from: H */
    public final C9433Ol1 f17948H;

    /* renamed from: a */
    public boolean f17949a;

    /* renamed from: b */
    public C9215Kk1 f17950b;

    /* renamed from: c */
    public final C9433Ol1 f17951c;

    /* renamed from: d */
    public final C11569jG0 f17952d;

    /* renamed from: e */
    public int f17953e;

    /* renamed from: f */
    public int f17954f;

    /* renamed from: g */
    public long f17955g;

    /* renamed from: h */
    public long f17956h;

    /* renamed from: i */
    public float f17957i;

    /* renamed from: j */
    public float f17958j;

    /* renamed from: k */
    public final C0354FP f17959k;

    /* renamed from: l */
    public final boolean f17960l;

    /* renamed from: m */
    public int f17961m;

    /* renamed from: n */
    public RL0 f17962n;

    /* renamed from: o */
    public boolean f17963o;

    /* renamed from: p */
    public final C9433Ol1 f17964p;

    /* renamed from: q */
    public InterfaceC2015cR f17965q;

    /* renamed from: r */
    public final C13167t31 f17966r;

    /* renamed from: s */
    public final C9271Ll1 f17967s;

    /* renamed from: t */
    public final C9271Ll1 f17968t;

    /* renamed from: u */
    public final SL0 f17969u;

    /* renamed from: v */
    public final C8675Ak1 f17970v;

    /* renamed from: w */
    public final C13893xZ1 f17971w;

    /* renamed from: x */
    public final C7911pl f17972x;

    /* renamed from: y */
    public final C9433Ol1 f17973y;

    /* renamed from: z */
    public final EK0 f17974z;

    public AbstractC9917Xk1(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            AbstractC13634vw0.m35244a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.f17951c = AbstractC11621je0.m31648I(new C13089sd1(0L));
        C11569jG0 c11569jG0 = new C11569jG0();
        c11569jG0.f49897b = this;
        c11569jG0.f49898c = new C9271Ll1(i);
        c11569jG0.f49899d = new C9217Kl1(f);
        c11569jG0.f49901f = new JL0(i, 30, 100);
        this.f17952d = c11569jG0;
        this.f17953e = i;
        this.f17955g = Long.MAX_VALUE;
        final int i2 = 0;
        this.f17959k = new C0354FP(new Function1(this) { // from class: Qk1

            /* renamed from: b */
            public final /* synthetic */ AbstractC9917Xk1 f12643b;

            {
                this.f12643b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Long] */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C9215Kk1 c9215Kk1;
                switch (i2) {
                    case 0:
                        ?? r14 = (Float) obj;
                        float floatValue = r14.floatValue();
                        AbstractC9917Xk1 abstractC9917Xk1 = this.f12643b;
                        long m36039p = AbstractC14007yB2.m36039p(abstractC9917Xk1);
                        float f2 = abstractC9917Xk1.f17957i + floatValue;
                        long m29578m0 = C10987fk0.m29578m0(f2);
                        abstractC9917Xk1.f17957i = f2 - m29578m0;
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j = m36039p + m29578m0;
                            long m29589s = C10987fk0.m29589s(j, abstractC9917Xk1.f17956h, abstractC9917Xk1.f17955g);
                            boolean z = j != m29589s;
                            long j2 = m29589s - m36039p;
                            float f3 = j2;
                            abstractC9917Xk1.f17958j = f3;
                            long abs = Math.abs(j2);
                            float f4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            if (abs != 0) {
                                abstractC9917Xk1.f17947G.setValue(Boolean.valueOf(f3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                                abstractC9917Xk1.f17948H.setValue(Boolean.valueOf(f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                            }
                            int i3 = (int) j2;
                            int i4 = -i3;
                            C9215Kk1 m4171d = ((C9215Kk1) abstractC9917Xk1.f17964p.getValue()).m4171d(i4);
                            if (m4171d != null && (c9215Kk1 = abstractC9917Xk1.f17950b) != null) {
                                C9215Kk1 m4171d2 = c9215Kk1.m4171d(i4);
                                if (m4171d2 != null) {
                                    abstractC9917Xk1.f17950b = m4171d2;
                                } else {
                                    m4171d = null;
                                }
                            }
                            if (m4171d != null) {
                                abstractC9917Xk1.m8254h(m4171d, abstractC9917Xk1.f17949a, true);
                                abstractC9917Xk1.f17943C.setValue(Ti2.f14964a);
                            } else {
                                C11569jG0 c11569jG02 = abstractC9917Xk1.f17952d;
                                AbstractC9917Xk1 abstractC9917Xk12 = (AbstractC9917Xk1) c11569jG02.f49897b;
                                C9217Kl1 c9217Kl1 = (C9217Kl1) c11569jG02.f49899d;
                                if (abstractC9917Xk12.m8260o() != 0) {
                                    f4 = i3 / abstractC9917Xk12.m8260o();
                                }
                                c9217Kl1.m4182i(c9217Kl1.m4181h() + f4);
                                LayoutNode layoutNode = (LayoutNode) abstractC9917Xk1.f17973y.getValue();
                                if (layoutNode != null) {
                                    layoutNode.m9498l();
                                }
                            }
                            if (z) {
                                r14 = Long.valueOf(j2);
                            }
                            floatValue = r14.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        AbstractC9917Xk1 abstractC9917Xk13 = this.f12643b;
                        QL0 ql0 = (QL0) obj;
                        OW1 m29041J = AbstractC6490eM.m29041J();
                        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
                        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
                        try {
                            ql0.m6005a(abstractC9917Xk13.f17953e);
                            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                            return Ti2.f14964a;
                        } catch (Throwable th) {
                            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                            throw th;
                        }
                }
            }
        });
        this.f17960l = true;
        this.f17961m = -1;
        this.f17964p = new C9433Ol1(AbstractC10025Zk1.f19557c, Y81.f18282g);
        this.f17965q = AbstractC10025Zk1.f19556b;
        this.f17966r = new C13167t31();
        this.f17967s = new C9271Ll1(-1);
        this.f17968t = new C9271Ll1(i);
        U81 u81 = U81.f15242l;
        AbstractC11621je0.m31692u(new KL0(this, 2), u81);
        AbstractC11621je0.m31692u(new KL0(this, 3), u81);
        final int i3 = 1;
        SL0 sl0 = new SL0(new Function1(this) { // from class: Qk1

            /* renamed from: b */
            public final /* synthetic */ AbstractC9917Xk1 f12643b;

            {
                this.f12643b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Long] */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C9215Kk1 c9215Kk1;
                switch (i3) {
                    case 0:
                        ?? r14 = (Float) obj;
                        float floatValue = r14.floatValue();
                        AbstractC9917Xk1 abstractC9917Xk1 = this.f12643b;
                        long m36039p = AbstractC14007yB2.m36039p(abstractC9917Xk1);
                        float f2 = abstractC9917Xk1.f17957i + floatValue;
                        long m29578m0 = C10987fk0.m29578m0(f2);
                        abstractC9917Xk1.f17957i = f2 - m29578m0;
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j = m36039p + m29578m0;
                            long m29589s = C10987fk0.m29589s(j, abstractC9917Xk1.f17956h, abstractC9917Xk1.f17955g);
                            boolean z = j != m29589s;
                            long j2 = m29589s - m36039p;
                            float f3 = j2;
                            abstractC9917Xk1.f17958j = f3;
                            long abs = Math.abs(j2);
                            float f4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            if (abs != 0) {
                                abstractC9917Xk1.f17947G.setValue(Boolean.valueOf(f3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                                abstractC9917Xk1.f17948H.setValue(Boolean.valueOf(f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                            }
                            int i32 = (int) j2;
                            int i4 = -i32;
                            C9215Kk1 m4171d = ((C9215Kk1) abstractC9917Xk1.f17964p.getValue()).m4171d(i4);
                            if (m4171d != null && (c9215Kk1 = abstractC9917Xk1.f17950b) != null) {
                                C9215Kk1 m4171d2 = c9215Kk1.m4171d(i4);
                                if (m4171d2 != null) {
                                    abstractC9917Xk1.f17950b = m4171d2;
                                } else {
                                    m4171d = null;
                                }
                            }
                            if (m4171d != null) {
                                abstractC9917Xk1.m8254h(m4171d, abstractC9917Xk1.f17949a, true);
                                abstractC9917Xk1.f17943C.setValue(Ti2.f14964a);
                            } else {
                                C11569jG0 c11569jG02 = abstractC9917Xk1.f17952d;
                                AbstractC9917Xk1 abstractC9917Xk12 = (AbstractC9917Xk1) c11569jG02.f49897b;
                                C9217Kl1 c9217Kl1 = (C9217Kl1) c11569jG02.f49899d;
                                if (abstractC9917Xk12.m8260o() != 0) {
                                    f4 = i32 / abstractC9917Xk12.m8260o();
                                }
                                c9217Kl1.m4182i(c9217Kl1.m4181h() + f4);
                                LayoutNode layoutNode = (LayoutNode) abstractC9917Xk1.f17973y.getValue();
                                if (layoutNode != null) {
                                    layoutNode.m9498l();
                                }
                            }
                            if (z) {
                                r14 = Long.valueOf(j2);
                            }
                            floatValue = r14.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        AbstractC9917Xk1 abstractC9917Xk13 = this.f12643b;
                        QL0 ql0 = (QL0) obj;
                        OW1 m29041J = AbstractC6490eM.m29041J();
                        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
                        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
                        try {
                            ql0.m6005a(abstractC9917Xk13.f17953e);
                            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                            return Ti2.f14964a;
                        } catch (Throwable th) {
                            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                            throw th;
                        }
                }
            }
        });
        this.f17969u = sl0;
        this.f17970v = new C8675Ak1(new C9701Tk1(0), sl0, new KL0(this, 4));
        this.f17971w = new C13893xZ1(20);
        this.f17972x = new C7911pl();
        this.f17973y = AbstractC11621je0.m31648I(null);
        this.f17974z = new EK0(this, 2);
        this.f17941A = AbstractC8158tE.m34612b(0, 0, 15);
        this.f17942B = new PL0();
        this.f17943C = AbstractC11621je0.m31688p();
        this.f17944D = AbstractC11621je0.m31688p();
        Boolean bool = Boolean.FALSE;
        this.f17945E = AbstractC11621je0.m31648I(bool);
        this.f17946F = AbstractC11621je0.m31648I(bool);
        this.f17947G = AbstractC11621je0.m31648I(bool);
        this.f17948H = AbstractC11621je0.m31648I(bool);
    }

    /* renamed from: g */
    public static /* synthetic */ Object m8249g(AbstractC9917Xk1 abstractC9917Xk1, int i, C11952lf2 c11952lf2, AbstractC0017AF abstractC0017AF, int i2) {
        InterfaceC6771id interfaceC6771id = c11952lf2;
        if ((i2 & 4) != 0) {
            interfaceC6771id = AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7, null);
        }
        return abstractC9917Xk1.m8253f(i, interfaceC6771id, abstractC0017AF);
    }

    /* renamed from: j */
    public static int m8250j(boolean z, C9215Kk1 c9215Kk1) {
        List list = c9215Kk1.f8158a;
        int i = c9215Kk1.f8165h;
        if (!z) {
            return (((C12747qX0) AbstractC8207tz.m34795Q0(list)).f55634a - i) - 1;
        }
        int i2 = i + 1;
        if (i2 < 0) {
            return Integer.MAX_VALUE;
        }
        return ((C12747qX0) AbstractC8207tz.m34804Z0(list)).f55634a + i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r8.mo2272b(r6, r7, r0) != r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r5.m8255i(r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m8251s(p000.AbstractC9917Xk1 r5, p000.Z31 r6, kotlin.jvm.functions.Function2 r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.C9809Vk1
            if (r0 == 0) goto L13
            r0 = r8
            Vk1 r0 = (p000.C9809Vk1) r0
            int r1 = r0.f16464k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16464k = r1
            goto L18
        L13:
            Vk1 r0 = new Vk1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f16462i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f16464k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Xk1 r5 = r0.f16459f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L7f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            P32 r5 = r0.f16461h
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            Z31 r6 = r0.f16460g
            Xk1 r5 = r0.f16459f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L56
        L41:
            p000.AbstractC13426uh0.m34954S(r8)
            r0.f16459f = r5
            r0.f16460g = r6
            r8 = r7
            P32 r8 = (p000.P32) r8
            r0.f16461h = r8
            r0.f16464k = r4
            java.lang.Object r8 = r5.m8255i(r0)
            if (r8 != r1) goto L56
            goto L7e
        L56:
            FP r8 = r5.f17959k
            boolean r8 = r8.mo2271a()
            if (r8 != 0) goto L6d
            jG0 r8 = r5.f17952d
            java.lang.Object r8 = r8.f49898c
            Ll1 r8 = (p000.C9271Ll1) r8
            int r8 = r8.m4510h()
            Ll1 r2 = r5.f17968t
            r2.m4511i(r8)
        L6d:
            FP r8 = r5.f17959k
            r0.f16459f = r5
            r2 = 0
            r0.f16460g = r2
            r0.f16461h = r2
            r0.f16464k = r3
            java.lang.Object r6 = r8.mo2272b(r6, r7, r0)
            if (r6 != r1) goto L7f
        L7e:
            return r1
        L7f:
            r6 = -1
            Ll1 r5 = r5.f17967s
            r5.m4511i(r6)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9917Xk1.m8251s(Xk1, Z31, kotlin.jvm.functions.Function2, AF):java.lang.Object");
    }

    /* renamed from: t */
    public static Object m8252t(AbstractC9917Xk1 abstractC9917Xk1, int i, AbstractC0017AF abstractC0017AF) {
        abstractC9917Xk1.getClass();
        Object mo2272b = abstractC9917Xk1.mo2272b(Z31.f18970a, new C9863Wk1(abstractC9917Xk1, i, null), abstractC0017AF);
        return mo2272b == EnumC1281TG.f14601a ? mo2272b : Ti2.f14964a;
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: a */
    public final boolean mo2271a() {
        return this.f17959k.mo2271a();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: b */
    public final Object mo2272b(Z31 z31, Function2 function2, AbstractC0017AF abstractC0017AF) {
        return m8251s(this, z31, function2, abstractC0017AF);
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: c */
    public final boolean mo3054c() {
        return ((Boolean) this.f17946F.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: d */
    public final boolean mo3055d() {
        return ((Boolean) this.f17945E.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: e */
    public final float mo2273e(float f) {
        return this.f17959k.mo2273e(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8253f(int r13, p000.InterfaceC6771id r14, p000.AbstractC0017AF r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof p000.C9593Rk1
            if (r0 == 0) goto L13
            r0 = r15
            Rk1 r0 = (p000.C9593Rk1) r0
            int r1 = r0.f13319j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13319j = r1
            goto L18
        L13:
            Rk1 r0 = new Rk1
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.f13317h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f13319j
            r3 = 0
            Ti2 r4 = p000.Ti2.f14964a
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3e
            if (r2 == r6) goto L35
            if (r2 != r5) goto L2d
            p000.AbstractC13426uh0.m34954S(r15)
            return r4
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            int r13 = r0.f13315f
            id r14 = r0.f13316g
            p000.AbstractC13426uh0.m34954S(r15)
        L3c:
            r10 = r14
            goto L70
        L3e:
            p000.AbstractC13426uh0.m34954S(r15)
            jG0 r15 = r12.f17952d
            java.lang.Object r2 = r15.f49898c
            Ll1 r2 = (p000.C9271Ll1) r2
            int r2 = r2.m4510h()
            if (r13 != r2) goto L5b
            java.lang.Object r15 = r15.f49899d
            Kl1 r15 = (p000.C9217Kl1) r15
            float r15 = r15.m4181h()
            int r15 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r15 != 0) goto L5b
        L59:
            r7 = r12
            goto Lb4
        L5b:
            int r15 = r12.mo8258m()
            if (r15 != 0) goto L62
            goto L59
        L62:
            r0.f13316g = r14
            r0.f13315f = r13
            r0.f13319j = r6
            java.lang.Object r15 = r12.m8255i(r0)
            if (r15 != r1) goto L3c
            r7 = r12
            goto Lb3
        L70:
            double r14 = (double) r3
            r6 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r2 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r2 > 0) goto L7e
            r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 > 0) goto L7e
            goto L94
        L7e:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "pageOffsetFraction "
            r14.<init>(r15)
            r14.append(r3)
            java.lang.String r15 = " is not within the range -0.5 to 0.5"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            p000.AbstractC13634vw0.m35244a(r14)
        L94:
            int r8 = r12.m8256k(r13)
            int r13 = r12.m8260o()
            float r13 = (float) r13
            float r9 = r3 * r13
            Sk1 r6 = new Sk1
            r11 = 0
            r7 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            r13 = 0
            r0.f13316g = r13
            r0.f13319j = r5
            Z31 r13 = p000.Z31.f18970a
            java.lang.Object r13 = r12.mo2272b(r13, r6, r0)
            if (r13 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9917Xk1.m8253f(int, id, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012e A[Catch: all -> 0x0170, TRY_LEAVE, TryCatch #0 {all -> 0x0170, blocks: (B:28:0x00c2, B:42:0x00d1, B:45:0x00da, B:48:0x00e7, B:50:0x00f3, B:55:0x012e, B:57:0x0123, B:61:0x010b), top: B:27:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8254h(p000.C9215Kk1 r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9917Xk1.m8254h(Kk1, boolean, boolean):void");
    }

    /* renamed from: i */
    public final Object m8255i(AbstractC0017AF abstractC0017AF) {
        Object m33400d;
        return (this.f17964p.getValue() == AbstractC10025Zk1.f19557c && (m33400d = this.f17972x.m33400d(abstractC0017AF)) == EnumC1281TG.f14601a) ? m33400d : Ti2.f14964a;
    }

    /* renamed from: k */
    public final int m8256k(int i) {
        if (mo8258m() > 0) {
            return C10987fk0.m29587r(i, 0, mo8258m() - 1);
        }
        return 0;
    }

    /* renamed from: l */
    public final C9215Kk1 m8257l() {
        return (C9215Kk1) this.f17964p.getValue();
    }

    /* renamed from: m */
    public abstract int mo8258m();

    /* renamed from: n */
    public final int m8259n() {
        return ((C9215Kk1) this.f17964p.getValue()).f8159b;
    }

    /* renamed from: o */
    public final int m8260o() {
        return ((C9215Kk1) this.f17964p.getValue()).f8160c + m8259n();
    }

    /* renamed from: p */
    public final long m8261p() {
        return ((C13089sd1) this.f17951c.getValue()).f57104a;
    }

    /* renamed from: q */
    public final boolean m8262q() {
        return ((int) Float.intBitsToFloat((int) (m8261p() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (m8261p() & 4294967295L))) == 0;
    }

    /* renamed from: r */
    public final void m8263r(float f, C9215Kk1 c9215Kk1) {
        RL0 rl0;
        RL0 rl02;
        RL0 rl03;
        List list = c9215Kk1.f8158a;
        if (this.f17960l && !list.isEmpty()) {
            boolean z = f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            int m8250j = m8250j(z, c9215Kk1);
            if (m8250j < 0 || m8250j >= mo8258m()) {
                return;
            }
            if (m8250j != this.f17961m) {
                if (this.f17963o != z && (rl03 = this.f17962n) != null) {
                    rl03.cancel();
                }
                this.f17963o = z;
                this.f17961m = m8250j;
                this.f17962n = this.f17969u.m6678a(m8250j, this.f17941A, true, null);
            }
            if (z) {
                if ((((C12747qX0) AbstractC8207tz.m34804Z0(list)).f55643j + (c9215Kk1.f8159b + c9215Kk1.f8160c)) - c9215Kk1.f8164g >= f || (rl02 = this.f17962n) == null) {
                    return;
                }
                rl02.mo6343a();
                return;
            }
            if (c9215Kk1.f8163f - ((C12747qX0) AbstractC8207tz.m34795Q0(list)).f55643j >= (-f) || (rl0 = this.f17962n) == null) {
                return;
            }
            rl0.mo6343a();
        }
    }

    /* renamed from: u */
    public final void m8264u(int i, float f, boolean z) {
        C11569jG0 c11569jG0 = this.f17952d;
        C9271Ll1 c9271Ll1 = (C9271Ll1) c11569jG0.f49898c;
        C9217Kl1 c9217Kl1 = (C9217Kl1) c11569jG0.f49899d;
        if (c9271Ll1.m4510h() != i || c9217Kl1.m4181h() != f) {
            this.f17970v.m295b();
        }
        ((C9271Ll1) c11569jG0.f49898c).m4511i(i);
        ((JL0) c11569jG0.f49901f).m3787b(i);
        c9217Kl1.m4182i(f);
        c11569jG0.f49900e = null;
        if (!z) {
            this.f17944D.setValue(Ti2.f14964a);
            return;
        }
        LayoutNode layoutNode = (LayoutNode) this.f17973y.getValue();
        if (layoutNode != null) {
            layoutNode.m9498l();
        }
    }
}

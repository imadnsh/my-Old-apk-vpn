package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: nW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7743nW extends AbstractC0766LQ implements InterfaceC9927Xp1, InterfaceC10204av0, InterfaceC0882NC {

    /* renamed from: c */
    public EnumC8937Fg1 f53251c;

    /* renamed from: d */
    public Function1 f53252d;

    /* renamed from: e */
    public boolean f53253e;

    /* renamed from: f */
    public InterfaceC13004s31 f53254f;

    /* renamed from: g */
    public C7496jr f53255g;

    /* renamed from: h */
    public C7895pW f53256h;

    /* renamed from: i */
    public boolean f53257i;

    /* renamed from: j */
    public boolean f53258j;

    /* renamed from: k */
    public C1100QV f53259k;

    /* renamed from: l */
    public C1296TV f53260l;

    /* renamed from: m */
    public C1233SV f53261m;

    /* renamed from: n */
    public C1168RV f53262n;

    /* renamed from: o */
    public AbstractC13426uh0 f53263o;

    /* renamed from: p */
    public CY1 f53264p;

    /* renamed from: r */
    public C8069rw f53266r;

    /* renamed from: s */
    public C9990Yu0 f53267s;

    /* renamed from: q */
    public long f53265q = 9205357640488583168L;

    /* renamed from: t */
    public long f53268t = 0;

    public AbstractC7743nW(Function1 function1, boolean z, InterfaceC13004s31 interfaceC13004s31, EnumC8937Fg1 enumC8937Fg1) {
        this.f53251c = enumC8937Fg1;
        this.f53252d = function1;
        this.f53253e = z;
        this.f53254f = interfaceC13004s31;
    }

    /* renamed from: B0 */
    public static void m32726B0(AbstractC7743nW abstractC7743nW, C9765Up1 c9765Up1, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        C1233SV c1233sv = abstractC7743nW.f53261m;
        if (c1233sv == null) {
            c1233sv = new C1233SV();
            c1233sv.f13929f = null;
            c1233sv.f13930g = Long.MAX_VALUE;
            c1233sv.f13931h = false;
            abstractC7743nW.f53261m = c1233sv;
        }
        c1233sv.f13929f = c9765Up1;
        c1233sv.f13930g = j;
        C8069rw c8069rw = abstractC7743nW.f53266r;
        if (c8069rw == null) {
            abstractC7743nW.f53266r = new C8069rw(abstractC7743nW.f53251c);
        } else {
            c8069rw.f56560c = abstractC7743nW.f53251c;
            c8069rw.f56559b = j2;
        }
        c1233sv.f13931h = false;
        abstractC7743nW.f53263o = c1233sv;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m32727u0(p000.AbstractC7743nW r5, p000.AbstractC0017AF r6) {
        /*
            boolean r0 = r6 instanceof p000.C6764iW
            if (r0 == 0) goto L13
            r0 = r6
            iW r0 = (p000.C6764iW) r0
            int r1 = r0.f47152h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47152h = r1
            goto L18
        L13:
            iW r0 = new iW
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f47150f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f47152h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r6)
            goto L4a
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r6)
            pW r6 = r5.f53256h
            if (r6 == 0) goto L4d
            s31 r2 = r5.f53254f
            if (r2 == 0) goto L4a
            oW r4 = new oW
            r4.<init>(r6)
            r0.f47152h = r3
            t31 r2 = (p000.C13167t31) r2
            java.lang.Object r6 = r2.m34549a(r4, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r6 = 0
            r5.f53256h = r6
        L4d:
            XV r6 = new XV
            r0 = 0
            r2 = 0
            r6.<init>(r0, r2)
            r5.mo11031E0(r6)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7743nW.m32727u0(nW, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        if (((p000.C13167t31) r2).m34549a(r5, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m32728v0(p000.AbstractC7743nW r6, p000.C1492WV r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.C7475jW
            if (r0 == 0) goto L13
            r0 = r8
            jW r0 = (p000.C7475jW) r0
            int r1 = r0.f50041j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50041j = r1
            goto L18
        L13:
            jW r0 = new jW
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f50039h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f50041j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            pW r7 = r0.f50038g
            WV r0 = r0.f50037f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L73
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            WV r7 = r0.f50037f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L59
        L3c:
            p000.AbstractC13426uh0.m34954S(r8)
            pW r8 = r6.f53256h
            if (r8 == 0) goto L59
            s31 r2 = r6.f53254f
            if (r2 == 0) goto L59
            oW r5 = new oW
            r5.<init>(r8)
            r0.f50037f = r7
            r0.f50041j = r4
            t31 r2 = (p000.C13167t31) r2
            java.lang.Object r8 = r2.m34549a(r5, r0)
            if (r8 != r1) goto L59
            goto L70
        L59:
            pW r8 = new pW
            r8.<init>()
            s31 r2 = r6.f53254f
            if (r2 == 0) goto L75
            r0.f50037f = r7
            r0.f50038g = r8
            r0.f50041j = r3
            t31 r2 = (p000.C13167t31) r2
            java.lang.Object r0 = r2.m34549a(r8, r0)
            if (r0 != r1) goto L71
        L70:
            return r1
        L71:
            r0 = r7
            r7 = r8
        L73:
            r8 = r7
            r7 = r0
        L75:
            r6.f53256h = r8
            long r7 = r7.f16989a
            r6.mo11030D0(r7)
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7743nW.m32728v0(nW, WV, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m32729w0(p000.AbstractC7743nW r5, p000.C1557XV r6, p000.AbstractC0017AF r7) {
        /*
            boolean r0 = r7 instanceof p000.C7540kW
            if (r0 == 0) goto L13
            r0 = r7
            kW r0 = (p000.C7540kW) r0
            int r1 = r0.f50884i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50884i = r1
            goto L18
        L13:
            kW r0 = new kW
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f50882g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f50884i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            XV r6 = r0.f50881f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4e
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            pW r7 = r5.f53256h
            if (r7 == 0) goto L51
            s31 r2 = r5.f53254f
            if (r2 == 0) goto L4e
            qW r4 = new qW
            r4.<init>(r7)
            r0.f50881f = r6
            r0.f50884i = r3
            t31 r2 = (p000.C13167t31) r2
            java.lang.Object r7 = r2.m34549a(r4, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r7 = 0
            r5.f53256h = r7
        L51:
            r5.mo11031E0(r6)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7743nW.m32729w0(nW, XV, AF):java.lang.Object");
    }

    /* renamed from: A0 */
    public final void m32730A0(C9765Up1 c9765Up1, long j, C8069rw c8069rw) {
        C1168RV c1168rv = this.f53262n;
        if (c1168rv == null) {
            c1168rv = new C1168RV();
            c1168rv.f13157f = null;
            c1168rv.f13158g = Long.MAX_VALUE;
            this.f53262n = c1168rv;
        }
        c1168rv.f13157f = c9765Up1;
        c1168rv.f13158g = j;
        c8069rw.f56559b = 0L;
        this.f53263o = c1168rv;
    }

    /* renamed from: C0 */
    public final void m32731C0(AbstractC1622YV abstractC1622YV) {
        if ((abstractC1622YV instanceof C1492WV) && !this.f53257i) {
            this.f53257i = true;
            m32736K0();
        }
        m32732F0().mo30060l(abstractC1622YV);
    }

    /* renamed from: D0 */
    public abstract void mo11030D0(long j);

    /* renamed from: E0 */
    public abstract void mo11031E0(C1557XV c1557xv);

    /* renamed from: F0 */
    public final InterfaceC8203tv m32732F0() {
        C7496jr c7496jr = this.f53255g;
        if (c7496jr != null) {
            return c7496jr;
        }
        throw new IllegalArgumentException("Events channel not initialized.");
    }

    /* renamed from: G0 */
    public final CY1 m32733G0() {
        CY1 cy1 = this.f53264p;
        if (cy1 != null) {
            return cy1;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    /* renamed from: H0 */
    public final void m32734H0(C9765Up1 c9765Up1, long j) {
        long mo8549O = IK1.m3493r0(getNode()).mo8549O(0L);
        if (!C13089sd1.m34277b(this.f53265q, 9205357640488583168L) && !C13089sd1.m34277b(mo8549O, this.f53265q)) {
            this.f53268t = C13089sd1.m34282g(this.f53268t, C13089sd1.m34281f(mo8549O, this.f53265q));
        }
        this.f53265q = mo8549O;
        H02.m2934f(m32733G0(), c9765Up1, this.f53268t);
        m32732F0().mo30060l(new C1423VV(j, false));
    }

    /* renamed from: I0 */
    public final void m32735I0(C9765Up1 c9765Up1, C9765Up1 c9765Up12, long j) {
        if (this.f53264p == null) {
            this.f53264p = new CY1();
        }
        H02.m2934f(m32733G0(), c9765Up1, 0L);
        long m34281f = C13089sd1.m34281f(c9765Up12.f15746c, j);
        this.f53268t = 0L;
        if (((Boolean) this.f53252d.invoke(new C10680dq1(c9765Up1.f15752i))).booleanValue()) {
            if (!this.f53257i) {
                if (this.f53255g == null) {
                    this.f53255g = AbstractC13426uh0.m34960a(Integer.MAX_VALUE, 6, null);
                }
                m32736K0();
            }
            this.f53265q = IK1.m3493r0(this).mo8549O(0L);
            m32732F0().mo30060l(new C1492WV(m34281f));
        }
    }

    /* renamed from: J0 */
    public abstract boolean mo11032J0();

    /* renamed from: K0 */
    public final void m32736K0() {
        this.f53257i = true;
        if (this.f53255g == null) {
            this.f53255g = AbstractC13426uh0.m34960a(Integer.MAX_VALUE, 6, null);
        }
        AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C7680mW(this, null), 3);
    }

    /* renamed from: L0 */
    public final void m32737L0(Function1 function1, boolean z, InterfaceC13004s31 interfaceC13004s31, EnumC8937Fg1 enumC8937Fg1, boolean z2) {
        this.f53252d = function1;
        boolean z3 = true;
        if (this.f53253e != z) {
            this.f53253e = z;
            if (!z) {
                m32738x0();
                this.f53267s = null;
            }
            z2 = true;
        }
        if (!AbstractC10379bz0.m10859k(this.f53254f, interfaceC13004s31)) {
            m32738x0();
            this.f53254f = interfaceC13004s31;
        }
        if (this.f53251c != enumC8937Fg1) {
            this.f53251c = enumC8937Fg1;
        } else {
            z3 = z2;
        }
        if (z3) {
            boolean z4 = this.f53258j;
            C1360UV c1360uv = C1360UV.f15464a;
            if (z4) {
                m32739z0();
                if (this.f53257i) {
                    m32732F0().mo30060l(c1360uv);
                }
                this.f53264p = null;
            }
            C9990Yu0 c9990Yu0 = this.f53267s;
            if (c9990Yu0 != null) {
                c9990Yu0.m8722a();
                AbstractC7743nW abstractC7743nW = c9990Yu0.f18897a;
                if (abstractC7743nW.f53257i) {
                    abstractC7743nW.m32731C0(c1360uv);
                }
                c9990Yu0.f18903g = null;
                C10044Zu0 c10044Zu0 = c9990Yu0.f18907k;
                c10044Zu0.f19681a = 0;
                c10044Zu0.f19682b.clear();
            }
        }
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: V */
    public final void mo4502V() {
        if (this.f53258j) {
            m32739z0();
            if (this.f53257i) {
                m32732F0().mo30060l(C1360UV.f15464a);
            }
            this.f53264p = null;
        }
        this.f53258j = false;
    }

    @Override // p000.InterfaceC10204av0
    /* renamed from: g0 */
    public final void mo10483g0() {
        C9990Yu0 c9990Yu0 = this.f53267s;
        if (c9990Yu0 != null) {
            c9990Yu0.m8722a();
            AbstractC7743nW abstractC7743nW = c9990Yu0.f18897a;
            if (abstractC7743nW.f53257i) {
                abstractC7743nW.m32731C0(C1360UV.f15464a);
            }
            c9990Yu0.f18903g = null;
            C10044Zu0 c10044Zu0 = c9990Yu0.f18907k;
            c10044Zu0.f19681a = 0;
            c10044Zu0.f19682b.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29, types: [java.lang.Object] */
    @Override // p000.InterfaceC10204av0
    /* renamed from: k */
    public final void mo10484k(C0473H9 c0473h9, EnumC9387Np1 enumC9387Np1) {
        Object obj;
        Object obj2;
        float f;
        Object obj3;
        C9612Ru0 c9612Ru0;
        float intBitsToFloat;
        C8069rw c8069rw;
        C9612Ru0 c9612Ru02;
        C9612Ru0 c9612Ru03;
        int i = c0473h9.f5503b;
        ArrayList arrayList = (ArrayList) c0473h9.f5504c;
        if (this.f53253e) {
            if (this.f53267s == null) {
                this.f53267s = new C9990Yu0(this);
            }
            C9990Yu0 c9990Yu0 = this.f53267s;
            if (c9990Yu0 != null) {
                AbstractC7743nW abstractC7743nW = c9990Yu0.f18897a;
                if (c9990Yu0.f18902f == null) {
                    C9720Tu0 c9720Tu0 = c9990Yu0.f18898b;
                    if (c9720Tu0 == null) {
                        EnumC9666Su0 enumC9666Su0 = EnumC9666Su0.f14223c;
                        c9720Tu0 = new C9720Tu0();
                        c9720Tu0.f15075k = enumC9666Su0;
                        c9720Tu0.f15076l = false;
                        c9990Yu0.f18898b = c9720Tu0;
                    }
                    c9990Yu0.f18902f = c9720Tu0;
                }
                AbstractC10216az0 abstractC10216az0 = c9990Yu0.f18902f;
                if (abstractC10216az0 == null) {
                    throw new IllegalArgumentException("currentDragState should not be null");
                }
                boolean z = true;
                if (abstractC10216az0 instanceof C9720Tu0) {
                    C9720Tu0 c9720Tu02 = (C9720Tu0) abstractC10216az0;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        C9612Ru0 c9612Ru04 = (C9612Ru0) arrayList.get(i2);
                        if (c9612Ru04.f13449h || !c9612Ru04.f13445d) {
                            return;
                        }
                    }
                    C9612Ru0 c9612Ru05 = (C9612Ru0) AbstractC8207tz.m34795Q0(arrayList);
                    EnumC9666Su0 enumC9666Su02 = AbstractC9936Xu0.f18101a[c9720Tu02.f15075k.ordinal()] == 1 ? !abstractC7743nW.mo11032J0() ? EnumC9666Su0.f14221a : EnumC9666Su0.f14222b : c9720Tu02.f15075k;
                    c9720Tu02.f15075k = enumC9666Su02;
                    if (enumC9387Np1 == EnumC9387Np1.f10455a && enumC9666Su02 == EnumC9666Su0.f14222b) {
                        c9612Ru05.f13450i = true;
                        c9720Tu02.f15076l = true;
                    }
                    if (enumC9387Np1 == EnumC9387Np1.f10456b) {
                        if (enumC9666Su02 == EnumC9666Su0.f14221a) {
                            C9990Yu0.m8721c(c9990Yu0, c9612Ru05, c9612Ru05.f13442a, 0L, 12);
                            return;
                        }
                        if (c9720Tu02.f15076l) {
                            c9990Yu0.m8726f(c9612Ru05, c9612Ru05, new C9558Qu0(i), 0L);
                            c9990Yu0.m8725e(c9612Ru05, new C9558Qu0(i), 0L);
                            long j = c9612Ru05.f13442a;
                            C9882Wu0 c9882Wu0 = c9990Yu0.f18899c;
                            if (c9882Wu0 == null) {
                                c9882Wu0 = new C9882Wu0();
                                c9882Wu0.f17271k = Long.MAX_VALUE;
                                c9990Yu0.f18899c = c9882Wu0;
                            }
                            c9882Wu0.f17271k = j;
                            c9990Yu0.f18902f = c9882Wu0;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!(abstractC10216az0 instanceof C9828Vu0)) {
                    if (abstractC10216az0 instanceof C9774Uu0) {
                        C9774Uu0 c9774Uu0 = (C9774Uu0) abstractC10216az0;
                        if (enumC9387Np1 != EnumC9387Np1.f10457c) {
                            return;
                        }
                        int size2 = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size2) {
                                break;
                            }
                            if (((C9612Ru0) arrayList.get(i3)).f13450i) {
                                z = false;
                                break;
                            }
                            i3++;
                        }
                        int size3 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size3) {
                                break;
                            }
                            if (!((C9612Ru0) arrayList.get(i4)).f13445d) {
                                i4++;
                            } else if (!arrayList.isEmpty()) {
                                if (z) {
                                    long m10835R = AbstractC10379bz0.m10835R((C9612Ru0) AbstractC8207tz.m34795Q0(arrayList), abstractC7743nW.f53251c, new C9558Qu0(i));
                                    C9612Ru0 c9612Ru06 = c9774Uu0.f15852k;
                                    AbstractC10379bz0.m10862n(c9612Ru06);
                                    long m34281f = C13089sd1.m34281f(m10835R, AbstractC10379bz0.m10835R(c9612Ru06, abstractC7743nW.f53251c, new C9558Qu0(i)));
                                    C9612Ru0 c9612Ru07 = c9774Uu0.f15852k;
                                    if (c9612Ru07 == null) {
                                        throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                                    }
                                    C9990Yu0.m8721c(c9990Yu0, c9612Ru07, c9774Uu0.f15853l, m34281f, 8);
                                    return;
                                }
                                return;
                            }
                        }
                        c9990Yu0.m8722a();
                        return;
                    }
                    if (!(abstractC10216az0 instanceof C9882Wu0)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C9882Wu0 c9882Wu02 = (C9882Wu0) abstractC10216az0;
                    if (enumC9387Np1 != EnumC9387Np1.f10456b) {
                        return;
                    }
                    long j2 = c9882Wu02.f17271k;
                    int size4 = arrayList.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size4) {
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i5);
                        if (Y51.m8438w(((C9612Ru0) obj).f13442a, j2)) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    C9612Ru0 c9612Ru08 = (C9612Ru0) obj;
                    if (c9612Ru08 == null) {
                        return;
                    }
                    boolean m10855g = AbstractC10379bz0.m10855g(c9612Ru08);
                    C1360UV c1360uv = C1360UV.f15464a;
                    if (!m10855g) {
                        if (c9612Ru08.f13450i) {
                            abstractC7743nW.m32731C0(c1360uv);
                            return;
                        }
                        EnumC8937Fg1 enumC8937Fg1 = abstractC7743nW.f53251c;
                        C9558Qu0 c9558Qu0 = new C9558Qu0(i);
                        if (C13089sd1.m34278c(C13089sd1.m34281f(AbstractC10379bz0.m10835R(c9612Ru08, enumC8937Fg1, c9558Qu0), AbstractC10379bz0.m10836S(c9612Ru08, enumC8937Fg1, c9558Qu0))) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            return;
                        }
                        EnumC8937Fg1 enumC8937Fg12 = abstractC7743nW.f53251c;
                        C9558Qu0 c9558Qu02 = new C9558Qu0(i);
                        c9990Yu0.m8725e(c9612Ru08, new C9558Qu0(i), c9612Ru08.f13450i ? 0L : C13089sd1.m34281f(AbstractC10379bz0.m10835R(c9612Ru08, enumC8937Fg12, c9558Qu02), AbstractC10379bz0.m10836S(c9612Ru08, enumC8937Fg12, c9558Qu02)));
                        c9612Ru08.f13450i = true;
                        return;
                    }
                    int size5 = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size5) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList.get(i6);
                        if (((C9612Ru0) obj2).f13445d) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    C9612Ru0 c9612Ru09 = (C9612Ru0) obj2;
                    if (c9612Ru09 != null) {
                        c9882Wu02.f17271k = c9612Ru09.f13442a;
                        return;
                    }
                    if (c9612Ru08.f13450i || !AbstractC10379bz0.m10855g(c9612Ru08)) {
                        abstractC7743nW.m32731C0(c1360uv);
                    } else {
                        AbstractC10379bz0.m10852e(c9990Yu0.m8724d(), c9612Ru08, abstractC7743nW.f53251c, new C9558Qu0(i), c9990Yu0.f18906j, c9990Yu0.f18908l);
                        float mo854e = ((Bn2) AbstractC10379bz0.m10819B(abstractC7743nW, AbstractC1277TC.f14562s)).mo854e();
                        long m1248l = c9990Yu0.m8724d().m1248l(IK1.m3462J(mo854e, mo854e));
                        C8170tQ c8170tQ = (C8170tQ) c9990Yu0.m8724d().f2029a;
                        C13769wm2 c13769wm2 = (C13769wm2) c8170tQ.f57688b;
                        AbstractC7626li.m32298q0(0, r7.length, null, c13769wm2.f59959d);
                        c13769wm2.f59960e = 0;
                        C13769wm2 c13769wm22 = (C13769wm2) c8170tQ.f57689c;
                        AbstractC7626li.m32298q0(0, r10.length, null, c13769wm22.f59959d);
                        c13769wm22.f59960e = 0;
                        c8170tQ.f57687a = 0L;
                        abstractC7743nW.m32731C0(new C1557XV(AbstractC8307vW.m35142a(m1248l), true));
                    }
                    c9990Yu0.m8722a();
                    return;
                }
                C9828Vu0 c9828Vu0 = (C9828Vu0) abstractC10216az0;
                if (enumC9387Np1 == EnumC9387Np1.f10455a) {
                    return;
                }
                int size6 = arrayList.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        obj3 = null;
                        break;
                    } else {
                        obj3 = arrayList.get(i7);
                        f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (Y51.m8438w(((C9612Ru0) obj3).f13442a, c9828Vu0.f16567l)) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
                C9612Ru0 c9612Ru010 = (C9612Ru0) obj3;
                if (c9612Ru010 == null) {
                    int size7 = arrayList.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size7) {
                            c9612Ru03 = 0;
                            break;
                        }
                        c9612Ru03 = arrayList.get(i8);
                        if (((C9612Ru0) c9612Ru03).f13445d) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    c9612Ru010 = c9612Ru03;
                    if (c9612Ru010 == null) {
                        c9990Yu0.m8722a();
                        return;
                    }
                    c9828Vu0.f16567l = c9612Ru010.f13442a;
                }
                C9612Ru0 c9612Ru011 = c9612Ru010;
                if (enumC9387Np1 == EnumC9387Np1.f10456b) {
                    if (c9612Ru011.f13450i) {
                        c9612Ru0 = c9612Ru011;
                        C9612Ru0 c9612Ru012 = c9828Vu0.f16566k;
                        if (c9612Ru012 == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                        }
                        long j3 = c9828Vu0.f16567l;
                        C8069rw c8069rw2 = c9990Yu0.f18905i;
                        if (c8069rw2 == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                        }
                        c9990Yu0.m8723b(c9612Ru012, j3, c8069rw2);
                    } else if (AbstractC10379bz0.m10855g(c9612Ru011)) {
                        int size8 = arrayList.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size8) {
                                c9612Ru02 = null;
                                break;
                            }
                            ?? r6 = arrayList.get(i9);
                            if (((C9612Ru0) r6).f13445d) {
                                c9612Ru02 = r6;
                                break;
                            }
                            i9++;
                        }
                        C9612Ru0 c9612Ru013 = c9612Ru02;
                        if (c9612Ru013 == null) {
                            c9990Yu0.m8722a();
                        } else {
                            c9828Vu0.f16567l = c9612Ru013.f13442a;
                        }
                    } else {
                        Bn2 bn2 = (Bn2) AbstractC10379bz0.m10819B(abstractC7743nW, AbstractC1277TC.f14562s);
                        float f2 = AbstractC6633gW.f45626a;
                        float mo855f = bn2.mo855f();
                        C8069rw c8069rw3 = c9990Yu0.f18905i;
                        if (c8069rw3 == null) {
                            throw new IllegalArgumentException("Touch slop detector not initialized.");
                        }
                        long m10835R2 = AbstractC10379bz0.m10835R(c9612Ru011, abstractC7743nW.f53251c, new C9558Qu0(i));
                        EnumC8937Fg1 enumC8937Fg13 = abstractC7743nW.f53251c;
                        long j4 = c9612Ru011.f13448g;
                        if (enumC8937Fg13 == null) {
                            c8069rw = c8069rw3;
                            c9612Ru0 = c9612Ru011;
                        } else {
                            if (i == 1) {
                                intBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
                            } else if (i == 2) {
                                intBitsToFloat = Float.intBitsToFloat((int) (j4 & 4294967295L));
                            } else {
                                c9612Ru0 = c9612Ru011;
                                c8069rw = c8069rw3;
                            }
                            if (enumC8937Fg13 == EnumC8937Fg1.f4455b) {
                                c9612Ru0 = c9612Ru011;
                                j4 = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
                            } else {
                                c9612Ru0 = c9612Ru011;
                                j4 = (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
                            }
                            c8069rw = c8069rw3;
                        }
                        long m33994a = c8069rw.m33994a(m10835R2, j4, mo855f);
                        if ((9223372034707292159L & m33994a) != 9205357640488583168L) {
                            c9612Ru0.f13450i = true;
                            C9612Ru0 c9612Ru014 = c9828Vu0.f16566k;
                            AbstractC10379bz0.m10862n(c9612Ru014);
                            c9990Yu0.m8726f(c9612Ru014, c9612Ru0, new C9558Qu0(i), m33994a);
                            c9990Yu0.m8725e(c9612Ru0, new C9558Qu0(i), m33994a);
                            long j5 = c9612Ru0.f13442a;
                            C9882Wu0 c9882Wu03 = c9990Yu0.f18899c;
                            if (c9882Wu03 == null) {
                                c9882Wu03 = new C9882Wu0();
                                c9882Wu03.f17271k = Long.MAX_VALUE;
                                c9990Yu0.f18899c = c9882Wu03;
                            }
                            c9882Wu03.f17271k = j5;
                            c9990Yu0.f18902f = c9882Wu03;
                        } else {
                            c9828Vu0.f16568m = true;
                        }
                    }
                    if (enumC9387Np1 == EnumC9387Np1.f10457c || !c9828Vu0.f16568m) {
                    }
                    if (!c9612Ru0.f13450i) {
                        c9828Vu0.f16568m = false;
                        return;
                    }
                    C9612Ru0 c9612Ru015 = c9828Vu0.f16566k;
                    if (c9612Ru015 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j6 = c9828Vu0.f16567l;
                    C8069rw c8069rw4 = c9990Yu0.f18905i;
                    if (c8069rw4 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    c9990Yu0.m8723b(c9612Ru015, j6, c8069rw4);
                    return;
                }
                c9612Ru0 = c9612Ru011;
                if (enumC9387Np1 == EnumC9387Np1.f10457c) {
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v49, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object, java.util.List] */
    /* renamed from: m */
    public void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        Object obj;
        Object obj2;
        C9765Up1 c9765Up1;
        Object obj3;
        C9765Up1 c9765Up12;
        boolean z = true;
        this.f53258j = true;
        if (this.f53253e) {
            if (this.f53263o == null) {
                C1100QV c1100qv = this.f53259k;
                if (c1100qv == null) {
                    EnumC1034PV enumC1034PV = EnumC1034PV.f11599c;
                    c1100qv = new C1100QV();
                    c1100qv.f12500f = enumC1034PV;
                    c1100qv.f12501g = false;
                    this.f53259k = c1100qv;
                }
                this.f53263o = c1100qv;
            }
            AbstractC13426uh0 abstractC13426uh0 = this.f53263o;
            if (abstractC13426uh0 == null) {
                throw new IllegalArgumentException("currentDragState should not be null");
            }
            if (abstractC13426uh0 instanceof C1100QV) {
                C1100QV c1100qv2 = (C1100QV) abstractC13426uh0;
                if (!c9279Lp1.f8964a.isEmpty() && AbstractC10402c62.m10988e(c9279Lp1, false)) {
                    C9765Up1 c9765Up13 = (C9765Up1) AbstractC8207tz.m34795Q0(c9279Lp1.f8964a);
                    EnumC1034PV enumC1034PV2 = AbstractC6699hW.f46327a[c1100qv2.f12500f.ordinal()] == 1 ? !mo11032J0() ? EnumC1034PV.f11597a : EnumC1034PV.f11598b : c1100qv2.f12500f;
                    c1100qv2.f12500f = enumC1034PV2;
                    if (enumC9387Np1 == EnumC9387Np1.f10455a && enumC1034PV2 == EnumC1034PV.f11598b) {
                        c9765Up13.m7423a();
                        c1100qv2.f12501g = true;
                    }
                    if (enumC9387Np1 == EnumC9387Np1.f10456b) {
                        if (enumC1034PV2 == EnumC1034PV.f11597a) {
                            m32726B0(this, c9765Up13, c9765Up13.f15744a, 0L, 12);
                            return;
                        }
                        if (c1100qv2.f12501g) {
                            m32735I0(c9765Up13, c9765Up13, 0L);
                            m32734H0(c9765Up13, 0L);
                            long j2 = c9765Up13.f15744a;
                            C1296TV c1296tv = this.f53260l;
                            if (c1296tv == null) {
                                c1296tv = new C1296TV();
                                c1296tv.f14741f = Long.MAX_VALUE;
                                this.f53260l = c1296tv;
                            }
                            c1296tv.f14741f = j2;
                            this.f53263o = c1296tv;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (abstractC13426uh0 instanceof C1233SV) {
                C1233SV c1233sv = (C1233SV) abstractC13426uh0;
                if (enumC9387Np1 == EnumC9387Np1.f10455a) {
                    return;
                }
                ?? r1 = c9279Lp1.f8964a;
                Collection collection = (Collection) r1;
                int size = collection.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        c9765Up1 = null;
                        break;
                    }
                    ?? r12 = r1.get(i);
                    if (Y51.m8438w(((C9765Up1) r12).f15744a, c1233sv.f13930g)) {
                        c9765Up1 = r12;
                        break;
                    }
                    i++;
                }
                C9765Up1 c9765Up14 = c9765Up1;
                if (c9765Up14 == null) {
                    int size2 = collection.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            c9765Up12 = 0;
                            break;
                        }
                        c9765Up12 = r1.get(i2);
                        if (((C9765Up1) c9765Up12).f15747d) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    c9765Up14 = c9765Up12;
                    if (c9765Up14 == null) {
                        m32739z0();
                        return;
                    }
                    c1233sv.f13930g = c9765Up14.f15744a;
                }
                if (enumC9387Np1 == EnumC9387Np1.f10456b) {
                    if (c9765Up14.m7424b()) {
                        C9765Up1 c9765Up15 = c1233sv.f13929f;
                        if (c9765Up15 == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                        }
                        long j3 = c1233sv.f13930g;
                        C8069rw c8069rw = this.f53266r;
                        if (c8069rw == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                        }
                        m32730A0(c9765Up15, j3, c8069rw);
                    } else if (AbstractC12586pY0.m33281i(c9765Up14)) {
                        int size3 = collection.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size3) {
                                obj3 = null;
                                break;
                            }
                            obj3 = r1.get(i3);
                            if (((C9765Up1) obj3).f15747d) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        C9765Up1 c9765Up16 = (C9765Up1) obj3;
                        if (c9765Up16 == null) {
                            m32739z0();
                        } else {
                            c1233sv.f13930g = c9765Up16.f15744a;
                        }
                    } else {
                        float m29785g = AbstractC6633gW.m29785g((Bn2) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14562s), c9765Up14.f15752i);
                        C8069rw c8069rw2 = this.f53266r;
                        if (c8069rw2 == null) {
                            throw new IllegalArgumentException("Touch slop detector not initialized.");
                        }
                        long m33994a = c8069rw2.m33994a(c9765Up14.f15746c, c9765Up14.f15750g, m29785g);
                        if ((9223372034707292159L & m33994a) != 9205357640488583168L) {
                            c9765Up14.m7423a();
                            C9765Up1 c9765Up17 = c1233sv.f13929f;
                            AbstractC10379bz0.m10862n(c9765Up17);
                            m32735I0(c9765Up17, c9765Up14, m33994a);
                            m32734H0(c9765Up14, m33994a);
                            long j4 = c9765Up14.f15744a;
                            C1296TV c1296tv2 = this.f53260l;
                            if (c1296tv2 == null) {
                                c1296tv2 = new C1296TV();
                                c1296tv2.f14741f = Long.MAX_VALUE;
                                this.f53260l = c1296tv2;
                            }
                            c1296tv2.f14741f = j4;
                            this.f53263o = c1296tv2;
                        } else {
                            c1233sv.f13931h = true;
                        }
                    }
                }
                if (enumC9387Np1 == EnumC9387Np1.f10457c && c1233sv.f13931h) {
                    if (!c9765Up14.m7424b()) {
                        c1233sv.f13931h = false;
                        return;
                    }
                    C9765Up1 c9765Up18 = c1233sv.f13929f;
                    if (c9765Up18 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j5 = c1233sv.f13930g;
                    C8069rw c8069rw3 = this.f53266r;
                    if (c8069rw3 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    m32730A0(c9765Up18, j5, c8069rw3);
                    return;
                }
                return;
            }
            if (abstractC13426uh0 instanceof C1168RV) {
                C1168RV c1168rv = (C1168RV) abstractC13426uh0;
                if (enumC9387Np1 != EnumC9387Np1.f10457c) {
                    return;
                }
                ?? r13 = c9279Lp1.f8964a;
                Collection collection2 = (Collection) r13;
                int size4 = collection2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        break;
                    }
                    if (((C9765Up1) r13.get(i4)).m7424b()) {
                        z = false;
                        break;
                    }
                    i4++;
                }
                int size5 = collection2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size5) {
                        break;
                    }
                    if (!((C9765Up1) r13.get(i5)).f15747d) {
                        i5++;
                    } else if (!r13.isEmpty()) {
                        if (z) {
                            long j6 = ((C9765Up1) AbstractC8207tz.m34795Q0(r13)).f15746c;
                            C9765Up1 c9765Up19 = c1168rv.f13157f;
                            AbstractC10379bz0.m10862n(c9765Up19);
                            long m34281f = C13089sd1.m34281f(j6, c9765Up19.f15746c);
                            C9765Up1 c9765Up110 = c1168rv.f13157f;
                            if (c9765Up110 == null) {
                                throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                            }
                            m32726B0(this, c9765Up110, c1168rv.f13158g, m34281f, 8);
                            return;
                        }
                        return;
                    }
                }
                m32739z0();
                return;
            }
            if (!(abstractC13426uh0 instanceof C1296TV)) {
                throw new NoWhenBranchMatchedException();
            }
            C1296TV c1296tv3 = (C1296TV) abstractC13426uh0;
            if (enumC9387Np1 != EnumC9387Np1.f10456b) {
                return;
            }
            long j7 = c1296tv3.f14741f;
            ?? r2 = c9279Lp1.f8964a;
            int size6 = ((Collection) r2).size();
            int i6 = 0;
            while (true) {
                if (i6 >= size6) {
                    obj = null;
                    break;
                }
                obj = r2.get(i6);
                if (Y51.m8438w(((C9765Up1) obj).f15744a, j7)) {
                    break;
                } else {
                    i6++;
                }
            }
            C9765Up1 c9765Up111 = (C9765Up1) obj;
            if (c9765Up111 == null) {
                return;
            }
            boolean m33281i = AbstractC12586pY0.m33281i(c9765Up111);
            C1360UV c1360uv = C1360UV.f15464a;
            if (!m33281i) {
                if (c9765Up111.m7424b()) {
                    m32732F0().mo30060l(c1360uv);
                    return;
                } else {
                    if (C13089sd1.m34278c(AbstractC12586pY0.m33259B(c9765Up111, true)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        return;
                    }
                    m32734H0(c9765Up111, AbstractC12586pY0.m33259B(c9765Up111, false));
                    c9765Up111.m7423a();
                    return;
                }
            }
            ?? r14 = c9279Lp1.f8964a;
            int size7 = ((Collection) r14).size();
            int i7 = 0;
            while (true) {
                if (i7 >= size7) {
                    obj2 = null;
                    break;
                }
                obj2 = r14.get(i7);
                if (((C9765Up1) obj2).f15747d) {
                    break;
                } else {
                    i7++;
                }
            }
            C9765Up1 c9765Up112 = (C9765Up1) obj2;
            if (c9765Up112 != null) {
                c1296tv3.f14741f = c9765Up112.f15744a;
                return;
            }
            if (c9765Up111.m7424b() || !AbstractC12586pY0.m33281i(c9765Up111)) {
                m32732F0().mo30060l(c1360uv);
            } else {
                H02.m2934f(m32733G0(), c9765Up111, 0L);
                float mo854e = ((Bn2) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14562s)).mo854e();
                long m1248l = m32733G0().m1248l(IK1.m3462J(mo854e, mo854e));
                C8170tQ c8170tQ = (C8170tQ) m32733G0().f2029a;
                C13769wm2 c13769wm2 = (C13769wm2) c8170tQ.f57688b;
                AbstractC7626li.m32298q0(0, r5.length, null, c13769wm2.f59959d);
                c13769wm2.f59960e = 0;
                C13769wm2 c13769wm22 = (C13769wm2) c8170tQ.f57689c;
                AbstractC7626li.m32298q0(0, r7.length, null, c13769wm22.f59959d);
                c13769wm22.f59960e = 0;
                c8170tQ.f57687a = 0L;
                m32732F0().mo30060l(new C1557XV(AbstractC8307vW.m35142a(m1248l), false));
                this.f53258j = false;
            }
            m32739z0();
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        this.f53257i = false;
        m32738x0();
        this.f53268t = 0L;
    }

    /* renamed from: x0 */
    public final void m32738x0() {
        C7895pW c7895pW = this.f53256h;
        if (c7895pW != null) {
            InterfaceC13004s31 interfaceC13004s31 = this.f53254f;
            if (interfaceC13004s31 != null) {
                ((C13167t31) interfaceC13004s31).m34550b(new C7814oW(c7895pW));
            }
            this.f53256h = null;
        }
    }

    /* renamed from: y0 */
    public abstract Object mo11034y0(C7614lW c7614lW, C7680mW c7680mW);

    /* renamed from: z0 */
    public final void m32739z0() {
        C1100QV c1100qv = this.f53259k;
        if (c1100qv == null) {
            EnumC1034PV enumC1034PV = EnumC1034PV.f11599c;
            c1100qv = new C1100QV();
            c1100qv.f12500f = enumC1034PV;
            c1100qv.f12501g = false;
            this.f53259k = c1100qv;
        }
        c1100qv.f12500f = EnumC1034PV.f11599c;
        c1100qv.f12501g = false;
        this.f53263o = c1100qv;
    }
}

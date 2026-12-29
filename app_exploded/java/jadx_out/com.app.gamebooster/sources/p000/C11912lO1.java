package p000;

import android.view.ViewTreeObserver;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function2;

/* renamed from: lO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11912lO1 {

    /* renamed from: a */
    public InterfaceC10608dO1 f51537a;

    /* renamed from: b */
    public C8083s9 f51538b;

    /* renamed from: c */
    public InterfaceC10083a90 f51539c;

    /* renamed from: d */
    public EnumC8937Fg1 f51540d;

    /* renamed from: e */
    public boolean f51541e;

    /* renamed from: f */
    public C13505v71 f51542f;

    /* renamed from: g */
    public final C10444cO1 f51543g;

    /* renamed from: h */
    public final TN1 f51544h;

    /* renamed from: i */
    public boolean f51545i;

    /* renamed from: j */
    public int f51546j = 1;

    /* renamed from: k */
    public FN1 f51547k = RN1.f13075b;

    /* renamed from: l */
    public final C11423iO1 f51548l = new C11423iO1(this);

    /* renamed from: m */
    public final C11599jV0 f51549m = new C11599jV0(this, 25);

    public C11912lO1(InterfaceC10608dO1 interfaceC10608dO1, C8083s9 c8083s9, InterfaceC10083a90 interfaceC10083a90, EnumC8937Fg1 enumC8937Fg1, boolean z, C13505v71 c13505v71, C10444cO1 c10444cO1, TN1 tn1) {
        this.f51537a = interfaceC10608dO1;
        this.f51538b = c8083s9;
        this.f51539c = interfaceC10083a90;
        this.f51540d = enumC8937Fg1;
        this.f51541e = z;
        this.f51542f = c13505v71;
        this.f51543g = c10444cO1;
        this.f51544h = tn1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m32202a(long r12, p000.AbstractC0017AF r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof p000.C10934fO1
            if (r0 == 0) goto L13
            r0 = r14
            fO1 r0 = (p000.C10934fO1) r0
            int r1 = r0.f44950i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44950i = r1
            goto L18
        L13:
            fO1 r0 = new fO1
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f44948g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f44950i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            XE1 r12 = r0.f44947f
            p000.AbstractC13426uh0.m34954S(r14)     // Catch: java.lang.Throwable -> L2b
            r6 = r11
            goto L59
        L2b:
            r0 = move-exception
            r12 = r0
            r6 = r11
            goto L69
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L37:
            p000.AbstractC13426uh0.m34954S(r14)
            XE1 r7 = new XE1
            r7.<init>()
            r7.f17533a = r12
            r11.f51545i = r4
            Z31 r14 = p000.Z31.f18970a     // Catch: java.lang.Throwable -> L66
            hO1 r5 = new hO1     // Catch: java.lang.Throwable -> L66
            r10 = 0
            r6 = r11
            r8 = r12
            r5.<init>(r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L63
            r0.f44947f = r7     // Catch: java.lang.Throwable -> L63
            r0.f44950i = r4     // Catch: java.lang.Throwable -> L63
            java.lang.Object r12 = r11.m32207f(r14, r5, r0)     // Catch: java.lang.Throwable -> L63
            if (r12 != r1) goto L58
            return r1
        L58:
            r12 = r7
        L59:
            r6.f51545i = r3
            long r12 = r12.f17533a
            tm2 r14 = new tm2
            r14.<init>(r12)
            return r14
        L63:
            r0 = move-exception
        L64:
            r12 = r0
            goto L69
        L66:
            r0 = move-exception
            r6 = r11
            goto L64
        L69:
            r6.f51545i = r3
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11912lO1.m32202a(long, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if ((r6 instanceof p000.C7672mO) != false) goto L24;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m32203b(long r4, boolean r6, p000.P32 r7) {
        /*
            r3 = this;
            Ti2 r0 = p000.Ti2.f14964a
            if (r6 == 0) goto Ld
            a90 r6 = r3.f51539c
            NL1 r1 = p000.RN1.f13074a
            boolean r6 = r6 instanceof p000.C7672mO
            if (r6 == 0) goto Ld
            goto L51
        Ld:
            Fg1 r6 = r3.f51540d
            Fg1 r1 = p000.EnumC8937Fg1.f4455b
            r2 = 0
            if (r6 != r1) goto L1a
            r6 = 1
        L15:
            long r4 = p000.C13280tm2.m34747a(r4, r2, r2, r6)
            goto L1c
        L1a:
            r6 = 2
            goto L15
        L1c:
            jO1 r6 = new jO1
            r1 = 0
            r6.<init>(r3, r1)
            s9 r1 = r3.f51538b
            if (r1 == 0) goto L3f
            dO1 r2 = r3.f51537a
            boolean r2 = r2.mo3055d()
            if (r2 != 0) goto L36
            dO1 r2 = r3.f51537a
            boolean r2 = r2.mo3054c()
            if (r2 == 0) goto L3f
        L36:
            java.lang.Object r4 = r1.m34127b(r4, r6, r7)
            TG r5 = p000.EnumC1281TG.f14601a
            if (r4 != r5) goto L51
            return r4
        L3f:
            jO1 r1 = new jO1
            lO1 r6 = r6.f49984i
            r1.<init>(r6, r7)
            r1.f49983h = r4
            java.lang.Object r4 = r1.invokeSuspend(r0)
            TG r5 = p000.EnumC1281TG.f14601a
            if (r4 != r5) goto L51
            return r4
        L51:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11912lO1.m32203b(long, boolean, P32):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23, types: [g11] */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [g11] */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [X31] */
    /* renamed from: c */
    public final long m32204c(FN1 fn1, long j, int i) {
        int i2;
        C14156z71 c14156z71;
        C14156z71 c14156z712;
        long j2;
        long j3;
        C14156z71 c14156z713;
        C7954qN c7954qN;
        AbstractC11039g11 abstractC11039g11;
        InterfaceC14232ze2 interfaceC14232ze2;
        C7954qN c7954qN2;
        AbstractC11039g11 abstractC11039g112;
        C14156z71 c14156z714 = this.f51542f.f58851a;
        int i3 = 262144;
        int i4 = 1;
        Object obj = null;
        if (c14156z714 == null || !c14156z714.isAttached()) {
            i2 = 262144;
            c14156z71 = null;
        } else {
            if (!c14156z714.getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui = c14156z714.getNode().getParent$ui();
            LayoutNode m3494s0 = IK1.m3494s0(c14156z714);
            loop0: while (true) {
                if (m3494s0 == null) {
                    i2 = i3;
                    interfaceC14232ze2 = null;
                    break;
                }
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & i3) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & i3) != 0) {
                            X31 x31 = null;
                            AbstractC0766LQ abstractC0766LQ = parent$ui;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                    interfaceC14232ze2 = (InterfaceC14232ze2) abstractC0766LQ;
                                    i2 = i3;
                                    if (AbstractC10379bz0.m10859k(c14156z714.f61639d, interfaceC14232ze2.mo708c()) && C14156z71.class == interfaceC14232ze2.getClass()) {
                                        break loop0;
                                    }
                                } else {
                                    i2 = i3;
                                    if ((abstractC0766LQ.getKindSet$ui() & i2) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                        AbstractC11039g11 abstractC11039g113 = abstractC0766LQ.f8682b;
                                        int i5 = 0;
                                        abstractC11039g112 = abstractC0766LQ;
                                        x31 = x31;
                                        while (abstractC11039g113 != null) {
                                            if ((abstractC11039g113.getKindSet$ui() & i2) != 0) {
                                                i5++;
                                                x31 = x31;
                                                if (i5 == 1) {
                                                    abstractC11039g112 = abstractC11039g113;
                                                } else {
                                                    if (x31 == null) {
                                                        x31 = new X31(new AbstractC11039g11[16]);
                                                    }
                                                    if (abstractC11039g112 != null) {
                                                        x31.m8107b(abstractC11039g112);
                                                        abstractC11039g112 = null;
                                                    }
                                                    x31.m8107b(abstractC11039g113);
                                                }
                                            }
                                            abstractC11039g113 = abstractC11039g113.getChild$ui();
                                            abstractC11039g112 = abstractC11039g112;
                                            x31 = x31;
                                        }
                                        if (i5 == 1) {
                                            i3 = i2;
                                            abstractC0766LQ = abstractC11039g112;
                                            x31 = x31;
                                        }
                                    }
                                }
                                abstractC11039g112 = IK1.m3465M(x31);
                                i3 = i2;
                                abstractC0766LQ = abstractC11039g112;
                                x31 = x31;
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                        i3 = i3;
                    }
                }
                int i6 = i3;
                m3494s0 = m3494s0.m9509w();
                parent$ui = (m3494s0 == null || (c7954qN2 = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN2.f55491f;
                i3 = i6;
            }
            c14156z71 = (C14156z71) interfaceC14232ze2;
        }
        long mo32697v = c14156z71 != null ? c14156z71.mo32697v(i, j) : 0L;
        long m34281f = C13089sd1.m34281f(j, mo32697v);
        long m32206e = m32206e(m32209h(fn1.mo1881a(m32208g(m32206e(this.f51540d == EnumC8937Fg1.f4455b ? C13089sd1.m34276a(m34281f, 1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : C13089sd1.m34276a(m34281f, 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))))));
        C10444cO1 c10444cO1 = this.f51543g;
        if (c10444cO1.isAttached()) {
            ViewTreeObserver viewTreeObserver = ((AndroidComposeView) IK1.m3495t0(c10444cO1)).getViewTreeObserver();
            try {
                if (AndroidComposeView.f20694P0 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    AndroidComposeView.f20694P0 = declaredMethod;
                }
                Method method = AndroidComposeView.f20694P0;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        long m34281f2 = C13089sd1.m34281f(m34281f, m32206e);
        C14156z71 c14156z715 = this.f51542f.f58851a;
        if (c14156z715 == null || !c14156z715.isAttached()) {
            c14156z712 = null;
        } else {
            if (!c14156z715.getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui2 = c14156z715.getNode().getParent$ui();
            LayoutNode m3494s02 = IK1.m3494s0(c14156z715);
            loop3: while (true) {
                if (m3494s02 == null) {
                    c14156z713 = null;
                    break;
                }
                if ((((AbstractC11039g11) m3494s02.f20651G.f55492g).getAggregateChildKindSet$ui() & i2) != 0) {
                    while (parent$ui2 != null) {
                        if ((parent$ui2.getKindSet$ui() & i2) != 0) {
                            AbstractC0766LQ abstractC0766LQ2 = parent$ui2;
                            ?? r8 = obj;
                            while (abstractC0766LQ2 != 0) {
                                if (abstractC0766LQ2 instanceof InterfaceC14232ze2) {
                                    ?? r7 = (InterfaceC14232ze2) abstractC0766LQ2;
                                    if (AbstractC10379bz0.m10859k(c14156z715.f61639d, r7.mo708c()) && C14156z71.class == r7.getClass()) {
                                        c14156z713 = r7;
                                        break loop3;
                                    }
                                } else if ((abstractC0766LQ2.getKindSet$ui() & i2) != 0 && (abstractC0766LQ2 instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g114 = abstractC0766LQ2.f8682b;
                                    int i7 = 0;
                                    abstractC11039g11 = abstractC0766LQ2;
                                    r8 = r8;
                                    while (abstractC11039g114 != null) {
                                        if ((abstractC11039g114.getKindSet$ui() & i2) != 0) {
                                            i7++;
                                            r8 = r8;
                                            if (i7 == i4) {
                                                abstractC11039g11 = abstractC11039g114;
                                            } else {
                                                if (r8 == 0) {
                                                    r8 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC11039g11 != null) {
                                                    r8.m8107b(abstractC11039g11);
                                                    abstractC11039g11 = null;
                                                }
                                                r8.m8107b(abstractC11039g114);
                                            }
                                        }
                                        abstractC11039g114 = abstractC11039g114.getChild$ui();
                                        i4 = 1;
                                        abstractC11039g11 = abstractC11039g11;
                                        r8 = r8;
                                    }
                                    if (i7 == i4) {
                                        abstractC0766LQ2 = abstractC11039g11;
                                        r8 = r8;
                                    }
                                }
                                abstractC11039g11 = IK1.m3465M(r8);
                                abstractC0766LQ2 = abstractC11039g11;
                                r8 = r8;
                            }
                        }
                        parent$ui2 = parent$ui2.getParent$ui();
                        obj = null;
                    }
                }
                m3494s02 = m3494s02.m9509w();
                parent$ui2 = (m3494s02 == null || (c7954qN = m3494s02.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                obj = null;
            }
            c14156z712 = c14156z713;
        }
        if (c14156z712 != null) {
            j3 = c14156z712.mo5385F(i, m32206e, m34281f2);
            j2 = m32206e;
        } else {
            j2 = m32206e;
            j3 = 0;
        }
        return C13089sd1.m34282g(C13089sd1.m34282g(mo32697v, j2), j3);
    }

    /* renamed from: d */
    public final float m32205d(float f) {
        return this.f51541e ? f * (-1) : f;
    }

    /* renamed from: e */
    public final long m32206e(long j) {
        return this.f51541e ? C13089sd1.m34283h(-1.0f, j) : j;
    }

    /* renamed from: f */
    public final Object m32207f(Z31 z31, Function2 function2, AbstractC0017AF abstractC0017AF) {
        Object mo2272b = this.f51537a.mo2272b(z31, new C11749kO1(this, function2, null), abstractC0017AF);
        return mo2272b == EnumC1281TG.f14601a ? mo2272b : Ti2.f14964a;
    }

    /* renamed from: g */
    public final float m32208g(long j) {
        return Float.intBitsToFloat((int) (this.f51540d == EnumC8937Fg1.f4455b ? j >> 32 : j & 4294967295L));
    }

    /* renamed from: h */
    public final long m32209h(float f) {
        long floatToRawIntBits;
        long j;
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0L;
        }
        if (this.f51540d == EnumC8937Fg1.f4455b) {
            long floatToRawIntBits2 = Float.floatToRawIntBits(f);
            floatToRawIntBits = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            j = floatToRawIntBits2 << 32;
        } else {
            long floatToRawIntBits3 = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            floatToRawIntBits = Float.floatToRawIntBits(f);
            j = floatToRawIntBits3 << 32;
        }
        return j | (floatToRawIntBits & 4294967295L);
    }

    /* renamed from: i */
    public final float m32210i(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        return ((double) ((float) Math.atan2((double) Math.abs(Float.intBitsToFloat(i)), (double) Math.abs(Float.intBitsToFloat(i2))))) >= 0.7853981633974483d ? this.f51540d == EnumC8937Fg1.f4454a ? Float.intBitsToFloat(i) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f51540d == EnumC8937Fg1.f4455b ? Float.intBitsToFloat(i2) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }
}

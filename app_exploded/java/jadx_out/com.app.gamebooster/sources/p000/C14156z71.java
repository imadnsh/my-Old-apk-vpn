package p000;

import androidx.compose.p003ui.node.LayoutNode;

/* renamed from: z71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14156z71 extends AbstractC11039g11 implements InterfaceC14232ze2, InterfaceC13016s71 {

    /* renamed from: a */
    public InterfaceC13016s71 f61636a;

    /* renamed from: b */
    public C13505v71 f61637b;

    /* renamed from: c */
    public C14156z71 f61638c;

    /* renamed from: d */
    public final String f61639d;

    public C14156z71(InterfaceC13016s71 interfaceC13016s71, C13505v71 c13505v71) {
        this.f61636a = interfaceC13016s71;
        this.f61637b = c13505v71 == null ? new C13505v71() : c13505v71;
        this.f61639d = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x010e, code lost:
    
        if (r3 == r5) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [g11] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // p000.InterfaceC13016s71
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo34057C(long r17, p000.InterfaceC8489yF r19) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14156z71.mo34057C(long, yF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [g11] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // p000.InterfaceC13016s71
    /* renamed from: F */
    public final long mo5385F(int i, long j, long j2) {
        C7954qN c7954qN;
        long mo5385F = this.f61636a.mo5385F(i, j, j2);
        C14156z71 c14156z71 = null;
        if (isAttached() && isAttached()) {
            if (!getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui = getNode().getParent$ui();
            LayoutNode m3494s0 = IK1.m3494s0(this);
            loop0: while (true) {
                if (m3494s0 == null) {
                    break;
                }
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                            AbstractC0766LQ abstractC0766LQ = parent$ui;
                            ?? r5 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                    ?? r3 = (InterfaceC14232ze2) abstractC0766LQ;
                                    if (AbstractC10379bz0.m10859k(this.f61639d, r3.mo708c()) && C14156z71.class == r3.getClass()) {
                                        c14156z71 = r3;
                                        break loop0;
                                    }
                                } else if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i2 = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r5 = r5;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                            i2++;
                                            r5 = r5;
                                            if (i2 == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r5.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r5.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r5 = r5;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r5);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                m3494s0 = m3494s0.m9509w();
                parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
            }
            c14156z71 = c14156z71;
        }
        C14156z71 c14156z712 = c14156z71;
        return C13089sd1.m34282g(mo5385F, c14156z712 != null ? c14156z712.mo5385F(i, C13089sd1.m34282g(j, mo5385F), C13089sd1.m34281f(j2, mo5385F)) : 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r14v16, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [g11] */
    @Override // p000.InterfaceC13016s71
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5386P(long r21, long r23, p000.InterfaceC8489yF r25) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14156z71.mo5386P(long, long, yF):java.lang.Object");
    }

    @Override // p000.InterfaceC14232ze2
    /* renamed from: c */
    public final Object mo708c() {
        return this.f61639d;
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        C13505v71 c13505v71 = this.f61637b;
        c13505v71.f58851a = this;
        c13505v71.f58852b = null;
        this.f61638c = null;
        c13505v71.f58853c = new C7684ma(this, 20);
        c13505v71.f58854d = getCoroutineScope();
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        YE1 ye1 = new YE1();
        AbstractC9028Gz0.m2874c0(this, new C8005r8(ye1, 2));
        C14156z71 c14156z71 = (C14156z71) ((InterfaceC14232ze2) ye1.f18428a);
        this.f61638c = c14156z71;
        C13505v71 c13505v71 = this.f61637b;
        c13505v71.f58852b = c14156z71;
        if (c13505v71.f58851a == this) {
            c13505v71.f58851a = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: r0 */
    public final InterfaceC1218SG m36283r0() {
        C14156z71 c14156z71;
        InterfaceC14232ze2 interfaceC14232ze2;
        C7954qN c7954qN;
        if (isAttached()) {
            if (!getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui = getNode().getParent$ui();
            LayoutNode m3494s0 = IK1.m3494s0(this);
            loop0: while (true) {
                if (m3494s0 == null) {
                    interfaceC14232ze2 = null;
                    break;
                }
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                            AbstractC0766LQ abstractC0766LQ = parent$ui;
                            ?? r6 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                    interfaceC14232ze2 = (InterfaceC14232ze2) abstractC0766LQ;
                                    if (AbstractC10379bz0.m10859k(this.f61639d, interfaceC14232ze2.mo708c()) && C14156z71.class == interfaceC14232ze2.getClass()) {
                                        break loop0;
                                    }
                                } else if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r6 = r6;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                            i++;
                                            r6 = r6;
                                            if (i == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r6 == 0) {
                                                    r6 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r6.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r6.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r6 = r6;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r6);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                m3494s0 = m3494s0.m9509w();
                parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
            }
            c14156z71 = (C14156z71) interfaceC14232ze2;
        } else {
            c14156z71 = null;
        }
        InterfaceC1218SG m36283r0 = c14156z71 != null ? c14156z71.m36283r0() : null;
        if (m36283r0 != null && AbstractC1676ZI.m8906F(m36283r0)) {
            return m36283r0;
        }
        InterfaceC1218SG interfaceC1218SG = this.f61637b.f58854d;
        if (interfaceC1218SG != null) {
            return interfaceC1218SG;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [g11] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // p000.InterfaceC13016s71
    /* renamed from: v */
    public final long mo32697v(int i, long j) {
        C7954qN c7954qN;
        C14156z71 c14156z71 = null;
        if (isAttached() && isAttached()) {
            if (!getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui = getNode().getParent$ui();
            LayoutNode m3494s0 = IK1.m3494s0(this);
            loop0: while (true) {
                if (m3494s0 == null) {
                    break;
                }
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                            AbstractC0766LQ abstractC0766LQ = parent$ui;
                            ?? r5 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                    ?? r3 = (InterfaceC14232ze2) abstractC0766LQ;
                                    if (AbstractC10379bz0.m10859k(this.f61639d, r3.mo708c()) && C14156z71.class == r3.getClass()) {
                                        c14156z71 = r3;
                                        break loop0;
                                    }
                                } else if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i2 = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r5 = r5;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                            i2++;
                                            r5 = r5;
                                            if (i2 == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r5.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r5.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r5 = r5;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r5);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                m3494s0 = m3494s0.m9509w();
                parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
            }
            c14156z71 = c14156z71;
        }
        long mo32697v = c14156z71 != null ? c14156z71.mo32697v(i, j) : 0L;
        return C13089sd1.m34282g(mo32697v, this.f61636a.mo32697v(i, C13089sd1.m34281f(j, mo32697v)));
    }
}

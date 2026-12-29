package p000;

/* renamed from: P */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC1001P extends AbstractC7582l2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1001P(V02 v02) {
        super(v02);
        if (v02 != null) {
        } else {
            m5480l(0);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m5480l(int r9) {
        /*
            r0 = 4
            r1 = 3
            r2 = 1
            if (r9 == r2) goto Lc
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Le:
            r4 = 2
            if (r9 == r2) goto L17
            if (r9 == r1) goto L17
            if (r9 == r0) goto L17
            r5 = r1
            goto L18
        L17:
            r5 = r4
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor"
            r7 = 0
            if (r9 == r2) goto L2f
            if (r9 == r4) goto L2a
            if (r9 == r1) goto L2f
            if (r9 == r0) goto L2f
            java.lang.String r8 = "storageManager"
            r5[r7] = r8
            goto L31
        L2a:
            java.lang.String r8 = "classifier"
            r5[r7] = r8
            goto L31
        L2f:
            r5[r7] = r6
        L31:
            if (r9 == r2) goto L3f
            if (r9 == r1) goto L3a
            if (r9 == r0) goto L3a
            r5[r2] = r6
            goto L43
        L3a:
            java.lang.String r6 = "getAdditionalNeighboursInSupertypeGraph"
            r5[r2] = r6
            goto L43
        L3f:
            java.lang.String r6 = "getBuiltIns"
            r5[r2] = r6
        L43:
            if (r9 == r2) goto L54
            if (r9 == r4) goto L50
            if (r9 == r1) goto L54
            if (r9 == r0) goto L54
            java.lang.String r6 = "<init>"
            r5[r4] = r6
            goto L54
        L50:
            java.lang.String r6 = "isSameClassifier"
            r5[r4] = r6
        L54:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L64
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1001P.m5480l(int):void");
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: e */
    public final AbstractC11247hI0 mo1045e() {
        AbstractC11247hI0 m3544e = AbstractC0557IR.m3544e(mo1043c());
        if (m3544e != null) {
            return m3544e;
        }
        m5480l(1);
        throw null;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: g */
    public final AbstractC13206tI0 mo5481g() {
        InterfaceC6464dx mo1043c = mo1043c();
        if (mo1043c == null) {
            AbstractC11247hI0.m30002a(107);
            throw null;
        }
        C12352o41 c12352o41 = AbstractC11247hI0.f46208e;
        if (AbstractC11247hI0.m30003b(mo1043c, FZ1.f4339a) || AbstractC11247hI0.m30003b(mo1043c, FZ1.f4341b)) {
            return null;
        }
        return mo1045e().m30009e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(((p000.AbstractC9807Vj1) ((p000.InterfaceC9753Uj1) r0)).f16453f, ((p000.AbstractC9807Vj1) ((p000.InterfaceC9753Uj1) r6)).f16453f) != false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0072 A[RETURN] */
    @Override // p000.AbstractC7582l2
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo5482j(p000.InterfaceC8602zx r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p000.InterfaceC6464dx
            r1 = 0
            if (r0 == 0) goto L73
            dx r0 = r5.mo1043c()
            java.lang.String r2 = "first"
            p000.AbstractC10379bz0.m10865q(r0, r2)
            o41 r2 = r0.getName()
            o41 r3 = r6.getName()
            boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r3)
            r3 = 1
            if (r2 != 0) goto L1f
        L1d:
            r6 = r1
            goto L70
        L1f:
            lM r0 = r0.mo521f()
            lM r6 = r6.mo521f()
        L27:
            if (r0 == 0) goto L51
            if (r6 == 0) goto L51
            boolean r2 = r0 instanceof p000.InterfaceC12998s11
            if (r2 == 0) goto L32
            boolean r6 = r6 instanceof p000.InterfaceC12998s11
            goto L70
        L32:
            boolean r2 = r6 instanceof p000.InterfaceC12998s11
            if (r2 == 0) goto L37
            goto L1d
        L37:
            boolean r2 = r0 instanceof p000.InterfaceC9753Uj1
            if (r2 == 0) goto L53
            boolean r2 = r6 instanceof p000.InterfaceC9753Uj1
            if (r2 == 0) goto L1d
            Uj1 r0 = (p000.InterfaceC9753Uj1) r0
            Vj1 r0 = (p000.AbstractC9807Vj1) r0
            Rc0 r0 = r0.f16453f
            Uj1 r6 = (p000.InterfaceC9753Uj1) r6
            Vj1 r6 = (p000.AbstractC9807Vj1) r6
            Rc0 r6 = r6.f16453f
            boolean r6 = p000.AbstractC10379bz0.m10859k(r0, r6)
            if (r6 == 0) goto L1d
        L51:
            r6 = r3
            goto L70
        L53:
            boolean r2 = r6 instanceof p000.InterfaceC9753Uj1
            if (r2 == 0) goto L58
            goto L1d
        L58:
            o41 r2 = r0.getName()
            o41 r4 = r6.getName()
            boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r4)
            if (r2 != 0) goto L67
            goto L1d
        L67:
            lM r0 = r0.mo521f()
            lM r6 = r6.mo521f()
            goto L27
        L70:
            if (r6 == 0) goto L73
            return r3
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1001P.mo5482j(zx):boolean");
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC6464dx mo1043c();
}

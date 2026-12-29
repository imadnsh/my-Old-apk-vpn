package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BM0 extends AbstractC7670mM implements InterfaceC10498ck1 {

    /* renamed from: i */
    public static final /* synthetic */ InterfaceC12711qF0[] f999i;

    /* renamed from: d */
    public final C13161t11 f1000d;

    /* renamed from: e */
    public final C9576Rc0 f1001e;

    /* renamed from: f */
    public final C13550vR0 f1002f;

    /* renamed from: g */
    public final C13550vR0 f1003g;

    /* renamed from: h */
    public final DM0 f1004h;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(BM0.class, "fragments", "getFragments()Ljava/util/List;", 0);
        JF1 jf1 = IF1.f6249a;
        f999i = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(BM0.class, "empty", "getEmpty()Z", 0, jf1)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BM0(p000.C13161t11 r4, p000.C9576Rc0 r5, p000.C14038yR0 r6) {
        /*
            r3 = this;
            java.lang.String r0 = "fqName"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            java.lang.String r0 = "storageManager"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            Td r0 = p000.W81.f16751c
            Sc0 r1 = r5.f13237a
            boolean r2 = r1.m6760c()
            if (r2 == 0) goto L17
            o41 r1 = p000.C9630Sc0.f14000e
            goto L1b
        L17:
            o41 r1 = r1.m6762f()
        L1b:
            r3.<init>(r0, r1)
            r3.f1000d = r4
            r3.f1001e = r5
            AM0 r4 = new AM0
            r5 = 0
            r4.<init>(r3, r5)
            vR0 r5 = new vR0
            r5.<init>(r6, r4)
            r3.f1002f = r5
            AM0 r4 = new AM0
            r5 = 1
            r4.<init>(r3, r5)
            vR0 r5 = new vR0
            r5.<init>(r6, r4)
            r3.f1003g = r5
            DM0 r4 = new DM0
            AM0 r5 = new AM0
            r0 = 2
            r5.<init>(r3, r0)
            r4.<init>(r6, r5)
            r3.f1004h = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.BM0.<init>(t11, Rc0, yR0):void");
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5886E(this, obj);
    }

    public final boolean equals(Object obj) {
        InterfaceC10498ck1 interfaceC10498ck1 = obj instanceof InterfaceC10498ck1 ? (InterfaceC10498ck1) obj : null;
        if (interfaceC10498ck1 == null) {
            return false;
        }
        BM0 bm0 = (BM0) interfaceC10498ck1;
        return AbstractC10379bz0.m10859k(this.f1001e, bm0.f1001e) && AbstractC10379bz0.m10859k(this.f1000d, bm0.f1000d);
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        C9576Rc0 c9576Rc0 = this.f1001e;
        if (c9576Rc0.f13237a.m6760c()) {
            return null;
        }
        return this.f1000d.mo3719L(c9576Rc0.m6439b());
    }

    public final int hashCode() {
        return this.f1001e.hashCode() + (this.f1000d.hashCode() * 31);
    }
}

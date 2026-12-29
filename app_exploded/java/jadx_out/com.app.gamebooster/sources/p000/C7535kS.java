package p000;

/* renamed from: kS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7535kS extends AU1 implements InterfaceC0963OR {

    /* renamed from: E */
    public final C11833ku1 f50855E;

    /* renamed from: F */
    public final InterfaceC12681q41 f50856F;

    /* renamed from: G */
    public final QU1 f50857G;

    /* renamed from: H */
    public final Bm2 f50858H;

    /* renamed from: I */
    public final InterfaceC1685ZR f50859I;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public C7535kS(p000.InterfaceC7602lM r12, p000.AU1 r13, p000.InterfaceC1368Ud r14, p000.C12352o41 r15, int r16, p000.C11833ku1 r17, p000.InterfaceC12681q41 r18, p000.QU1 r19, p000.Bm2 r20, p000.InterfaceC1685ZR r21, p000.IX1 r22) {
        /*
            r11 = this;
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            java.lang.String r0 = "containingDeclaration"
            p000.AbstractC10379bz0.m10865q(r12, r0)
            java.lang.String r0 = "annotations"
            p000.AbstractC10379bz0.m10865q(r14, r0)
            java.lang.String r0 = "kind"
            r5 = r16
            p000.AbstractC8432xM.m35732r(r5, r0)
            java.lang.String r0 = "proto"
            p000.AbstractC10379bz0.m10865q(r7, r0)
            java.lang.String r0 = "nameResolver"
            p000.AbstractC10379bz0.m10865q(r8, r0)
            java.lang.String r0 = "typeTable"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            java.lang.String r0 = "versionRequirementTable"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            if (r22 != 0) goto L38
            td1 r0 = p000.IX1.f6443j9
            r6 = r0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0 = r11
            goto L3f
        L38:
            r6 = r22
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
        L3f:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f50855E = r7
            r11.f50856F = r8
            r11.f50857G = r9
            r11.f50858H = r10
            r1 = r21
            r11.f50859I = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7535kS.<init>(lM, AU1, Ud, o41, int, ku1, q41, QU1, Bm2, ZR, IX1):void");
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: A */
    public final InterfaceC12681q41 mo5622A() {
        return this.f50856F;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: B */
    public final InterfaceC1685ZR mo5623B() {
        return this.f50859I;
    }

    @Override // p000.AU1, p000.AbstractC9958Ye0
    /* renamed from: J0 */
    public final AbstractC9958Ye0 mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        C12352o41 c12352o412;
        AbstractC10379bz0.m10865q(interfaceC7602lM, "newOwner");
        AbstractC8432xM.m35732r(i, "kind");
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "annotations");
        AU1 au1 = (AU1) interfaceC9850We0;
        if (c12352o41 == null) {
            C12352o41 name = getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            c12352o412 = name;
        } else {
            c12352o412 = c12352o41;
        }
        C7535kS c7535kS = new C7535kS(interfaceC7602lM, au1, interfaceC1368Ud, c12352o412, i, this.f50855E, this.f50856F, this.f50857G, this.f50858H, this.f50859I, ix1);
        c7535kS.f18733w = this.f18733w;
        return c7535kS;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: W */
    public final AbstractC0200D1 mo5625W() {
        return this.f50855E;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: w */
    public final QU1 mo5628w() {
        return this.f50857G;
    }
}

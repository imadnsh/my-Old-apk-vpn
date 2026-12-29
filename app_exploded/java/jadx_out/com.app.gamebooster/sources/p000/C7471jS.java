package p000;

/* renamed from: jS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7471jS extends C8747Bt1 implements InterfaceC0963OR {

    /* renamed from: B */
    public final C13140su1 f50003B;

    /* renamed from: C */
    public final InterfaceC12681q41 f50004C;

    /* renamed from: D */
    public final QU1 f50005D;

    /* renamed from: E */
    public final Bm2 f50006E;

    /* renamed from: F */
    public final InterfaceC1685ZR f50007F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7471jS(InterfaceC7602lM interfaceC7602lM, InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud, N01 n01, C0621JR c0621jr, boolean z, C12352o41 c12352o41, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, C13140su1 c13140su1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, Bm2 bm2, InterfaceC1685ZR interfaceC1685ZR) {
        super(interfaceC7602lM, interfaceC14276zt1, interfaceC1368Ud, n01, c0621jr, z, c12352o41, i, IX1.f6443j9, z2, z3, z6, z4, z5);
        AbstractC10379bz0.m10865q(interfaceC7602lM, "containingDeclaration");
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "annotations");
        AbstractC10379bz0.m10865q(n01, "modality");
        AbstractC10379bz0.m10865q(c0621jr, "visibility");
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC8432xM.m35732r(i, "kind");
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        AbstractC10379bz0.m10865q(bm2, "versionRequirementTable");
        this.f50003B = c13140su1;
        this.f50004C = interfaceC12681q41;
        this.f50005D = qu1;
        this.f50006E = bm2;
        this.f50007F = interfaceC1685ZR;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: A */
    public final InterfaceC12681q41 mo5622A() {
        return this.f50004C;
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: B */
    public final InterfaceC1685ZR mo5623B() {
        return this.f50007F;
    }

    @Override // p000.C8747Bt1
    /* renamed from: J0 */
    public final C8747Bt1 mo901J0(InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr, InterfaceC14276zt1 interfaceC14276zt1, int i, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "newOwner");
        AbstractC10379bz0.m10865q(n01, "newModality");
        AbstractC10379bz0.m10865q(c0621jr, "newVisibility");
        AbstractC8432xM.m35732r(i, "kind");
        AbstractC10379bz0.m10865q(c12352o41, "newName");
        return new C7471jS(interfaceC7602lM, interfaceC14276zt1, getAnnotations(), n01, c0621jr, this.f1369g, c12352o41, i, this.f1377o, this.f1378p, isExternal(), this.f1381s, this.f1379q, this.f50003B, this.f50004C, this.f50005D, this.f50006E, this.f50007F);
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: W */
    public final AbstractC0200D1 mo5625W() {
        return this.f50003B;
    }

    @Override // p000.C8747Bt1, p000.QY0
    public final boolean isExternal() {
        return T80.f14453E.mo5911d(this.f50003B.f57337d).booleanValue();
    }

    @Override // p000.InterfaceC2017cS
    /* renamed from: w */
    public final QU1 mo5628w() {
        return this.f50005D;
    }
}

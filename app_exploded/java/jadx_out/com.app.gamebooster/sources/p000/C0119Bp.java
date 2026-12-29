package p000;

/* renamed from: Bp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0119Bp extends AbstractC0766LQ implements OP1 {

    /* renamed from: c */
    public C8328vp f1303c;

    /* renamed from: d */
    public float f1304d;

    /* renamed from: e */
    public AbstractC1191Rq f1305e;

    /* renamed from: f */
    public AS1 f1306f;

    /* renamed from: g */
    public final C0584Is f1307g;

    public C0119Bp(float f, AbstractC1191Rq abstractC1191Rq, AS1 as1) {
        this.f1304d = f;
        this.f1305e = abstractC1191Rq;
        this.f1306f = as1;
        C0584Is c0584Is = new C0584Is(new C0659Js(), new C7507k0(this, 11));
        m4337r0(c0584Is);
        this.f1307g = c0584Is;
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        WP1.m7943f(yp1, this.f1306f);
    }

    @Override // p000.OP1
    /* renamed from: a */
    public final boolean mo644a() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }
}

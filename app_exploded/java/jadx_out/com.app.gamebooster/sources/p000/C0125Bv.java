package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Bv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0125Bv extends AbstractC8398wv {

    /* renamed from: d */
    public final W90 f1412d;

    /* renamed from: e */
    public final int f1413e;

    public C0125Bv(W90 w90, int i, InterfaceC0481HG interfaceC0481HG, int i2, EnumC6392cr enumC6392cr) {
        super(interfaceC0481HG, i2, enumC6392cr);
        this.f1412d = w90;
        this.f1413e = i;
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: d */
    public final String mo926d() {
        return "concurrency=" + this.f1413e;
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: e */
    public final Object mo927e(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        int i = AbstractC10938fQ1.f44965a;
        Object collect = this.f1412d.collect(new C0061Av((ZA0) interfaceC8489yF.get$context().get(V81.f16067h), new C10775eQ1(this.f1413e), interfaceC14273zs1, new C11427iQ1(interfaceC14273zs1), 0), interfaceC8489yF);
        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: f */
    public final AbstractC8398wv mo928f(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        return new C0125Bv(this.f1412d, this.f1413e, interfaceC0481HG, i, enumC6392cr);
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: h */
    public final C13786ws1 mo929h(InterfaceC1218SG interfaceC1218SG) {
        Function2 c8334vv = new C8334vv(this, null);
        EnumC6392cr enumC6392cr = EnumC6392cr.f42842a;
        EnumC1408VG enumC1408VG = EnumC1408VG.f16167a;
        C13786ws1 c13786ws1 = new C13786ws1(AbstractC0677K8.m4022T(interfaceC1218SG, this.f60015a), AbstractC13426uh0.m34960a(this.f60016b, 4, enumC6392cr));
        c13786ws1.m33463i0(enumC1408VG, c13786ws1, c8334vv);
        return c13786ws1;
    }
}

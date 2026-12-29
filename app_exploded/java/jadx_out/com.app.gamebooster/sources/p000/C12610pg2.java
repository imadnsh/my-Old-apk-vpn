package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: pg2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12610pg2 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f54975a;

    /* renamed from: b */
    public final C12936rg2 f54976b;

    public /* synthetic */ C12610pg2(C12936rg2 c12936rg2, int i) {
        this.f54975a = i;
        this.f54976b = c12936rg2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f54975a) {
            case 0:
                int intValue = ((Number) obj).intValue();
                BL0 bl0 = this.f54976b.f56317a;
                InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) bl0.f988b;
                C0834MR c0834mr = (C0834MR) bl0.f987a;
                C7576kx m10799u = AbstractC10369bv2.m10799u(interfaceC12681q41, intValue);
                return m10799u.f51277c ? c0834mr.m4728i(m10799u) : AbstractC12776qh2.m33615I((InterfaceC12998s11) c0834mr.f9335b, m10799u);
            case 1:
                int intValue2 = ((Number) obj).intValue();
                BL0 bl02 = this.f54976b.f56317a;
                C7576kx m10799u2 = AbstractC10369bv2.m10799u((InterfaceC12681q41) bl02.f988b, intValue2);
                if (!m10799u2.f51277c) {
                    InterfaceC12998s11 interfaceC12998s11 = (InterfaceC12998s11) ((C0834MR) bl02.f987a).f9335b;
                    AbstractC10379bz0.m10865q(interfaceC12998s11, "<this>");
                    InterfaceC8602zx m33615I = AbstractC12776qh2.m33615I(interfaceC12998s11, m10799u2);
                    if (m33615I instanceof InterfaceC10161ag2) {
                        return (InterfaceC10161ag2) m33615I;
                    }
                }
                return null;
            default:
                C8803Cu1 c8803Cu1 = (C8803Cu1) obj;
                AbstractC10379bz0.m10865q(c8803Cu1, "it");
                return AbstractC12602pe0.m33335J(c8803Cu1, (QU1) this.f54976b.f56317a.f990d);
        }
    }
}

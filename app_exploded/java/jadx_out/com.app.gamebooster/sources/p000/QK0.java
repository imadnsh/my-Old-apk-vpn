package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QK0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f12407a;

    /* renamed from: b */
    public final RK0 f12408b;

    public /* synthetic */ QK0(RK0 rk0, int i) {
        this.f12407a = i;
        this.f12408b = rk0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f12407a) {
            case 0:
                return AbstractC10426cF1.m11011a(AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(this.f12408b.f13047b.f43258a))).m32095a();
            case 1:
                RK0 rk0 = this.f12408b;
                C9576Rc0 mo3619b = rk0.mo3619b();
                C10590dF1 c10590dF1 = rk0.f13047b;
                C1320Ts c1320Ts = rk0.f13046a;
                if (mo3619b == null) {
                    return X10.m8101c(W10.f16649E, c10590dF1.toString());
                }
                C13024sA0 c13024sA0 = (C13024sA0) c1320Ts.f15038b;
                InterfaceC12998s11 interfaceC12998s11 = c13024sA0.f56770o;
                InterfaceC6464dx m7275k = U81.m7275k(mo3619b, interfaceC12998s11.mo3720e());
                if (m7275k == null) {
                    C12220nF1 c12220nF1 = new C12220nF1(AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(c10590dF1.f43258a)));
                    QU1 qu1 = c13024sA0.f56766k;
                    qu1.getClass();
                    T41 t41 = (T41) qu1.f12499a;
                    if (t41 == null) {
                        AbstractC10379bz0.m10851d0("resolver");
                        throw null;
                    }
                    m7275k = t41.m6916A(c12220nF1);
                    if (m7275k == null) {
                        m7275k = AbstractC12776qh2.m33617K(interfaceC12998s11, new C7576kx(mo3619b.m6439b(), mo3619b.f13237a.m6762f()), (C1320Ts) c13024sA0.f56759d.m10653c().f9345l);
                    }
                }
                return m7275k.mo2810h();
            default:
                RK0 rk02 = this.f12408b;
                ArrayList m28801b = rk02.f13047b.m28801b();
                ArrayList arrayList = new ArrayList();
                Iterator it = m28801b.iterator();
                while (it.hasNext()) {
                    InterfaceC10000Yz0 interfaceC10000Yz0 = (InterfaceC10000Yz0) it.next();
                    C12352o41 c12352o41 = ((AbstractC10753eF1) interfaceC10000Yz0).f43963a;
                    if (c12352o41 == null) {
                        c12352o41 = KC0.f7770b;
                    }
                    AbstractC0682KD m6342c = rk02.m6342c(interfaceC10000Yz0);
                    Pair pair = m6342c != null ? new Pair(c12352o41, m6342c) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return AbstractC10949fW0.m29447t0(arrayList);
        }
    }
}

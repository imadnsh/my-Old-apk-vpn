package p000;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: jE0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11565jE0 extends AbstractC0682KD {
    public C11565jE0(C7576kx c7576kx, int i) {
        super(new C11239hE0(new C7773nx(c7576kx, i)));
    }

    @Override // p000.AbstractC0682KD
    /* renamed from: a */
    public final AbstractC13206tI0 mo269a(InterfaceC12998s11 interfaceC12998s11) {
        AbstractC13206tI0 abstractC13206tI0;
        AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
        C10651dg2.f43522b.getClass();
        C10651dg2 c10651dg2 = C10651dg2.f43523c;
        AbstractC11247hI0 mo3720e = interfaceC12998s11.mo3720e();
        mo3720e.getClass();
        InterfaceC6464dx m30014j = mo3720e.m30014j(FZ1.f4329Q.m6763g());
        Object obj = this.f7786a;
        AbstractC11402iE0 abstractC11402iE0 = (AbstractC11402iE0) obj;
        if (abstractC11402iE0 instanceof C11076gE0) {
            abstractC13206tI0 = ((C11076gE0) obj).f45451a;
        } else {
            if (!(abstractC11402iE0 instanceof C11239hE0)) {
                throw new NoWhenBranchMatchedException();
            }
            C7773nx c7773nx = ((C11239hE0) obj).f46185a;
            C7576kx c7576kx = c7773nx.f53643a;
            int i = c7773nx.f53644b;
            InterfaceC6464dx m33614H = AbstractC12776qh2.m33614H(interfaceC12998s11, c7576kx);
            if (m33614H == null) {
                abstractC13206tI0 = X10.m8101c(W10.f16652d, c7576kx.toString(), String.valueOf(i));
            } else {
                KU1 mo2810h = m33614H.mo2810h();
                AbstractC10379bz0.m10864p(mo2810h, "getDefaultType(...)");
                AbstractC11967lk2 m7501e0 = Uv2.m7501e0(mo2810h);
                for (int i2 = 0; i2 < i; i2++) {
                    AbstractC11247hI0 mo3720e2 = interfaceC12998s11.mo3720e();
                    Rl2 rl2 = Rl2.f13333c;
                    m7501e0 = mo3720e2.m30012h(m7501e0);
                }
                abstractC13206tI0 = m7501e0;
            }
        }
        return AbstractC11621je0.m31655P(c10651dg2, m30014j, Uv2.m7483R(new IZ1(abstractC13206tI0)));
    }
}

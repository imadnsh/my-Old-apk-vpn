package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Re0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9580Re0 extends AbstractC1001P {

    /* renamed from: c */
    public final /* synthetic */ C9634Se0 f13269c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9580Re0(C9634Se0 c9634Se0) {
        super(c9634Se0.f14037e);
        this.f13269c = c9634Se0;
    }

    @Override // p000.AbstractC1001P, p000.InterfaceC11466ig2
    /* renamed from: c */
    public final InterfaceC8602zx mo1043c() {
        return this.f13269c;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return true;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: f */
    public final Collection mo6451f() {
        List m7484S;
        C9634Se0 c9634Se0 = this.f13269c;
        int i = c9634Se0.f14040h;
        AbstractC11135gf0 abstractC11135gf0 = c9634Se0.f14039g;
        C10482cf0 c10482cf0 = C10482cf0.f22695c;
        if (AbstractC10379bz0.m10859k(abstractC11135gf0, c10482cf0)) {
            m7484S = Uv2.m7483R(C9634Se0.f14035l);
        } else if (AbstractC10379bz0.m10859k(abstractC11135gf0, C10646df0.f43514c)) {
            m7484S = Uv2.m7484S(C9634Se0.f14036m, new C7576kx(GZ1.f5082l, c10482cf0.m29805a(i)));
        } else {
            C10972ff0 c10972ff0 = C10972ff0.f45096c;
            if (AbstractC10379bz0.m10859k(abstractC11135gf0, c10972ff0)) {
                m7484S = Uv2.m7483R(C9634Se0.f14035l);
            } else {
                if (!AbstractC10379bz0.m10859k(abstractC11135gf0, C10809ef0.f44283c)) {
                    int i2 = AbstractC7513k6.f50597a;
                    throw new IllegalStateException("should not be called");
                }
                m7484S = Uv2.m7484S(C9634Se0.f14036m, new C7576kx(GZ1.f5076f, c10972ff0.m29805a(i)));
            }
        }
        InterfaceC12998s11 mo521f = ((AbstractC9807Vj1) c9634Se0.f14038f).mo521f();
        List<C7576kx> list = m7484S;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        for (C7576kx c7576kx : list) {
            InterfaceC6464dx m33614H = AbstractC12776qh2.m33614H(mo521f, c7576kx);
            if (m33614H == null) {
                throw new IllegalStateException(("Built-in class " + c7576kx + " not found").toString());
            }
            List m34821q1 = AbstractC8207tz.m34821q1(m33614H.mo2811o().getParameters().size(), c9634Se0.f14043k);
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m34821q1, 10));
            Iterator it = m34821q1.iterator();
            while (it.hasNext()) {
                arrayList2.add(new IZ1(((Eg2) it.next()).mo2810h()));
            }
            C10651dg2.f43522b.getClass();
            arrayList.add(AbstractC11621je0.m31655P(C10651dg2.f43523c, m33614H, arrayList2));
        }
        return AbstractC8207tz.m34825u1(arrayList);
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        return this.f13269c.f14043k;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: h */
    public final V81 mo6452h() {
        return V81.f16071l;
    }

    @Override // p000.AbstractC1001P
    /* renamed from: m */
    public final InterfaceC6464dx mo1043c() {
        return this.f13269c;
    }

    public final String toString() {
        return this.f13269c.toString();
    }
}

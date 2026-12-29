package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TK0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f14653a;

    /* renamed from: b */
    public final UK0 f14654b;

    public /* synthetic */ TK0(UK0 uk0, int i) {
        this.f14653a = i;
        this.f14654b = uk0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f14653a) {
            case 0:
                UK0 uk0 = this.f14654b;
                if (AbstractC0557IR.m3545f(uk0) == null) {
                    return null;
                }
                ((C13024sA0) uk0.f15321g.f15038b).f56778w.getClass();
                return null;
            case 1:
                UK0 uk02 = this.f14654b;
                C12220nF1 c12220nF1 = uk02.f15322h;
                ArrayList typeParameters = c12220nF1.getTypeParameters();
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(typeParameters, 10));
                Iterator it = typeParameters.iterator();
                while (it.hasNext()) {
                    BF1 bf1 = (BF1) it.next();
                    Eg2 mo1153h = ((Gg2) uk02.f15324j.f15039c).mo1153h(bf1);
                    if (mo1153h == null) {
                        throw new AssertionError("Parameter " + bf1 + " surely belongs to class " + c12220nF1 + ", so it must be resolved");
                    }
                    arrayList.add(mo1153h);
                }
                return arrayList;
            default:
                return AbstractC8978Ga2.m2714r(this.f14654b);
        }
    }
}

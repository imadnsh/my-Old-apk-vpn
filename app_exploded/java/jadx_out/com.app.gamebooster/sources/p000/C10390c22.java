package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: c22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10390c22 extends AbstractC10302bZ0 {

    /* renamed from: b */
    public final InterfaceC12998s11 f22237b;

    /* renamed from: c */
    public final C9576Rc0 f22238c;

    public C10390c22(InterfaceC12998s11 interfaceC12998s11, C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "moduleDescriptor");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        this.f22237b = interfaceC12998s11;
        this.f22238c = c9576Rc0;
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        if (c8501yR.m36090a(C8501yR.f61125h)) {
            C9576Rc0 c9576Rc0 = this.f22238c;
            if (!c9576Rc0.f13237a.m6760c() || !c8501yR.f61137a.contains(C8302vR.f59058a)) {
                InterfaceC12998s11 interfaceC12998s11 = this.f22237b;
                Collection mo3722j = interfaceC12998s11.mo3722j(c9576Rc0, function1);
                ArrayList arrayList = new ArrayList(mo3722j.size());
                Iterator it = mo3722j.iterator();
                while (it.hasNext()) {
                    C12352o41 m6762f = ((C9576Rc0) it.next()).f13237a.m6762f();
                    if (((Boolean) function1.invoke(m6762f)).booleanValue()) {
                        BM0 bm0 = null;
                        if (!m6762f.f53732b) {
                            BM0 bm02 = (BM0) interfaceC12998s11.mo3719L(c9576Rc0.m6438a(m6762f));
                            if (!((Boolean) R81.m6211I(bm02.f1003g, BM0.f999i[1])).booleanValue()) {
                                bm0 = bm02;
                            }
                        }
                        AbstractC10369bv2.m10786h(arrayList, bm0);
                    }
                }
                return arrayList;
            }
        }
        return C12994s00.f56619a;
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        return C13972y00.f60869a;
    }

    public final String toString() {
        return "subpackages of " + this.f22238c + " from " + this.f22237b;
    }
}

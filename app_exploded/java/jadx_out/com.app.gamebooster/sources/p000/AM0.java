package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AM0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f191a;

    /* renamed from: b */
    public final BM0 f192b;

    public /* synthetic */ AM0(BM0 bm0, int i) {
        this.f191a = i;
        this.f192b = bm0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f191a) {
            case 0:
                BM0 bm0 = this.f192b;
                C13161t11 c13161t11 = bm0.f1000d;
                c13161t11.m34545G0();
                return Cg2.m1323g0((C7874pC) c13161t11.f57511l.getValue(), bm0.f1001e);
            case 1:
                BM0 bm02 = this.f192b;
                C13161t11 c13161t112 = bm02.f1000d;
                c13161t112.m34545G0();
                return Boolean.valueOf(Cg2.m1310Z((C7874pC) c13161t112.f57511l.getValue(), bm02.f1001e));
            default:
                BM0 bm03 = this.f192b;
                C13550vR0 c13550vR0 = bm03.f1003g;
                InterfaceC12711qF0[] interfaceC12711qF0Arr = BM0.f999i;
                boolean booleanValue = ((Boolean) R81.m6211I(c13550vR0, interfaceC12711qF0Arr[1])).booleanValue();
                C9576Rc0 c9576Rc0 = bm03.f1001e;
                C13161t11 c13161t113 = bm03.f1000d;
                if (booleanValue) {
                    return ZY0.f19402b;
                }
                List list = (List) R81.m6211I(bm03.f1002f, interfaceC12711qF0Arr[0]);
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC9753Uj1) it.next()).mo7405y());
                }
                return AbstractC13100sh0.m34376y(AbstractC8207tz.m34811g1(arrayList, new C10390c22(c13161t113, c9576Rc0)), "package view scope for " + c9576Rc0 + " in " + c13161t113.getName());
        }
    }
}

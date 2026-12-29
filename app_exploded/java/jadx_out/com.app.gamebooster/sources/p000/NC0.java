package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NC0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f9979a;

    /* renamed from: b */
    public final C13161t11 f9980b;

    public /* synthetic */ NC0(C13161t11 c13161t11, int i) {
        this.f9979a = i;
        this.f9980b = c13161t11;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f9979a) {
            case 0:
                return new PC0(this.f9980b);
            case 1:
                C13161t11 c13161t11 = this.f9980b;
                C12835r11 c12835r11 = c13161t11.f57507h;
                if (c12835r11 == null) {
                    StringBuilder sb = new StringBuilder("Dependencies of module ");
                    String str = c13161t11.getName().f53731a;
                    AbstractC10379bz0.m10864p(str, "toString(...)");
                    sb.append(str);
                    sb.append(" were not set before querying module content");
                    throw new AssertionError(sb.toString());
                }
                List list = c12835r11.f55907a;
                c13161t11.m34545G0();
                list.contains(c13161t11);
                List list2 = list;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ((C13161t11) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    InterfaceC9915Xj1 interfaceC9915Xj1 = ((C13161t11) it2.next()).f57508i;
                    AbstractC10379bz0.m10862n(interfaceC9915Xj1);
                    arrayList.add(interfaceC9915Xj1);
                }
                return new C7874pC(arrayList, "CompositeProvider@ModuleDescriptor for " + c13161t11.getName());
            default:
                return ((BM0) this.f9980b.mo3719L(GZ1.f5079i)).f1004h;
        }
    }
}

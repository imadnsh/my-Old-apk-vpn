package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: HA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0475HA {

    /* renamed from: a */
    public static final LinkedHashSet f5539a;

    static {
        Set<EnumC9931Xr1> set = EnumC9931Xr1.f18024e;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(set, 10));
        for (EnumC9931Xr1 enumC9931Xr1 : set) {
            AbstractC10379bz0.m10865q(enumC9931Xr1, "primitiveType");
            arrayList.add(GZ1.f5082l.m6438a(enumC9931Xr1.f18034a));
        }
        ArrayList m34811g1 = AbstractC8207tz.m34811g1(AbstractC8207tz.m34811g1(AbstractC8207tz.m34811g1(arrayList, FZ1.f4349f.m6763g()), FZ1.f4353h.m6763g()), FZ1.f4355j.m6763g());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = m34811g1.iterator();
        while (it.hasNext()) {
            C9576Rc0 c9576Rc0 = (C9576Rc0) it.next();
            AbstractC10379bz0.m10865q(c9576Rc0, "topLevelFqName");
            linkedHashSet.add(new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()));
        }
        f5539a = linkedHashSet;
    }
}

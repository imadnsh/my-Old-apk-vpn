package p000;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J72 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f6846a;

    /* renamed from: b */
    public final Object f6847b;

    public /* synthetic */ J72(Object obj, int i) {
        this.f6846a = i;
        this.f6847b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ig2 m7066c;
        switch (this.f6846a) {
            case 0:
                float[] fArr = ((VW0) obj).f16300a;
                YI0 yi0 = (YI0) this.f6847b;
                if (yi0.mo8553k()) {
                    AbstractC13263th0.m34729v(yi0).mo8554m(yi0, fArr);
                }
                return Ti2.f14964a;
            case 1:
                HU1 hu1 = (HU1) this.f6847b;
                Hg2 hg2 = (Hg2) obj;
                Eg2 eg2 = hg2.f5934a;
                OA0 oa0 = hg2.f5935b;
                Set set = oa0.f10710e;
                if (set != null && set.contains(eg2.mo191a())) {
                    return hu1.m3206i(oa0);
                }
                KU1 mo2810h = eg2.mo2810h();
                AbstractC10379bz0.m10864p(mo2810h, "getDefaultType(...)");
                LinkedHashSet<Eg2> linkedHashSet = new LinkedHashSet();
                Uv2.m7536z(mo2810h, mo2810h, linkedHashSet, set);
                int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(linkedHashSet, 10));
                if (m29786e0 < 16) {
                    m29786e0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
                for (Eg2 eg22 : linkedHashSet) {
                    if (set == null || !set.contains(eg22)) {
                        Set set2 = oa0.f10710e;
                        m7066c = C9695Th1.m7066c(eg22, oa0, hu1, hu1.m3207j(eg22, OA0.m5181a(oa0, null, false, set2 != null ? AbstractC11920lS1.m32221u0(set2, eg2) : AbstractC13019s81.m34095f0(eg2), null, 47)));
                    } else {
                        m7066c = Ug2.m7398k(eg22, oa0);
                    }
                    linkedHashMap.put(eg22.mo2811o(), m7066c);
                }
                Qg2 qg2 = new Qg2(new JZ1(linkedHashMap, 1));
                List upperBounds = eg2.getUpperBounds();
                AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
                C10126aS1 m3212o = hu1.m3212o(qg2, upperBounds, oa0);
                if (m3212o.f20063a.isEmpty()) {
                    return hu1.m3206i(oa0);
                }
                if (m3212o.f20063a.f5037i == 1) {
                    return (AbstractC13206tI0) AbstractC8207tz.m34813i1(m3212o);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
            default:
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) this.f6847b;
                AbstractC10379bz0.m10865q((InterfaceC12998s11) obj, "it");
                return abstractC13206tI0;
        }
    }
}

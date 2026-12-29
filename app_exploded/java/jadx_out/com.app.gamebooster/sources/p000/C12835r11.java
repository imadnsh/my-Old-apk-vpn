package p000;

import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: r11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12835r11 {

    /* renamed from: a */
    public final List f55907a;

    public C12835r11(C11620jd2 c11620jd2) {
        AbstractC10379bz0.m10865q(c11620jd2, Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH);
        C7980qn c7980qn = new C7980qn(c11620jd2.f50158a, 0);
        C7980qn c7980qn2 = new C7980qn(c11620jd2.f50159b);
        C7980qn c7980qn3 = new C7980qn(c11620jd2.f50161d, 4);
        AbstractC7457jE abstractC7457jE = c11620jd2.f50160c;
        this.f55907a = Uv2.m7484S(c7980qn, c7980qn2, c7980qn3, new C7980qn(abstractC7457jE, 2), new C7980qn(abstractC7457jE, 3), new Z71(abstractC7457jE), new Y71(abstractC7457jE));
    }

    /* renamed from: a */
    public boolean m33747a(C12655pv2 c12655pv2) {
        List list = this.f55907a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC1405VD abstractC1405VD = (AbstractC1405VD) obj;
            abstractC1405VD.getClass();
            if (abstractC1405VD.mo7600b(c12655pv2) && abstractC1405VD.mo7601c(abstractC1405VD.f16128a.mo31453g())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            C13996y80.m35989h().m35991e(Ju2.f7510a, "Work " + c12655pv2.f55187a + " constrained by " + AbstractC8207tz.m34802X0(arrayList, null, null, null, C9267Lj1.f8845J, 31));
        }
        return arrayList.isEmpty();
    }

    public C12835r11(List list) {
        this.f55907a = list;
    }
}

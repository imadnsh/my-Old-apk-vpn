package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: t60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13175t60 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ List f57542i;

    /* renamed from: j */
    public final /* synthetic */ List f57543j;

    /* renamed from: k */
    public final /* synthetic */ C13338u60 f57544k;

    /* renamed from: l */
    public final /* synthetic */ boolean f57545l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13175t60(List<String> list, List<String> list2, C13338u60 c13338u60, boolean z) {
        super(0);
        this.f57542i = list;
        this.f57543j = list2;
        this.f57544k = c13338u60;
        this.f57545l = z;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Map] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Set m34902s0 = AbstractC13386uQ1.m34902s0(AbstractC13386uQ1.m34898o0(AbstractC13386uQ1.m34894k0(AbstractC7626li.m32283b0(new InterfaceC12571pQ1[]{AbstractC8207tz.m34787I0(this.f57542i), AbstractC8207tz.m34787I0(this.f57543j)})), C13012s60.f56699i));
        C13338u60 c13338u60 = this.f57544k;
        LinkedHashMap m29450w0 = AbstractC10949fW0.m29450w0(c13338u60.f58199b);
        ArrayList arrayList = new ArrayList();
        for (Z50 z50 : Z50.m8812b()) {
            boolean m8815d = z50.m8815d(m34902s0);
            int i = AbstractC12849r60.f55946a[z50.m8813a().ordinal()];
            if (i == 1) {
                m29450w0.put(z50, Boolean.valueOf(m8815d));
            } else if (i == 2) {
                if (!m29450w0.containsKey(z50) || (this.f57545l && !c13338u60.f58200c)) {
                    m29450w0.put(z50, Boolean.valueOf(m8815d));
                } else {
                    Boolean bool = (Boolean) m29450w0.get(z50);
                    boolean booleanValue = bool != null ? bool.booleanValue() : false;
                    if (booleanValue != m8815d) {
                        arrayList.add(new C8367wQ(z50.m8814c(), m8815d, booleanValue));
                    }
                }
            }
        }
        c13338u60.f58199b = m29450w0;
        c13338u60.f58200c = true;
        return arrayList;
    }
}

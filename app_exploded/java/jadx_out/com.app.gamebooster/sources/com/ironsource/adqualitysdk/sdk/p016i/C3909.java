package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ĩ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3909 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C3906 f31156;

    public C3909(C3906 c3906) {
        this.f31156 = c3906;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean z;
        C3906 c3906 = this.f31156;
        if (c3906.f31153) {
            C4145 c4145 = c3906.f31148.f34406;
            Context context = c3906.f31152;
            C3986 c3986 = new C3986(this);
            if (c4145.f31936.get()) {
                return;
            }
            C3880s.f30895 = AbstractC4622.m20895().mo20904();
            AbstractC4364.f32631 = AbstractC4622.m20895().mo20905();
            synchronized (c4145) {
                z = c4145.f31935;
            }
            if (z) {
                AbstractC3865n.m20532(new C4240(c3986));
                return;
            }
            String str = AbstractC4429.f32828;
            ArrayList arrayList = new ArrayList(AbstractC4429.f32826.keySet());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                List<AbstractC3992> list = (List) AbstractC4429.f32826.get(str2);
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (AbstractC3992 abstractC3992 : list) {
                        if (AbstractC4429.m20770(abstractC3992)) {
                            arrayList2.add(abstractC3992);
                        }
                    }
                    linkedHashMap.put(str2, arrayList2);
                }
            }
            c4145.m20677(context, c3986, linkedHashMap);
        }
    }
}

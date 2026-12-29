package com.iab.omid.library.applovin.processor;

import android.view.View;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.internal.C3173c;
import com.iab.omid.library.applovin.processor.InterfaceC3184a;
import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3195e;
import com.iab.omid.library.applovin.utils.C3198h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.processor.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C3186c implements InterfaceC3184a {

    /* renamed from: a */
    private final InterfaceC3184a f27695a;

    public C3186c(InterfaceC3184a interfaceC3184a) {
        this.f27695a = interfaceC3184a;
    }

    /* renamed from: a */
    public ArrayList<View> m16992a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C3173c m16920c = C3173c.m16920c();
        if (m16920c != null) {
            Collection<C3152a> m16921a = m16920c.m16921a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m16921a.size() * 2) + 3);
            Iterator<C3152a> it = m16921a.iterator();
            while (it.hasNext()) {
                View m16852e = it.next().m16852e();
                if (m16852e != null && C3198h.m17094g(m16852e) && (rootView = m16852e.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m17091d = C3198h.m17091d(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C3198h.m17091d(arrayList.get(size - 1)) > m17091d) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC3184a
    /* renamed from: a */
    public JSONObject mo16987a(View view) {
        JSONObject m17044a = C3193c.m17044a(0, 0, 0, 0);
        C3193c.m17046a(m17044a, C3195e.m17070a());
        return m17044a;
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC3184a
    /* renamed from: a */
    public void mo16988a(View view, JSONObject jSONObject, InterfaceC3184a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m16992a().iterator();
        while (it.hasNext()) {
            aVar.mo16989a(it.next(), this.f27695a, jSONObject, z2);
        }
    }
}

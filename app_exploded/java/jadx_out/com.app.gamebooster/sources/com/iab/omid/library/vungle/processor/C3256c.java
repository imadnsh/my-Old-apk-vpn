package com.iab.omid.library.vungle.processor;

import android.view.View;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.internal.C3242c;
import com.iab.omid.library.vungle.processor.InterfaceC3254a;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3265e;
import com.iab.omid.library.vungle.utils.C3268h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.processor.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3256c implements InterfaceC3254a {

    /* renamed from: a */
    private final InterfaceC3254a f27863a;

    public C3256c(InterfaceC3254a interfaceC3254a) {
        this.f27863a = interfaceC3254a;
    }

    /* renamed from: a */
    public ArrayList<View> m17308a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C3242c m17233c = C3242c.m17233c();
        if (m17233c != null) {
            Collection<C3220a> m17234a = m17233c.m17234a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m17234a.size() * 2) + 3);
            Iterator<C3220a> it = m17234a.iterator();
            while (it.hasNext()) {
                View m17164e = it.next().m17164e();
                if (m17164e != null && C3268h.m17419g(m17164e) && (rootView = m17164e.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m17416d = C3268h.m17416d(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C3268h.m17416d(arrayList.get(size - 1)) > m17416d) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.vungle.processor.InterfaceC3254a
    /* renamed from: a */
    public JSONObject mo17303a(View view) {
        JSONObject m17364a = C3263c.m17364a(0, 0, 0, 0);
        C3263c.m17367a(m17364a, C3265e.m17395a());
        return m17364a;
    }

    @Override // com.iab.omid.library.vungle.processor.InterfaceC3254a
    /* renamed from: a */
    public void mo17304a(View view, JSONObject jSONObject, InterfaceC3254a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m17308a().iterator();
        while (it.hasNext()) {
            aVar.mo17305a(it.next(), this.f27863a, jSONObject, z2);
        }
    }
}

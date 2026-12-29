package com.applovin.impl;

import com.applovin.impl.sdk.C2768a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.v1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2831v1 implements C2768a.a {

    /* renamed from: a */
    private final C2782l f26108a;

    /* renamed from: b */
    private final Map f26109b = new HashMap();

    /* renamed from: c */
    private final Object f26110c = new Object();

    public C2831v1(C2782l c2782l) {
        this.f26108a = c2782l;
    }

    /* renamed from: a */
    public void m15428a(C2586g3 c2586g3) {
        if (AbstractC2501a4.m11545b(c2586g3)) {
            if (!this.f26108a.m14681f().m14229a(c2586g3, this)) {
                this.f26108a.m14650Z().destroyAd(c2586g3);
                return;
            }
            synchronized (this.f26110c) {
                try {
                    String adUnitId = c2586g3.getAdUnitId();
                    List list = (List) this.f26109b.get(adUnitId);
                    if (list == null) {
                        list = new ArrayList();
                        this.f26109b.put(adUnitId, list);
                    }
                    double m11923H = c2586g3.m11923H();
                    int i = 0;
                    while (i < list.size() && m11923H <= ((C2586g3) list.get(i)).m11923H()) {
                        i++;
                    }
                    list.add(i, c2586g3);
                    if (list.size() > ((Integer) this.f26108a.m14652a(AbstractC2833v3.f26178Q8)).intValue()) {
                        C2586g3 c2586g32 = (C2586g3) list.remove(list.size() - 1);
                        this.f26108a.m14681f().m14228a(c2586g32);
                        this.f26108a.m14650Z().destroyAd(c2586g32);
                        this.f26108a.m14637R().m12092a(C2595h2.f24259M0, c2586g32);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: b */
    public void m15429b(C2586g3 c2586g3) {
        synchronized (this.f26110c) {
            try {
                List list = (List) this.f26109b.get(c2586g3.getAdUnitId());
                if (CollectionUtils.isEmpty(list)) {
                    return;
                }
                list.remove(c2586g3);
                this.f26108a.m14681f().m14228a(c2586g3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.sdk.C2768a.a
    public void onAdExpired(InterfaceC2821u1 interfaceC2821u1) {
        C2586g3 c2586g3 = (C2586g3) interfaceC2821u1;
        this.f26108a.m14635Q();
        if (C2803p.m15039a()) {
            this.f26108a.m14635Q().m15050a("FailoverAdCacheManager", "Failover ad expired for ad unit: " + c2586g3.getAdUnitId() + ". Removing from cache");
        }
        m15429b(c2586g3);
        this.f26108a.m14650Z().destroyAd(c2586g3);
        this.f26108a.m14637R().m12092a(C2595h2.f24257L0, c2586g3);
    }

    /* renamed from: a */
    public C2586g3 m15427a(String str) {
        synchronized (this.f26110c) {
            try {
                List list = (List) this.f26109b.get(str);
                if (CollectionUtils.isEmpty(list)) {
                    return null;
                }
                return (C2586g3) list.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package com.applovin.impl.sdk.network;

import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2835v5;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class PostbackServiceImpl implements AppLovinPostbackService {

    /* renamed from: a */
    private final C2782l f25847a;

    public PostbackServiceImpl(C2782l c2782l) {
        this.f25847a = c2782l;
    }

    /* renamed from: a */
    private boolean m14887a(C2801e c2801e) {
        Map m14901i = c2801e.m14901i();
        if (m14901i == null) {
            return false;
        }
        Object obj = m14901i.get("event");
        if ("postinstall".equals(obj)) {
            obj = m14901i.get("sub_event");
        }
        return EventServiceImpl.ALLOW_PRE_INIT_EVENT_TYPES.contains(obj);
    }

    @Override // com.applovin.sdk.AppLovinPostbackService
    public void dispatchPostbackAsync(String str, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(C2801e.m14995b(this.f25847a).mo14920b(str).mo14917a(false).mo14918a(), appLovinPostbackListener);
    }

    public void dispatchPostbackRequest(C2801e c2801e, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(c2801e, C2609i6.b.OTHER, appLovinPostbackListener);
    }

    public String toString() {
        return "PostbackService{}";
    }

    public void dispatchPostbackRequest(C2801e c2801e, C2609i6.b bVar, AppLovinPostbackListener appLovinPostbackListener) {
        C2835v5 c2835v5 = new C2835v5(c2801e, bVar, this.f25847a, appLovinPostbackListener);
        c2835v5.m13517a(m14887a(c2801e));
        this.f25847a.m14706s0().m12642a((AbstractRunnableC2695n5) c2835v5, bVar);
    }
}

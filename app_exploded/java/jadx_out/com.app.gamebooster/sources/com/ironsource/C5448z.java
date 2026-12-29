package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5448z implements InterfaceC5420x7 {

    /* renamed from: a */
    private final InterfaceC4935c9 f38314a;

    public C5448z(InterfaceC4935c9 interfaceC4935c9) {
        AbstractC10379bz0.m10865q(interfaceC4935c9, "sessionDepthService");
        this.f38314a = interfaceC4935c9;
    }

    @Override // com.ironsource.InterfaceC5420x7
    /* renamed from: a */
    public void mo24683a(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "output");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C4933c7.f34672Y0, Integer.valueOf(this.f38314a.mo21298a(EnumC12072mN0.f52441c)));
        map.put("interstitial", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(C4933c7.f34672Y0, Integer.valueOf(this.f38314a.mo21298a(EnumC12072mN0.f52442d)));
        map.put(C4933c7.f34665V0, linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(C4933c7.f34672Y0, Integer.valueOf(this.f38314a.mo21298a(EnumC12072mN0.f52440b)));
        map.put("banner", linkedHashMap3);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put(C4933c7.f34672Y0, Integer.valueOf(this.f38314a.mo21298a(EnumC12072mN0.f52443e)));
        map.put("nativeAd", linkedHashMap4);
    }
}

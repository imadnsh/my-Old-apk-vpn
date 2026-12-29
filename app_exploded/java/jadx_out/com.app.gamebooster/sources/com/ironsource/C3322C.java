package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.C */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3322C implements InterfaceC3485L0 {

    /* renamed from: a */
    private final C4908b1 f28185a;

    /* renamed from: b */
    private final C3304B f28186b;

    /* renamed from: c */
    private final BaseAdAdapter<?, ?> f28187c;

    public C3322C(C4908b1 c4908b1, C3304B c3304b, BaseAdAdapter<?, ?> baseAdAdapter) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        this.f28185a = c4908b1;
        this.f28186b = c3304b;
        this.f28187c = baseAdAdapter;
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface, java.lang.Object] */
    @Override // com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        String str;
        AbstractC10379bz0.m10865q(enumC3449J0, "event");
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter<?, ?> baseAdAdapter = this.f28187c;
            String str2 = "";
            if (baseAdAdapter != null) {
                ?? networkAdapter = baseAdAdapter.getNetworkAdapter();
                AbstractC10379bz0.m10862n(networkAdapter);
                str = networkAdapter.getAdapterVersion();
            } else {
                str = "";
            }
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, str);
            BaseAdAdapter<?, ?> baseAdAdapter2 = this.f28187c;
            if (baseAdAdapter2 != null) {
                ?? networkAdapter2 = baseAdAdapter2.getNetworkAdapter();
                AbstractC10379bz0.m10862n(networkAdapter2);
                str2 = networkAdapter2.getNetworkSDKVersion();
            }
            AbstractC10379bz0.m10862n(str2);
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, str2);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(C5413x0.m24624a(this.f28185a, AbstractC8323vk.m35202m("could not get adapter version for event data ", this.f28186b.m17692x()), (String) null, 2, (Object) null));
        }
        hashMap.put("spId", this.f28186b.m17679k().m22146i());
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f28186b.m17679k().m22138a());
        hashMap.put("instanceType", Integer.valueOf(this.f28186b.m17688t()));
        String m18516k = this.f28186b.m17683o().m18516k();
        C4908b1 c4908b1 = this.f28185a;
        AbstractC10379bz0.m10862n(m18516k);
        String m21167e = c4908b1.m21167e(m18516k);
        if (!TextUtils.isEmpty(m21167e)) {
            hashMap.put("dynamicDemandSource", m21167e);
        }
        hashMap.put("sessionDepth", Integer.valueOf(this.f28186b.m17691w()));
        if (!TextUtils.isEmpty(this.f28186b.m17690v().getCustomNetwork())) {
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.f28186b.m17690v().getCustomNetwork());
        }
        return hashMap;
    }
}

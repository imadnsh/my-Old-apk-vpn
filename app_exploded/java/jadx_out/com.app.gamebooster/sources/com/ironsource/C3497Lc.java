package com.ironsource;

import android.content.Context;
import com.ironsource.C5126m4;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Lc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3497Lc implements InterfaceC3479Kc {
    @Override // com.ironsource.InterfaceC3479Kc
    /* renamed from: a */
    public void mo18889a(InterfaceC5056id interfaceC5056id) {
        AbstractC10379bz0.m10865q(interfaceC5056id, "onNetworkSDKInitListener");
        IronSourceNetwork.addInitListener(interfaceC5056id);
    }

    @Override // com.ironsource.InterfaceC3479Kc
    /* renamed from: b */
    public void mo18891b(String str) {
        AbstractC10379bz0.m10865q(str, "controllerUrl");
        SDKUtils.setControllerUrl(str);
    }

    @Override // com.ironsource.InterfaceC3479Kc
    /* renamed from: a */
    public void mo18888a(Context context, String str, String str2, Map<String, String> map) {
        AbstractC10379bz0.m10865q(context, "applicationContext");
        AbstractC10379bz0.m10865q(str, C5126m4.j.f36043g);
        AbstractC10379bz0.m10865q(str2, "userId");
        AbstractC10379bz0.m10865q(map, "initParams");
        IronSourceNetwork.initSDK(context, str, str2, map);
    }

    @Override // com.ironsource.InterfaceC3479Kc
    /* renamed from: a */
    public void mo18890a(String str) {
        AbstractC10379bz0.m10865q(str, "controllerConfig");
        SDKUtils.setControllerConfig(str);
    }

    @Override // com.ironsource.InterfaceC3479Kc
    /* renamed from: a */
    public void mo18887a(int i) {
        SDKUtils.setDebugMode(i);
    }
}

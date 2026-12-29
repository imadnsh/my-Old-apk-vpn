package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView;

/* renamed from: com.applovin.impl.sdk.nativeAd.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC2796c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f25845a;

    /* renamed from: b */
    public final /* synthetic */ Object f25846b;

    public /* synthetic */ RunnableC2796c(Object obj, int i) {
        this.f25845a = i;
        this.f25846b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25845a) {
            case 0:
                ((AppLovinVastMediaView.C2792e) this.f25846b).m14872a();
                break;
            default:
                ((AppLovinVastMediaView.ViewOnClickListenerC2793f) this.f25846b).m14875a();
                break;
        }
    }
}

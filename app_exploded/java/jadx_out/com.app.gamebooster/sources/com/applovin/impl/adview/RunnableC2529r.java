package com.applovin.impl.adview;

import com.applovin.impl.adview.AppLovinWebVideoPlayerView;

/* renamed from: com.applovin.impl.adview.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC2529r implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f23328a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinWebVideoPlayerView.C2507b f23329b;

    public /* synthetic */ RunnableC2529r(AppLovinWebVideoPlayerView.C2507b c2507b, int i) {
        this.f23328a = i;
        this.f23329b = c2507b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23328a) {
            case 0:
                this.f23329b.m11604b();
                break;
            case 1:
                this.f23329b.m11606c();
                break;
            default:
                this.f23329b.m11598a();
                break;
        }
    }
}

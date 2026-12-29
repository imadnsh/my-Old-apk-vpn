package p000;

import com.applovin.impl.AbstractC2850x2;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdDisplayListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class XA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17520a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinAdDisplayListener f17521b;

    /* renamed from: c */
    public final /* synthetic */ AppLovinAd f17522c;

    public /* synthetic */ XA2(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd, int i) {
        this.f17520a = i;
        this.f17521b = appLovinAdDisplayListener;
        this.f17522c = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17520a) {
            case 0:
                AbstractC2850x2.m15608c(this.f17521b, this.f17522c);
                break;
            default:
                AbstractC2850x2.m15617d(this.f17521b, this.f17522c);
                break;
        }
    }
}

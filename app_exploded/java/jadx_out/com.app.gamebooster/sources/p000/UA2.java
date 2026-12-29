package p000;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.sdk.AppLovinAd;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class UA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f15270a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinAdViewEventListener f15271b;

    /* renamed from: c */
    public final /* synthetic */ AppLovinAd f15272c;

    /* renamed from: d */
    public final /* synthetic */ AppLovinAdView f15273d;

    public /* synthetic */ UA2(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, int i) {
        this.f15270a = i;
        this.f15271b = appLovinAdViewEventListener;
        this.f15272c = appLovinAd;
        this.f15273d = appLovinAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15270a) {
            case 0:
                AbstractC2850x2.m15614d(this.f15271b, this.f15272c, this.f15273d);
                break;
            case 1:
                AbstractC2850x2.m15622e(this.f15271b, this.f15272c, this.f15273d);
                break;
            default:
                AbstractC2850x2.m15628f(this.f15271b, this.f15272c, this.f15273d);
                break;
        }
    }
}

package p000;

import com.applovin.impl.AbstractC2850x2;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class SA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f13727a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinAdRewardListener f13728b;

    /* renamed from: c */
    public final /* synthetic */ AppLovinAd f13729c;

    /* renamed from: d */
    public final /* synthetic */ Map f13730d;

    public /* synthetic */ SA2(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map, int i) {
        this.f13727a = i;
        this.f13728b = appLovinAdRewardListener;
        this.f13729c = appLovinAd;
        this.f13730d = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13727a) {
            case 0:
                AbstractC2850x2.m15626e(this.f13728b, this.f13729c, this.f13730d);
                break;
            case 1:
                AbstractC2850x2.m15618d(this.f13728b, this.f13729c, this.f13730d);
                break;
            default:
                AbstractC2850x2.m15631f(this.f13728b, this.f13729c, this.f13730d);
                break;
        }
    }
}

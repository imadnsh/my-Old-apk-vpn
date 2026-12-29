package p000;

import com.applovin.impl.AbstractC2850x2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class WA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f16781a;

    /* renamed from: b */
    public final /* synthetic */ boolean f16782b;

    /* renamed from: c */
    public final /* synthetic */ MaxNativeAdListener f16783c;

    /* renamed from: d */
    public final /* synthetic */ MaxAd f16784d;

    public /* synthetic */ WA2(boolean z, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd, int i) {
        this.f16781a = i;
        this.f16782b = z;
        this.f16783c = maxNativeAdListener;
        this.f16784d = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16781a) {
            case 0:
                AbstractC2850x2.m15578a(this.f16782b, this.f16783c, this.f16784d);
                break;
            default:
                AbstractC2850x2.m15603b(this.f16782b, this.f16783c, this.f16784d);
                break;
        }
    }
}

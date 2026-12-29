package p000;

import com.applovin.mediation.MaxAdFormat;
import com.applovin.reactnative.AppLovinMAXModuleImpl;

/* renamed from: xg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC8452xg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f60507a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinMAXModuleImpl f60508b;

    /* renamed from: c */
    public final /* synthetic */ MaxAdFormat f60509c;

    /* renamed from: d */
    public final /* synthetic */ String f60510d;

    public /* synthetic */ RunnableC8452xg(int i, MaxAdFormat maxAdFormat, AppLovinMAXModuleImpl appLovinMAXModuleImpl, String str) {
        this.f60507a = i;
        this.f60508b = appLovinMAXModuleImpl;
        this.f60509c = maxAdFormat;
        this.f60510d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f60507a) {
            case 0:
                this.f60508b.lambda$hideAdView$10(this.f60509c, this.f60510d);
                break;
            case 1:
                this.f60508b.lambda$stopAutoRefresh$16(this.f60509c, this.f60510d);
                break;
            case 2:
                this.f60508b.lambda$startAutoRefresh$15(this.f60509c, this.f60510d);
                break;
            case 3:
                this.f60508b.lambda$showAdView$9(this.f60509c, this.f60510d);
                break;
            default:
                this.f60508b.lambda$destroyAdView$11(this.f60509c, this.f60510d);
                break;
        }
    }
}

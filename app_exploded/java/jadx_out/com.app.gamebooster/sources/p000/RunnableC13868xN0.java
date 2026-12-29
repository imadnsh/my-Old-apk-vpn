package p000;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;

/* renamed from: xN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC13868xN0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f60327a;

    /* renamed from: b */
    public final /* synthetic */ LevelPlayNativeAd f60328b;

    /* renamed from: c */
    public final /* synthetic */ AdInfo f60329c;

    public /* synthetic */ RunnableC13868xN0(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo, int i) {
        this.f60327a = i;
        this.f60328b = levelPlayNativeAd;
        this.f60329c = adInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f60327a) {
            case 0:
                LevelPlayNativeAd.m22481a(this.f60328b, this.f60329c);
                break;
            default:
                LevelPlayNativeAd.m22485b(this.f60328b, this.f60329c);
                break;
        }
    }
}

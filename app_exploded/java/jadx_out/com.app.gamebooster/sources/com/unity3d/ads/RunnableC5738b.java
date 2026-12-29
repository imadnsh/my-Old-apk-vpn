package com.unity3d.ads;

/* renamed from: com.unity3d.ads.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC5738b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f41352a;

    /* renamed from: b */
    public final /* synthetic */ LoadListener f41353b;

    /* renamed from: c */
    public final /* synthetic */ Throwable f41354c;

    public /* synthetic */ RunnableC5738b(LoadListener loadListener, Throwable th, int i) {
        this.f41352a = i;
        this.f41353b = loadListener;
        this.f41354c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f41352a) {
            case 0:
                InterstitialAd$Companion$load$2.invokeSuspend$lambda$3$lambda$2(this.f41353b, this.f41354c);
                break;
            case 1:
                RewardedAd$Companion$load$2.invokeSuspend$lambda$3$lambda$2(this.f41353b, this.f41354c);
                break;
            default:
                RewardedOffersAd$Companion$load$2.invokeSuspend$lambda$3$lambda$2(this.f41353b, this.f41354c);
                break;
        }
    }
}

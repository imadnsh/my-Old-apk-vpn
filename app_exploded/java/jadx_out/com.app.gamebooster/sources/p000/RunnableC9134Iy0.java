package p000;

import com.unity3d.ads.InterstitialAd;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.RewardedAd;
import com.unity3d.ads.RewardedOffersAd;

/* renamed from: Iy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC9134Iy0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f6771a;

    /* renamed from: b */
    public final /* synthetic */ LoadListener f6772b;

    public /* synthetic */ RunnableC9134Iy0(LoadListener loadListener, int i) {
        this.f6771a = i;
        this.f6772b = loadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6771a) {
            case 0:
                InterstitialAd.Companion.load$lambda$0(this.f6772b);
                break;
            case 1:
                RewardedAd.Companion.load$lambda$0(this.f6772b);
                break;
            default:
                RewardedOffersAd.Companion.load$lambda$0(this.f6772b);
                break;
        }
    }
}

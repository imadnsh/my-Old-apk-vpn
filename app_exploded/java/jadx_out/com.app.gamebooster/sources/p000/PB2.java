package p000;

import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PB2 extends FullScreenContentCallback {

    /* renamed from: a */
    public final AbstractAdViewAdapter f11406a;

    /* renamed from: b */
    public final MediationInterstitialListener f11407b;

    public PB2(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.f11406a = abstractAdViewAdapter;
        this.f11407b = mediationInterstitialListener;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        this.f11407b.onAdClosed(this.f11406a);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        this.f11407b.onAdOpened(this.f11406a);
    }
}

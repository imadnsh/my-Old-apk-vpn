package p000;

import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzd;
import com.google.android.gms.ads.formats.zze;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.internal.ads.zzbny;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TB2 extends AdListener implements zzg, zze, zzd {

    /* renamed from: a */
    public final AbstractAdViewAdapter f14542a;

    /* renamed from: b */
    public final MediationNativeListener f14543b;

    public TB2(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
        this.f14542a = abstractAdViewAdapter;
        this.f14543b = mediationNativeListener;
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        this.f14543b.onAdClicked(this.f14542a);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.f14543b.onAdClosed(this.f14542a);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f14543b.onAdFailedToLoad(this.f14542a, loadAdError);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        this.f14543b.onAdImpression(this.f14542a);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.f14543b.onAdOpened(this.f14542a);
    }

    @Override // com.google.android.gms.ads.formats.zzg
    public final void zza(UnifiedNativeAd unifiedNativeAd) {
        C11885lB2 c11885lB2 = new C11885lB2();
        c11885lB2.setHeadline(unifiedNativeAd.zza());
        c11885lB2.setImages(unifiedNativeAd.zzb());
        c11885lB2.setBody(unifiedNativeAd.zzc());
        c11885lB2.setIcon(unifiedNativeAd.zzd());
        c11885lB2.setCallToAction(unifiedNativeAd.zze());
        c11885lB2.setAdvertiser(unifiedNativeAd.zzf());
        c11885lB2.setStarRating(unifiedNativeAd.zzg());
        c11885lB2.setStore(unifiedNativeAd.zzh());
        c11885lB2.setPrice(unifiedNativeAd.zzi());
        c11885lB2.zzb(unifiedNativeAd.zzk());
        c11885lB2.setOverrideImpressionRecording(true);
        c11885lB2.setOverrideClickHandling(true);
        c11885lB2.zza(unifiedNativeAd.zzj());
        this.f14543b.onAdLoaded(this.f14542a, c11885lB2);
    }

    @Override // com.google.android.gms.ads.formats.zze
    public final void zzb(zzbny zzbnyVar) {
        this.f14543b.zzc(this.f14542a, zzbnyVar);
    }

    @Override // com.google.android.gms.ads.formats.zzd
    public final void zzc(zzbny zzbnyVar, String str) {
        this.f14543b.zzd(this.f14542a, zzbnyVar, str);
    }
}

package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: com.applovin.impl.b3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2536b3 extends MaxNativeAdListener implements MaxAdRevenueListener {

    /* renamed from: a */
    private final int f23347a;

    /* renamed from: b */
    private final MaxNativeAdLoader f23348b;

    /* renamed from: c */
    private final Queue f23349c = new LinkedList();

    /* renamed from: d */
    private boolean f23350d = false;

    /* renamed from: e */
    private final Object f23351e = new Object();

    /* renamed from: f */
    private a f23352f;

    /* renamed from: com.applovin.impl.b3$a */
    public interface a {
        void onAdRevenuePaid(MaxAd maxAd);

        void onNativeAdClicked(MaxAd maxAd);

        void onNativeAdLoadFailed(String str, MaxError maxError);

        void onNativeAdLoaded();
    }

    public C2536b3(MaxAdPlacerSettings maxAdPlacerSettings, Context context, a aVar) {
        this.f23347a = maxAdPlacerSettings.getMaxPreloadedAdCount();
        this.f23352f = aVar;
        MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(maxAdPlacerSettings.getAdUnitId(), context);
        this.f23348b = maxNativeAdLoader;
        maxNativeAdLoader.setNativeAdListener(this);
        maxNativeAdLoader.setRevenueListener(this);
        maxNativeAdLoader.setPlacement(maxAdPlacerSettings.getPlacement());
        maxNativeAdLoader.setLocalExtraParameter(MaxNativeAdLoaderImpl.KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE, EnumC2602i.NATIVE_AD_PLACER);
    }

    /* renamed from: a */
    public void m11838a(MaxAd maxAd) {
        this.f23348b.destroy(maxAd);
    }

    /* renamed from: b */
    public MaxAd m11840b() {
        MaxAd maxAd;
        synchronized (this.f23351e) {
            maxAd = null;
            while (!this.f23349c.isEmpty() && (maxAd == null || maxAd.getNativeAd().isExpired())) {
                try {
                    maxAd = (MaxAd) this.f23349c.remove();
                } catch (Throwable th) {
                    throw th;
                }
            }
            m11843e();
        }
        return maxAd;
    }

    /* renamed from: c */
    public void m11841c() {
        this.f23352f = null;
        m11837a();
        this.f23348b.destroy();
    }

    /* renamed from: d */
    public boolean m11842d() {
        boolean z;
        synchronized (this.f23351e) {
            z = !this.f23349c.isEmpty();
        }
        return z;
    }

    /* renamed from: e */
    public void m11843e() {
        synchronized (this.f23351e) {
            try {
                if (!this.f23350d && this.f23349c.size() < this.f23347a) {
                    this.f23350d = true;
                    this.f23348b.loadAd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        a aVar = this.f23352f;
        if (aVar != null) {
            aVar.onAdRevenuePaid(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdClicked(MaxAd maxAd) {
        a aVar = this.f23352f;
        if (aVar != null) {
            aVar.onNativeAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        a aVar = this.f23352f;
        if (aVar != null) {
            aVar.onNativeAdLoadFailed(str, maxError);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        synchronized (this.f23351e) {
            this.f23349c.add(maxAd);
            this.f23350d = false;
            m11843e();
        }
        a aVar = this.f23352f;
        if (aVar != null) {
            aVar.onNativeAdLoaded();
        }
    }

    /* renamed from: a */
    public void m11837a() {
        synchronized (this.f23351e) {
            try {
                Iterator it = this.f23349c.iterator();
                while (it.hasNext()) {
                    m11838a((MaxAd) it.next());
                }
                this.f23349c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public boolean m11839a(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        return this.f23348b.render(maxNativeAdView, maxAd);
    }
}

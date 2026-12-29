package com.ironsource.mediationsdk;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.C4910b3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5165i extends AbstractC5138a<BannerAdListener> implements BannerSmashListener {
    public C5165i(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, UUID uuid) {
        super(abstractAdapter, networkSettings, IronSource.EnumC5137a.BANNER, uuid);
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: a */
    public void mo22455a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        Integer num = adData.getInt("instanceType");
        C5175o c5175o = (C5175o) adData.getAdUnitData().get(C4910b3.f34530t);
        if (c5175o == null) {
            IronLog.INTERNAL.error(m22453a("Banner layout is null, cannot load banner ad"));
            if (this.f36128b.get() != null) {
                ((BannerAdListener) this.f36128b.get()).onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, IronSourceError.ERROR_BN_LOAD_NO_CONFIG, "Banner layout is null");
                return;
            }
            return;
        }
        if (num == null || num.intValue() != 1) {
            this.f36127a.loadBannerForBidding(jSONObject, jSONObject2, adData.getServerData(), c5175o.getSize(), this);
        } else {
            this.f36127a.loadBanner(jSONObject, jSONObject2, c5175o.getSize(), this);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: b */
    public IronSource.EnumC5137a mo22457b() {
        return IronSource.EnumC5137a.BANNER;
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: c */
    public void mo22459c(JSONObject jSONObject) {
        this.f36127a.onBannerViewBound(jSONObject);
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: d */
    public void mo22460d(JSONObject jSONObject) {
        this.f36127a.onBannerViewWillBind(jSONObject);
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        if (this.f36128b.get() != null) {
            ((BannerAdListener) this.f36128b.get()).onAdClicked();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        if (this.f36128b.get() != null) {
            ((BannerAdListener) this.f36128b.get()).onAdLeftApplication();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose(m22453a("error = " + ironSourceError));
        if (this.f36128b.get() != null) {
            ((BannerAdListener) this.f36128b.get()).onAdLoadFailed(m22776a(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        onBannerAdLoaded(view, layoutParams, new HashMap());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        if (this.f36128b.get() != null) {
            ((BannerAdListener) this.f36128b.get()).onAdScreenDismissed();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        if (this.f36128b.get() != null) {
            ((BannerAdListener) this.f36128b.get()).onAdScreenPresented();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        onBannerAdShown(new HashMap());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams, Map<String, Object> map) {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        if (this.f36128b.get() != null) {
            ((BannerAdListener) this.f36128b.get()).onAdLoadSuccess(view, layoutParams, map);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown(Map<String, Object> map) {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        if (this.f36128b.get() != null) {
            ((BannerAdListener) this.f36128b.get()).onAdOpened(map);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: a */
    public void mo22454a(JSONObject jSONObject) {
        this.f36127a.destroyBanner(jSONObject);
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: a */
    public void mo22456a(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        this.f36127a.collectBannerBiddingData(jSONObject, jSONObject2, biddingDataCallback);
    }

    /* renamed from: a */
    public boolean m22776a(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 606;
    }
}

package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.UUID;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.mediationsdk.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5178r extends AbstractC5138a<NativeAdListener> implements NativeAdSmashListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5178r(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, UUID uuid) {
        super(abstractAdapter, networkSettings, IronSource.EnumC5137a.NATIVE_AD, uuid);
        AbstractC10379bz0.m10865q(uuid, "adUnitObjectId");
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: a */
    public void mo22455a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        AbstractC10379bz0.m10865q(jSONObject2, "adUnitData");
        AbstractC10379bz0.m10865q(adData, "adData");
        Integer num = adData.getInt("instanceType");
        if (num == null || num.intValue() != 1) {
            this.f36127a.loadNativeAdForBidding(jSONObject, jSONObject2, adData.getServerData(), this);
        } else {
            this.f36127a.loadNativeAd(jSONObject, jSONObject2, this);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: b */
    public IronSource.EnumC5137a mo22457b() {
        return IronSource.EnumC5137a.NATIVE_AD;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener
    public void onNativeAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        NativeAdListener nativeAdListener = (NativeAdListener) this.f36128b.get();
        if (nativeAdListener != null) {
            nativeAdListener.onAdClicked();
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener
    public void onNativeAdInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener
    public void onNativeAdInitSuccess() {
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener
    public void onNativeAdLoadFailed(IronSourceError ironSourceError) {
        String str;
        IronLog.ADAPTER_CALLBACK.verbose(m22453a("error = " + ironSourceError));
        int errorCode = ironSourceError != null ? ironSourceError.getErrorCode() : 1000;
        if (ironSourceError == null || (str = ironSourceError.getErrorMessage()) == null) {
            str = "";
        }
        if (this.f36128b.get() != null) {
            AdapterErrorType adapterErrorType = m22975a(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL;
            NativeAdListener nativeAdListener = (NativeAdListener) this.f36128b.get();
            if (nativeAdListener != null) {
                nativeAdListener.onAdLoadFailed(adapterErrorType, errorCode, str);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener
    public void onNativeAdLoaded(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        AbstractC10379bz0.m10865q(adapterNativeAdData, "adapterNativeAdData");
        AbstractC10379bz0.m10865q(adapterNativeAdViewBinder, "nativeAdViewBinder");
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        NativeAdListener nativeAdListener = (NativeAdListener) this.f36128b.get();
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadSuccess(adapterNativeAdData, adapterNativeAdViewBinder);
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener
    public void onNativeAdShown() {
        IronLog.ADAPTER_CALLBACK.verbose(m22452a());
        NativeAdListener nativeAdListener = (NativeAdListener) this.f36128b.get();
        if (nativeAdListener != null) {
            nativeAdListener.onAdOpened();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: a */
    public void mo22454a(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        this.f36127a.destroyNativeAd(jSONObject);
    }

    @Override // com.ironsource.mediationsdk.AbstractC5138a
    /* renamed from: a */
    public void mo22456a(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        AbstractC10379bz0.m10865q(biddingDataCallback, "biddingDataCallback");
        AbstractAdapter abstractAdapter = this.f36127a;
        AbstractC10379bz0.m10862n(jSONObject);
        abstractAdapter.collectNativeAdBiddingData(jSONObject, jSONObject2, biddingDataCallback);
    }

    /* renamed from: a */
    private final boolean m22975a(IronSourceError ironSourceError) {
        return ironSourceError != null && ironSourceError.getErrorCode() == 706;
    }
}

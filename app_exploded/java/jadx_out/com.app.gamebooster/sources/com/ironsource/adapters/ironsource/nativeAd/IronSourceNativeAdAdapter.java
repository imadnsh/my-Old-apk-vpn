package com.ironsource.adapters.ironsource.nativeAd;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3327C4;
import com.ironsource.C3600R8;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.ironsource.adapters.ironsource.IronSourceAdapter;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.RunnableC1397V5;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IronSourceNativeAdAdapter extends AbstractNativeAdAdapter<IronSourceAdapter> {
    private C3600R8 nativeAd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IronSourceNativeAdAdapter(IronSourceAdapter ironSourceAdapter) {
        super(ironSourceAdapter);
        AbstractC10379bz0.m10865q(ironSourceAdapter, C4933c7.f34663U1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadNativeAdForBidding$lambda$0(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String str) {
        try {
            C3600R8 m19471a = C3600R8.f29712j.m19471a();
            m19471a.mo19465a(new IronSourceNativeAdListener(new IronSourceNativeAdViewBinder(m19471a, ironSourceNativeAdAdapter.getNativeAdProperties(jSONObject)), nativeAdSmashListener));
            Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            JSONObject prepareLoadParams = ironSourceNativeAdAdapter.prepareLoadParams(jSONObject, str);
            AbstractC10379bz0.m10862n(currentActiveActivity);
            m19471a.mo19464a(currentActiveActivity, prepareLoadParams);
            ironSourceNativeAdAdapter.nativeAd = m19471a;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            nativeAdSmashListener.onNativeAdLoadFailed(new IronSourceError(510, AbstractC8323vk.m35202m("IronSourceAdapter loadNativeAd exception ", e.getMessage())));
        }
    }

    private final JSONObject prepareLoadParams(JSONObject jSONObject, String str) {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put("demandSourceName", getAdapter().getDemandSourceName(jSONObject)).put(C5126m4.f35753s, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION).put("inAppBidding", true).put(getAdapter().ADM_KEY, C5142d.m22568b().m22570a(str));
        HashMap<String, String> initParams = getAdapter().getInitParams();
        AbstractC10379bz0.m10862n(initParams);
        for (Map.Entry<String, String> entry : initParams.entrySet()) {
            put.put(entry.getKey(), entry.getValue());
        }
        AbstractC10379bz0.m10862n(put);
        return put;
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter, com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public void destroyNativeAd(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        C3600R8 c3600r8 = this.nativeAd;
        if (c3600r8 != null) {
            c3600r8.mo19463a();
        }
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter, com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public Map<String, Object> getNativeAdBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        return new HashMap();
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter, com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public void initNativeAdForBidding(String str, String str2, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        AbstractC10379bz0.m10865q(nativeAdSmashListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        getAdapter().initSDK(str, jSONObject);
        nativeAdSmashListener.onNativeAdInitSuccess();
    }

    @Override // com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter, com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface
    public void loadNativeAdForBidding(JSONObject jSONObject, JSONObject jSONObject2, String str, NativeAdSmashListener nativeAdSmashListener) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        AbstractC10379bz0.m10865q(nativeAdSmashListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        postOnUIThread(new RunnableC1397V5(this, jSONObject, nativeAdSmashListener, str, 8));
    }
}

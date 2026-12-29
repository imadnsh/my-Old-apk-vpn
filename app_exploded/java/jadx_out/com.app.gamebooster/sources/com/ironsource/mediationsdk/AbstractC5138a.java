package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3315Ba;
import com.ironsource.C3751Zf;
import com.ironsource.InterfaceC3434I3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import java.lang.ref.WeakReference;
import java.util.UUID;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.mediationsdk.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC5138a<Listener extends AdapterAdListener> extends BaseAdAdapter<C5179s, Listener> implements AdapterAdFullScreenInterface<Listener>, AdapterBannerInterface<Listener>, AdapterNativeAdInterface<Listener>, AdapterBindAdViewInterface, InterfaceC3434I3 {

    /* renamed from: a */
    protected AbstractAdapter f36127a;

    /* renamed from: b */
    protected WeakReference<Listener> f36128b;

    public AbstractC5138a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, UUID uuid) {
        super(C3751Zf.m20366a(enumC5137a), networkSettings, uuid);
        this.f36128b = new WeakReference<>(null);
        this.f36127a = abstractAdapter;
    }

    /* renamed from: a */
    public static AbstractC5138a<?> m22449a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, UUID uuid) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return new C5183v(abstractAdapter, networkSettings, uuid);
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return new C5174n(abstractAdapter, networkSettings, uuid);
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return new C5165i(abstractAdapter, networkSettings, uuid);
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return new C5178r(abstractAdapter, networkSettings, uuid);
        }
        IronLog.INTERNAL.error("ad unit not supported - " + enumC5137a);
        return null;
    }

    /* renamed from: a */
    public abstract void mo22455a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData);

    /* renamed from: b */
    public abstract IronSource.EnumC5137a mo22457b();

    /* renamed from: b */
    public boolean mo22458b(JSONObject jSONObject) {
        m22451b("isAdAvailable");
        return false;
    }

    /* renamed from: c */
    public void mo22459c(JSONObject jSONObject) {
        m22451b("onAdViewWillBind");
    }

    @Override // com.ironsource.InterfaceC3434I3
    public void collectBiddingData(AdData adData, Context context, BiddingDataCallback biddingDataCallback) {
        mo22456a(C3315Ba.m17841a(adData.getConfiguration()), C3315Ba.m17841a(adData.getAdUnitData()), biddingDataCallback);
    }

    /* renamed from: d */
    public void mo22460d(JSONObject jSONObject) {
        m22451b("onAdViewWillBind");
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface
    public void destroyAd(AdData adData) {
        mo22454a(C3315Ba.m17841a(adData.getConfiguration()));
    }

    /* renamed from: e */
    public void mo22461e(JSONObject jSONObject) {
        m22451b(C5607h.f39748aj);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public boolean isAdAvailable(AdData adData) {
        return mo22458b(C3315Ba.m17841a(adData.getConfiguration()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface
    public void loadAd(AdData adData, Context context, Listener listener) {
        m22450a(adData, listener);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface
    public void onAdViewBound(AdData adData) {
        mo22459c(C3315Ba.m17841a(adData.getConfiguration()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface
    public void onAdViewWillBind(AdData adData) {
        mo22460d(C3315Ba.m17841a(adData.getConfiguration()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public void showAd(AdData adData, Activity activity, Listener listener) {
        this.f36128b = new WeakReference<>(listener);
        mo22461e(C3315Ba.m17841a(adData.getConfiguration()));
    }

    /* renamed from: b */
    private void m22451b(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Method '", str, "' is not supported for ");
        m4597n.append(getClass().getName());
        ironLog.error(m22453a(m4597n.toString()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface
    public void loadAd(AdData adData, Activity activity, ISBannerSize iSBannerSize, Listener listener) {
        m22450a(adData, listener);
    }

    /* renamed from: a */
    public void mo22454a(JSONObject jSONObject) {
        m22451b("destroyAd");
    }

    /* renamed from: a */
    public void mo22456a(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        m22451b("collectBiddingData");
    }

    /* renamed from: a */
    public String m22453a(String str) {
        String enumC5137a = mo22457b().toString();
        return TextUtils.isEmpty(str) ? enumC5137a : AbstractC8323vk.m35212w(enumC5137a, " - ", str);
    }

    /* renamed from: a */
    public String m22452a() {
        return m22453a((String) null);
    }

    /* renamed from: a */
    private void m22450a(AdData adData, Listener listener) {
        this.f36128b = new WeakReference<>(listener);
        mo22455a(C3315Ba.m17841a(adData.getConfiguration()), C3315Ba.m17841a(adData.getAdUnitData()), adData);
    }
}

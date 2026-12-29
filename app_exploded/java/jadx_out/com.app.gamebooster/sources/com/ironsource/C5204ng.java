package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.C5175o;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13814x12;
import p000.AbstractC6490eM;
import p000.AbstractC8207tz;

/* renamed from: com.ironsource.ng */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5204ng {

    /* renamed from: a */
    public static final C5204ng f36792a = new C5204ng();

    private C5204ng() {
    }

    /* renamed from: a */
    public final String m23170a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return C3647U1.m19828a(context, m23184c(context));
    }

    /* renamed from: b */
    public final String m23181b(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return C3647U1.m19832b(context, m23184c(context));
    }

    /* renamed from: c */
    public final String m23184c(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return C3647U1.m19839g(context);
    }

    /* renamed from: d */
    public final ConcurrentHashMap<String, List<String>> m23186d() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.putAll(C5141c.m22536c().m22562e());
        concurrentHashMap.putAll(C3387Fa.m18352b().m18357c());
        return concurrentHashMap;
    }

    /* renamed from: e */
    public final void m23187e() {
        C5176p.m22887g().m22903G();
    }

    /* renamed from: a */
    public final JSONObject m23174a(boolean z) {
        JSONObject m23043b = IronSourceUtils.m23043b(z);
        AbstractC10379bz0.m10864p(m23043b, "getMediationAdditionalData(...)");
        return m23043b;
    }

    /* renamed from: b */
    public final JSONObject m23182b() {
        JSONObject m20346b = C3742Z6.m20342a().m20346b();
        AbstractC10379bz0.m10864p(m20346b, "toJSON(...)");
        return m20346b;
    }

    /* renamed from: c */
    public final JSONObject m23185c() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            ConcurrentHashMap<String, AdapterBaseWrapper> m22563f = C5141c.m22536c().m22563f();
            AbstractC10379bz0.m10862n(m22563f);
            for (Map.Entry<String, AdapterBaseWrapper> entry : m22563f.entrySet()) {
                if (entry.getValue().getAdapterBaseInterface() != null) {
                    C5204ng c5204ng = f36792a;
                    String key = entry.getKey();
                    AbstractC10379bz0.m10864p(key, "<get-key>(...)");
                    String m23173a = c5204ng.m23173a(key);
                    AdapterBaseInterface adapterBaseInterface = entry.getValue().getAdapterBaseInterface();
                    AbstractC10379bz0.m10864p(adapterBaseInterface, "getAdapterBaseInterface(...)");
                    String adapterVersion = adapterBaseInterface.getAdapterVersion();
                    AbstractC10379bz0.m10864p(adapterVersion, "getAdapterVersion(...)");
                    jsonObjectInit.putOpt(m23173a, c5204ng.m23166a(adapterVersion, adapterBaseInterface.getNetworkSDKVersion()));
                }
            }
            return jsonObjectInit;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return jsonObjectInit;
        }
    }

    /* renamed from: a */
    public final void m23178a(InterfaceC5348tb interfaceC5348tb) {
        C5345t8.m24245a().m24276b(interfaceC5348tb);
    }

    /* renamed from: b */
    public final LevelPlayAdSize m23180b(String str, int i, int i2) {
        if (str != null && str.length() != 0 && !str.equals(C5166j.f36417f)) {
            if (str.equals(C5166j.f36414c)) {
                return LevelPlayAdSize.MEDIUM_RECTANGLE;
            }
            return AbstractC6490eM.m29092v(str);
        }
        return AbstractC6490eM.m29094w(i, i2);
    }

    /* renamed from: a */
    public final void m23175a(InterfaceC3388Fb interfaceC3388Fb) {
        C4978ee.m21604a().m21641b(interfaceC3388Fb);
    }

    /* renamed from: a */
    public final void m23177a(InterfaceC3656Ua interfaceC3656Ua) {
        C3559P2.m19272a().m19298b(interfaceC3656Ua);
    }

    /* renamed from: a */
    public final int m23167a() {
        return C4957dc.f34873x.m21537d().mo20255a().mo19132c();
    }

    /* renamed from: a */
    public final String m23171a(C3336Cd c3336Cd) {
        String m18020c;
        return (c3336Cd == null || (m18020c = c3336Cd.m18020c()) == null) ? new String() : m18020c;
    }

    /* renamed from: a */
    public final String m23172a(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, "networkSettings");
        String providerDefaultInstance = networkSettings.getProviderDefaultInstance();
        return providerDefaultInstance == null ? new String() : providerDefaultInstance;
    }

    /* renamed from: a */
    public final boolean m23179a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(networkSettings, "networkSettings");
        AbstractC10379bz0.m10865q(enumC5137a, "adUnit");
        return networkSettings.isBidder(enumC5137a);
    }

    /* renamed from: a */
    public final ISBannerSize m23168a(String str, int i, int i2) {
        return new ISBannerSize(str, i, i2);
    }

    /* renamed from: b */
    public final void m23183b(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        IronLog.INTERNAL.error(str);
    }

    /* renamed from: a */
    public final C5175o m23169a(Activity activity, ISBannerSize iSBannerSize) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(iSBannerSize, "size");
        C5175o m22918b = C5176p.m22887g().m22918b(activity, iSBannerSize);
        AbstractC10379bz0.m10864p(m22918b, "createBanner(...)");
        return m22918b;
    }

    /* renamed from: a */
    public final void m23176a(EnumC3544O5 enumC3544O5, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(enumC3544O5, "event");
        AbstractC10379bz0.m10865q(jSONObject, "data");
        C3301Ae.m17652i().mo17760a(new C3526N5(enumC3544O5, jSONObject));
    }

    /* renamed from: a */
    private final JSONObject m23166a(String str, String str2) {
        return new JSONObject(AbstractC10949fW0.m29437j0(new Pair(C5021gg.f35124b, str), new Pair("sdkVersion", str2)));
    }

    /* renamed from: a */
    public final String m23173a(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        try {
            if (!AbstractC13814x12.m35631y0(str, "-", false)) {
                return !AbstractC13814x12.m35631y0(str, "_", false) ? str : (String) AbstractC8207tz.m34795Q0(AbstractC13814x12.m35612X0(str, new String[]{"_"}, 6));
            }
            String str2 = (String) AbstractC8207tz.m34804Z0(AbstractC13814x12.m35612X0(str, new String[]{"-"}, 6));
            return !AbstractC13814x12.m35631y0(str2, "_", false) ? str2 : (String) AbstractC8207tz.m34795Q0(AbstractC13814x12.m35612X0(str2, new String[]{"_"}, 6));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.getMessage());
            return str;
        }
    }
}

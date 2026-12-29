package com.applovin.impl;

import android.net.Uri;
import android.text.format.Formatter;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinAdSize;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.j2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2615j2 {
    /* renamed from: a */
    public static Map m12719a(AppLovinAdImpl appLovinAdImpl) {
        HashMap hashMap = new HashMap(10);
        if (appLovinAdImpl != null) {
            CollectionUtils.putStringIfValid(CreativeInfo.f40164aT, appLovinAdImpl.getAdDomain(), hashMap);
            CollectionUtils.putStringIfValid(CreativeInfo.f40174c, String.valueOf(appLovinAdImpl.getAdIdNumber()), hashMap);
            MaxAdFormat m15265d = appLovinAdImpl.getAdZone().m15265d();
            CollectionUtils.putStringIfValid("ad_format", m15265d != null ? m15265d.getLabel() : null, hashMap);
            CollectionUtils.putStringIfValid("ad_zone_id", appLovinAdImpl.getAdZone().m15266e(), hashMap);
            CollectionUtils.putStringIfValid("clcode", appLovinAdImpl.getClCode(), hashMap);
            CollectionUtils.putStringIfValid("dsp_id", appLovinAdImpl.getDspId(), hashMap);
            CollectionUtils.putStringIfValid("dsp_name", appLovinAdImpl.getDspName(), hashMap);
            CollectionUtils.putStringIfValid("ad_size", appLovinAdImpl.getSize().getLabel(), hashMap);
            CollectionUtils.putStringIfValid("ad_event_id", appLovinAdImpl.getMediationServeId(), hashMap);
            CollectionUtils.putStringIfValid("is_omsdk_enabled", String.valueOf(appLovinAdImpl.isOpenMeasurementEnabled()), hashMap);
            if (appLovinAdImpl instanceof AbstractC2770b) {
                AbstractC2770b abstractC2770b = (AbstractC2770b) appLovinAdImpl;
                CollectionUtils.putStringIfValid("is_persisted_ad", String.valueOf(abstractC2770b.mo14255z0()), hashMap);
                CollectionUtils.putStringIfValid("template_stage_info", String.valueOf(abstractC2770b.m14360b0()), hashMap);
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    public static String m12723b(AbstractC2770b abstractC2770b) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "reshow_count", abstractC2770b.m14334T());
        JsonUtils.putInt(jSONObject, "reshow_count_from_render_process_gone", abstractC2770b.m14336U());
        return jSONObject.toString();
    }

    /* renamed from: a */
    public static Map m12720a(AbstractC2770b abstractC2770b) {
        HashMap hashMap = new HashMap();
        if (abstractC2770b != null) {
            C2782l sdk = abstractC2770b.getSdk();
            if (((Boolean) sdk.m14652a(C2548c5.f23510L)).booleanValue()) {
                HashMap hashMap2 = new HashMap();
                Iterator it = new ArrayList(abstractC2770b.m14383m().keySet()).iterator();
                while (it.hasNext()) {
                    String path = Uri.parse((String) it.next()).getPath();
                    hashMap2.put(path, Formatter.formatFileSize(C2782l.m14609p(), new File(path).length()));
                }
                hashMap.put("path", hashMap2.toString());
            }
            if ((abstractC2770b instanceof C2769a) && ((Boolean) sdk.m14652a(C2548c5.f23518M)).booleanValue()) {
                hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, ((C2769a) abstractC2770b).m14245h1());
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map m12721a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        HashMap hashMap = new HashMap(7);
        if (appLovinNativeAdImpl == null) {
            return hashMap;
        }
        CollectionUtils.putStringIfValid(CreativeInfo.f40164aT, appLovinNativeAdImpl.getAdDomain(), hashMap);
        CollectionUtils.putStringIfValid(CreativeInfo.f40174c, String.valueOf(appLovinNativeAdImpl.getAdIdNumber()), hashMap);
        CollectionUtils.putStringIfValid("clcode", appLovinNativeAdImpl.getClCode(), hashMap);
        CollectionUtils.putStringIfValid("dsp_id", appLovinNativeAdImpl.getDspId(), hashMap);
        CollectionUtils.putStringIfValid("dsp_name", appLovinNativeAdImpl.getDspName(), hashMap);
        CollectionUtils.putStringIfValid("ad_size", AppLovinAdSize.NATIVE.toString(), hashMap);
        CollectionUtils.putStringIfValid("ad_event_id", appLovinNativeAdImpl.getMediationServeId(), hashMap);
        CollectionUtils.putStringIfValid("is_omsdk_enabled", String.valueOf(appLovinNativeAdImpl.isOpenMeasurementEnabled()), hashMap);
        return hashMap;
    }

    /* renamed from: a */
    public static Map m12717a(AbstractC2546c3 abstractC2546c3) {
        Map m12718a = m12718a((C2703o3) abstractC2546c3);
        CollectionUtils.putStringIfValid("bcode", abstractC2546c3.m11918C(), m12718a);
        CollectionUtils.putStringIfValid("creative_id", abstractC2546c3.getCreativeId(), m12718a);
        CollectionUtils.putStringIfValid("ad_unit_id", abstractC2546c3.getAdUnitId(), m12718a);
        CollectionUtils.putStringIfValid("ad_event_id", abstractC2546c3.m11934T(), m12718a);
        CollectionUtils.putStringIfValid("ad_format", abstractC2546c3.getFormat().getLabel(), m12718a);
        CollectionUtils.putStringIfValid("dsp_id", abstractC2546c3.getDspId(), m12718a);
        CollectionUtils.putStringIfValid("dsp_name", abstractC2546c3.getDspName(), m12718a);
        return m12718a;
    }

    /* renamed from: a */
    public static Map m12718a(C2703o3 c2703o3) {
        HashMap hashMap = new HashMap(3);
        CollectionUtils.putStringIfValid(BrandSafetyEvent.f40617ad, c2703o3.m13572c(), hashMap);
        String m13568b = c2703o3.m13568b();
        CollectionUtils.putStringIfValid("adapter_class", m13568b, hashMap);
        CollectionUtils.putStringIfValid("adapter_version", AbstractC2501a4.m11532a(m13568b).getAdapterVersion(), hashMap);
        return hashMap;
    }

    /* renamed from: a */
    public static Map m12722a(MaxError maxError) {
        HashMap hashMap = new HashMap(4);
        CollectionUtils.putStringIfValid("error_message", maxError.getMessage(), hashMap);
        CollectionUtils.putStringIfValid("error_code", String.valueOf(maxError.getCode()), hashMap);
        CollectionUtils.putStringIfValid("mediated_network_error_message", maxError.getMediatedNetworkErrorMessage(), hashMap);
        CollectionUtils.putStringIfValid("mediated_network_error_code", String.valueOf(maxError.getMediatedNetworkErrorCode()), hashMap);
        return hashMap;
    }

    /* renamed from: a */
    public static String m12716a(String str) {
        return StringUtils.prefixToIndex(1000, str);
    }
}

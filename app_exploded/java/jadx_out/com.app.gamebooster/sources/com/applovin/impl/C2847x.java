package com.applovin.impl;

import com.amazon.device.ads.DTBAdSize;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.vungle.ads.internal.protos.Sdk;
import org.apache.commons.net.nntp.NNTPReply;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2847x {

    /* renamed from: a */
    private final String f26272a;

    /* renamed from: b */
    private final DTBAdSize f26273b;

    /* renamed from: com.applovin.impl.x$a */
    public enum a {
        VIDEO,
        DISPLAY,
        INTERSTITIAL
    }

    public C2847x(String str, JSONObject jSONObject, MaxAdFormat maxAdFormat) {
        this.f26272a = str;
        this.f26273b = m15513a(JsonUtils.getInt(jSONObject, "type", m15514a(maxAdFormat).ordinal()), maxAdFormat, str);
    }

    /* renamed from: a */
    public DTBAdSize m15515a() {
        return this.f26273b;
    }

    /* renamed from: a */
    private a m15514a(MaxAdFormat maxAdFormat) {
        return maxAdFormat.isAdViewAd() ? a.DISPLAY : a.INTERSTITIAL;
    }

    /* renamed from: a */
    private DTBAdSize m15513a(int i, MaxAdFormat maxAdFormat, String str) {
        try {
            if (a.VIDEO.ordinal() == i) {
                return new DTBAdSize.DTBVideo(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, NNTPReply.AUTHENTICATION_REQUIRED, str);
            }
            if (a.DISPLAY.ordinal() == i) {
                return new DTBAdSize(maxAdFormat.getSize().getWidth(), maxAdFormat.getSize().getHeight(), str);
            }
            if (a.INTERSTITIAL.ordinal() == i) {
                return new DTBAdSize.DTBInterstitialAdSize(str);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}

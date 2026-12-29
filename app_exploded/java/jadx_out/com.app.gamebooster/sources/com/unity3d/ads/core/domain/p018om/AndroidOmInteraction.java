package com.unity3d.ads.core.domain.p018om;

import android.webkit.WebView;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.EnumC8226uH;
import p000.EnumC8690As0;
import p000.EnumC9105Ij1;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/om/AndroidOmInteraction;", "Lcom/unity3d/ads/core/domain/om/OmInteraction;", "<init>", "()V", "Lorg/json/JSONObject;", "options", "LAs0;", "getImpressionType", "(Lorg/json/JSONObject;)LAs0;", "LuH;", "getCreativeType", "(Lorg/json/JSONObject;)LuH;", "LIj1;", "getVideoEventsOwner", "(Lorg/json/JSONObject;)LIj1;", "getMediaEventsOwner", "getImpressionsOwner", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Landroid/webkit/WebView;", "getWebview", "(Lcom/unity3d/ads/core/data/model/AdObject;)Landroid/webkit/WebView;", "Lcom/unity3d/ads/core/data/model/OmidOptions;", "getOMidOptions", "(Lorg/json/JSONObject;)Lcom/unity3d/ads/core/data/model/OmidOptions;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AndroidOmInteraction implements OmInteraction {
    private final EnumC8226uH getCreativeType(JSONObject options) {
        int optInt = options.optInt("creativeType");
        if (optInt == 1) {
            return EnumC8226uH.DEFINED_BY_JAVASCRIPT;
        }
        if (optInt == 2) {
            return EnumC8226uH.HTML_DISPLAY;
        }
        if (optInt == 3) {
            return EnumC8226uH.NATIVE_DISPLAY;
        }
        if (optInt == 4) {
            return EnumC8226uH.VIDEO;
        }
        if (optInt == 5) {
            return EnumC8226uH.AUDIO;
        }
        throw new IllegalArgumentException("Invalid creativeType");
    }

    private final EnumC8690As0 getImpressionType(JSONObject options) {
        switch (options.optInt("impressionType")) {
            case 1:
                return EnumC8690As0.DEFINED_BY_JAVASCRIPT;
            case 2:
                return EnumC8690As0.UNSPECIFIED;
            case 3:
                return EnumC8690As0.LOADED;
            case 4:
                return EnumC8690As0.BEGIN_TO_RENDER;
            case 5:
                return EnumC8690As0.ONE_PIXEL;
            case 6:
                return EnumC8690As0.VIEWABLE;
            case 7:
                return EnumC8690As0.AUDIBLE;
            case 8:
                return EnumC8690As0.OTHER;
            default:
                throw new IllegalArgumentException("Invalid impressionType");
        }
    }

    private final EnumC9105Ij1 getImpressionsOwner(JSONObject options) {
        EnumC9105Ij1 enumC9105Ij1 = EnumC9105Ij1.NONE;
        try {
            int optInt = options.optInt("impressionOwner");
            if (optInt == 1) {
                return EnumC9105Ij1.JAVASCRIPT;
            }
            if (optInt == 2) {
                return EnumC9105Ij1.NATIVE;
            }
            if (optInt == 3) {
                return enumC9105Ij1;
            }
            throw new IllegalArgumentException("Invalid impressionOwner");
        } catch (IllegalArgumentException unused) {
            return enumC9105Ij1;
        }
    }

    private final EnumC9105Ij1 getMediaEventsOwner(JSONObject options) {
        EnumC9105Ij1 enumC9105Ij1 = EnumC9105Ij1.NONE;
        try {
            int optInt = options.optInt("mediaEventsOwner");
            if (optInt == 1) {
                return EnumC9105Ij1.JAVASCRIPT;
            }
            if (optInt == 2) {
                return EnumC9105Ij1.NATIVE;
            }
            if (optInt == 3) {
                return enumC9105Ij1;
            }
            throw new IllegalArgumentException("Invalid mediaEventsOwner");
        } catch (IllegalArgumentException unused) {
            return enumC9105Ij1;
        }
    }

    private final EnumC9105Ij1 getVideoEventsOwner(JSONObject options) {
        EnumC9105Ij1 enumC9105Ij1 = EnumC9105Ij1.NONE;
        try {
            int optInt = options.optInt("videoEventsOwner");
            if (optInt == 1) {
                return EnumC9105Ij1.JAVASCRIPT;
            }
            if (optInt == 2) {
                return EnumC9105Ij1.NATIVE;
            }
            if (optInt == 3) {
                return enumC9105Ij1;
            }
            throw new IllegalArgumentException("Invalid videoEventsOwner");
        } catch (IllegalArgumentException unused) {
            return enumC9105Ij1;
        }
    }

    @Override // com.unity3d.ads.core.domain.p018om.OmInteraction
    public OmidOptions getOMidOptions(JSONObject options) {
        AbstractC10379bz0.m10865q(options, "options");
        return new OmidOptions(options.optBoolean("isolateVerificationScripts"), getImpressionsOwner(options), getVideoEventsOwner(options), options.optString("customReferenceData"), getImpressionType(options), getCreativeType(options), getMediaEventsOwner(options));
    }

    @Override // com.unity3d.ads.core.domain.p018om.OmInteraction
    public WebView getWebview(AdObject adObject) {
        WebViewContainer webViewContainer;
        AbstractC10379bz0.m10865q(adObject, "adObject");
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null) {
            return null;
        }
        return webViewContainer.getWebView();
    }
}

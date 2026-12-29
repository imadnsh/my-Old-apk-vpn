package com.adapty.p007ui.internal.mapping.viewconfig;

import android.net.Uri;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC8207tz;
import p000.C12994s00;

@Metadata(m32049d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a<\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001a0\u00192\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019j\u0002`\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001fH\u0000\u001a\"\u0010 \u001a\u00020!2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019j\u0002`\u001dH\u0002\u001a\"\u0010#\u001a\u00020$2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019j\u0002`\u001dH\u0002\u001a*\u0010%\u001a\u00020&2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019j\u0002`\u001d2\u0006\u0010'\u001a\u00020\u0001H\u0002\u001a\"\u0010(\u001a\u00020\u001a2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019j\u0002`\u001dH\u0002\u001a.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001a0*2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019j\u0002`\u001dH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, m32050d2 = {"ASSETS", "", "COLOR", "CUSTOM_ID", "FALLBACK_ASSET_ID", "FAMILY_NAME", "H_RES", "ID", "IMAGE", "IS_ITALIC", "LETTER_SPACING", "LINE_HEIGHT", "LOCALIZATIONS", "POINTS", "PREVIEW_VALUE", "RESOURCES", "SIZE", "TYPE", "URL", "VALUE", "VALUES", "VIDEO_PREVIEW_ASSET_SUFFIX", "V_RES", "WEIGHT", "mapAssets", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "config", "", "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;", "localesOrderedDesc", "", "mapColorAsset", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "asset", "mapFontAsset", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "mapGradientAsset", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "type", "mapImageAsset", "mapVideoAsset", "Lkotlin/Pair;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewConfigurationAssetMappingKt {
    private static final String ASSETS = "assets";
    private static final String COLOR = "color";
    private static final String CUSTOM_ID = "custom_id";
    private static final String FALLBACK_ASSET_ID = "fallback_asset_id";
    private static final String FAMILY_NAME = "family_name";
    private static final String H_RES = "h_res";

    /* renamed from: ID */
    private static final String f22837ID = "id";
    private static final String IMAGE = "image";
    private static final String IS_ITALIC = "italic";
    private static final String LETTER_SPACING = "letter_spacing";
    private static final String LINE_HEIGHT = "line_height";
    private static final String LOCALIZATIONS = "localizations";
    private static final String POINTS = "points";
    private static final String PREVIEW_VALUE = "preview_value";
    private static final String RESOURCES = "resources";
    private static final String SIZE = "size";
    private static final String TYPE = "type";
    private static final String URL = "url";
    private static final String VALUE = "value";
    private static final String VALUES = "values";
    private static final String VIDEO_PREVIEW_ASSET_SUFFIX = "$$preview";
    private static final String V_RES = "v_res";
    private static final String WEIGHT = "weight";

    /* JADX WARN: Removed duplicated region for block: B:105:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, com.adapty.ui.AdaptyUI.FlowConfiguration.Asset> mapAssets(java.util.Map<java.lang.String, ? extends java.lang.Object> r9, java.util.Set<java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationAssetMappingKt.mapAssets(java.util.Map, java.util.Set):java.util.Map");
    }

    private static final AdaptyUI.FlowConfiguration.Asset.Color mapColorAsset(Map<String, ? extends Object> map) {
        Object obj = map.get("value");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "color value should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        int parseColorInt = ColorKt.parseColorInt(str);
        Object obj2 = map.get(CUSTOM_ID);
        return new AdaptyUI.FlowConfiguration.Asset.Color(parseColorInt, (String) (obj2 instanceof String ? obj2 : null));
    }

    private static final AdaptyUI.FlowConfiguration.Asset.Font mapFontAsset(Map<String, ? extends Object> map) {
        String str;
        Object obj = map.get(FAMILY_NAME);
        if (!(obj instanceof Iterable)) {
            obj = null;
        }
        Iterable iterable = (Iterable) obj;
        if (iterable == null || (str = (String) AbstractC8207tz.m34796R0(iterable)) == null) {
            Object obj2 = map.get(FAMILY_NAME);
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            str = (String) obj2;
            if (str == null) {
                str = "adapty_system";
            }
        }
        String str2 = str;
        Object obj3 = map.get(RESOURCES);
        if (!(obj3 instanceof Iterable)) {
            obj3 = null;
        }
        Iterable iterable2 = (Iterable) obj3;
        List m34825u1 = iterable2 != null ? AbstractC8207tz.m34825u1(iterable2) : C12994s00.f56619a;
        Object obj4 = map.get(WEIGHT);
        if (!(obj4 instanceof Number)) {
            obj4 = null;
        }
        Number number = (Number) obj4;
        int intValue = number != null ? number.intValue() : 400;
        Object obj5 = map.get(IS_ITALIC);
        if (!(obj5 instanceof Boolean)) {
            obj5 = null;
        }
        Boolean bool = (Boolean) obj5;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Object obj6 = map.get(SIZE);
        if (!(obj6 instanceof Number)) {
            obj6 = null;
        }
        Number number2 = (Number) obj6;
        float floatValue = number2 != null ? number2.floatValue() : 15.0f;
        Object obj7 = map.get("color");
        if (!(obj7 instanceof String)) {
            obj7 = null;
        }
        String str3 = (String) obj7;
        Integer valueOf = Integer.valueOf(str3 != null ? ColorKt.parseColorInt(str3) : -16777216);
        Object obj8 = map.get(LETTER_SPACING);
        if (!(obj8 instanceof Number)) {
            obj8 = null;
        }
        Number number3 = (Number) obj8;
        Float valueOf2 = number3 != null ? Float.valueOf(number3.floatValue()) : null;
        Object obj9 = map.get(LINE_HEIGHT);
        if (!(obj9 instanceof Number)) {
            obj9 = null;
        }
        Number number4 = (Number) obj9;
        Float valueOf3 = number4 != null ? Float.valueOf(number4.floatValue()) : null;
        Object obj10 = map.get(CUSTOM_ID);
        return new AdaptyUI.FlowConfiguration.Asset.Font(str2, m34825u1, intValue, booleanValue, floatValue, valueOf, valueOf2, valueOf3, (String) (obj10 instanceof String ? obj10 : null));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Gradient mapGradientAsset(java.util.Map<java.lang.String, ? extends java.lang.Object> r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationAssetMappingKt.mapGradientAsset(java.util.Map, java.lang.String):com.adapty.ui.AdaptyUI$FlowConfiguration$Asset$Gradient");
    }

    private static final AdaptyUI.FlowConfiguration.Asset mapImageAsset(Map<String, ? extends Object> map) {
        Object obj = map.get("value");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj2 = map.get(CUSTOM_ID);
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        if (str != null && str.length() != 0) {
            return new AdaptyUI.FlowConfiguration.Asset.Image(new AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str(str), str2);
        }
        Object obj3 = map.get("url");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str3 = (String) obj3;
        if (str3 == null) {
            return new AdaptyUI.FlowConfiguration.Asset.Image(new AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str(null), str2);
        }
        Object obj4 = map.get(PREVIEW_VALUE);
        if (!(obj4 instanceof String)) {
            obj4 = null;
        }
        String str4 = (String) obj4;
        return new AdaptyUI.FlowConfiguration.Asset.RemoteImage(str3, str4 != null ? new AdaptyUI.FlowConfiguration.Asset.Image(new AdaptyUI.FlowConfiguration.Asset.Image.Source.Base64Str(str4), null, 2, null) : null, str2);
    }

    private static final Pair<AdaptyUI.FlowConfiguration.Asset.Video, AdaptyUI.FlowConfiguration.Asset> mapVideoAsset(Map<String, ? extends Object> map) {
        Object obj = map.get("url");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "url value for video should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = map.get("image");
        if (!(obj2 instanceof Map)) {
            obj2 = null;
        }
        Map map2 = (Map) obj2;
        if (map2 == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "image value for video should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj3 = map.get(CUSTOM_ID);
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str2 = (String) obj3;
        Object obj4 = map.get(V_RES);
        if (!(obj4 instanceof Number)) {
            obj4 = null;
        }
        Number number = (Number) obj4;
        int intValue = number != null ? number.intValue() : 0;
        Object obj5 = map.get(H_RES);
        Number number2 = (Number) (obj5 instanceof Number ? obj5 : null);
        return new Pair<>(new AdaptyUI.FlowConfiguration.Asset.Video(new AdaptyUI.FlowConfiguration.Asset.Video.Source.Uri(Uri.parse(str)), intValue, number2 != null ? number2.intValue() : 0, str2), mapImageAsset(map2));
    }
}

package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.SliderElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.applovin.sdk.AppLovinMediationProvider;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C10987fk0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\u0007"}, m32050d2 = {"toSliderElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SliderElementMappingKt {
    public static final UIElement toSliderElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        TwoWayBinding twoWayBinding;
        int m29576l0;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj = map.get("min");
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "min in Slider must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        float floatValue = number.floatValue();
        Object obj2 = map.get(AppLovinMediationProvider.MAX);
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        if (number2 == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "max in Slider must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        float floatValue2 = number2.floatValue();
        Object obj3 = map.get("step");
        Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
        float floatValue3 = number3 != null ? number3.floatValue() : 1.0f;
        int i = 0;
        if (floatValue3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (m29576l0 = C10987fk0.m29576l0((floatValue2 - floatValue) / floatValue3) - 1) >= 0) {
            i = m29576l0;
        }
        int i2 = i;
        Object obj4 = map.get("value");
        if (obj4 == null || (twoWayBinding = CommonAttributeMappingKt.toTwoWayBinding(obj4)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "value in Slider must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        return new SliderElement(twoWayBinding, floatValue, floatValue2, i2, BaseUIElementMappingKt.extractBaseProps(map));
    }
}

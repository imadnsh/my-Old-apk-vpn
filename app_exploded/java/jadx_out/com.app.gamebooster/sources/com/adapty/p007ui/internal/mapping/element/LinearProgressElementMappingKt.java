package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.p008ui.attributes.HorizontalAlign;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.LinearProgressElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.applovin.sdk.AppLovinMediationProvider;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12994s00;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u001a,\u0010\u0007\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\b"}, m32050d2 = {"toHorizontalProgressElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "toVerticalProgressElement", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LinearProgressElementMappingKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [s00] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v60, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v62 */
    public static final UIElement toHorizontalProgressElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        VisualValue visualValue;
        OneWayBinding oneWayBinding;
        ?? m7483R;
        Action action;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj = map.get("asset_id");
        if (obj == null || (visualValue = CommonAttributeMappingKt.toVisualValue(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "asset_id in HorizontalProgress must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = map.get("value");
        if (obj2 == null || (oneWayBinding = CommonAttributeMappingKt.toOneWayBinding(obj2)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "value in HorizontalProgress must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj3 = map.get("duration");
        Number number = obj3 instanceof Number ? (Number) obj3 : null;
        if (number == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "duration in HorizontalProgress must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        int intValue = number.intValue();
        Object obj4 = map.get("action");
        Iterable iterable = obj4 instanceof Iterable ? (Iterable) obj4 : null;
        if (iterable != null) {
            m7483R = new ArrayList();
            for (Object obj5 : iterable) {
                Map map3 = obj5 instanceof Map ? (Map) obj5 : null;
                Action action2 = map3 != null ? InteractiveAttributeMappingKt.toAction(map3) : null;
                if (action2 != null) {
                    m7483R.add(action2);
                }
            }
        } else {
            Object obj6 = map.get("action");
            Map map4 = obj6 instanceof Map ? (Map) obj6 : null;
            m7483R = (map4 == null || (action = InteractiveAttributeMappingKt.toAction(map4)) == null) ? 0 : Uv2.m7483R(action);
            if (m7483R == 0) {
                m7483R = C12994s00.f56619a;
            }
        }
        List list = m7483R;
        LinearProgressElement.Orientation.Horizontal horizontal = new LinearProgressElement.Orientation.Horizontal(CommonAttributeMappingKt.toHorizontalAlign(map.get("align"), HorizontalAlign.START));
        Object obj7 = map.get("min");
        Number number2 = obj7 instanceof Number ? (Number) obj7 : null;
        float floatValue = number2 != null ? number2.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Object obj8 = map.get(AppLovinMediationProvider.MAX);
        Number number3 = obj8 instanceof Number ? (Number) obj8 : null;
        float floatValue2 = number3 != null ? number3.floatValue() : 1.0f;
        Object obj9 = map.get("skip_animation_on_overflow");
        Boolean bool = obj9 instanceof Boolean ? (Boolean) obj9 : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Object obj10 = map.get("corner_radius");
        Shape.CornerRadius cornerRadius = obj10 != null ? CommonAttributeMappingKt.toCornerRadius(obj10) : null;
        AspectRatio aspectRatio = CommonAttributeMappingKt.toAspectRatio(map.get("image_aspect"));
        Object obj11 = map.get("clip");
        Boolean bool2 = obj11 instanceof Boolean ? (Boolean) obj11 : null;
        return new LinearProgressElement(horizontal, visualValue, oneWayBinding, intValue, floatValue, floatValue2, booleanValue, cornerRadius, aspectRatio, bool2 != null ? bool2.booleanValue() : true, CommonAttributeMappingKt.toInterpolator(map.get("interpolator")), list, BaseUIElementMappingKt.extractBaseProps(map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [s00] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v60, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v62 */
    public static final UIElement toVerticalProgressElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        VisualValue visualValue;
        OneWayBinding oneWayBinding;
        ?? m7483R;
        Action action;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj = map.get("asset_id");
        if (obj == null || (visualValue = CommonAttributeMappingKt.toVisualValue(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "asset_id in VerticalProgress must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = map.get("value");
        if (obj2 == null || (oneWayBinding = CommonAttributeMappingKt.toOneWayBinding(obj2)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "value in VerticalProgress must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj3 = map.get("duration");
        Number number = obj3 instanceof Number ? (Number) obj3 : null;
        if (number == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "duration in VerticalProgress must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        int intValue = number.intValue();
        Object obj4 = map.get("action");
        Iterable iterable = obj4 instanceof Iterable ? (Iterable) obj4 : null;
        if (iterable != null) {
            m7483R = new ArrayList();
            for (Object obj5 : iterable) {
                Map map3 = obj5 instanceof Map ? (Map) obj5 : null;
                Action action2 = map3 != null ? InteractiveAttributeMappingKt.toAction(map3) : null;
                if (action2 != null) {
                    m7483R.add(action2);
                }
            }
        } else {
            Object obj6 = map.get("action");
            Map map4 = obj6 instanceof Map ? (Map) obj6 : null;
            m7483R = (map4 == null || (action = InteractiveAttributeMappingKt.toAction(map4)) == null) ? 0 : Uv2.m7483R(action);
            if (m7483R == 0) {
                m7483R = C12994s00.f56619a;
            }
        }
        List list = m7483R;
        LinearProgressElement.Orientation.Vertical vertical = new LinearProgressElement.Orientation.Vertical(CommonAttributeMappingKt.toVerticalAlign(map.get("align"), VerticalAlign.BOTTOM));
        Object obj7 = map.get("min");
        Number number2 = obj7 instanceof Number ? (Number) obj7 : null;
        float floatValue = number2 != null ? number2.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Object obj8 = map.get(AppLovinMediationProvider.MAX);
        Number number3 = obj8 instanceof Number ? (Number) obj8 : null;
        float floatValue2 = number3 != null ? number3.floatValue() : 1.0f;
        Object obj9 = map.get("skip_animation_on_overflow");
        Boolean bool = obj9 instanceof Boolean ? (Boolean) obj9 : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Object obj10 = map.get("corner_radius");
        Shape.CornerRadius cornerRadius = obj10 != null ? CommonAttributeMappingKt.toCornerRadius(obj10) : null;
        AspectRatio aspectRatio = CommonAttributeMappingKt.toAspectRatio(map.get("image_aspect"));
        Object obj11 = map.get("clip");
        Boolean bool2 = obj11 instanceof Boolean ? (Boolean) obj11 : null;
        return new LinearProgressElement(vertical, visualValue, oneWayBinding, intValue, floatValue, floatValue2, booleanValue, cornerRadius, aspectRatio, bool2 != null ? bool2.booleanValue() : true, CommonAttributeMappingKt.toInterpolator(map.get("interpolator")), list, BaseUIElementMappingKt.extractBaseProps(map));
    }
}

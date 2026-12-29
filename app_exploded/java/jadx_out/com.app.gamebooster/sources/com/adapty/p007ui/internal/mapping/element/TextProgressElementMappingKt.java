package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.TextAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.TextProgressElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringIdKt;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.firebase.messaging.Constants;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C12994s00;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\u0007"}, m32050d2 = {"toTextProgressElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TextProgressElementMappingKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [s00] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v58, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v60 */
    public static final UIElement toTextProgressElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        OneWayBinding oneWayBinding;
        ?? m7483R;
        Action action;
        TextProgressElement.Format format;
        Map map3;
        Object obj;
        StringId stringId;
        TextProgressElement.FormatItem formatItem;
        StringId stringId2;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj2 = map.get("value");
        if (obj2 == null || (oneWayBinding = CommonAttributeMappingKt.toOneWayBinding(obj2)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "value in TextProgress must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj3 = map.get("duration");
        Number number = obj3 instanceof Number ? (Number) obj3 : null;
        if (number == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "duration in TextProgress must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        int intValue = number.intValue();
        Object obj4 = map.get("action");
        Iterable iterable = obj4 instanceof Iterable ? (Iterable) obj4 : null;
        if (iterable != null) {
            m7483R = new ArrayList();
            for (Object obj5 : iterable) {
                Map map4 = obj5 instanceof Map ? (Map) obj5 : null;
                Action action2 = map4 != null ? InteractiveAttributeMappingKt.toAction(map4) : null;
                if (action2 != null) {
                    m7483R.add(action2);
                }
            }
        } else {
            Object obj6 = map.get("action");
            Map map5 = obj6 instanceof Map ? (Map) obj6 : null;
            m7483R = (map5 == null || (action = InteractiveAttributeMappingKt.toAction(map5)) == null) ? 0 : Uv2.m7483R(action);
            if (m7483R == 0) {
                m7483R = C12994s00.f56619a;
            }
        }
        List list = m7483R;
        Object obj7 = map.get("format");
        if (obj7 == null || (stringId2 = StringIdKt.toStringId(obj7)) == null) {
            Object obj8 = map.get("format");
            Iterable iterable2 = obj8 instanceof Iterable ? (Iterable) obj8 : null;
            if (iterable2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj9 : iterable2) {
                    if (!(obj9 instanceof Map) || (obj = (map3 = (Map) obj9).get("string_id")) == null || (stringId = StringIdKt.toStringId(obj)) == null) {
                        formatItem = null;
                    } else {
                        Object obj10 = map3.get(Constants.MessagePayloadKeys.FROM);
                        Number number2 = obj10 instanceof Number ? (Number) obj10 : null;
                        if (number2 == null) {
                            throw LibraryGroupInternalsKt.adaptyError$default(null, "from in TextProgress format item must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
                        }
                        formatItem = new TextProgressElement.FormatItem(number2.doubleValue(), stringId);
                    }
                    if (formatItem != null) {
                        arrayList.add(formatItem);
                    }
                }
                List m34819o1 = AbstractC8207tz.m34819o1(new Comparator() { // from class: com.adapty.ui.internal.mapping.element.TextProgressElementMappingKt$toTextProgressElement$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return AbstractC0492HP.m3133q(Double.valueOf(((TextProgressElement.FormatItem) t2).getFromValue()), Double.valueOf(((TextProgressElement.FormatItem) t).getFromValue()));
                    }
                }, arrayList);
                if (m34819o1.isEmpty()) {
                    m34819o1 = null;
                }
                if (m34819o1 != null) {
                    format = new TextProgressElement.Format(m34819o1);
                }
            }
            throw LibraryGroupInternalsKt.adaptyError$default(null, "format in TextProgress must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        format = new TextProgressElement.Format(Uv2.m7483R(new TextProgressElement.FormatItem(Double.MAX_VALUE, stringId2)));
        TextAlign textAlign$default = TextAttributeMappingKt.toTextAlign$default(map.get("align"), null, 1, null);
        Object obj11 = map.get("min");
        Number number3 = obj11 instanceof Number ? (Number) obj11 : null;
        float floatValue = number3 != null ? number3.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Object obj12 = map.get(AppLovinMediationProvider.MAX);
        Number number4 = obj12 instanceof Number ? (Number) obj12 : null;
        float floatValue2 = number4 != null ? number4.floatValue() : 1.0f;
        Object obj13 = map.get("skip_animation_on_overflow");
        Boolean bool = obj13 instanceof Boolean ? (Boolean) obj13 : null;
        return new TextProgressElement(oneWayBinding, intValue, floatValue, floatValue2, bool != null ? bool.booleanValue() : false, CommonAttributeMappingKt.toInterpolator(map.get("interpolator")), list, format, textAlign$default, BaseUIElementMappingKt.toTextAttributes(map), BaseUIElementMappingKt.extractBaseProps(map));
    }
}

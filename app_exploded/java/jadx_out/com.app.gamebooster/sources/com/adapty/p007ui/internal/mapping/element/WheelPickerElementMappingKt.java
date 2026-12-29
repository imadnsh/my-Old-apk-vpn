package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.p008ui.element.WheelPickerDataSource;
import com.adapty.p007ui.internal.p008ui.element.WheelPickerElement;
import com.adapty.p007ui.internal.text.StringIdKt;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.applovin.sdk.AppLovinMediationProvider;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\u0007"}, m32050d2 = {"toWheelPickerElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelPickerElementMappingKt {
    public static final UIElement toWheelPickerElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        TwoWayBinding twoWayBinding;
        ArrayList arrayList;
        WheelPickerDataSource range;
        Object obj;
        Object obj2;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj3 = map.get("value");
        if (obj3 == null || (twoWayBinding = CommonAttributeMappingKt.toTwoWayBinding(obj3)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "value in WheelPicker must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj4 = map.get("items");
        List list = obj4 instanceof List ? (List) obj4 : null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj5 : list) {
                String str = obj5 instanceof String ? (String) obj5 : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
        } else {
            arrayList = null;
        }
        Object obj6 = map.get("min");
        Number number = obj6 instanceof Number ? (Number) obj6 : null;
        Double valueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        Object obj7 = map.get(AppLovinMediationProvider.MAX);
        Number number2 = obj7 instanceof Number ? (Number) obj7 : null;
        Double valueOf2 = number2 != null ? Double.valueOf(number2.doubleValue()) : null;
        Object obj8 = map.get("step");
        Number number3 = obj8 instanceof Number ? (Number) obj8 : null;
        double doubleValue = number3 != null ? number3.doubleValue() : 1.0d;
        if (arrayList != null) {
            range = new WheelPickerDataSource.StringList(arrayList);
        } else {
            if (valueOf == null || valueOf2 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "WheelPicker requires either 'items' or 'min'/'max'", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            range = new WheelPickerDataSource.Range(valueOf.doubleValue(), valueOf2.doubleValue(), doubleValue);
        }
        Object obj9 = map.get("item_height");
        Number number4 = obj9 instanceof Number ? (Number) obj9 : null;
        float floatValue = number4 != null ? number4.floatValue() : 40.0f;
        Object obj10 = map.get("visible_items");
        Number number5 = obj10 instanceof Number ? (Number) obj10 : null;
        int intValue = number5 != null ? number5.intValue() : 5;
        if (intValue % 2 == 0) {
            intValue++;
        }
        int i = intValue;
        Object obj11 = map.get("indicator");
        Map map3 = obj11 instanceof Map ? (Map) obj11 : null;
        BaseTextElement.Attributes textAttributes = BaseUIElementMappingKt.toTextAttributes(map);
        Object obj12 = map.get("selected_color");
        VisualValue visualValue = obj12 != null ? CommonAttributeMappingKt.toVisualValue(obj12) : null;
        VisualValue visualValue2 = (map3 == null || (obj2 = map3.get(C5126m4.i.f35949V)) == null) ? null : CommonAttributeMappingKt.toVisualValue(obj2);
        Shape.CornerRadius cornerRadius = (map3 == null || (obj = map3.get("rect_corner_radius")) == null) ? null : CommonAttributeMappingKt.toCornerRadius(obj);
        Object obj13 = map.get("string_id");
        return new WheelPickerElement(twoWayBinding, range, floatValue, i, textAttributes, visualValue, visualValue2, cornerRadius, obj13 != null ? StringIdKt.toStringId(obj13) : null, BaseUIElementMappingKt.extractBaseProps(map));
    }
}

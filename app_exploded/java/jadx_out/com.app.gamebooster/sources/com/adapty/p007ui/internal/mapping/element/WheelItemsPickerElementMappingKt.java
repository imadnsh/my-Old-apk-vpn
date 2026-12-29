package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.p008ui.element.WheelPickerDataSource;
import com.adapty.p007ui.internal.p008ui.element.WheelPickerElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringIdKt;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\u0007"}, m32050d2 = {"toWheelItemsPickerElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelItemsPickerElementMappingKt {
    public static final UIElement toWheelItemsPickerElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        TwoWayBinding twoWayBinding;
        StringId stringId;
        WheelPickerDataSource.Items.Item item;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj = map.get("value");
        if (obj == null || (twoWayBinding = CommonAttributeMappingKt.toTwoWayBinding(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "value in WheelItemsPicker must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = map.get("items");
        Iterable iterable = obj2 instanceof Iterable ? (Iterable) obj2 : null;
        if (iterable != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : iterable) {
                Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
                if (map3 != null) {
                    Object obj4 = map3.get("value");
                    if (obj4 != null) {
                        if (!(obj4 instanceof String) && !(obj4 instanceof Number) && !(obj4 instanceof Boolean)) {
                            obj4 = null;
                        }
                        if (obj4 != null) {
                            Object obj5 = map3.get("string_id");
                            if (obj5 == null || (stringId = StringIdKt.toStringId(obj5)) == null) {
                                throw LibraryGroupInternalsKt.adaptyError$default(null, "Missing key \"string_id\"", AdaptyErrorCode.DECODING_FAILED, 1, null);
                            }
                            item = new WheelPickerDataSource.Items.Item(obj4, stringId);
                        }
                    }
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "Missing or non-primitive key \"value\"", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
                item = null;
                if (item != null) {
                    arrayList.add(item);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                return new WheelPickerElement(twoWayBinding, new WheelPickerDataSource.Items(arrayList), 40.0f, 5, null, null, null, null, null, BaseUIElementMappingKt.extractBaseProps(map));
            }
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, "items in WheelItemsPicker must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }
}

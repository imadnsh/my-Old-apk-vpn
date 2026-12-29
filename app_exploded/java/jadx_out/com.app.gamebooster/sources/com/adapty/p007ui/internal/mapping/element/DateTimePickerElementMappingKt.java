package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.DateTimeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.DateTime;
import com.adapty.p007ui.internal.p008ui.element.DateTimePickerElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.applovin.sdk.AppLovinMediationProvider;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C13972y00;

@Metadata(m32049d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\b\u001a\u00020\tH\u0002\u001a,\u0010\n\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u001a,\u0010\u000b\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\f"}, m32050d2 = {"toCompactDateTimePickerElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "toDateTimePickerElement", "kind", "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;", "toGraphicalDateTimePickerElement", "toWheelDateTimePickerElement", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DateTimePickerElementMappingKt {
    public static final UIElement toCompactDateTimePickerElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        return toDateTimePickerElement(map, DateTimePickerElement.Kind.Compact);
    }

    private static final UIElement toDateTimePickerElement(Map<?, ?> map, DateTimePickerElement.Kind kind) {
        TwoWayBinding twoWayBinding;
        Set<String> set;
        Object obj = map.get("value");
        if (obj == null || (twoWayBinding = CommonAttributeMappingKt.toTwoWayBinding(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "value in DateTimePicker must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = map.get("components");
        Iterable iterable = obj2 instanceof Iterable ? (Iterable) obj2 : null;
        if (iterable != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : iterable) {
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            set = AbstractC8207tz.m34829y1(arrayList);
        } else {
            set = null;
        }
        if (set == null) {
            set = C13972y00.f60869a;
        }
        boolean z = false;
        boolean z2 = false;
        for (String str2 : set) {
            if (AbstractC10379bz0.m10859k(str2, "date")) {
                z = true;
            } else if (AbstractC10379bz0.m10859k(str2, "hour_and_minute")) {
                z2 = true;
            }
        }
        if (!z && !z2) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "components in DateTimePicker must contain at least one of 'date'/'hour_and_minute'", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        DateTimePickerElement.Components components = new DateTimePickerElement.Components(z, z2);
        Object obj4 = map.get("min");
        DateTime dateTime = obj4 != null ? DateTimeMappingKt.toDateTime(obj4) : null;
        Object obj5 = map.get(AppLovinMediationProvider.MAX);
        DateTime dateTime2 = obj5 != null ? DateTimeMappingKt.toDateTime(obj5) : null;
        Object obj6 = map.get(C5126m4.i.f35949V);
        return new DateTimePickerElement(kind, twoWayBinding, components, dateTime, dateTime2, obj6 != null ? CommonAttributeMappingKt.toVisualValue(obj6) : null, BaseUIElementMappingKt.extractBaseProps(map));
    }

    public static final UIElement toGraphicalDateTimePickerElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        return toDateTimePickerElement(map, DateTimePickerElement.Kind.Graphical);
    }

    public static final UIElement toWheelDateTimePickerElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        return toDateTimePickerElement(map, DateTimePickerElement.Kind.Wheel);
    }
}

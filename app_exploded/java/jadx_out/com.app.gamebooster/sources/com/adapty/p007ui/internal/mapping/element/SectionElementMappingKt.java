package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.SectionElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a{\u0010\u000f\u001a\u00020\f*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u00032\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "stateMap", "", "inheritShrink", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;", "childMapper", "toSectionElement", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SectionElementMappingKt {
    public static final UIElement toSectionElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, int i, Function2 function2) {
        OneWayBinding oneWayBinding;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(map3, "stateMap");
        AbstractC10379bz0.m10865q(function2, "childMapper");
        BaseProps extractBaseProps = BaseUIElementMappingKt.extractBaseProps(map);
        Object obj = map.get(FirebaseAnalytics.Param.INDEX);
        if (obj == null || (oneWayBinding = CommonAttributeMappingKt.toOneWayBinding(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "index in Section must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = map.get("content");
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "content in Section must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            Map map4 = obj3 instanceof Map ? (Map) obj3 : null;
            UIElement uIElement = map4 != null ? (UIElement) function2.invoke(map4, Integer.valueOf(i)) : null;
            if (uIElement != null) {
                arrayList.add(uIElement);
            }
        }
        Object obj4 = map.get("duration");
        Number number = obj4 instanceof Number ? (Number) obj4 : null;
        return new SectionElement(oneWayBinding, arrayList, number != null ? Integer.valueOf(number.intValue()) : null, CommonAttributeMappingKt.toInterpolator(map.get("interpolator")), extractBaseProps);
    }
}

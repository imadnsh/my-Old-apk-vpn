package com.adapty.p007ui.internal.mapping.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.HStackElement;
import com.adapty.p007ui.internal.p008ui.element.SkippedElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C12994s00;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a{\u0010\u000f\u001a\u00020\f*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u00032\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "stateMap", "", "inheritShrink", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;", "childMapper", "toHStackElement", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HStackElementMappingKt {
    public static final UIElement toHStackElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, int i, Function2 function2) {
        ArrayList arrayList;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(map3, "stateMap");
        AbstractC10379bz0.m10865q(function2, "childMapper");
        Pair<BaseProps, Integer> extractBasePropsWithShrinkInheritance = BaseUIComplexElementMappingKt.extractBasePropsWithShrinkInheritance(map, i);
        BaseProps baseProps = (BaseProps) extractBasePropsWithShrinkInheritance.f51157a;
        int intValue = ((Number) extractBasePropsWithShrinkInheritance.f51158b).intValue();
        Object obj = map.get("content");
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                Map map4 = obj2 instanceof Map ? (Map) obj2 : null;
                UIElement uIElement = map4 != null ? (UIElement) function2.invoke(map4, Integer.valueOf(intValue)) : null;
                if (uIElement != null) {
                    arrayList.add(uIElement);
                }
            }
        } else {
            arrayList = null;
        }
        boolean shouldSkipContainer = BaseUIElementMappingKt.shouldSkipContainer(arrayList, baseProps);
        List list2 = arrayList;
        if (shouldSkipContainer) {
            return SkippedElement.INSTANCE;
        }
        if (arrayList == null) {
            list2 = C12994s00.f56619a;
        }
        return new HStackElement(list2, CommonAttributeMappingKt.toVerticalAlign$default(map.get("v_align"), null, 1, null), BaseUIElementMappingKt.extractSpacingOrNull(map), baseProps);
    }
}

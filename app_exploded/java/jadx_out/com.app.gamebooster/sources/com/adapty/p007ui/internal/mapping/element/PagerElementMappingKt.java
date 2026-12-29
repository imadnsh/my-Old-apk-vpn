package com.adapty.p007ui.internal.mapping.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.PagerAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.InteractionBehavior;
import com.adapty.p007ui.internal.p008ui.attributes.PageSize;
import com.adapty.p007ui.internal.p008ui.attributes.PagerAnimation;
import com.adapty.p007ui.internal.p008ui.attributes.PagerIndicator;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.PagerElement;
import com.adapty.p007ui.internal.p008ui.element.SkippedElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C12994s00;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a{\u0010\u000f\u001a\u00020\f*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u00032\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "stateMap", "", "inheritShrink", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;", "childMapper", "toPagerElement", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PagerElementMappingKt {
    public static final UIElement toPagerElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, int i, Function2 function2) {
        List list;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(map3, "stateMap");
        AbstractC10379bz0.m10865q(function2, "childMapper");
        BaseProps extractBaseProps = BaseUIElementMappingKt.extractBaseProps(map);
        PageSize pageSize = PagerAttributeMappingKt.toPageSize(map.get("page_width"));
        PageSize pageSize2 = PagerAttributeMappingKt.toPageSize(map.get("page_height"));
        Object obj = map.get("page_padding");
        EdgeEntities edgeEntities = obj != null ? CommonAttributeMappingKt.toEdgeEntities(obj) : null;
        Float extractSpacingOrNull = BaseUIElementMappingKt.extractSpacingOrNull(map);
        Object obj2 = map.get("content");
        List list2 = obj2 instanceof List ? (List) obj2 : null;
        if (list2 != null) {
            list = new ArrayList();
            for (Object obj3 : list2) {
                Map map4 = obj3 instanceof Map ? (Map) obj3 : null;
                UIElement uIElement = map4 != null ? (UIElement) function2.invoke(map4, Integer.valueOf(i)) : null;
                if (uIElement != null) {
                    list.add(uIElement);
                }
            }
        } else {
            list = null;
        }
        if (BaseUIElementMappingKt.shouldSkipContainer(list, extractBaseProps)) {
            return SkippedElement.INSTANCE;
        }
        if (list == null) {
            list = C12994s00.f56619a;
        }
        List list3 = list;
        Object obj4 = map.get("page_control");
        Map map5 = obj4 instanceof Map ? (Map) obj4 : null;
        PagerIndicator pagerIndicator = map5 != null ? PagerAttributeMappingKt.toPagerIndicator(map5) : null;
        Object obj5 = map.get("animation");
        Map map6 = obj5 instanceof Map ? (Map) obj5 : null;
        PagerAnimation pagerAnimation = map6 != null ? PagerAttributeMappingKt.toPagerAnimation(map6) : null;
        InteractionBehavior interactionBehavior = PagerAttributeMappingKt.toInteractionBehavior(map.get("interaction"));
        Object obj6 = map.get("page_index");
        return new PagerElement(pageSize, pageSize2, edgeEntities, extractSpacingOrNull, list3, pagerIndicator, pagerAnimation, interactionBehavior, obj6 != null ? CommonAttributeMappingKt.toTwoWayBinding(obj6) : null, extractBaseProps);
    }
}

package com.adapty.p007ui.internal.mapping.element;

import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002&\u0010\u0005\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001j\u0002`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"", "Lkotlin/Function2;", "", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;", "childMapper", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "toOverlayItem", "(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/OverlayItem;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class OverlayItemMappingKt {
    public static final OverlayItem toOverlayItem(Map<?, ?> map, Function2 function2) {
        UIElement uIElement;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(function2, "childMapper");
        Object obj = map.get("content");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        if (map2 == null || (uIElement = (UIElement) function2.invoke(map2, 0)) == null) {
            return null;
        }
        return new OverlayItem(CommonAttributeMappingKt.toAlign(map), uIElement);
    }
}

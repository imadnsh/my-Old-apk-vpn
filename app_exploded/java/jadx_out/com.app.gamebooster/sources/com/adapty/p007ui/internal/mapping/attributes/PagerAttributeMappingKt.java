package com.adapty.p007ui.internal.mapping.attributes;

import androidx.media3.common.C1848C;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.InteractionBehavior;
import com.adapty.p007ui.internal.p008ui.attributes.Interpolator;
import com.adapty.p007ui.internal.p008ui.attributes.PageSize;
import com.adapty.p007ui.internal.p008ui.attributes.PagerAnimation;
import com.adapty.p007ui.internal.p008ui.attributes.PagerIndicator;
import com.adapty.p007ui.internal.p008ui.attributes.Transition;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
import com.adapty.p007ui.internal.utils.StringSource;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0002H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007H\u0000\u001a\u0014\u0010\b\u001a\u00020\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007H\u0000¨\u0006\n"}, m32050d2 = {"toInteractionBehavior", "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;", "", "toPageSize", "Lcom/adapty/ui/internal/ui/attributes/PageSize;", "toPagerAnimation", "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;", "", "toPagerIndicator", "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PagerAttributeMappingKt {
    public static final InteractionBehavior toInteractionBehavior(Object obj) {
        return AbstractC10379bz0.m10859k(obj, "none") ? InteractionBehavior.NONE : AbstractC10379bz0.m10859k(obj, "cancel_animation") ? InteractionBehavior.CANCEL_ANIMATION : InteractionBehavior.PAUSE_ANIMATION;
    }

    public static final PageSize toPageSize(Object obj) {
        DimUnit dimUnit;
        if (!(obj instanceof Map)) {
            return (obj == null || (dimUnit = CommonAttributeMappingKt.toDimUnit(obj)) == null) ? new PageSize.PageFraction(1.0f) : new PageSize.Unit(dimUnit);
        }
        Object obj2 = ((Map) obj).get("parent");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        return number != null ? new PageSize.PageFraction(number.floatValue()) : new PageSize.Unit(CommonAttributeMappingKt.toDimUnit(obj));
    }

    public static final PagerAnimation toPagerAnimation(Map<?, ?> map) {
        Transition transition;
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("start_delay");
        Number number = obj instanceof Number ? (Number) obj : null;
        long longValue = number != null ? number.longValue() : 0L;
        Object obj2 = map.get("after_interaction_delay");
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        long longValue2 = number2 != null ? number2.longValue() : C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        Object obj3 = map.get("page_transition");
        Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
        if (map2 == null || (transition = CommonAttributeMappingKt.toTransition(map2)) == null) {
            transition = new Transition(300.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new Interpolator.Named("ease_in_out"));
        }
        Transition transition2 = transition;
        Object obj4 = map.get("repeat_transition");
        Map map3 = obj4 instanceof Map ? (Map) obj4 : null;
        return new PagerAnimation(longValue, longValue2, transition2, map3 != null ? CommonAttributeMappingKt.toTransition(map3) : null);
    }

    public static final PagerIndicator toPagerIndicator(Map<?, ?> map) {
        EdgeEntities edgeEntities;
        VisualValue any;
        VisualValue any2;
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("layout");
        PagerIndicator.Layout layout = AbstractC10379bz0.m10859k(obj instanceof String ? (String) obj : null, "overlaid") ? PagerIndicator.Layout.OVERLAID : PagerIndicator.Layout.STACKED;
        VerticalAlign verticalAlign = CommonAttributeMappingKt.toVerticalAlign(map.get("v_align"), VerticalAlign.BOTTOM);
        Object obj2 = map.get("dot_size");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        float floatValue = number != null ? number.floatValue() : 6.0f;
        Object obj3 = map.get("spacing");
        Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
        float floatValue2 = number2 != null ? number2.floatValue() : 6.0f;
        Object obj4 = map.get("padding");
        if (obj4 == null || (edgeEntities = CommonAttributeMappingKt.toEdgeEntities(obj4)) == null) {
            edgeEntities = new EdgeEntities(6.0f);
        }
        EdgeEntities edgeEntities2 = edgeEntities;
        Object obj5 = map.get(C5126m4.i.f35949V);
        if (obj5 == null || (any = CommonAttributeMappingKt.toVisualValue(obj5)) == null) {
            any = VisualValue.INSTANCE.any(new StringSource.Value("#FFFFFFFF"));
        }
        VisualValue visualValue = any;
        Object obj6 = map.get("selected_color");
        if (obj6 == null || (any2 = CommonAttributeMappingKt.toVisualValue(obj6)) == null) {
            any2 = VisualValue.INSTANCE.any(new StringSource.Value("#D3D3D3FF"));
        }
        return new PagerIndicator(layout, verticalAlign, edgeEntities2, floatValue, floatValue2, visualValue, any2);
    }
}

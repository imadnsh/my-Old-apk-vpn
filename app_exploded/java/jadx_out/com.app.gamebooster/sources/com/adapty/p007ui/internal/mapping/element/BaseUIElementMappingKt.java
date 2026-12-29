package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.attributes.Box;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.Offset;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.p008ui.event.EventHandler;
import com.adapty.p007ui.internal.p008ui.event.EventHandlerKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.facebook.react.modules.appstate.AppStateModule;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0002\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\r*\u00020\fH\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\r*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001f0\u0000j\u0002` H\u0000¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010&\u001a\u00020\u001a*\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0015\u0010&\u001a\u00020\u001a*\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b&\u0010)¨\u0006*"}, m32050d2 = {"", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "extractBaseProps", "(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;", "", "Lcom/adapty/ui/internal/ui/event/EventHandler;", "Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;", "deriveOnAppearAnimationStarts", "(Ljava/util/List;)Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "toTextAttributes", "(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "", "", "toFloatOrNull", "(Ljava/lang/Object;)Ljava/lang/Float;", "toWeightOrNull", "extractSpacingOrNull", "(Ljava/util/Map;)Ljava/lang/Float;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;", "toOnOverflowMode", "(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;", "", "Lcom/adapty/ui/internal/ui/element/UIElement;", "content", "baseProps", "", "shouldSkipContainer", "(Ljava/util/Collection;Lcom/adapty/ui/internal/ui/element/BaseProps;)Z", "", "assetId", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "LTi2;", "checkAsset", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "isNullOrEmpty", "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z", "Lcom/adapty/ui/internal/ui/attributes/DimSpec;", "(Lcom/adapty/ui/internal/ui/attributes/DimSpec;)Z", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BaseUIElementMappingKt {
    public static final void checkAsset(String str, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map) {
        AbstractC10379bz0.m10865q(str, "assetId");
        AbstractC10379bz0.m10865q(map, ViewConfigurationMapper.ASSETS);
        if (map.get(str) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC8323vk.m35203n("asset_id (", str, ") does not exist"), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
    }

    private static final OnAppearAnimationStarts deriveOnAppearAnimationStarts(List<EventHandler> list) {
        Object next;
        List appearAnimations$default = EventHandlerKt.appearAnimations$default(list, null, null, 3, null);
        if (appearAnimations$default.isEmpty()) {
            appearAnimations$default = null;
        }
        if (appearAnimations$default == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : appearAnimations$default) {
            if (((Animation) obj).getRole() == Animation.Role.Box) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int startDelayMillis = ((Animation) next).getStartDelayMillis();
                do {
                    Object next2 = it.next();
                    int startDelayMillis2 = ((Animation) next2).getStartDelayMillis();
                    if (startDelayMillis > startDelayMillis2) {
                        next = next2;
                        startDelayMillis = startDelayMillis2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Animation animation = (Animation) next;
        Object start = animation != null ? animation.getStart() : null;
        Box box = start instanceof Box ? (Box) start : null;
        DimUnit width = box != null ? box.getWidth() : null;
        DimUnit height = box != null ? box.getHeight() : null;
        if (width == null && height == null) {
            return null;
        }
        return new OnAppearAnimationStarts(width, height);
    }

    @InternalAdaptyApi
    public static final BaseProps extractBaseProps(Map<?, ?> map) {
        DimUnit heightStart;
        DimUnit widthStart;
        Object obj;
        Object obj2;
        AbstractC10379bz0.m10865q(map, "<this>");
        boolean m10859k = AbstractC10379bz0.m10859k(map.get("type"), "box");
        List<EventHandler> extractEventHandlers = EventHandlerMappingKt.extractEventHandlers(map);
        OnAppearAnimationStarts deriveOnAppearAnimationStarts = extractEventHandlers != null ? deriveOnAppearAnimationStarts(extractEventHandlers) : null;
        DimSpec dimSpec = (!m10859k || (obj2 = map.get("width")) == null) ? null : CommonAttributeMappingKt.toDimSpec(obj2, DimSpec.Axis.X);
        DimSpec dimSpec2 = (!m10859k || (obj = map.get("height")) == null) ? null : CommonAttributeMappingKt.toDimSpec(obj, DimSpec.Axis.Y);
        if (dimSpec instanceof DimSpec.Specified) {
            dimSpec = (deriveOnAppearAnimationStarts == null || (widthStart = deriveOnAppearAnimationStarts.getWidthStart()) == null) ? (DimSpec.Specified) dimSpec : new DimSpec.Specified(widthStart, DimSpec.Axis.X);
        }
        if (dimSpec2 instanceof DimSpec.Specified) {
            dimSpec2 = (deriveOnAppearAnimationStarts == null || (heightStart = deriveOnAppearAnimationStarts.getHeightStart()) == null) ? (DimSpec.Specified) dimSpec2 : new DimSpec.Specified(heightStart, DimSpec.Axis.Y);
        }
        Object obj3 = map.get("weight");
        Float weightOrNull = obj3 != null ? toWeightOrNull(obj3) : null;
        Object obj4 = map.get("decorator");
        Shape shape = obj4 != null ? CommonAttributeMappingKt.toShape(obj4) : null;
        Object obj5 = map.get("padding");
        EdgeEntities edgeEntities = obj5 != null ? CommonAttributeMappingKt.toEdgeEntities(obj5) : null;
        Object obj6 = map.get("offset");
        Offset offset = obj6 != null ? CommonAttributeMappingKt.toOffset(obj6) : null;
        Object obj7 = map.get("opacity");
        Number number = obj7 instanceof Number ? (Number) obj7 : null;
        float floatValue = number != null ? number.floatValue() : 1.0f;
        Object obj8 = map.get("focus_id");
        String str = obj8 instanceof String ? (String) obj8 : null;
        Object obj9 = map.get("rotation");
        Rotation staticRotation = obj9 != null ? CommonAttributeMappingKt.toStaticRotation(obj9) : null;
        Object obj10 = map.get("scale");
        Scale staticScale = obj10 != null ? CommonAttributeMappingKt.toStaticScale(obj10) : null;
        Object obj11 = map.get("ui_enabled");
        return new BaseProps(dimSpec, dimSpec2, weightOrNull, shape, edgeEntities, offset, floatValue, str, staticRotation, staticScale, obj11 != null ? CommonAttributeMappingKt.toOneWayBinding(obj11) : null, extractEventHandlers);
    }

    public static final Float extractSpacingOrNull(Map<?, ?> map) {
        Float floatOrNull;
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("spacing");
        if (obj != null && (floatOrNull = toFloatOrNull(obj)) != null) {
            if (!(floatOrNull.floatValue() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                return floatOrNull;
            }
        }
        return null;
    }

    private static final boolean isNullOrEmpty(EdgeEntities edgeEntities) {
        if (edgeEntities == null) {
            return true;
        }
        List<DimUnit> m7484S = Uv2.m7484S(edgeEntities.getStart(), edgeEntities.getTop(), edgeEntities.getEnd(), edgeEntities.getBottom());
        if ((m7484S instanceof Collection) && m7484S.isEmpty()) {
            return true;
        }
        for (DimUnit dimUnit : m7484S) {
            DimUnit.Exact exact = dimUnit instanceof DimUnit.Exact ? (DimUnit.Exact) dimUnit : null;
            if (!AbstractC10379bz0.m10858j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, exact != null ? Float.valueOf(exact.getValue$adapty_ui_release()) : null)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean shouldSkipContainer(Collection<? extends UIElement> collection, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        return (collection == null || collection.isEmpty()) && isNullOrEmpty(baseProps.getPadding$adapty_ui_release()) && isNullOrEmpty(baseProps.getWidthSpec$adapty_ui_release()) && isNullOrEmpty(baseProps.getHeightSpec$adapty_ui_release());
    }

    public static final Float toFloatOrNull(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number != null) {
            return Float.valueOf(number.floatValue());
        }
        return null;
    }

    public static final BaseTextElement.OnOverflowMode toOnOverflowMode(Map<?, ?> map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("on_overflow");
        if (obj instanceof List) {
            if (((List) obj).contains("scale")) {
                return BaseTextElement.OnOverflowMode.SCALE;
            }
            return null;
        }
        if (AbstractC10379bz0.m10859k(obj, "scale")) {
            return BaseTextElement.OnOverflowMode.SCALE;
        }
        return null;
    }

    public static final BaseTextElement.Attributes toTextAttributes(Map<?, ?> map) {
        VisualValue visualValue;
        VisualValue visualValue2;
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("font");
        VisualValue assetVisualValue = obj != null ? CommonAttributeMappingKt.toAssetVisualValue(obj) : null;
        Object obj2 = map.get("size");
        Float floatOrNull = obj2 != null ? toFloatOrNull(obj2) : null;
        Object obj3 = map.get("strike");
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Object obj4 = map.get("underline");
        Boolean bool2 = obj4 instanceof Boolean ? (Boolean) obj4 : null;
        boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Object obj5 = map.get("text_color");
        if (obj5 == null || (visualValue = CommonAttributeMappingKt.toVisualValue(obj5)) == null) {
            Object obj6 = map.get(C5126m4.i.f35949V);
            visualValue = obj6 != null ? CommonAttributeMappingKt.toVisualValue(obj6) : null;
        }
        Object obj7 = map.get("text_background");
        if (obj7 == null || (visualValue2 = CommonAttributeMappingKt.toVisualValue(obj7)) == null) {
            Object obj8 = map.get(AppStateModule.APP_STATE_BACKGROUND);
            visualValue2 = obj8 != null ? CommonAttributeMappingKt.toVisualValue(obj8) : null;
        }
        Object obj9 = map.get("tint");
        VisualValue visualValue3 = obj9 != null ? CommonAttributeMappingKt.toVisualValue(obj9) : null;
        Object obj10 = map.get("letter_spacing");
        Float floatOrNull2 = obj10 != null ? toFloatOrNull(obj10) : null;
        Object obj11 = map.get("line_height");
        return new BaseTextElement.Attributes(assetVisualValue, floatOrNull, booleanValue, booleanValue2, visualValue, visualValue2, visualValue3, floatOrNull2, obj11 != null ? toFloatOrNull(obj11) : null);
    }

    public static final Float toWeightOrNull(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        Float floatOrNull = toFloatOrNull(obj);
        if (floatOrNull == null) {
            return null;
        }
        float floatValue = floatOrNull.floatValue();
        if (floatValue > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return floatOrNull;
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, "weight (" + floatValue + ") must be greater than 0", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    private static final boolean isNullOrEmpty(DimSpec dimSpec) {
        if (!(dimSpec instanceof DimSpec.Specified)) {
            return true;
        }
        DimUnit value = ((DimSpec.Specified) dimSpec).getValue();
        DimUnit.Exact exact = value instanceof DimUnit.Exact ? (DimUnit.Exact) value : null;
        return AbstractC10379bz0.m10858j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, exact != null ? Float.valueOf(exact.getValue$adapty_ui_release()) : null);
    }
}

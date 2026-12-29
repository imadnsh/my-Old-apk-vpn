package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.p008ui.attributes.Align;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.GridItem;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.EH0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000P\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0013*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0002\u001a\u0014\u0010\u0014\u001a\u00020\u0013*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0002\u001a\u0014\u0010\u0015\u001a\u00020\u0013*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0002\u001a:\u0010\u0016\u001a\u00020\u0017*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u001c\u0010\u001a\u001a\u0018\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"*\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, m32050d2 = {"SHRINK_HEIGHT_ONLY", "", "SHRINK_WIDTH_ONLY", "horizontalContainerTypes", "", "", "multiContainerTypes", "verticalContainerTypes", "children", "", "", "", "getChildren", "(Ljava/util/Map;)Ljava/util/List;", "extractBasePropsWithShrinkInheritance", "Lkotlin/Pair;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "inheritShrink", "hasChildren", "", "isHorizontalContainer", "isVerticalContainer", "toGridItem", "Lcom/adapty/ui/internal/ui/element/GridItem;", "dimAxis", "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;", "childMapper", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BaseUIComplexElementMappingKt {
    private static final int SHRINK_HEIGHT_ONLY = 2;
    private static final int SHRINK_WIDTH_ONLY = 1;
    private static final Set<String> horizontalContainerTypes;
    private static final Set<String> multiContainerTypes;
    private static final Set<String> verticalContainerTypes;

    static {
        Set<String> m32280R0 = AbstractC7626li.m32280R0(new String[]{"row", "legacy_row", "h_stack"});
        horizontalContainerTypes = m32280R0;
        Set<String> m32280R02 = AbstractC7626li.m32280R0(new String[]{"column", "legacy_column", "v_stack"});
        verticalContainerTypes = m32280R02;
        EH0 eh0 = new EH0(3);
        eh0.m1849b(m32280R0.toArray(new String[0]));
        eh0.m1849b(m32280R02.toArray(new String[0]));
        eh0.m1848a("z_stack");
        ArrayList arrayList = eh0.f3269a;
        Object[] array = arrayList.toArray(new String[arrayList.size()]);
        AbstractC10379bz0.m10865q(array, "elements");
        multiContainerTypes = AbstractC7626li.m32280R0(array);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<com.adapty.p007ui.internal.p008ui.element.BaseProps, java.lang.Integer> extractBasePropsWithShrinkInheritance(java.util.Map<?, ?> r22, int r23) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.element.BaseUIComplexElementMappingKt.extractBasePropsWithShrinkInheritance(java.util.Map, int):kotlin.Pair");
    }

    private static final List<Object> getChildren(Map<?, ?> map) {
        Object obj = map.get("content");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        if (map2 != null) {
            return Uv2.m7483R(map2);
        }
        Object obj2 = map.get("content");
        if (obj2 instanceof List) {
            return (List) obj2;
        }
        return null;
    }

    private static final boolean hasChildren(Map<?, ?> map) {
        return (map.get("content") instanceof Map) || (map.get("content") instanceof Collection);
    }

    private static final boolean isHorizontalContainer(Map<?, ?> map) {
        return AbstractC8207tz.m34790L0(horizontalContainerTypes, map.get("type"));
    }

    private static final boolean isVerticalContainer(Map<?, ?> map) {
        return AbstractC8207tz.m34790L0(verticalContainerTypes, map.get("type"));
    }

    public static final GridItem toGridItem(Map<?, ?> map, DimSpec.Axis axis, Function1 function1) {
        UIElement uIElement;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(axis, "dimAxis");
        AbstractC10379bz0.m10865q(function1, "childMapper");
        Object obj = map.get("fixed");
        DimSpec dimSpec = obj != null ? CommonAttributeMappingKt.toDimSpec(obj, axis) : null;
        Object obj2 = map.get("content");
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null || (uIElement = (UIElement) function1.invoke(map2)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "content in RowItem must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Align align = CommonAttributeMappingKt.toAlign(map);
        Object obj3 = map.get("weight");
        GridItem gridItem = new GridItem(axis, dimSpec, uIElement, align, new BaseProps(null, null, obj3 != null ? BaseUIElementMappingKt.toWeightOrNull(obj3) : null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, null, null, 4091, null));
        boolean z = axis == DimSpec.Axis.X;
        BaseProps baseProps = gridItem.getBaseProps();
        if ((!z || baseProps.getWidthSpec$adapty_ui_release() == null) && ((z || baseProps.getHeightSpec$adapty_ui_release() == null) && baseProps.getWeight$adapty_ui_release() == null)) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Either side or weight in GridItem must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        return gridItem;
    }
}

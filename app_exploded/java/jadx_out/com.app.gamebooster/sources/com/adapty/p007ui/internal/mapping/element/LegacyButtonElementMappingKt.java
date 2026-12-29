package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.LegacyButtonElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adjust.sdk.Constants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C12994s00;
import p000.Uv2;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a{\u0010\u000f\u001a\u00020\f*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u00032\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "stateMap", "", "inheritShrink", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;", "childMapper", "toLegacyButtonElement", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LegacyButtonElementMappingKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [s00] */
    public static final UIElement toLegacyButtonElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, int i, Function2 function2) {
        ?? m7483R;
        Action action;
        UIElement uIElement;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(map3, "stateMap");
        AbstractC10379bz0.m10865q(function2, "childMapper");
        Object obj = map.get("action");
        Iterable iterable = obj instanceof Iterable ? (Iterable) obj : null;
        if (iterable != null) {
            m7483R = new ArrayList();
            for (Object obj2 : iterable) {
                Map map4 = obj2 instanceof Map ? (Map) obj2 : null;
                Action action2 = map4 != null ? InteractiveAttributeMappingKt.toAction(map4) : null;
                if (action2 != null) {
                    m7483R.add(action2);
                }
            }
        } else {
            Object obj3 = map.get("action");
            Map map5 = obj3 instanceof Map ? (Map) obj3 : null;
            m7483R = (map5 == null || (action = InteractiveAttributeMappingKt.toAction(map5)) == null) ? 0 : Uv2.m7483R(action);
            if (m7483R == 0) {
                m7483R = C12994s00.f56619a;
            }
        }
        List list = m7483R;
        Object obj4 = map.get(Constants.NORMAL);
        Map map6 = obj4 instanceof Map ? (Map) obj4 : null;
        if (map6 == null || (uIElement = (UIElement) function2.invoke(map6, Integer.valueOf(i))) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "normal in legacy Button must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj5 = map.get("selected");
        Map map7 = obj5 instanceof Map ? (Map) obj5 : null;
        UIElement uIElement2 = map7 != null ? (UIElement) function2.invoke(map7, Integer.valueOf(i)) : null;
        Object obj6 = map.get("is_selected");
        return new LegacyButtonElement(list, uIElement, uIElement2, obj6 != null ? CommonAttributeMappingKt.toOneWayBinding(obj6) : null, BaseUIElementMappingKt.extractBaseProps(map));
    }
}

package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.element.ElementMapper;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.OverlayContainerElement;
import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.p008ui.element.UnknownElement;
import com.facebook.react.modules.appstate.AppStateModule;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13814x12;
import p000.AbstractC8323vk;
import p000.C12994s00;
import p000.C13157t00;
import p000.E12;

@Metadata(m32049d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J¤\u0001\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00032\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0003j\u0002`\f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000ej\u0002`\u000f2(\u0010\u0010\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\u00110\u0003j\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u00142(\u0010\u0015\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\u00110\u0003j\u0002`\u0016H\u0002Jp\u0010\u0017\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00032\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0003j\u0002`\f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u000ej\u0002`\u000f2(\u0010\u0010\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\u00110\u0003j\u0002`\u0012J:\u0010\u0018\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\u00110\u0003j\u0002`\u00162\u000e\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/element/UIElementFactory;", "", "mappers", "", "", "Lcom/adapty/ui/internal/mapping/element/ElementMapper;", "(Ljava/util/Map;)V", "createElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "config", ViewConfigurationMapper.ASSETS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "stateMap", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "templates", "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;", "Lcom/adapty/ui/internal/mapping/viewconfig/Templates;", "inheritShrink", "", "childSlots", "Lcom/adapty/ui/internal/mapping/element/ChildSlots;", "createElementTree", "extractChildSlots", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UIElementFactory {
    private final Map<String, ElementMapper> mappers;

    /* JADX WARN: Multi-variable type inference failed */
    public UIElementFactory(Map<String, ? extends ElementMapper> map) {
        AbstractC10379bz0.m10865q(map, "mappers");
        this.mappers = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [s00] */
    public final UIElement createElement(Map<?, ?> config, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> assets, Map<String, Object> stateMap, Map<String, ? extends Map<String, ? extends Object>> templates, int inheritShrink, Map<String, ? extends Map<String, ? extends Object>> childSlots) {
        Map<?, ?> map;
        UIElement uIElement;
        UIElement uIElement2;
        ArrayList arrayList;
        Map<String, ? extends Object> map2;
        Object obj = config.get("type");
        ArrayList arrayList2 = null;
        String str = obj instanceof String ? (String) obj : null;
        if (AbstractC10379bz0.m10859k(str, "child")) {
            Object obj2 = config.get("name");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "'child' element must have a 'name' property", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Map<String, ? extends Object> map3 = childSlots.get(str2);
            if (map3 != null) {
                return createElement(map3, assets, stateMap, templates, inheritShrink, childSlots);
            }
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC8323vk.m35203n("Missing required child slot: '", str2, "'"), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (str != null && E12.m1735v0(str, "#", false) && (map2 = templates.get(AbstractC13814x12.m35606R0(str, "#"))) != null) {
            return createElement(map2, assets, stateMap, templates, inheritShrink, AbstractC10949fW0.m29441n0(childSlots, extractChildSlots(config)));
        }
        ElementMapper elementMapper = str != null ? this.mappers.get(str) : null;
        if (elementMapper instanceof ElementMapper.Leaf) {
            uIElement2 = (UIElement) ((ElementMapper.Leaf) elementMapper).getFn().invoke(config, assets);
            map = config;
        } else {
            if (elementMapper instanceof ElementMapper.Container) {
                map = config;
                uIElement = (UIElement) ((ElementMapper.Container) elementMapper).getFn().invoke(config, assets, stateMap, Integer.valueOf(inheritShrink), new UIElementFactory$createElement$element$1(this, assets, stateMap, templates, childSlots));
            } else {
                map = config;
                if (elementMapper != null) {
                    throw new NoWhenBranchMatchedException();
                }
                uIElement = UnknownElement.INSTANCE;
            }
            uIElement2 = uIElement;
        }
        Object obj3 = map.get("overlay");
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj4 : list) {
                Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                OverlayItem overlayItem = map4 != null ? OverlayItemMappingKt.toOverlayItem(map4, new UIElementFactory$createElement$overlays$1$1(this, assets, stateMap, templates, childSlots)) : null;
                if (overlayItem != null) {
                    arrayList.add(overlayItem);
                }
            }
        } else {
            arrayList = null;
        }
        Object obj5 = map.get(AppStateModule.APP_STATE_BACKGROUND);
        List list2 = obj5 instanceof List ? (List) obj5 : null;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj6 : list2) {
                Map map5 = obj6 instanceof Map ? (Map) obj6 : null;
                OverlayItem overlayItem2 = map5 != null ? OverlayItemMappingKt.toOverlayItem(map5, new UIElementFactory$createElement$backgrounds$1$1(this, assets, stateMap, templates, childSlots)) : null;
                if (overlayItem2 != null) {
                    arrayList3.add(overlayItem2);
                }
            }
            arrayList2 = arrayList3;
        }
        if ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) {
            return uIElement2;
        }
        ?? r1 = C12994s00.f56619a;
        if (arrayList == null) {
            arrayList = r1;
        }
        if (arrayList2 == null) {
            arrayList2 = r1;
        }
        return new OverlayContainerElement(uIElement2, arrayList, arrayList2, BaseProps.copy$default(uIElement2.getBaseProps(), null, null, null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, null, null, 4087, null));
    }

    private final Map<String, Map<String, Object>> extractChildSlots(Map<?, ?> config) {
        Pair pair;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : config.entrySet()) {
            Object key = entry.getKey();
            if (!AbstractC10379bz0.m10859k(key, "type") && (key instanceof String)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Map) {
                AbstractC10379bz0.m10863o(key2, "null cannot be cast to non-null type kotlin.String");
                pair = new Pair((String) key2, (Map) value);
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return AbstractC10949fW0.m29447t0(arrayList);
    }

    public final UIElement createElementTree(Map<?, ?> config, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> assets, Map<String, Object> stateMap, Map<String, ? extends Map<String, ? extends Object>> templates) {
        AbstractC10379bz0.m10865q(config, "config");
        AbstractC10379bz0.m10865q(assets, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(stateMap, "stateMap");
        AbstractC10379bz0.m10865q(templates, "templates");
        return createElement(config, assets, stateMap, templates, 0, C13157t00.f57499a);
    }
}

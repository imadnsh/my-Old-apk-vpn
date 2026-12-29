package com.adapty.p007ui.internal.mapping.viewconfig;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.element.EventHandlerMappingKt;
import com.adapty.p007ui.internal.mapping.element.OverlayItemMappingKt;
import com.adapty.p007ui.internal.mapping.element.UIElementFactory;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.attributes.AppearanceAnimation;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.ScreenTransition;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.BoxElement;
import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.ContentWrapper;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8323vk;
import p000.C12994s00;
import p000.C13157t00;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0094\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u00132\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0013j\u0004\u0018\u0001`\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0013j\u0002`\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u001cj\u0002`\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2(\u0010 \u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00170\u0013j\u0002`!H\u0000\u001a\u008c\u0001\u0010\"\u001a\u00020#2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00172\u0006\u0010%\u001a\u00020&2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0013j\u0002`\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u001cj\u0002`\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2(\u0010 \u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00170\u0013j\u0002`!H\u0002\u001a\u0086\u0001\u0010'\u001a\u00020(2\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0013j\u0002`\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u001cj\u0002`\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2*\b\u0002\u0010 \u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00170\u0013j\u0002`!H\u0000\u001a\u008a\u0001\u0010*\u001a\u00020+2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001c2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0013j\u0002`\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u001cj\u0002`\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2(\u0010 \u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00170\u0013j\u0002`!2\b\b\u0002\u0010-\u001a\u00020.H\u0002\u001a\u008e\u0001\u0010/\u001a\b\u0012\u0004\u0012\u00020100*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00172\u0006\u00102\u001a\u00020\u00012\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0013j\u0002`\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u001cj\u0002`\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2(\u0010 \u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00170\u0013j\u0002`!H\u0002\u001a.\u00103\u001a\n\u0012\u0004\u0012\u000204\u0018\u000100*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00172\u0006\u00102\u001a\u00020\u0001H\u0002\u001a*\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002060\u0013*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u0017H\u0002\u001av\u00107\u001a\u000208*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00132\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190\u0013j\u0002`\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u001cj\u0002`\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2(\u0010 \u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u00170\u0013j\u0002`!H\u0002\u001a*\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020:0\u0013*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013j\u0002`\u0017H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006;"}, m32050d2 = {"BACKGROUND", "", "CONTENT", "COVER", "DECORATOR", "DEFAULT", "DEFAULT_CONTENT_V_ALIGN", "EVENT_HANDLERS", "FOOTER", "H_ALIGN", "OFFSET", "OPACITY", "ORDER", "OVERLAY", "PADDING", "ROTATION", "SCALE", "V_ALIGN", "mapNavigators", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "navigatorsConfig", "", "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;", ViewConfigurationMapper.ASSETS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "stateMap", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "uiElementFactory", "Lcom/adapty/ui/internal/mapping/element/UIElementFactory;", "templates", "Lcom/adapty/ui/internal/mapping/viewconfig/Templates;", "mapScreen", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;", "rawScreen", "layoutBehaviour", "Lcom/adapty/ui/internal/mapping/viewconfig/LayoutBehaviour;", "mapScreens", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", ConfigNormalizerKt.SCREENS, "putContentIntoWrapper", "Lcom/adapty/ui/internal/utils/ContentWrapper;", "rawContent", "hoistDecorator", "", "parseAlignedElements", "", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "key", "parseLifecycleActions", "Lcom/adapty/ui/internal/ui/element/Action;", "toAppearanceMap", "Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;", "toElementTree", "Lcom/adapty/ui/internal/ui/element/UIElement;", "toTransitionsMap", "Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewConfigurationScreenMappingKt {
    private static final String BACKGROUND = "background";
    private static final String CONTENT = "content";
    private static final String COVER = "cover";
    private static final String DECORATOR = "decorator";
    private static final String DEFAULT = "default";
    private static final String DEFAULT_CONTENT_V_ALIGN = "top";
    private static final String EVENT_HANDLERS = "event_handlers";
    private static final String FOOTER = "footer";
    private static final String H_ALIGN = "h_align";
    private static final String OFFSET = "offset";
    private static final String OPACITY = "opacity";
    private static final String ORDER = "order";
    private static final String OVERLAY = "overlay";
    private static final String PADDING = "padding";
    private static final String ROTATION = "rotation";
    private static final String SCALE = "scale";
    private static final String V_ALIGN = "v_align";

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutBehaviour.values().length];
            try {
                iArr[LayoutBehaviour.HERO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutBehaviour.TRANSPARENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutBehaviour.FLAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutBehaviour.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, com.adapty.ui.AdaptyUI.FlowConfiguration.NavigatorConfig> mapNavigators(java.util.Map<java.lang.String, ? extends java.lang.Object> r25, java.util.Map<java.lang.String, ? extends com.adapty.ui.AdaptyUI.FlowConfiguration.Asset> r26, java.util.Map<java.lang.String, java.lang.Object> r27, com.adapty.p007ui.internal.mapping.element.UIElementFactory r28, java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r29) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationScreenMappingKt.mapNavigators(java.util.Map, java.util.Map, java.util.Map, com.adapty.ui.internal.mapping.element.UIElementFactory, java.util.Map):java.util.Map");
    }

    private static final AdaptyUI.FlowConfiguration.Screen mapScreen(Map<String, ? extends Object> map, LayoutBehaviour layoutBehaviour, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, UIElementFactory uIElementFactory, Map<String, ? extends Map<String, ? extends Object>> map4) {
        List list;
        List list2;
        List list3;
        ContentWrapper putContentIntoWrapper;
        UIElement elementTree;
        ContentWrapper putContentIntoWrapper$default;
        UIElement elementTree2;
        Action action;
        Action action2;
        Action action3;
        Object obj = map.get("on_device_back");
        if (!(obj instanceof Map)) {
            obj = null;
        }
        Map map5 = (Map) obj;
        if (map5 == null || (action3 = InteractiveAttributeMappingKt.toAction(map5)) == null) {
            Object obj2 = map.get("on_device_back");
            if (!(obj2 instanceof Iterable)) {
                obj2 = null;
            }
            Iterable iterable = (Iterable) obj2;
            if (iterable != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    Map map6 = obj3 instanceof Map ? (Map) obj3 : null;
                    Action action4 = map6 != null ? InteractiveAttributeMappingKt.toAction(map6) : null;
                    if (action4 != null) {
                        arrayList.add(action4);
                    }
                }
                list = arrayList;
            } else {
                list = null;
            }
        } else {
            list = Uv2.m7483R(action3);
        }
        Object obj4 = map.get("on_outside_tap");
        if (!(obj4 instanceof Map)) {
            obj4 = null;
        }
        Map map7 = (Map) obj4;
        if (map7 == null || (action2 = InteractiveAttributeMappingKt.toAction(map7)) == null) {
            Object obj5 = map.get("on_outside_tap");
            if (!(obj5 instanceof Iterable)) {
                obj5 = null;
            }
            Iterable iterable2 = (Iterable) obj5;
            if (iterable2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : iterable2) {
                    Map map8 = obj6 instanceof Map ? (Map) obj6 : null;
                    Action action5 = map8 != null ? InteractiveAttributeMappingKt.toAction(map8) : null;
                    if (action5 != null) {
                        arrayList2.add(action5);
                    }
                }
                list2 = arrayList2;
            } else {
                list2 = null;
            }
        } else {
            list2 = Uv2.m7483R(action2);
        }
        Object obj7 = map.get("on_focus_change");
        if (!(obj7 instanceof Map)) {
            obj7 = null;
        }
        Map map9 = (Map) obj7;
        if (map9 == null || (action = InteractiveAttributeMappingKt.toAction(map9)) == null) {
            Object obj8 = map.get("on_focus_change");
            if (!(obj8 instanceof Iterable)) {
                obj8 = null;
            }
            Iterable iterable3 = (Iterable) obj8;
            if (iterable3 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj9 : iterable3) {
                    Map map10 = obj9 instanceof Map ? (Map) obj9 : null;
                    Action action6 = map10 != null ? InteractiveAttributeMappingKt.toAction(map10) : null;
                    if (action6 != null) {
                        arrayList3.add(action6);
                    }
                }
                list3 = arrayList3;
            } else {
                list3 = null;
            }
        } else {
            list3 = Uv2.m7483R(action);
        }
        List<Action> parseLifecycleActions = parseLifecycleActions(map, "on_will_appear");
        List<Action> parseLifecycleActions2 = parseLifecycleActions(map, "on_did_appear");
        List<Action> parseLifecycleActions3 = parseLifecycleActions(map, "on_will_disappear");
        List<Action> parseLifecycleActions4 = parseLifecycleActions(map, "on_did_disappear");
        Object obj10 = map.get("content_scroll_value");
        TwoWayBinding twoWayBinding = obj10 != null ? CommonAttributeMappingKt.toTwoWayBinding(obj10) : null;
        Object obj11 = map.get("footer_scroll_value");
        TwoWayBinding twoWayBinding2 = obj11 != null ? CommonAttributeMappingKt.toTwoWayBinding(obj11) : null;
        List<OverlayItem> parseAlignedElements = parseAlignedElements(map, OVERLAY, map2, map3, uIElementFactory, map4);
        List<OverlayItem> parseAlignedElements2 = parseAlignedElements(map, "background", map2, map3, uIElementFactory, map4);
        Object obj12 = map.get(COVER);
        if (!(obj12 instanceof Map)) {
            obj12 = null;
        }
        Map map11 = (Map) obj12;
        UIElement elementTree3 = map11 != null ? toElementTree(map11, map2, map3, uIElementFactory, map4) : null;
        BoxElement boxElement = elementTree3 instanceof BoxElement ? (BoxElement) elementTree3 : null;
        Object obj13 = map.get(FOOTER);
        if (!(obj13 instanceof Map)) {
            obj13 = null;
        }
        Map map12 = (Map) obj13;
        UIElement elementTree4 = map12 != null ? toElementTree(map12, map2, map3, uIElementFactory, map4) : null;
        int i = WhenMappings.$EnumSwitchMapping$0[layoutBehaviour.ordinal()];
        if (i == 1) {
            if (boxElement == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "cover in 'hero' layout in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj14 = map.get("content");
            if (!(obj14 instanceof Map)) {
                obj14 = null;
            }
            Map map13 = (Map) obj14;
            if (map13 == null || (putContentIntoWrapper = putContentIntoWrapper(AbstractC10949fW0.m29450w0(map13), map2, map3, uIElementFactory, map4, true)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "content in 'default' screen in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            return new AdaptyUI.FlowConfiguration.Screen.Hero(boxElement, putContentIntoWrapper, elementTree4, list, list2, list3, parseLifecycleActions, parseLifecycleActions2, parseLifecycleActions3, parseLifecycleActions4, twoWayBinding, twoWayBinding2, parseAlignedElements, parseAlignedElements2);
        }
        if (i == 2) {
            Object obj15 = map.get("content");
            if (!(obj15 instanceof Map)) {
                obj15 = null;
            }
            Map map14 = (Map) obj15;
            if (map14 == null || (elementTree = toElementTree(map14, map2, map3, uIElementFactory, map4)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "content in 'default' screen in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            return new AdaptyUI.FlowConfiguration.Screen.Transparent(boxElement, elementTree, elementTree4, list, list2, list3, parseLifecycleActions, parseLifecycleActions2, parseLifecycleActions3, parseLifecycleActions4, twoWayBinding, twoWayBinding2, parseAlignedElements, parseAlignedElements2);
        }
        if (i == 3) {
            Object obj16 = map.get("content");
            if (!(obj16 instanceof Map)) {
                obj16 = null;
            }
            Map map15 = (Map) obj16;
            if (map15 == null || (putContentIntoWrapper$default = putContentIntoWrapper$default(AbstractC10949fW0.m29450w0(map15), map2, map3, uIElementFactory, map4, false, 32, null)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "content in 'default' screen in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            return new AdaptyUI.FlowConfiguration.Screen.Flat(boxElement, putContentIntoWrapper$default, elementTree4, list, list2, list3, parseLifecycleActions, parseLifecycleActions2, parseLifecycleActions3, parseLifecycleActions4, twoWayBinding, twoWayBinding2, parseAlignedElements, parseAlignedElements2);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Object obj17 = map.get("content");
        if (!(obj17 instanceof Map)) {
            obj17 = null;
        }
        Map map16 = (Map) obj17;
        if (map16 == null || (elementTree2 = toElementTree(map16, map2, map3, uIElementFactory, map4)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "content in 'default' screen in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        return new AdaptyUI.FlowConfiguration.Screen.Plain(elementTree2, list, list2, list3, parseLifecycleActions, parseLifecycleActions2, parseLifecycleActions3, parseLifecycleActions4, twoWayBinding, twoWayBinding2, parseAlignedElements, parseAlignedElements2);
    }

    public static final AdaptyUI.FlowConfiguration.ScreenBundle mapScreens(Map<String, ? extends Object> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, UIElementFactory uIElementFactory, Map<String, ? extends Map<String, ? extends Object>> map4) {
        LayoutBehaviour layoutBehaviour;
        Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map5;
        Map<String, Object> map6;
        UIElementFactory uIElementFactory2;
        Map<String, ? extends Map<String, ? extends Object>> map7;
        AbstractC10379bz0.m10865q(map, ConfigNormalizerKt.SCREENS);
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(map3, "stateMap");
        AbstractC10379bz0.m10865q(uIElementFactory, "uiElementFactory");
        AbstractC10379bz0.m10865q(map4, "templates");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Map map8 = value instanceof Map ? (Map) value : null;
            if (map8 == null) {
                map5 = map2;
                map6 = map3;
                uIElementFactory2 = uIElementFactory;
                map7 = map4;
            } else {
                Object obj = map8.get("layout_behaviour");
                String str = (String) (obj instanceof String ? obj : null);
                if (str == null || (layoutBehaviour = LayoutBehaviour.INSTANCE.from(str)) == null) {
                    layoutBehaviour = LayoutBehaviour.DEFAULT;
                }
                map5 = map2;
                map6 = map3;
                uIElementFactory2 = uIElementFactory;
                map7 = map4;
                linkedHashMap.put(key, mapScreen(map8, layoutBehaviour, map5, map6, uIElementFactory2, map7));
            }
            map2 = map5;
            map3 = map6;
            uIElementFactory = uIElementFactory2;
            map4 = map7;
        }
        return new AdaptyUI.FlowConfiguration.ScreenBundle(linkedHashMap, map3);
    }

    public static /* synthetic */ AdaptyUI.FlowConfiguration.ScreenBundle mapScreens$default(Map map, Map map2, Map map3, UIElementFactory uIElementFactory, Map map4, int i, Object obj) {
        if ((i & 16) != 0) {
            map4 = C13157t00.f57499a;
        }
        return mapScreens(map, map2, map3, uIElementFactory, map4);
    }

    private static final List<OverlayItem> parseAlignedElements(Map<String, ? extends Object> map, String str, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, UIElementFactory uIElementFactory, Map<String, ? extends Map<String, ? extends Object>> map4) {
        Object obj = map.get(str);
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Map map5 = obj2 instanceof Map ? (Map) obj2 : null;
            OverlayItem overlayItem = map5 != null ? OverlayItemMappingKt.toOverlayItem(map5, new ViewConfigurationScreenMappingKt$parseAlignedElements$1$1(uIElementFactory, map2, map3, map4)) : null;
            if (overlayItem != null) {
                arrayList.add(overlayItem);
            }
        }
        return arrayList;
    }

    private static final List<Action> parseLifecycleActions(Map<String, ? extends Object> map, String str) {
        Action action;
        Object obj = map.get(str);
        if (!(obj instanceof Map)) {
            obj = null;
        }
        Map map2 = (Map) obj;
        if (map2 != null && (action = InteractiveAttributeMappingKt.toAction(map2)) != null) {
            return Uv2.m7483R(action);
        }
        Object obj2 = map.get(str);
        if (!(obj2 instanceof Iterable)) {
            obj2 = null;
        }
        Iterable iterable = (Iterable) obj2;
        if (iterable == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : iterable) {
            Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
            Action action2 = map3 != null ? InteractiveAttributeMappingKt.toAction(map3) : null;
            if (action2 != null) {
                arrayList.add(action2);
            }
        }
        return arrayList;
    }

    private static final ContentWrapper putContentIntoWrapper(Map<String, Object> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, UIElementFactory uIElementFactory, Map<String, ? extends Map<String, ? extends Object>> map4, boolean z) {
        BaseProps baseProps;
        Object remove = map.remove(V_ALIGN);
        if (remove == null) {
            remove = DEFAULT_CONTENT_V_ALIGN;
        }
        if (z) {
            Object remove2 = map.remove(DECORATOR);
            Shape shape = remove2 != null ? CommonAttributeMappingKt.toShape(remove2) : null;
            Object remove3 = map.remove(PADDING);
            EdgeEntities edgeEntities = remove3 != null ? CommonAttributeMappingKt.toEdgeEntities(remove3) : null;
            Object obj = map.get(OPACITY);
            Number number = obj instanceof Number ? (Number) obj : null;
            float floatValue = number != null ? number.floatValue() : 1.0f;
            Object remove4 = map.remove(ROTATION);
            Rotation staticRotation = remove4 != null ? CommonAttributeMappingKt.toStaticRotation(remove4) : null;
            Object remove5 = map.remove(SCALE);
            baseProps = new BaseProps(null, null, null, shape, edgeEntities, null, floatValue, null, staticRotation, remove5 != null ? CommonAttributeMappingKt.toStaticScale(remove5) : null, null, EventHandlerMappingKt.extractEventHandlers(map), 1191, null);
            map.remove(OPACITY);
            map.remove(EVENT_HANDLERS);
        } else {
            baseProps = null;
        }
        Object remove6 = map.remove(OFFSET);
        return new ContentWrapper(toElementTree(map, map2, map3, uIElementFactory, map4), AlignKt.plus(CommonAttributeMappingKt.toVerticalAlign$default(remove, null, 1, null), CommonAttributeMappingKt.toHorizontalAlign$default(map.remove(H_ALIGN), null, 1, null)), baseProps, remove6 != null ? CommonAttributeMappingKt.toOffset(remove6) : null);
    }

    public static /* synthetic */ ContentWrapper putContentIntoWrapper$default(Map map, Map map2, Map map3, UIElementFactory uIElementFactory, Map map4, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        return putContentIntoWrapper(map, map2, map3, uIElementFactory, map4, z);
    }

    private static final Map<String, AppearanceAnimation> toAppearanceMap(Map<String, ? extends Object> map) {
        List list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Map map2 = value instanceof Map ? (Map) value : null;
            if (map2 != null) {
                Object obj = map2.get("background");
                Map map3 = obj instanceof Map ? (Map) obj : null;
                Animation<?> animation = map3 != null ? CommonAttributeMappingKt.toAnimation(map3) : null;
                Object obj2 = map2.get("content");
                Iterable iterable = obj2 instanceof Iterable ? (Iterable) obj2 : null;
                if (iterable != null) {
                    list = new ArrayList();
                    for (Object obj3 : iterable) {
                        Map map4 = obj3 instanceof Map ? (Map) obj3 : null;
                        Animation<?> animation2 = map4 != null ? CommonAttributeMappingKt.toAnimation(map4) : null;
                        if (animation2 != null) {
                            list.add(animation2);
                        }
                    }
                } else {
                    list = C12994s00.f56619a;
                }
                linkedHashMap.put(key, new AppearanceAnimation(animation, list));
            }
        }
        return linkedHashMap;
    }

    private static final UIElement toElementTree(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, UIElementFactory uIElementFactory, Map<String, ? extends Map<String, ? extends Object>> map4) {
        return uIElementFactory.createElementTree(map, map2, map3, map4);
    }

    private static final Map<String, ScreenTransition> toTransitionsMap(Map<String, ? extends Object> map) {
        List list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Map map2 = value instanceof Map ? (Map) value : null;
            if (map2 != null) {
                Object obj = map2.get("outgoing");
                Iterable iterable = obj instanceof Iterable ? (Iterable) obj : null;
                List list2 = C12994s00.f56619a;
                if (iterable != null) {
                    list = new ArrayList();
                    for (Object obj2 : iterable) {
                        Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
                        Animation<?> animation = map3 != null ? CommonAttributeMappingKt.toAnimation(map3) : null;
                        if (animation != null) {
                            list.add(animation);
                        }
                    }
                } else {
                    list = list2;
                }
                Object obj3 = map2.get("incoming");
                Iterable iterable2 = obj3 instanceof Iterable ? (Iterable) obj3 : null;
                if (iterable2 != null) {
                    list2 = new ArrayList();
                    for (Object obj4 : iterable2) {
                        Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                        Animation<?> animation2 = map4 != null ? CommonAttributeMappingKt.toAnimation(map4) : null;
                        if (animation2 != null) {
                            list2.add(animation2);
                        }
                    }
                }
                Object obj5 = map2.get("is_incoming_on_top");
                Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
                if (bool == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC8323vk.m35203n("'is_incoming_on_top' in ScreenTransition '", key, "' should not be null"), AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
                linkedHashMap.put(key, new ScreenTransition(list, list2, bool.booleanValue()));
            }
        }
        return linkedHashMap;
    }
}

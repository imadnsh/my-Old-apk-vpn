package com.adapty.p007ui.internal.mapping.viewconfig;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.models.AdaptyFlow;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.element.IfElementMappingKt;
import com.adapty.p007ui.internal.mapping.element.UIElementFactory;
import com.adapty.p007ui.internal.mapping.element.UIElementFactoryKt;
import com.adapty.p007ui.internal.utils.FlowMode;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8539yz;
import p000.C13972y00;
import p000.GV0;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\"\u0010\b\u001a\u001e\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000b0\tj\u0002`\fH\u0002J(\u0010\r\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J(\u0010\r\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J2\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00152\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nj\u0002`\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;", "", "uiElementFactory", "Lcom/adapty/ui/internal/mapping/element/UIElementFactory;", "(Lcom/adapty/ui/internal/mapping/element/UIElementFactory;)V", "findMediaUrls", "", "", ViewConfigurationMapper.ASSETS, "", "", "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;", "Lcom/adapty/ui/internal/mapping/viewconfig/JsonArray;", AdaptyImmutableMapTypeAdapterFactory.MAP, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "data", "flow", "Lcom/adapty/models/AdaptyFlow;", C5126m4.a.f35779t, "Lcom/adapty/ui/internal/utils/FlowMode;", "mapToMediaUrls", "Lkotlin/Pair;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewConfigurationMapper {
    public static final String ANDROID_LOCALE_ID = "android_locale_id";
    public static final String ASSETS = "assets";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DATA = "data";
    public static final String DEFAULT_LOCALIZATION = "default_localization";

    /* renamed from: ID */
    public static final String f22838ID = "id";
    public static final String IS_HARD_PAYWALL = "is_hard_paywall";
    public static final String LANG = "lang";
    public static final String LOCALIZATIONS = "localizations";
    public static final String PAYWALL_BUILDER_CONFIG = "paywall_builder_config";
    public static final String PAYWALL_BUILDER_ID = "paywall_builder_id";
    public static final String TYPE = "type";
    public static final String URL = "url";
    private final UIElementFactory uiElementFactory;

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\u0010\u001a\u00020\u001124\b\u0002\u0010\u0012\u001a.\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0014\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u0014j\u0002`\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper$Companion;", "", "()V", "ANDROID_LOCALE_ID", "", "ASSETS", "DATA", "DEFAULT_LOCALIZATION", "ID", "IS_HARD_PAYWALL", "LANG", "LOCALIZATIONS", "PAYWALL_BUILDER_CONFIG", "PAYWALL_BUILDER_ID", "TYPE", "URL", "createDefault", "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;", "videoMapperFn", "Lkotlin/Function2;", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ViewConfigurationMapper createDefault$default(Companion companion, Function2 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                function2 = null;
            }
            return companion.createDefault(function2);
        }

        public final ViewConfigurationMapper createDefault(Function2 videoMapperFn) {
            IfElementMappingKt.setHasVideoSupport(videoMapperFn != null);
            GV0 gv0 = new GV0();
            gv0.put("image", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$1.INSTANCE));
            gv0.put("text", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$2.INSTANCE));
            gv0.put("space", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$3.INSTANCE));
            gv0.put("timer", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$4.INSTANCE));
            gv0.put("toggle", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$5.INSTANCE));
            gv0.put("text_field", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$6.INSTANCE));
            gv0.put("text_editor", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$7.INSTANCE));
            gv0.put("slider", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$8.INSTANCE));
            gv0.put("horizontal_progress", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$9.INSTANCE));
            gv0.put("vertical_progress", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$10.INSTANCE));
            gv0.put("radial_progress", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$11.INSTANCE));
            gv0.put("text_progress", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$12.INSTANCE));
            gv0.put("wheel_picker", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$13.INSTANCE));
            gv0.put("wheel_items_picker", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$14.INSTANCE));
            gv0.put("wheel_range_picker", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$15.INSTANCE));
            gv0.put("compact_datetime_picker", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$16.INSTANCE));
            gv0.put("wheel_datetime_picker", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$17.INSTANCE));
            gv0.put("graphical_datetime_picker", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$18.INSTANCE));
            gv0.put("screen_holder", UIElementFactoryKt.leaf(ViewConfigurationMapper$Companion$createDefault$mappers$1$19.INSTANCE));
            gv0.put("box", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$20.INSTANCE));
            gv0.put("button", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$21.INSTANCE));
            gv0.put("legacy_button", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$22.INSTANCE));
            gv0.put("column", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$23.INSTANCE));
            gv0.put("legacy_column", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$24.INSTANCE));
            gv0.put("v_stack", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$25.INSTANCE));
            gv0.put("h_stack", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$26.INSTANCE));
            gv0.put("z_stack", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$27.INSTANCE));
            gv0.put("row", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$28.INSTANCE));
            gv0.put("legacy_row", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$29.INSTANCE));
            gv0.put("pager", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$30.INSTANCE));
            gv0.put("section", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$31.INSTANCE));
            gv0.put("if", UIElementFactoryKt.container(ViewConfigurationMapper$Companion$createDefault$mappers$1$32.INSTANCE));
            if (videoMapperFn != null) {
                gv0.put("video", UIElementFactoryKt.leaf(videoMapperFn));
            }
            return new ViewConfigurationMapper(new UIElementFactory(gv0.m2639b()));
        }

        private Companion() {
        }
    }

    public ViewConfigurationMapper(UIElementFactory uIElementFactory) {
        AbstractC10379bz0.m10865q(uIElementFactory, "uiElementFactory");
        this.uiElementFactory = uIElementFactory;
    }

    private final Set<String> findMediaUrls(Iterable<? extends Map<String, ? extends Object>> assets) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map<String, ? extends Object> map : assets) {
            Object obj = map.get("type");
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str = (String) obj;
            if (AbstractC10379bz0.m10859k(str, "image")) {
                Object obj2 = map.get("url");
                String str2 = (String) (obj2 instanceof String ? obj2 : null);
                if (str2 != null) {
                    linkedHashSet.add(str2);
                }
            } else if (AbstractC10379bz0.m10859k(str, "video")) {
                Object obj3 = map.get("image");
                if (!(obj3 instanceof Map)) {
                    obj3 = null;
                }
                Map map2 = (Map) obj3;
                if (map2 != null) {
                    Object obj4 = map2.get("url");
                    String str3 = (String) (obj4 instanceof String ? obj4 : null);
                    if (str3 != null) {
                        linkedHashSet.add(str3);
                    }
                }
            }
        }
        return linkedHashSet;
    }

    public final AdaptyUI.FlowConfiguration map(Map<String, ? extends Object> data, AdaptyFlow flow) {
        AbstractC10379bz0.m10865q(data, "data");
        AbstractC10379bz0.m10865q(flow, "flow");
        return map(data, new FlowMode.Live(flow));
    }

    public final Pair<String, Set<String>> mapToMediaUrls(Map<String, ? extends Object> data) {
        AbstractC10379bz0.m10865q(data, "data");
        Object obj = data.get("paywall_builder_id");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "id in ViewConfiguration should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = data.get("paywall_builder_config");
        if (!(obj2 instanceof Map)) {
            obj2 = null;
        }
        Map map = (Map) obj2;
        if (map == null) {
            return new Pair<>(str, C13972y00.f60869a);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Object obj3 = map.get(ASSETS);
        if (!(obj3 instanceof Iterable)) {
            obj3 = null;
        }
        Iterable<? extends Map<String, ? extends Object>> iterable = (Iterable) obj3;
        if (iterable != null) {
            AbstractC8539yz.m36252x0(findMediaUrls(iterable), linkedHashSet);
        }
        Object obj4 = map.get(LOCALIZATIONS);
        if (!(obj4 instanceof Iterable)) {
            obj4 = null;
        }
        Iterable iterable2 = (Iterable) obj4;
        if (iterable2 != null) {
            Iterator it = iterable2.iterator();
            while (it.hasNext()) {
                Object obj5 = ((Map) it.next()).get(ASSETS);
                if (!(obj5 instanceof Iterable)) {
                    obj5 = null;
                }
                Iterable<? extends Map<String, ? extends Object>> iterable3 = (Iterable) obj5;
                if (iterable3 != null) {
                    AbstractC8539yz.m36252x0(findMediaUrls(iterable3), linkedHashSet);
                }
            }
        }
        return new Pair<>(str, linkedHashSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x013d, code lost:
    
        if (r0 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0109, code lost:
    
        if (r4 == null) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.ui.AdaptyUI.FlowConfiguration map(java.util.Map<java.lang.String, ? extends java.lang.Object> r22, com.adapty.p007ui.internal.utils.FlowMode r23) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper.map(java.util.Map, com.adapty.ui.internal.utils.FlowMode):com.adapty.ui.AdaptyUI$FlowConfiguration");
    }
}

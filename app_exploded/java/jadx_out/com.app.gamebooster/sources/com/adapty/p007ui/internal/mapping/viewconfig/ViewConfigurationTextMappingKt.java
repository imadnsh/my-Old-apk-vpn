package com.adapty.p007ui.internal.mapping.viewconfig;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.text.TagConverterKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C12994s00;
import p000.GV0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000P\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00152\u000e\u0010\u0017\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0015H\u0002\u001a$\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\u0002`\u001bH\u0002\u001a\u0014\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002\u001a\"\u0010\u001d\u001a\u00020\u001e2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\u0002`\u001bH\u0002\u001a\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0001H\u0002\u001a\u001a\u0010 \u001a\u0004\u0018\u00010!2\u000e\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0015H\u0002\u001a\"\u0010#\u001a\u00020$2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\u0002`\u001bH\u0002\u001a<\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020$0\u00152\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\u0002`\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010)H\u0000\u001a(\u0010*\u001a\u0004\u0018\u00010\u0019*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\u0002`\u001b2\u0006\u0010+\u001a\u00020\u0001H\u0002\u001a\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0015H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006/"}, m32050d2 = {"ACTION", "", "ATTRS", "BACKGROUND", "COLOR", "CONVERTER", "FALLBACK", "FONT", "ID", "IMAGE", "LETTER_SPACING", "LOCALIZATIONS", "SIZE", "STRIKE", "STRINGS", "TAG", "TEXT", "TINT", "UNDERLINE", "VALUE", "extractConverterParams", "", "", "raw", "mapRichText", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;", "rawRichText", "Lcom/adapty/ui/internal/mapping/viewconfig/JsonObject;", "", "mapRichTextAttrs", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "rawRichTextAttrs", "mapRichTextItem", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;", "rawRichTextItem", "mapTextItem", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "rawTextItem", "mapTexts", "config", "localesOrderedDesc", "", "getAsRichText", "key", "toItemActions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewConfigurationTextMappingKt {
    private static final String ACTION = "action";
    private static final String ATTRS = "attributes";
    private static final String BACKGROUND = "background";
    private static final String COLOR = "color";
    private static final String CONVERTER = "converter";
    private static final String FALLBACK = "fallback";
    private static final String FONT = "font";

    /* renamed from: ID */
    private static final String f22839ID = "id";
    private static final String IMAGE = "image";
    private static final String LETTER_SPACING = "letter_spacing";
    private static final String LOCALIZATIONS = "localizations";
    private static final String SIZE = "size";
    private static final String STRIKE = "strike";
    private static final String STRINGS = "strings";
    private static final String TAG = "tag";
    private static final String TEXT = "text";
    private static final String TINT = "tint";
    private static final String UNDERLINE = "underline";
    private static final String VALUE = "value";

    private static final Map<String, Object> extractConverterParams(Map<?, ?> map) {
        GV0 gv0 = new GV0();
        Object obj = map.get("format");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null) {
        }
        Object obj2 = map.get(TagConverterKt.CONVERTER_PARAM_DATE_STYLE);
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        if (str2 != null) {
        }
        Object obj3 = map.get(TagConverterKt.CONVERTER_PARAM_TIME_STYLE);
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str3 = (String) obj3;
        if (str3 != null) {
            gv0.put(TagConverterKt.CONVERTER_PARAM_TIME_STYLE, str3);
        }
        GV0 m2639b = gv0.m2639b();
        if (m2639b.isEmpty()) {
            return null;
        }
        return m2639b;
    }

    private static final AdaptyUI.FlowConfiguration.RichText getAsRichText(Map<String, ? extends Object> map, String str) {
        AdaptyUI.FlowConfiguration.RichText mapRichText;
        Object obj = map.get(str);
        if (!(obj instanceof Iterable)) {
            obj = null;
        }
        Iterable iterable = (Iterable) obj;
        if (iterable != null && (mapRichText = mapRichText((Iterable<?>) iterable)) != null) {
            return mapRichText;
        }
        Object obj2 = map.get(str);
        if (!(obj2 instanceof Map)) {
            obj2 = null;
        }
        Map map2 = (Map) obj2;
        AdaptyUI.FlowConfiguration.RichText mapRichText2 = map2 != null ? mapRichText((Map<String, ? extends Object>) map2) : null;
        if (mapRichText2 != null) {
            return mapRichText2;
        }
        Object obj3 = map.get(str);
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str2 = (String) obj3;
        if (str2 != null) {
            return new AdaptyUI.FlowConfiguration.RichText(mapRichTextItem(str2));
        }
        return null;
    }

    private static final AdaptyUI.FlowConfiguration.RichText mapRichText(Map<String, ? extends Object> map) {
        AdaptyUI.FlowConfiguration.RichText.Item mapRichTextItem = mapRichTextItem(map);
        if (mapRichTextItem == null) {
            return null;
        }
        return new AdaptyUI.FlowConfiguration.RichText(mapRichTextItem);
    }

    private static final AdaptyUI.FlowConfiguration.RichText.Attributes mapRichTextAttrs(Map<String, ? extends Object> map) {
        Object obj = map.get(FONT);
        VisualValue assetVisualValue = obj != null ? CommonAttributeMappingKt.toAssetVisualValue(obj) : null;
        Object obj2 = map.get(SIZE);
        if (!(obj2 instanceof Number)) {
            obj2 = null;
        }
        Number number = (Number) obj2;
        Float valueOf = number != null ? Float.valueOf(number.floatValue()) : null;
        Object obj3 = map.get(STRIKE);
        if (!(obj3 instanceof Boolean)) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Object obj4 = map.get(UNDERLINE);
        if (!(obj4 instanceof Boolean)) {
            obj4 = null;
        }
        Boolean bool2 = (Boolean) obj4;
        boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Object obj5 = map.get("color");
        VisualValue visualValue = obj5 != null ? CommonAttributeMappingKt.toVisualValue(obj5) : null;
        Object obj6 = map.get("background");
        VisualValue visualValue2 = obj6 != null ? CommonAttributeMappingKt.toVisualValue(obj6) : null;
        Object obj7 = map.get(TINT);
        VisualValue visualValue3 = obj7 != null ? CommonAttributeMappingKt.toVisualValue(obj7) : null;
        Object obj8 = map.get(LETTER_SPACING);
        if (!(obj8 instanceof Number)) {
            obj8 = null;
        }
        Number number2 = (Number) obj8;
        return new AdaptyUI.FlowConfiguration.RichText.Attributes(assetVisualValue, valueOf, booleanValue, booleanValue2, visualValue, visualValue2, visualValue3, number2 != null ? Float.valueOf(number2.floatValue()) : null);
    }

    private static final AdaptyUI.FlowConfiguration.RichText.Item mapRichTextItem(String str) {
        return new AdaptyUI.FlowConfiguration.RichText.Item.Text(str, null, null, 4, null);
    }

    private static final AdaptyUI.FlowConfiguration.TextItem mapTextItem(Map<String, ? extends Object> map) {
        Object obj = map.get("id");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        AdaptyUI.FlowConfiguration.RichText asRichText = getAsRichText(map, "value");
        if (str == null || asRichText == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "id and value in strings in Localization should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        return new AdaptyUI.FlowConfiguration.TextItem(asRichText, getAsRichText(map, FALLBACK));
    }

    public static final Map<String, AdaptyUI.FlowConfiguration.TextItem> mapTexts(Map<String, ? extends Object> map, Set<String> set) {
        Object obj;
        AbstractC10379bz0.m10865q(map, "config");
        AbstractC10379bz0.m10865q(set, "localesOrderedDesc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : set) {
            Object obj2 = map.get("localizations");
            if (!(obj2 instanceof Iterable)) {
                obj2 = null;
            }
            Iterable iterable = (Iterable) obj2;
            if (iterable != null) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    Object obj3 = ((Map) obj).get("id");
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    if (AbstractC10379bz0.m10859k((String) obj3, str)) {
                        break;
                    }
                }
                Map map2 = (Map) obj;
                if (map2 != null) {
                    Object obj4 = map2.get(STRINGS);
                    if (!(obj4 instanceof Iterable)) {
                        obj4 = null;
                    }
                    Iterable<Map> iterable2 = (Iterable) obj4;
                    if (iterable2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Map map3 : iterable2) {
                            Object obj5 = map3.get("id");
                            if (!(obj5 instanceof String)) {
                                obj5 = null;
                            }
                            String str2 = (String) obj5;
                            Pair pair = str2 != null ? new Pair(str2, map3) : null;
                            if (pair != null) {
                                arrayList.add(pair);
                            }
                        }
                        linkedHashMap.putAll(AbstractC10949fW0.m29447t0(arrayList));
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList2.add(new Pair((String) entry.getKey(), mapTextItem((Map) entry.getValue())));
        }
        return AbstractC10949fW0.m29447t0(arrayList2);
    }

    private static final List<Action> toItemActions(Map<?, ?> map) {
        Action action;
        Object obj = map.get("action");
        C12994s00 c12994s00 = C12994s00.f56619a;
        if (obj == null) {
            return c12994s00;
        }
        Iterable iterable = obj instanceof Iterable ? (Iterable) obj : null;
        if (iterable == null) {
            Map map2 = obj instanceof Map ? (Map) obj : null;
            return (map2 == null || (action = InteractiveAttributeMappingKt.toAction(map2)) == null) ? c12994s00 : Uv2.m7483R(action);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
            Action action2 = map3 != null ? InteractiveAttributeMappingKt.toAction(map3) : null;
            if (action2 != null) {
                arrayList.add(action2);
            }
        }
        return arrayList;
    }

    private static final AdaptyUI.FlowConfiguration.RichText.Item mapRichTextItem(Map<?, ?> map) {
        Object obj = map.get("attributes");
        if (!(obj instanceof Map)) {
            obj = null;
        }
        Map map2 = (Map) obj;
        AdaptyUI.FlowConfiguration.RichText.Attributes mapRichTextAttrs = map2 != null ? mapRichTextAttrs(map2) : null;
        List<Action> itemActions = toItemActions(map);
        Object obj2 = map.get("image");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str = (String) obj2;
        if (str != null) {
            return new AdaptyUI.FlowConfiguration.RichText.Item.Image(str, mapRichTextAttrs, itemActions);
        }
        Object obj3 = map.get(TAG);
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str2 = (String) obj3;
        if (str2 != null) {
            Object obj4 = map.get(CONVERTER);
            return new AdaptyUI.FlowConfiguration.RichText.Item.Tag(str2, mapRichTextAttrs, itemActions, (String) (obj4 instanceof String ? obj4 : null), extractConverterParams(map));
        }
        Object obj5 = map.get("text");
        if (!(obj5 instanceof String)) {
            obj5 = null;
        }
        String str3 = (String) obj5;
        if (str3 != null) {
            return new AdaptyUI.FlowConfiguration.RichText.Item.Text(str3, mapRichTextAttrs, itemActions);
        }
        return null;
    }

    private static final AdaptyUI.FlowConfiguration.RichText mapRichText(Iterable<?> iterable) {
        AdaptyUI.FlowConfiguration.RichText.Item mapRichTextItem;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj instanceof String) {
                mapRichTextItem = mapRichTextItem((String) obj);
            } else {
                mapRichTextItem = obj instanceof Map ? mapRichTextItem((Map<?, ?>) obj) : null;
            }
            if (mapRichTextItem != null) {
                arrayList.add(mapRichTextItem);
            }
        }
        return new AdaptyUI.FlowConfiguration.RichText(arrayList);
    }
}

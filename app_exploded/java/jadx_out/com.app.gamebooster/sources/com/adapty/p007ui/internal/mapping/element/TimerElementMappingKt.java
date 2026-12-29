package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.TextAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.element.TimerElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringIdKt;
import com.google.firebase.messaging.Constants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C12994s00;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\u0007"}, m32050d2 = {"toTimerElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TimerElementMappingKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [s00] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v38, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v40 */
    public static final UIElement toTimerElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        ?? m7483R;
        Action action;
        TimerElement.Format format;
        Map map3;
        Object obj;
        StringId stringId;
        TimerElement.FormatItem formatItem;
        Integer num;
        StringId stringId2;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj2 = map.get("id");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str != null) {
            String str2 = str.length() > 0 ? str : null;
            if (str2 != null) {
                Object obj3 = map.get("action");
                Iterable iterable = obj3 instanceof Iterable ? (Iterable) obj3 : null;
                if (iterable != null) {
                    m7483R = new ArrayList();
                    for (Object obj4 : iterable) {
                        Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                        Action action2 = map4 != null ? InteractiveAttributeMappingKt.toAction(map4) : null;
                        if (action2 != null) {
                            m7483R.add(action2);
                        }
                    }
                } else {
                    Object obj5 = map.get("action");
                    Map map5 = obj5 instanceof Map ? (Map) obj5 : null;
                    m7483R = (map5 == null || (action = InteractiveAttributeMappingKt.toAction(map5)) == null) ? 0 : Uv2.m7483R(action);
                    if (m7483R == 0) {
                        m7483R = C12994s00.f56619a;
                    }
                }
                List list = m7483R;
                Object obj6 = map.get("format");
                if (obj6 == null || (stringId2 = StringIdKt.toStringId(obj6)) == null) {
                    Object obj7 = map.get("format");
                    Iterable iterable2 = obj7 instanceof Iterable ? (Iterable) obj7 : null;
                    if (iterable2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj8 : iterable2) {
                            if (!(obj8 instanceof Map) || (obj = (map3 = (Map) obj8).get("string_id")) == null || (stringId = StringIdKt.toStringId(obj)) == null) {
                                formatItem = null;
                            } else {
                                Object obj9 = map3.get(Constants.MessagePayloadKeys.FROM);
                                Number number = obj9 instanceof Number ? (Number) obj9 : null;
                                if (number == null) {
                                    throw LibraryGroupInternalsKt.adaptyError$default(null, "from in Timer format item must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
                                }
                                formatItem = new TimerElement.FormatItem(number.longValue(), stringId);
                            }
                            if (formatItem != null) {
                                arrayList.add(formatItem);
                            }
                        }
                        List m34819o1 = AbstractC8207tz.m34819o1(new Comparator() { // from class: com.adapty.ui.internal.mapping.element.TimerElementMappingKt$toTimerElement$$inlined$sortedByDescending$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return AbstractC0492HP.m3133q(Long.valueOf(((TimerElement.FormatItem) t2).getFromSeconds()), Long.valueOf(((TimerElement.FormatItem) t).getFromSeconds()));
                            }
                        }, arrayList);
                        if (m34819o1.isEmpty()) {
                            m34819o1 = null;
                        }
                        if (m34819o1 != null) {
                            format = new TimerElement.Format(m34819o1);
                        }
                    }
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "format in Timer must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
                format = new TimerElement.Format(Uv2.m7483R(new TimerElement.FormatItem(Long.MAX_VALUE, stringId2)));
                TextAlign textAlign$default = TextAttributeMappingKt.toTextAlign$default(map.get("align"), null, 1, null);
                BaseTextElement.Attributes textAttributes = BaseUIElementMappingKt.toTextAttributes(map);
                Object obj10 = map.get("max_rows");
                Number number2 = obj10 instanceof Number ? (Number) obj10 : null;
                if (number2 != null) {
                    int intValue = number2.intValue();
                    Integer valueOf = Integer.valueOf(intValue);
                    if (intValue > 0) {
                        num = valueOf;
                        return new TimerElement(str2, list, format, textAlign$default, textAttributes, num, BaseUIElementMappingKt.toOnOverflowMode(map), BaseUIElementMappingKt.extractBaseProps(map));
                    }
                }
                num = null;
                return new TimerElement(str2, list, format, textAlign$default, textAttributes, num, BaseUIElementMappingKt.toOnOverflowMode(map), BaseUIElementMappingKt.extractBaseProps(map));
            }
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, "id in Timer must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }
}

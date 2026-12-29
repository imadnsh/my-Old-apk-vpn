package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.TextAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.adapty.p007ui.internal.p008ui.element.TextElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringIdKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000¨\u0006\u0007"}, m32050d2 = {"toTextElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TextElementMappingKt {
    public static final UIElement toTextElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        StringId stringId;
        Integer num;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj = map.get("string_id");
        if (obj == null || (stringId = StringIdKt.toStringId(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "string_id in Text must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        TextAlign textAlign$default = TextAttributeMappingKt.toTextAlign$default(map.get("align"), null, 1, null);
        Object obj2 = map.get("max_rows");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number != null) {
            int intValue = number.intValue();
            Integer valueOf = Integer.valueOf(intValue);
            if (intValue > 0) {
                num = valueOf;
                return new TextElement(stringId, textAlign$default, num, BaseUIElementMappingKt.toOnOverflowMode(map), BaseUIElementMappingKt.toTextAttributes(map), BaseUIElementMappingKt.extractBaseProps(map));
            }
        }
        num = null;
        return new TextElement(stringId, textAlign$default, num, BaseUIElementMappingKt.toOnOverflowMode(map), BaseUIElementMappingKt.toTextAttributes(map), BaseUIElementMappingKt.extractBaseProps(map));
    }
}

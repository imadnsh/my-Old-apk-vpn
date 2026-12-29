package com.adapty.p007ui.internal.mapping.viewconfig;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.element.DateTimePickerElementMappingKt;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C10319bf0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public /* synthetic */ class ViewConfigurationMapper$Companion$createDefault$mappers$1$18 extends C10319bf0 implements Function2 {
    public static final ViewConfigurationMapper$Companion$createDefault$mappers$1$18 INSTANCE = new ViewConfigurationMapper$Companion$createDefault$mappers$1$18();

    public ViewConfigurationMapper$Companion$createDefault$mappers$1$18() {
        super(2, DateTimePickerElementMappingKt.class, "toGraphicalDateTimePickerElement", "toGraphicalDateTimePickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final UIElement invoke(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        AbstractC10379bz0.m10865q(map, "p0");
        AbstractC10379bz0.m10865q(map2, "p1");
        return DateTimePickerElementMappingKt.toGraphicalDateTimePickerElement(map, map2);
    }
}

package com.adapty.p007ui.internal.mapping.viewconfig;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.element.LegacyButtonElementMappingKt;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.InterfaceC9148Je0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public /* synthetic */ class ViewConfigurationMapper$Companion$createDefault$mappers$1$22 extends C10319bf0 implements InterfaceC9148Je0 {
    public static final ViewConfigurationMapper$Companion$createDefault$mappers$1$22 INSTANCE = new ViewConfigurationMapper$Companion$createDefault$mappers$1$22();

    public ViewConfigurationMapper$Companion$createDefault$mappers$1$22() {
        super(5, LegacyButtonElementMappingKt.class, "toLegacyButtonElement", "toLegacyButtonElement(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;", 1);
    }

    public final UIElement invoke(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, int i, Function2 function2) {
        AbstractC10379bz0.m10865q(map, "p0");
        AbstractC10379bz0.m10865q(map2, "p1");
        AbstractC10379bz0.m10865q(map3, "p2");
        AbstractC10379bz0.m10865q(function2, "p4");
        return LegacyButtonElementMappingKt.toLegacyButtonElement(map, map2, map3, i, function2);
    }

    @Override // p000.InterfaceC9148Je0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return invoke((Map<?, ?>) obj, (Map<String, ? extends AdaptyUI.FlowConfiguration.Asset>) obj2, (Map<String, Object>) obj3, ((Number) obj4).intValue(), (Function2) obj5);
    }
}

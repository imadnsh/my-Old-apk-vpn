package com.adapty.p007ui.internal.mapping.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/ui/element/UIElement;", "childConfig", "", "nextShrink", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UIElementFactory$createElement$backgrounds$1$1 extends EI0 implements Function2 {
    final /* synthetic */ Map<String, AdaptyUI.FlowConfiguration.Asset> $assets;
    final /* synthetic */ Map<String, Map<String, Object>> $childSlots;
    final /* synthetic */ Map<String, Object> $stateMap;
    final /* synthetic */ Map<String, Map<String, Object>> $templates;
    final /* synthetic */ UIElementFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UIElementFactory$createElement$backgrounds$1$1(UIElementFactory uIElementFactory, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, Map<String, Object> map2, Map<String, ? extends Map<String, ? extends Object>> map3, Map<String, ? extends Map<String, ? extends Object>> map4) {
        super(2);
        this.this$0 = uIElementFactory;
        this.$assets = map;
        this.$stateMap = map2;
        this.$templates = map3;
        this.$childSlots = map4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((Map<?, ?>) obj, ((Number) obj2).intValue());
    }

    public final UIElement invoke(Map<?, ?> map, int i) {
        UIElement createElement;
        AbstractC10379bz0.m10865q(map, "childConfig");
        createElement = this.this$0.createElement(map, this.$assets, this.$stateMap, this.$templates, i, this.$childSlots);
        return createElement;
    }
}

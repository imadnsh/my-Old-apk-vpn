package com.adapty.p007ui.internal.mapping.element;

import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003H\n¢\u0006\u0002\b\u0004"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/ui/element/UIElement;", "childConfig", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyColumnElementMappingKt$toLegacyColumnElement$1$1 extends EI0 implements Function1 {
    final /* synthetic */ Function2 $childMapper;
    final /* synthetic */ int $inheritShrink;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyColumnElementMappingKt$toLegacyColumnElement$1$1(Function2 function2, int i) {
        super(1);
        this.$childMapper = function2;
        this.$inheritShrink = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final UIElement invoke(Map<?, ?> map) {
        AbstractC10379bz0.m10865q(map, "childConfig");
        return (UIElement) this.$childMapper.invoke(map, Integer.valueOf(this.$inheritShrink));
    }
}

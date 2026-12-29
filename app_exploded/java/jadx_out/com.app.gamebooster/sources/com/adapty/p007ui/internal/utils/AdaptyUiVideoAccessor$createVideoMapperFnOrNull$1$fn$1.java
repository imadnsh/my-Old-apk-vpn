package com.adapty.p007ui.internal.utils;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003j\u0002`\u0007H\n¢\u0006\u0002\b\b"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/ui/element/UIElement;", "config", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyUiVideoAccessor$createVideoMapperFnOrNull$1$fn$1 extends EI0 implements Function2 {
    final /* synthetic */ Method $method;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUiVideoAccessor$createVideoMapperFnOrNull$1$fn$1(Method method) {
        super(2);
        this.$method = method;
    }

    @Override // kotlin.jvm.functions.Function2
    public final UIElement invoke(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        AbstractC10379bz0.m10865q(map, "config");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object invoke = this.$method.invoke(null, map, map2);
        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type com.adapty.ui.internal.ui.element.UIElement");
        return (UIElement) invoke;
    }
}

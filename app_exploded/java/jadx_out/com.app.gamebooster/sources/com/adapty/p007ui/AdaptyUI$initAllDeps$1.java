package com.adapty.p007ui;

import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.utils.AdaptyUiVideoAccessor;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI$initAllDeps$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyUiVideoAccessor $adaptyUiVideoAccessor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUI$initAllDeps$1(AdaptyUiVideoAccessor adaptyUiVideoAccessor) {
        super(0);
        this.$adaptyUiVideoAccessor = adaptyUiVideoAccessor;
    }

    @Override // p000.InterfaceC13254te0
    public final ViewConfigurationMapper invoke() {
        return ViewConfigurationMapper.INSTANCE.createDefault(this.$adaptyUiVideoAccessor.createVideoMapperFnOrNull());
    }
}

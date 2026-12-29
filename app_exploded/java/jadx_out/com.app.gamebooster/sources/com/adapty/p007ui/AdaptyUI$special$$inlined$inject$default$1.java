package com.adapty.p007ui;

import com.adapty.internal.p006di.Dependencies;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "invoke", "()Ljava/lang/Object;", "com/adapty/internal/di/Dependencies$inject$1"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI$special$$inlined$inject$default$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $named;
    final /* synthetic */ InterfaceC13254te0 $putIfAbsent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUI$special$$inlined$inject$default$1(String str, InterfaceC13254te0 interfaceC13254te0) {
        super(0);
        this.$named = str;
        this.$putIfAbsent = interfaceC13254te0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.adapty.ui.internal.mapping.viewconfig.ViewConfigurationMapper, java.lang.Object] */
    @Override // p000.InterfaceC13254te0
    public final ViewConfigurationMapper invoke() {
        return Dependencies.INSTANCE.resolve(this.$named, IF1.f6249a.mo3768b(ViewConfigurationMapper.class), this.$putIfAbsent);
    }
}

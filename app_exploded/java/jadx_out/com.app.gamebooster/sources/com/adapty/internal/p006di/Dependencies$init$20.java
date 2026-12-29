package com.adapty.internal.p006di;

import com.adapty.internal.data.cloud.DefaultResponseBodyConverter;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C9696Ti0;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/DefaultResponseBodyConverter;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$20 extends EI0 implements InterfaceC13254te0 {
    public static final Dependencies$init$20 INSTANCE = new Dependencies$init$20();

    public Dependencies$init$20() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final DefaultResponseBodyConverter invoke() {
        return new DefaultResponseBodyConverter((C9696Ti0) Dependencies.INSTANCE.resolve("base", IF1.f6249a.mo3768b(C9696Ti0.class), null));
    }
}

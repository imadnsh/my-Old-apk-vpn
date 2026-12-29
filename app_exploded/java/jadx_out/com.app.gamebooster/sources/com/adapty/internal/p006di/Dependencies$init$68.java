package com.adapty.internal.p006di;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.utils.WebPaywallUrlCreator;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/utils/WebPaywallUrlCreator;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$68 extends EI0 implements InterfaceC13254te0 {
    public static final Dependencies$init$68 INSTANCE = new Dependencies$init$68();

    public Dependencies$init$68() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final WebPaywallUrlCreator invoke() {
        return new WebPaywallUrlCreator((CacheRepository) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(CacheRepository.class), null));
    }
}

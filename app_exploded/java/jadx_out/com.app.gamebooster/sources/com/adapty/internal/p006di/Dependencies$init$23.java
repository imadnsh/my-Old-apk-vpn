package com.adapty.internal.p006di;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cache.ResponseCacheKeyProvider;
import com.adapty.internal.data.cloud.MainRequestFactory;
import com.adapty.internal.data.cloud.NetConfigManager;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.PayloadProvider;
import com.adapty.models.AdaptyConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C9696Ti0;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/MainRequestFactory;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$23 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyConfig $config;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$23(AdaptyConfig adaptyConfig) {
        super(0);
        this.$config = adaptyConfig;
    }

    @Override // p000.InterfaceC13254te0
    public final MainRequestFactory invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new MainRequestFactory((CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null), (ResponseCacheKeyProvider) dependencies.resolve(null, jf1.mo3768b(ResponseCacheKeyProvider.class), null), (MetaInfoRetriever) dependencies.resolve(null, jf1.mo3768b(MetaInfoRetriever.class), null), (PayloadProvider) dependencies.resolve(null, jf1.mo3768b(PayloadProvider.class), null), (NetConfigManager) dependencies.resolve(null, jf1.mo3768b(NetConfigManager.class), null), (C9696Ti0) dependencies.resolve("base", jf1.mo3768b(C9696Ti0.class), null), this.$config);
    }
}

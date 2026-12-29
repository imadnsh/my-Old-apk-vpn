package com.adapty.internal.p006di;

import android.content.Context;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.cloud.StoreManager;
import com.adapty.internal.utils.ReplacementModeMapper;
import com.adapty.models.AdaptyConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/StoreManager;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$50 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $appContext;
    final /* synthetic */ AdaptyConfig $config;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$50(Context context, AdaptyConfig adaptyConfig) {
        super(0);
        this.$appContext = context;
        this.$config = adaptyConfig;
    }

    @Override // p000.InterfaceC13254te0
    public final StoreManager invoke() {
        Context context = this.$appContext;
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new StoreManager(context, (CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null), (ReplacementModeMapper) dependencies.resolve(null, jf1.mo3768b(ReplacementModeMapper.class), null), (AnalyticsTracker) dependencies.resolve("base", jf1.mo3768b(AnalyticsTracker.class), null), this.$config.getEnablePendingPrepaidPlans());
    }
}

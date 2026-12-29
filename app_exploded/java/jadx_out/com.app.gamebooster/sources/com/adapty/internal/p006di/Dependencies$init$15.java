package com.adapty.internal.p006di;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsEventRecorder;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C9696Ti0;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$15 extends EI0 implements InterfaceC13254te0 {
    public static final Dependencies$init$15 INSTANCE = new Dependencies$init$15();

    public Dependencies$init$15() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final AnalyticsEventRecorder invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new AnalyticsEventRecorder((CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null), (C9696Ti0) dependencies.resolve("analytics", jf1.mo3768b(C9696Ti0.class), null), (InterfaceC10122aQ1) dependencies.resolve("local", jf1.mo3768b(InterfaceC10122aQ1.class), null), (MetaInfoRetriever) dependencies.resolve(null, jf1.mo3768b(MetaInfoRetriever.class), null));
    }
}

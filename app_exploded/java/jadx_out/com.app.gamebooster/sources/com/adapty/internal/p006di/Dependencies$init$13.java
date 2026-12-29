package com.adapty.internal.p006di;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher;
import com.adapty.internal.data.cloud.HttpClient;
import com.adapty.internal.data.cloud.MainRequestFactory;
import com.adapty.internal.data.cloud.NetConfigManager;
import com.adapty.internal.utils.LifecycleManager;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$13 extends EI0 implements InterfaceC13254te0 {
    public static final Dependencies$init$13 INSTANCE = new Dependencies$init$13();

    public Dependencies$init$13() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final AnalyticsEventQueueDispatcher invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new AnalyticsEventQueueDispatcher((CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null), (HttpClient) dependencies.resolve("analytics", jf1.mo3768b(HttpClient.class), null), (MainRequestFactory) dependencies.resolve(null, jf1.mo3768b(MainRequestFactory.class), null), (NetConfigManager) dependencies.resolve(null, jf1.mo3768b(NetConfigManager.class), null), (LifecycleManager) dependencies.resolve(null, jf1.mo3768b(LifecycleManager.class), null), (InterfaceC10122aQ1) dependencies.resolve("local", jf1.mo3768b(InterfaceC10122aQ1.class), null), (InterfaceC10122aQ1) dependencies.resolve(ServiceProvider.NAMED_REMOTE, jf1.mo3768b(InterfaceC10122aQ1.class), null));
    }
}

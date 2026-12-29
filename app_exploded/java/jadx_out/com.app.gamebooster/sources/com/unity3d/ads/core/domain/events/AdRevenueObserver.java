package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8978Ga2;
import p000.C11037g02;
import p000.C7507k0;
import p000.C90;
import p000.InterfaceC1218SG;
import p000.Ti2;
import p000.W31;
import p000.W90;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;", "", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "getUniversalRequestForPayLoad", "LSG;", "scope", "Lcom/unity3d/ads/core/data/repository/AdRevenueRepository;", "adRevenueRepository", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "gatewayClient", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getRequestPolicy", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;LSG;Lcom/unity3d/ads/core/data/repository/AdRevenueRepository;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/log/Logger;)V", "LTi2;", "invoke", "()V", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "LSG;", "Lcom/unity3d/ads/core/data/repository/AdRevenueRepository;", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "Lcom/unity3d/ads/core/log/Logger;", "LW31;", "", "isRunning", "LW31;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdRevenueObserver {
    private final AdRevenueRepository adRevenueRepository;
    private final GatewayClient gatewayClient;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final W31 isRunning;
    private final Logger logger;
    private final InterfaceC1218SG scope;

    public AdRevenueObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, InterfaceC1218SG interfaceC1218SG, AdRevenueRepository adRevenueRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, Logger logger) {
        AbstractC10379bz0.m10865q(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(adRevenueRepository, "adRevenueRepository");
        AbstractC10379bz0.m10865q(gatewayClient, "gatewayClient");
        AbstractC10379bz0.m10865q(getRequestPolicy, "getRequestPolicy");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = interfaceC1218SG;
        this.adRevenueRepository = adRevenueRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.logger = logger;
        this.isRunning = AbstractC8978Ga2.m2690d(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invoke$lambda$1(AdRevenueObserver adRevenueObserver, Throwable th) {
        W31 w31 = adRevenueObserver.isRunning;
        Boolean bool = Boolean.FALSE;
        C11037g02 c11037g02 = (C11037g02) w31;
        c11037g02.getClass();
        c11037g02.m29682k(null, bool);
        return Ti2.f14964a;
    }

    public final void invoke() {
        C11037g02 c11037g02;
        Object value;
        Boolean bool;
        W31 w31 = this.isRunning;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!c11037g02.m29680i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        C90.m1066R(new W90(this.adRevenueRepository.getAdRevenueEvents(), new AdRevenueObserver$invoke$2(this, null), 2), this.scope).mo8849A(new C7507k0(this, 5));
    }
}

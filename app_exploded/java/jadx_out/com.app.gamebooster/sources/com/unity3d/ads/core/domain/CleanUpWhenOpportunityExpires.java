package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.EmbeddableAdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0567Ib;
import p000.C0756LG;
import p000.C14217zZ1;
import p000.InterfaceC0823MG;
import p000.InterfaceC1218SG;
import p000.Ti2;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires;", "", "LKG;", "defaultDispatcher", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "<init>", "(LKG;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "Lcom/unity3d/ads/adplayer/AdPlayer;", "adPlayer", "", "canBeRecovered", "(Lcom/unity3d/ads/adplayer/AdPlayer;)Z", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "LTi2;", "invoke", "(Lcom/unity3d/ads/core/data/model/AdObject;)V", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "LMG;", "coroutineExceptionHandler", "LMG;", "LSG;", "coroutineScope", "LSG;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CleanUpWhenOpportunityExpires {
    private final InterfaceC0823MG coroutineExceptionHandler;
    private final InterfaceC1218SG coroutineScope;
    private final Logger logger;
    private final SessionRepository sessionRepository;

    public CleanUpWhenOpportunityExpires(AbstractC0685KG abstractC0685KG, Logger logger, SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.logger = logger;
        this.sessionRepository = sessionRepository;
        C5773xa5c277d3 c5773xa5c277d3 = new C5773xa5c277d3(C0756LG.f8560a, this);
        this.coroutineExceptionHandler = c5773xa5c277d3;
        this.coroutineScope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), abstractC0685KG).plus(c5773xa5c277d3));
    }

    private final boolean canBeRecovered(AdPlayer adPlayer) {
        return this.sessionRepository.getNativeConfiguration().m29732z().m28721y() && adPlayer != null && !(adPlayer instanceof EmbeddableAdPlayer) && RecoverAdPlayerKt.isRenderProcessGone(adPlayer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invoke$lambda$2(CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, AdPlayer adPlayer, ZA0 za0, Throwable th) {
        if (!cleanUpWhenOpportunityExpires.canBeRecovered(adPlayer)) {
            za0.mo8854c(null);
        }
        return Ti2.f14964a;
    }

    public final void invoke(AdObject adObject) {
        InterfaceC1218SG adScope;
        AbstractC10379bz0.m10865q(adObject, "adObject");
        if (adObject.getAdScope() == null) {
            throw new IllegalArgumentException("AdObject does not have an adScope.");
        }
        C14217zZ1 m34687G = AbstractC13263th0.m34687G(this.coroutineScope, null, null, new CleanUpWhenOpportunityExpires$invoke$job$1(adObject, null), 3);
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (adScope = adPlayer.getScope()) == null) {
            adScope = adObject.getAdScope();
        }
        AbstractC13426uh0.m34980y(adScope.getCoroutineContext()).mo8849A(new C0567Ib(this, adPlayer, m34687G, 1));
    }
}

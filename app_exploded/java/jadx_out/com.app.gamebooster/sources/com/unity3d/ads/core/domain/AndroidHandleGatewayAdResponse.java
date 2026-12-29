package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.ironsource.C5115lf;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC8264us;
import p000.C12859r91;
import p000.C1582Xt;
import p000.C1649Yt;
import p000.C1715Zt;
import p000.C8145t5;
import p000.EnumC7472jT;
import p000.InterfaceC8489yF;
import p000.M10;

@Metadata(m32049d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J'\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u001c\u0010-\u001a\u0004\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010+H\u0082@¢\u0006\u0004\b-\u0010.JR\u00107\u001a\u0002062\u0006\u00100\u001a\u00020/2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00102\u001a\u0002012\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00103\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u000104H\u0096B¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010?R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010@R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010AR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010BR\u0014\u0010C\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse;", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "campaignRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;", "getLatestWebViewConfiguration", "Lcom/unity3d/ads/adplayer/AdPlayerScope;", "adPlayerScope", "Lcom/unity3d/ads/core/domain/LoadAdViewer;", "loadAdViewer", "Lcom/unity3d/ads/core/domain/CacheWebViewAssets;", "cacheWebViewAssets", "Lcom/unity3d/ads/core/domain/CacheAssets;", "cacheAssets", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/AdRefresh;", "adRefresh", "<init>", "(Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;Lcom/unity3d/ads/adplayer/AdPlayerScope;Lcom/unity3d/ads/core/domain/LoadAdViewer;Lcom/unity3d/ads/core/domain/CacheWebViewAssets;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/AdRefresh;)V", "Lt5;", C5115lf.f35640n, "LjT;", "adType", "", "canCacheAssetsNatively", "(Lt5;LjT;)Z", "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "requiredAssetsNotCachedFailure", "()Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "Lus;", "opportunityId", "", "placementId", "LXt;", "metadata", "LTi2;", "saveCampaignState", "(Lus;Ljava/lang/String;LXt;)V", "Lcom/unity3d/ads/adplayer/AdPlayer;", "adPlayer", "cleanup", "(Lcom/unity3d/ads/adplayer/AdPlayer;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Landroid/content/Context;", "context", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "Lcom/unity3d/ads/core/domain/LoadContext;", "loadContext", "Lcom/unity3d/ads/core/data/model/LoadResult;", "invoke", "(Lcom/unity3d/ads/UnityAdsLoadOptions;Lus;Lt5;Landroid/content/Context;Ljava/lang/String;LjT;ZLcom/unity3d/ads/core/domain/LoadContext;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;", "Lcom/unity3d/ads/adplayer/AdPlayerScope;", "Lcom/unity3d/ads/core/domain/LoadAdViewer;", "Lcom/unity3d/ads/core/domain/CacheWebViewAssets;", "Lcom/unity3d/ads/core/domain/CacheAssets;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/AdRefresh;", "isDeferredWebViewEnabled", "Z", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidHandleGatewayAdResponse implements HandleGatewayAdResponse {
    private final AdPlayerScope adPlayerScope;
    private final AdRefresh adRefresh;
    private final AdRepository adRepository;
    private final CacheAssets cacheAssets;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final CampaignRepository campaignRepository;
    private final GetLatestWebViewConfiguration getLatestWebViewConfiguration;
    private final boolean isDeferredWebViewEnabled;
    private final LoadAdViewer loadAdViewer;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    public AndroidHandleGatewayAdResponse(AdRepository adRepository, CampaignRepository campaignRepository, SendDiagnosticEvent sendDiagnosticEvent, GetLatestWebViewConfiguration getLatestWebViewConfiguration, AdPlayerScope adPlayerScope, LoadAdViewer loadAdViewer, CacheWebViewAssets cacheWebViewAssets, CacheAssets cacheAssets, SessionRepository sessionRepository, AdRefresh adRefresh) {
        AbstractC10379bz0.m10865q(adRepository, "adRepository");
        AbstractC10379bz0.m10865q(campaignRepository, "campaignRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(getLatestWebViewConfiguration, "getLatestWebViewConfiguration");
        AbstractC10379bz0.m10865q(adPlayerScope, "adPlayerScope");
        AbstractC10379bz0.m10865q(loadAdViewer, "loadAdViewer");
        AbstractC10379bz0.m10865q(cacheWebViewAssets, "cacheWebViewAssets");
        AbstractC10379bz0.m10865q(cacheAssets, "cacheAssets");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(adRefresh, "adRefresh");
        this.adRepository = adRepository;
        this.campaignRepository = campaignRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getLatestWebViewConfiguration = getLatestWebViewConfiguration;
        this.adPlayerScope = adPlayerScope;
        this.loadAdViewer = loadAdViewer;
        this.cacheWebViewAssets = cacheWebViewAssets;
        this.cacheAssets = cacheAssets;
        this.sessionRepository = sessionRepository;
        this.adRefresh = adRefresh;
    }

    private final boolean canCacheAssetsNatively(C8145t5 response, EnumC7472jT adType) {
        return adType != EnumC7472jT.DIAGNOSTIC_AD_TYPE_BANNER && response.m34571v() && response.m34566p().m8286f() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cleanup(AdPlayer adPlayer, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(C12859r91.f55981a, new AndroidHandleGatewayAdResponse$cleanup$2(adPlayer, null), interfaceC8489yF);
    }

    private final LoadResult.Failure requiredAssetsNotCachedFailure() {
        return new LoadResult.Failure(M10.PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "asset_cache", "Required campaign assets were not cached", null, 36, null);
    }

    private final void saveCampaignState(AbstractC8264us opportunityId, String placementId, C1582Xt metadata) {
        if (metadata.m8288h().isEmpty()) {
            return;
        }
        CampaignRepository campaignRepository = this.campaignRepository;
        C1649Yt m9088l = C1715Zt.m9088l();
        AbstractC10379bz0.m10864p(m9088l, "newBuilder(...)");
        AbstractC8264us m8288h = metadata.m8288h();
        AbstractC10379bz0.m10864p(m8288h, "getCampaignStateData(...)");
        m9088l.m8704b(m8288h);
        m9088l.m8705c(metadata.m8289i());
        AbstractC10379bz0.m10865q(placementId, "value");
        m9088l.m8708f(placementId);
        AbstractC10379bz0.m10865q(opportunityId, "value");
        m9088l.m8706d(opportunityId);
        AbstractC3086e build = m9088l.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        campaignRepository.setCampaign(opportunityId, (C1715Zt) build);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(5:5|6|7|8|9))|335|6|7|8|9|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0191, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0192, code lost:
    
        r2 = r0;
        r11 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x03cc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x06a4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x06a5, code lost:
    
        r2 = r0;
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x069f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x06a0, code lost:
    
        r2 = r0;
        r5 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0549 A[Catch: all -> 0x056a, CancellationException -> 0x056e, TryCatch #35 {CancellationException -> 0x056e, all -> 0x056a, blocks: (B:55:0x06b2, B:56:0x06bc, B:58:0x06cc, B:60:0x06e5, B:62:0x06d2, B:64:0x06d8, B:66:0x06e0, B:102:0x0565, B:123:0x0541, B:125:0x0549, B:129:0x0572, B:133:0x0589, B:134:0x05a2, B:136:0x05b0), top: B:122:0x0541 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0572 A[Catch: all -> 0x056a, CancellationException -> 0x056e, TryCatch #35 {CancellationException -> 0x056e, all -> 0x056a, blocks: (B:55:0x06b2, B:56:0x06bc, B:58:0x06cc, B:60:0x06e5, B:62:0x06d2, B:64:0x06d8, B:66:0x06e0, B:102:0x0565, B:123:0x0541, B:125:0x0549, B:129:0x0572, B:133:0x0589, B:134:0x05a2, B:136:0x05b0), top: B:122:0x0541 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0468 A[Catch: all -> 0x03c8, CancellationException -> 0x03cc, TryCatch #25 {all -> 0x03c8, blocks: (B:88:0x0727, B:154:0x045e, B:156:0x0468, B:158:0x048a, B:162:0x049d, B:165:0x04a6, B:168:0x04c3, B:171:0x04e7, B:173:0x04eb, B:178:0x0504, B:199:0x05ce, B:200:0x05e2, B:202:0x05e8, B:205:0x05f6, B:210:0x05fa, B:232:0x0731, B:241:0x042d, B:238:0x0453, B:254:0x03a4, B:259:0x03dd), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x048a A[Catch: all -> 0x03c8, CancellationException -> 0x03cc, TryCatch #25 {all -> 0x03c8, blocks: (B:88:0x0727, B:154:0x045e, B:156:0x0468, B:158:0x048a, B:162:0x049d, B:165:0x04a6, B:168:0x04c3, B:171:0x04e7, B:173:0x04eb, B:178:0x0504, B:199:0x05ce, B:200:0x05e2, B:202:0x05e8, B:205:0x05f6, B:210:0x05fa, B:232:0x0731, B:241:0x042d, B:238:0x0453, B:254:0x03a4, B:259:0x03dd), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0387 A[Catch: all -> 0x014f, CancellationException -> 0x0191, TRY_LEAVE, TryCatch #28 {all -> 0x014f, blocks: (B:150:0x0145, B:244:0x0185, B:246:0x0352, B:248:0x0387, B:252:0x0399, B:288:0x01b0, B:293:0x02ee, B:296:0x0301, B:307:0x01ca, B:309:0x01da, B:311:0x01ec, B:313:0x01e4, B:317:0x0226), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0395 A[Catch: all -> 0x03d0, CancellationException -> 0x03d3, TRY_ENTER, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x03d3, blocks: (B:250:0x0395, B:279:0x03a1, B:290:0x02a4, B:294:0x02f1, B:315:0x021c, B:319:0x024a), top: B:314:0x021c }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x069b A[Catch: all -> 0x069f, CancellationException -> 0x06a4, TRY_ENTER, TryCatch #29 {CancellationException -> 0x06a4, all -> 0x069f, blocks: (B:27:0x069b, B:34:0x072d, B:35:0x0730, B:52:0x06ac), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x02ee A[Catch: all -> 0x014f, CancellationException -> 0x0191, TRY_ENTER, TRY_LEAVE, TryCatch #28 {all -> 0x014f, blocks: (B:150:0x0145, B:244:0x0185, B:246:0x0352, B:248:0x0387, B:252:0x0399, B:288:0x01b0, B:293:0x02ee, B:296:0x0301, B:307:0x01ca, B:309:0x01da, B:311:0x01ec, B:313:0x01e4, B:317:0x0226), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0301 A[Catch: all -> 0x014f, CancellationException -> 0x0191, TRY_ENTER, TryCatch #28 {all -> 0x014f, blocks: (B:150:0x0145, B:244:0x0185, B:246:0x0352, B:248:0x0387, B:252:0x0399, B:288:0x01b0, B:293:0x02ee, B:296:0x0301, B:307:0x01ca, B:309:0x01da, B:311:0x01ec, B:313:0x01e4, B:317:0x0226), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x06a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x072d A[Catch: all -> 0x069f, CancellationException -> 0x06a4, TRY_ENTER, TryCatch #29 {CancellationException -> 0x06a4, all -> 0x069f, blocks: (B:27:0x069b, B:34:0x072d, B:35:0x0730, B:52:0x06ac), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0678 A[Catch: all -> 0x0673, TryCatch #12 {all -> 0x0673, blocks: (B:25:0x0695, B:43:0x0665, B:47:0x0678, B:79:0x0648), top: B:78:0x0648 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x06b2 A[Catch: all -> 0x056a, CancellationException -> 0x056e, TRY_ENTER, TryCatch #35 {CancellationException -> 0x056e, all -> 0x056a, blocks: (B:55:0x06b2, B:56:0x06bc, B:58:0x06cc, B:60:0x06e5, B:62:0x06d2, B:64:0x06d8, B:66:0x06e0, B:102:0x0565, B:123:0x0541, B:125:0x0549, B:129:0x0572, B:133:0x0589, B:134:0x05a2, B:136:0x05b0), top: B:122:0x0541 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0648 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0727 A[Catch: all -> 0x03c8, CancellationException -> 0x03cc, TRY_ENTER, TRY_LEAVE, TryCatch #25 {all -> 0x03c8, blocks: (B:88:0x0727, B:154:0x045e, B:156:0x0468, B:158:0x048a, B:162:0x049d, B:165:0x04a6, B:168:0x04c3, B:171:0x04e7, B:173:0x04eb, B:178:0x0504, B:199:0x05ce, B:200:0x05e2, B:202:0x05e8, B:205:0x05f6, B:210:0x05fa, B:232:0x0731, B:241:0x042d, B:238:0x0453, B:254:0x03a4, B:259:0x03dd), top: B:8:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00c7  */
    /* JADX WARN: Type inference failed for: r2v46, types: [int] */
    /* JADX WARN: Type inference failed for: r2v58, types: [int] */
    /* JADX WARN: Type inference failed for: r2v66, types: [int] */
    /* JADX WARN: Type inference failed for: r45v4, types: [M10] */
    /* JADX WARN: Type inference failed for: r45v5, types: [M10] */
    /* JADX WARN: Type inference failed for: r45v8, types: [M10] */
    /* JADX WARN: Type inference failed for: r45v9, types: [M10] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v32, types: [int] */
    @Override // com.unity3d.ads.core.domain.HandleGatewayAdResponse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(com.unity3d.ads.UnityAdsLoadOptions r44, p000.AbstractC8264us r45, p000.C8145t5 r46, android.content.Context r47, java.lang.String r48, p000.EnumC7472jT r49, boolean r50, com.unity3d.ads.core.domain.LoadContext r51, p000.InterfaceC8489yF r52) {
        /*
            Method dump skipped, instructions count: 1970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.invoke(com.unity3d.ads.UnityAdsLoadOptions, us, t5, android.content.Context, java.lang.String, jT, boolean, com.unity3d.ads.core.domain.LoadContext, yF):java.lang.Object");
    }
}

package com.unity3d.ads.core.data.model;

import android.app.Activity;
import androidx.media3.common.C1848C;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8264us;
import p000.EnumC7472jT;
import p000.InterfaceC1218SG;
import p000.W31;

@Metadata(m32049d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010)J\u0010\u0010-\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b/\u0010+J\u0012\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b2\u0010+J\u0010\u00103\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b5\u0010.J\u0010\u00106\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014HÆ\u0003¢\u0006\u0004\b8\u00109J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014HÆ\u0003¢\u0006\u0004\b:\u00109J\u0012\u0010;\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b=\u0010>J\u0018\u0010?\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\"HÆ\u0003¢\u0006\u0004\bC\u0010DJæ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010#\u001a\u00020\"HÆ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bG\u0010+J\u0010\u0010I\u001a\u00020HHÖ\u0001¢\u0006\u0004\bI\u0010JJ\u001a\u0010L\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bL\u0010MR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010N\u001a\u0004\bO\u0010'\"\u0004\bP\u0010QR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010R\u001a\u0004\bS\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010T\u001a\u0004\bU\u0010+R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010R\u001a\u0004\bV\u0010)\"\u0004\bW\u0010XR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010Y\u001a\u0004\b\n\u0010.\"\u0004\bZ\u0010[R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010T\u001a\u0004\b\\\u0010+\"\u0004\b]\u0010^R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010_\u001a\u0004\b`\u00101\"\u0004\ba\u0010bR$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010T\u001a\u0004\bc\u0010+\"\u0004\bd\u0010^R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010e\u001a\u0004\bf\u00104R\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010Y\u001a\u0004\b\u0011\u0010.R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010g\u001a\u0004\bh\u00107R*\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010i\u001a\u0004\bj\u00109\"\u0004\bk\u0010lR(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010i\u001a\u0004\bm\u00109\"\u0004\bn\u0010lR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010o\u001a\u0004\bp\u0010<\"\u0004\bq\u0010rR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010s\u001a\u0004\bt\u0010>\"\u0004\bu\u0010vR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010w\u001a\u0004\bx\u0010@\"\u0004\by\u0010zR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010{\u001a\u0004\b|\u0010B\"\u0004\b}\u0010~R\u0018\u0010#\u001a\u00020\"8\u0006¢\u0006\r\n\u0004\b#\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010DR,\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R&\u0010\u0088\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010Y\u001a\u0005\b\u0089\u0001\u0010.\"\u0005\b\u008a\u0001\u0010[¨\u0006\u008b\u0001"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/AdObject;", "", "LSG;", "adScope", "Lus;", "opportunityId", "", "placementId", HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, "", "isOfferwallAd", "offerwallPlacementName", "Lcom/unity3d/ads/adplayer/AdPlayer;", "adPlayer", "playerServerId", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "LjT;", "adType", "LW31;", "LZX;", "ttl", "Lcom/unity3d/ads/core/data/model/AdObjectState;", "state", "Lcom/unity3d/ads/LoadConfiguration;", "loadConfiguration", "Lcom/unity3d/ads/ShowConfiguration;", "showConfiguration", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "activity", "Lcom/unity3d/ads/core/data/model/AdRefreshState;", "adRefreshState", "Lcom/unity3d/ads/core/data/model/AssetCacheTracker;", "assetCacheTracker", "<init>", "(LSG;Lus;Ljava/lang/String;Lus;ZLjava/lang/String;Lcom/unity3d/ads/adplayer/AdPlayer;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;ZLjT;LW31;LW31;Lcom/unity3d/ads/LoadConfiguration;Lcom/unity3d/ads/ShowConfiguration;Ljava/lang/ref/WeakReference;Lcom/unity3d/ads/core/data/model/AdRefreshState;Lcom/unity3d/ads/core/data/model/AssetCacheTracker;)V", "component1", "()LSG;", "component2", "()Lus;", "component3", "()Ljava/lang/String;", "component4", "component5", "()Z", "component6", "component7", "()Lcom/unity3d/ads/adplayer/AdPlayer;", "component8", "component9", "()Lcom/unity3d/ads/UnityAdsLoadOptions;", "component10", "component11", "()LjT;", "component12", "()LW31;", "component13", "component14", "()Lcom/unity3d/ads/LoadConfiguration;", "component15", "()Lcom/unity3d/ads/ShowConfiguration;", "component16", "()Ljava/lang/ref/WeakReference;", "component17", "()Lcom/unity3d/ads/core/data/model/AdRefreshState;", "component18", "()Lcom/unity3d/ads/core/data/model/AssetCacheTracker;", "copy", "(LSG;Lus;Ljava/lang/String;Lus;ZLjava/lang/String;Lcom/unity3d/ads/adplayer/AdPlayer;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;ZLjT;LW31;LW31;Lcom/unity3d/ads/LoadConfiguration;Lcom/unity3d/ads/ShowConfiguration;Ljava/lang/ref/WeakReference;Lcom/unity3d/ads/core/data/model/AdRefreshState;Lcom/unity3d/ads/core/data/model/AssetCacheTracker;)Lcom/unity3d/ads/core/data/model/AdObject;", "toString", "", "hashCode", "()I", C5266r2.f37146d, "equals", "(Ljava/lang/Object;)Z", "LSG;", "getAdScope", "setAdScope", "(LSG;)V", "Lus;", "getOpportunityId", "Ljava/lang/String;", "getPlacementId", "getTrackingToken", "setTrackingToken", "(Lus;)V", "Z", "setOfferwallAd", "(Z)V", "getOfferwallPlacementName", "setOfferwallPlacementName", "(Ljava/lang/String;)V", "Lcom/unity3d/ads/adplayer/AdPlayer;", "getAdPlayer", "setAdPlayer", "(Lcom/unity3d/ads/adplayer/AdPlayer;)V", "getPlayerServerId", "setPlayerServerId", "Lcom/unity3d/ads/UnityAdsLoadOptions;", "getLoadOptions", "LjT;", "getAdType", "LW31;", "getTtl", "setTtl", "(LW31;)V", "getState", "setState", "Lcom/unity3d/ads/LoadConfiguration;", "getLoadConfiguration", "setLoadConfiguration", "(Lcom/unity3d/ads/LoadConfiguration;)V", "Lcom/unity3d/ads/ShowConfiguration;", "getShowConfiguration", "setShowConfiguration", "(Lcom/unity3d/ads/ShowConfiguration;)V", "Ljava/lang/ref/WeakReference;", "getActivity", "setActivity", "(Ljava/lang/ref/WeakReference;)V", "Lcom/unity3d/ads/core/data/model/AdRefreshState;", "getAdRefreshState", "setAdRefreshState", "(Lcom/unity3d/ads/core/data/model/AdRefreshState;)V", "Lcom/unity3d/ads/core/data/model/AssetCacheTracker;", "getAssetCacheTracker", "Lcom/unity3d/ads/core/data/model/AdViewerLoadData;", "adViewerLoadData", "Lcom/unity3d/ads/core/data/model/AdViewerLoadData;", "getAdViewerLoadData$unity_ads_defaultRelease", "()Lcom/unity3d/ads/core/data/model/AdViewerLoadData;", "setAdViewerLoadData$unity_ads_defaultRelease", "(Lcom/unity3d/ads/core/data/model/AdViewerLoadData;)V", C5126m4.i.f35919D0, "isRecovered$unity_ads_defaultRelease", "setRecovered$unity_ads_defaultRelease", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class AdObject {
    private WeakReference<Activity> activity;
    private AdPlayer adPlayer;
    private AdRefreshState adRefreshState;
    private InterfaceC1218SG adScope;
    private final EnumC7472jT adType;
    private AdViewerLoadData adViewerLoadData;
    private final AssetCacheTracker assetCacheTracker;
    private final boolean isHeaderBidding;
    private boolean isOfferwallAd;
    private boolean isRecovered;
    private LoadConfiguration loadConfiguration;
    private final UnityAdsLoadOptions loadOptions;
    private String offerwallPlacementName;
    private final AbstractC8264us opportunityId;
    private final String placementId;
    private String playerServerId;
    private ShowConfiguration showConfiguration;
    private W31 state;
    private AbstractC8264us trackingToken;
    private W31 ttl;

    public AdObject(InterfaceC1218SG interfaceC1218SG, AbstractC8264us abstractC8264us, String str, AbstractC8264us abstractC8264us2, boolean z, String str2, AdPlayer adPlayer, String str3, UnityAdsLoadOptions unityAdsLoadOptions, boolean z2, EnumC7472jT enumC7472jT, W31 w31, W31 w312, LoadConfiguration loadConfiguration, ShowConfiguration showConfiguration, WeakReference<Activity> weakReference, AdRefreshState adRefreshState, AssetCacheTracker assetCacheTracker) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "adScope");
        AbstractC10379bz0.m10865q(abstractC8264us, "opportunityId");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(abstractC8264us2, HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN);
        AbstractC10379bz0.m10865q(unityAdsLoadOptions, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        AbstractC10379bz0.m10865q(enumC7472jT, "adType");
        AbstractC10379bz0.m10865q(w31, "ttl");
        AbstractC10379bz0.m10865q(w312, "state");
        AbstractC10379bz0.m10865q(assetCacheTracker, "assetCacheTracker");
        this.adScope = interfaceC1218SG;
        this.opportunityId = abstractC8264us;
        this.placementId = str;
        this.trackingToken = abstractC8264us2;
        this.isOfferwallAd = z;
        this.offerwallPlacementName = str2;
        this.adPlayer = adPlayer;
        this.playerServerId = str3;
        this.loadOptions = unityAdsLoadOptions;
        this.isHeaderBidding = z2;
        this.adType = enumC7472jT;
        this.ttl = w31;
        this.state = w312;
        this.loadConfiguration = loadConfiguration;
        this.showConfiguration = showConfiguration;
        this.activity = weakReference;
        this.adRefreshState = adRefreshState;
        this.assetCacheTracker = assetCacheTracker;
    }

    public static /* synthetic */ AdObject copy$default(AdObject adObject, InterfaceC1218SG interfaceC1218SG, AbstractC8264us abstractC8264us, String str, AbstractC8264us abstractC8264us2, boolean z, String str2, AdPlayer adPlayer, String str3, UnityAdsLoadOptions unityAdsLoadOptions, boolean z2, EnumC7472jT enumC7472jT, W31 w31, W31 w312, LoadConfiguration loadConfiguration, ShowConfiguration showConfiguration, WeakReference weakReference, AdRefreshState adRefreshState, AssetCacheTracker assetCacheTracker, int i, Object obj) {
        AssetCacheTracker assetCacheTracker2;
        AdRefreshState adRefreshState2;
        InterfaceC1218SG interfaceC1218SG2 = (i & 1) != 0 ? adObject.adScope : interfaceC1218SG;
        AbstractC8264us abstractC8264us3 = (i & 2) != 0 ? adObject.opportunityId : abstractC8264us;
        String str4 = (i & 4) != 0 ? adObject.placementId : str;
        AbstractC8264us abstractC8264us4 = (i & 8) != 0 ? adObject.trackingToken : abstractC8264us2;
        boolean z3 = (i & 16) != 0 ? adObject.isOfferwallAd : z;
        String str5 = (i & 32) != 0 ? adObject.offerwallPlacementName : str2;
        AdPlayer adPlayer2 = (i & 64) != 0 ? adObject.adPlayer : adPlayer;
        String str6 = (i & 128) != 0 ? adObject.playerServerId : str3;
        UnityAdsLoadOptions unityAdsLoadOptions2 = (i & 256) != 0 ? adObject.loadOptions : unityAdsLoadOptions;
        boolean z4 = (i & 512) != 0 ? adObject.isHeaderBidding : z2;
        EnumC7472jT enumC7472jT2 = (i & 1024) != 0 ? adObject.adType : enumC7472jT;
        W31 w313 = (i & 2048) != 0 ? adObject.ttl : w31;
        W31 w314 = (i & 4096) != 0 ? adObject.state : w312;
        LoadConfiguration loadConfiguration2 = (i & 8192) != 0 ? adObject.loadConfiguration : loadConfiguration;
        InterfaceC1218SG interfaceC1218SG3 = interfaceC1218SG2;
        ShowConfiguration showConfiguration2 = (i & 16384) != 0 ? adObject.showConfiguration : showConfiguration;
        WeakReference weakReference2 = (i & 32768) != 0 ? adObject.activity : weakReference;
        AdRefreshState adRefreshState3 = (i & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? adObject.adRefreshState : adRefreshState;
        if ((i & 131072) != 0) {
            adRefreshState2 = adRefreshState3;
            assetCacheTracker2 = adObject.assetCacheTracker;
        } else {
            assetCacheTracker2 = assetCacheTracker;
            adRefreshState2 = adRefreshState3;
        }
        return adObject.copy(interfaceC1218SG3, abstractC8264us3, str4, abstractC8264us4, z3, str5, adPlayer2, str6, unityAdsLoadOptions2, z4, enumC7472jT2, w313, w314, loadConfiguration2, showConfiguration2, weakReference2, adRefreshState2, assetCacheTracker2);
    }

    /* renamed from: component1, reason: from getter */
    public final InterfaceC1218SG getAdScope() {
        return this.adScope;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsHeaderBidding() {
        return this.isHeaderBidding;
    }

    /* renamed from: component11, reason: from getter */
    public final EnumC7472jT getAdType() {
        return this.adType;
    }

    /* renamed from: component12, reason: from getter */
    public final W31 getTtl() {
        return this.ttl;
    }

    /* renamed from: component13, reason: from getter */
    public final W31 getState() {
        return this.state;
    }

    /* renamed from: component14, reason: from getter */
    public final LoadConfiguration getLoadConfiguration() {
        return this.loadConfiguration;
    }

    /* renamed from: component15, reason: from getter */
    public final ShowConfiguration getShowConfiguration() {
        return this.showConfiguration;
    }

    public final WeakReference<Activity> component16() {
        return this.activity;
    }

    /* renamed from: component17, reason: from getter */
    public final AdRefreshState getAdRefreshState() {
        return this.adRefreshState;
    }

    /* renamed from: component18, reason: from getter */
    public final AssetCacheTracker getAssetCacheTracker() {
        return this.assetCacheTracker;
    }

    /* renamed from: component2, reason: from getter */
    public final AbstractC8264us getOpportunityId() {
        return this.opportunityId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    /* renamed from: component4, reason: from getter */
    public final AbstractC8264us getTrackingToken() {
        return this.trackingToken;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsOfferwallAd() {
        return this.isOfferwallAd;
    }

    /* renamed from: component6, reason: from getter */
    public final String getOfferwallPlacementName() {
        return this.offerwallPlacementName;
    }

    /* renamed from: component7, reason: from getter */
    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    /* renamed from: component8, reason: from getter */
    public final String getPlayerServerId() {
        return this.playerServerId;
    }

    /* renamed from: component9, reason: from getter */
    public final UnityAdsLoadOptions getLoadOptions() {
        return this.loadOptions;
    }

    public final AdObject copy(InterfaceC1218SG adScope, AbstractC8264us opportunityId, String placementId, AbstractC8264us trackingToken, boolean isOfferwallAd, String offerwallPlacementName, AdPlayer adPlayer, String playerServerId, UnityAdsLoadOptions loadOptions, boolean isHeaderBidding, EnumC7472jT adType, W31 ttl, W31 state, LoadConfiguration loadConfiguration, ShowConfiguration showConfiguration, WeakReference<Activity> activity, AdRefreshState adRefreshState, AssetCacheTracker assetCacheTracker) {
        AbstractC10379bz0.m10865q(adScope, "adScope");
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(trackingToken, HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN);
        AbstractC10379bz0.m10865q(loadOptions, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        AbstractC10379bz0.m10865q(adType, "adType");
        AbstractC10379bz0.m10865q(ttl, "ttl");
        AbstractC10379bz0.m10865q(state, "state");
        AbstractC10379bz0.m10865q(assetCacheTracker, "assetCacheTracker");
        return new AdObject(adScope, opportunityId, placementId, trackingToken, isOfferwallAd, offerwallPlacementName, adPlayer, playerServerId, loadOptions, isHeaderBidding, adType, ttl, state, loadConfiguration, showConfiguration, activity, adRefreshState, assetCacheTracker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdObject)) {
            return false;
        }
        AdObject adObject = (AdObject) other;
        return AbstractC10379bz0.m10859k(this.adScope, adObject.adScope) && AbstractC10379bz0.m10859k(this.opportunityId, adObject.opportunityId) && AbstractC10379bz0.m10859k(this.placementId, adObject.placementId) && AbstractC10379bz0.m10859k(this.trackingToken, adObject.trackingToken) && this.isOfferwallAd == adObject.isOfferwallAd && AbstractC10379bz0.m10859k(this.offerwallPlacementName, adObject.offerwallPlacementName) && AbstractC10379bz0.m10859k(this.adPlayer, adObject.adPlayer) && AbstractC10379bz0.m10859k(this.playerServerId, adObject.playerServerId) && AbstractC10379bz0.m10859k(this.loadOptions, adObject.loadOptions) && this.isHeaderBidding == adObject.isHeaderBidding && this.adType == adObject.adType && AbstractC10379bz0.m10859k(this.ttl, adObject.ttl) && AbstractC10379bz0.m10859k(this.state, adObject.state) && AbstractC10379bz0.m10859k(this.loadConfiguration, adObject.loadConfiguration) && AbstractC10379bz0.m10859k(this.showConfiguration, adObject.showConfiguration) && AbstractC10379bz0.m10859k(this.activity, adObject.activity) && this.adRefreshState == adObject.adRefreshState && AbstractC10379bz0.m10859k(this.assetCacheTracker, adObject.assetCacheTracker);
    }

    public final WeakReference<Activity> getActivity() {
        return this.activity;
    }

    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    public final AdRefreshState getAdRefreshState() {
        return this.adRefreshState;
    }

    public final InterfaceC1218SG getAdScope() {
        return this.adScope;
    }

    public final EnumC7472jT getAdType() {
        return this.adType;
    }

    /* renamed from: getAdViewerLoadData$unity_ads_defaultRelease, reason: from getter */
    public final AdViewerLoadData getAdViewerLoadData() {
        return this.adViewerLoadData;
    }

    public final AssetCacheTracker getAssetCacheTracker() {
        return this.assetCacheTracker;
    }

    public final LoadConfiguration getLoadConfiguration() {
        return this.loadConfiguration;
    }

    public final UnityAdsLoadOptions getLoadOptions() {
        return this.loadOptions;
    }

    public final String getOfferwallPlacementName() {
        return this.offerwallPlacementName;
    }

    public final AbstractC8264us getOpportunityId() {
        return this.opportunityId;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final String getPlayerServerId() {
        return this.playerServerId;
    }

    public final ShowConfiguration getShowConfiguration() {
        return this.showConfiguration;
    }

    public final W31 getState() {
        return this.state;
    }

    public final AbstractC8264us getTrackingToken() {
        return this.trackingToken;
    }

    public final W31 getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        int m34587e = AbstractC13186t92.m34587e((this.trackingToken.hashCode() + AbstractC13186t92.m34585c((this.opportunityId.hashCode() + (this.adScope.hashCode() * 31)) * 31, 31, this.placementId)) * 31, 31, this.isOfferwallAd);
        String str = this.offerwallPlacementName;
        int hashCode = (m34587e + (str == null ? 0 : str.hashCode())) * 31;
        AdPlayer adPlayer = this.adPlayer;
        int hashCode2 = (hashCode + (adPlayer == null ? 0 : adPlayer.hashCode())) * 31;
        String str2 = this.playerServerId;
        int hashCode3 = (this.state.hashCode() + ((this.ttl.hashCode() + ((this.adType.hashCode() + AbstractC13186t92.m34587e((this.loadOptions.hashCode() + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.isHeaderBidding)) * 31)) * 31)) * 31;
        LoadConfiguration loadConfiguration = this.loadConfiguration;
        int hashCode4 = (hashCode3 + (loadConfiguration == null ? 0 : loadConfiguration.hashCode())) * 31;
        ShowConfiguration showConfiguration = this.showConfiguration;
        int hashCode5 = (hashCode4 + (showConfiguration == null ? 0 : showConfiguration.hashCode())) * 31;
        WeakReference<Activity> weakReference = this.activity;
        int hashCode6 = (hashCode5 + (weakReference == null ? 0 : weakReference.hashCode())) * 31;
        AdRefreshState adRefreshState = this.adRefreshState;
        return this.assetCacheTracker.hashCode() + ((hashCode6 + (adRefreshState != null ? adRefreshState.hashCode() : 0)) * 31);
    }

    public final boolean isHeaderBidding() {
        return this.isHeaderBidding;
    }

    public final boolean isOfferwallAd() {
        return this.isOfferwallAd;
    }

    /* renamed from: isRecovered$unity_ads_defaultRelease, reason: from getter */
    public final boolean getIsRecovered() {
        return this.isRecovered;
    }

    public final void setActivity(WeakReference<Activity> weakReference) {
        this.activity = weakReference;
    }

    public final void setAdPlayer(AdPlayer adPlayer) {
        this.adPlayer = adPlayer;
    }

    public final void setAdRefreshState(AdRefreshState adRefreshState) {
        this.adRefreshState = adRefreshState;
    }

    public final void setAdScope(InterfaceC1218SG interfaceC1218SG) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "<set-?>");
        this.adScope = interfaceC1218SG;
    }

    public final void setAdViewerLoadData$unity_ads_defaultRelease(AdViewerLoadData adViewerLoadData) {
        this.adViewerLoadData = adViewerLoadData;
    }

    public final void setLoadConfiguration(LoadConfiguration loadConfiguration) {
        this.loadConfiguration = loadConfiguration;
    }

    public final void setOfferwallAd(boolean z) {
        this.isOfferwallAd = z;
    }

    public final void setOfferwallPlacementName(String str) {
        this.offerwallPlacementName = str;
    }

    public final void setPlayerServerId(String str) {
        this.playerServerId = str;
    }

    public final void setRecovered$unity_ads_defaultRelease(boolean z) {
        this.isRecovered = z;
    }

    public final void setShowConfiguration(ShowConfiguration showConfiguration) {
        this.showConfiguration = showConfiguration;
    }

    public final void setState(W31 w31) {
        AbstractC10379bz0.m10865q(w31, "<set-?>");
        this.state = w31;
    }

    public final void setTrackingToken(AbstractC8264us abstractC8264us) {
        AbstractC10379bz0.m10865q(abstractC8264us, "<set-?>");
        this.trackingToken = abstractC8264us;
    }

    public final void setTtl(W31 w31) {
        AbstractC10379bz0.m10865q(w31, "<set-?>");
        this.ttl = w31;
    }

    public String toString() {
        return "AdObject(adScope=" + this.adScope + ", opportunityId=" + this.opportunityId + ", placementId=" + this.placementId + ", trackingToken=" + this.trackingToken + ", isOfferwallAd=" + this.isOfferwallAd + ", offerwallPlacementName=" + this.offerwallPlacementName + ", adPlayer=" + this.adPlayer + ", playerServerId=" + this.playerServerId + ", loadOptions=" + this.loadOptions + ", isHeaderBidding=" + this.isHeaderBidding + ", adType=" + this.adType + ", ttl=" + this.ttl + ", state=" + this.state + ", loadConfiguration=" + this.loadConfiguration + ", showConfiguration=" + this.showConfiguration + ", activity=" + this.activity + ", adRefreshState=" + this.adRefreshState + ", assetCacheTracker=" + this.assetCacheTracker + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ AdObject(p000.InterfaceC1218SG r22, p000.AbstractC8264us r23, java.lang.String r24, p000.AbstractC8264us r25, boolean r26, java.lang.String r27, com.unity3d.ads.adplayer.AdPlayer r28, java.lang.String r29, com.unity3d.ads.UnityAdsLoadOptions r30, boolean r31, p000.EnumC7472jT r32, p000.W31 r33, p000.W31 r34, com.unity3d.ads.LoadConfiguration r35, com.unity3d.ads.ShowConfiguration r36, java.lang.ref.WeakReference r37, com.unity3d.ads.core.data.model.AdRefreshState r38, com.unity3d.ads.core.data.model.AssetCacheTracker r39, int r40, kotlin.jvm.internal.DefaultConstructorMarker r41) {
        /*
            r21 = this;
            r0 = r40
            r1 = r0 & 16
            if (r1 == 0) goto L9
            r1 = 0
            r7 = r1
            goto Lb
        L9:
            r7 = r26
        Lb:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L12
            r8 = r2
            goto L14
        L12:
            r8 = r27
        L14:
            r1 = r0 & 64
            if (r1 == 0) goto L1a
            r9 = r2
            goto L1c
        L1a:
            r9 = r28
        L1c:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L22
            r10 = r2
            goto L24
        L22:
            r10 = r29
        L24:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L2e
            g02 r1 = p000.AbstractC8978Ga2.m2690d(r2)
            r14 = r1
            goto L30
        L2e:
            r14 = r33
        L30:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L3c
            com.unity3d.ads.core.data.model.AdObjectState r1 = com.unity3d.ads.core.data.model.AdObjectState.INIT
            g02 r1 = p000.AbstractC8978Ga2.m2690d(r1)
            r15 = r1
            goto L3e
        L3c:
            r15 = r34
        L3e:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L45
            r16 = r2
            goto L47
        L45:
            r16 = r35
        L47:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L4e
            r17 = r2
            goto L50
        L4e:
            r17 = r36
        L50:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L59
            r18 = r2
            goto L5b
        L59:
            r18 = r37
        L5b:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L63
            r19 = r2
            goto L65
        L63:
            r19 = r38
        L65:
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L83
            com.unity3d.ads.core.data.model.AssetCacheTracker r0 = new com.unity3d.ads.core.data.model.AssetCacheTracker
            r1 = 1
            r0.<init>(r2, r1, r2)
            r20 = r0
        L72:
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r11 = r30
            r12 = r31
            r13 = r32
            goto L86
        L83:
            r20 = r39
            goto L72
        L86:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.model.AdObject.<init>(SG, us, java.lang.String, us, boolean, java.lang.String, com.unity3d.ads.adplayer.AdPlayer, java.lang.String, com.unity3d.ads.UnityAdsLoadOptions, boolean, jT, W31, W31, com.unity3d.ads.LoadConfiguration, com.unity3d.ads.ShowConfiguration, java.lang.ref.WeakReference, com.unity3d.ads.core.data.model.AdRefreshState, com.unity3d.ads.core.data.model.AssetCacheTracker, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

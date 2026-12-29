package com.unity3d.ads.adplayer;

import com.ironsource.C5126m4;
import com.ironsource.C5383v8;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8978Ga2;
import p000.C11037g02;
import p000.C6556fK;
import p000.C8145t5;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.Ti2;
import p000.W31;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0001jBM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00124\u0010\u000b\u001a0\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0017\u001a\u00020\b2\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001f\u0010\u0013J\u0018\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000fH\u0096@¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b$\u0010\"J\u0018\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b&\u0010\"J\u0010\u0010'\u001a\u00020\bH\u0096@¢\u0006\u0004\b'\u0010\u0013J\u0018\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0096@¢\u0006\u0004\b*\u0010+J\u0018\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b0\u0010/J\u0018\u00101\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b1\u0010/J\u0018\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00020\b2\u0006\u00102\u001a\u000205H\u0096@¢\u0006\u0004\b6\u00107J\u0018\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0001H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0001H\u0082@¢\u0006\u0004\bB\u0010\u0013J\u000f\u0010C\u001a\u00020\u0001H\u0002¢\u0006\u0004\bC\u0010DR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010E\u001a\u0004\bF\u0010GRB\u0010\u000b\u001a0\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020>0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR \u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR \u0010V\u001a\b\u0012\u0004\u0012\u00020U0O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010R\u001a\u0004\bW\u0010TR \u0010Y\u001a\b\u0012\u0004\u0012\u00020X0O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010R\u001a\u0004\bZ\u0010TR\u0013\u0010^\u001a\u0004\u0018\u00010[8F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0011\u0010_\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0013\u0010c\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020[8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010]R\u0016\u0010g\u001a\u0004\u0018\u00010\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010DR\u0016\u0010i\u001a\u0004\u0018\u00010\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010D¨\u0006k"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DeferredAdPlayer;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "LSG;", "scope", "Lt5;", "initialResponse", "Lkotlin/Function3;", "Lkotlin/Function1;", "LTi2;", "LyF;", "", "loadAdViewer", "<init>", "(LSG;Lt5;LHe0;)V", "transform", "", "tryRefresh", "(Lkotlin/jvm/functions/Function1;)Z", "prepare", "(LyF;)Ljava/lang/Object;", "", "", "unityAdsShowOptions", "requestShow", "(Ljava/util/Map;LyF;)Ljava/lang/Object;", "dispatchShowCompleted", "()V", "Lcom/unity3d/ads/adplayer/ShowOptions;", "showOptions", "show", "(Lcom/unity3d/ads/adplayer/ShowOptions;)V", "destroy", "isMuted", "sendMuteChange", "(ZLyF;)Ljava/lang/Object;", C5383v8.f38077k, "sendVisibilityChange", "isFocused", "sendFocusChange", "sendActivityDestroyed", "", "volume", "sendVolumeChange", "(DLyF;)Ljava/lang/Object;", "", "value", "sendUserConsentChange", "([BLyF;)Ljava/lang/Object;", "sendPrivacyFsmChange", "onAllowedPiiChange", "event", "onBroadcastEvent", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "Lcom/unity3d/services/ads/offerwall/OfferwallEvent;", "sendOfferwallEvent", "(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;LyF;)Ljava/lang/Object;", "ad", "load", "(Lt5;LyF;)Ljava/lang/Object;", "player", "onWebViewCreated", "(Lcom/unity3d/ads/adplayer/AdPlayer;)V", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;", "outcome", "finishLoading", "(Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;)Z", "awaitAdPlayer", "requireAdPlayer", "()Lcom/unity3d/ads/adplayer/AdPlayer;", "LSG;", "getScope", "()LSG;", "LHe0;", "LW31;", C5126m4.i.f35991t, "LW31;", "LZA0;", "loading", "LZA0;", "Ly90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "onShowEvent", "Ly90;", "getOnShowEvent", "()Ly90;", "Lcom/unity3d/ads/core/data/model/OfferwallShowEvent;", "onOfferwallEvent", "getOnOfferwallEvent", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "onLoadEvent", "getOnLoadEvent", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "getCreatedWebViewContainer", "()Lcom/unity3d/ads/adplayer/WebViewContainer;", "createdWebViewContainer", "isCommittedToShow", "()Z", "getCurrentAd", "()Lt5;", "currentAd", "getWebViewContainer", "webViewContainer", "getCreatedAdPlayer", "createdAdPlayer", "getReadyToShowAdPlayer", "readyToShowAdPlayer", "Stage", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DeferredAdPlayer implements AdPlayer {
    private final InterfaceC9040He0 loadAdViewer;
    private volatile ZA0 loading;
    private final InterfaceC13999y90 onLoadEvent;
    private final InterfaceC13999y90 onOfferwallEvent;
    private final InterfaceC13999y90 onShowEvent;
    private final InterfaceC1218SG scope;
    private final W31 stage;

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;", "", "player", "Lcom/unity3d/ads/adplayer/AdPlayer;", "getPlayer", "()Lcom/unity3d/ads/adplayer/AdPlayer;", "Selected", "Loading", "Ready", "Failed", "Destroyed", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface Stage {

        @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class DefaultImpls {
            public static AdPlayer getPlayer(Stage stage) {
                return null;
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;", "<init>", "()V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Destroyed implements Stage {
            public static final Destroyed INSTANCE = new Destroyed();

            private Destroyed() {
            }

            @Override // com.unity3d.ads.adplayer.DeferredAdPlayer.Stage
            public AdPlayer getPlayer() {
                return DefaultImpls.getPlayer(this);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Failed;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Failed implements Stage {
            private final Throwable cause;

            public Failed(Throwable th) {
                AbstractC10379bz0.m10865q(th, "cause");
                this.cause = th;
            }

            public final Throwable getCause() {
                return this.cause;
            }

            @Override // com.unity3d.ads.adplayer.DeferredAdPlayer.Stage
            public AdPlayer getPlayer() {
                return DefaultImpls.getPlayer(this);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Loading;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;", "Lt5;", "ad", "Lcom/unity3d/ads/adplayer/AdPlayer;", "player", "<init>", "(Lt5;Lcom/unity3d/ads/adplayer/AdPlayer;)V", "Lt5;", "getAd", "()Lt5;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "getPlayer", "()Lcom/unity3d/ads/adplayer/AdPlayer;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Loading implements Stage {
            private final C8145t5 ad;
            private final AdPlayer player;

            public Loading(C8145t5 c8145t5, AdPlayer adPlayer) {
                AbstractC10379bz0.m10865q(c8145t5, "ad");
                this.ad = c8145t5;
                this.player = adPlayer;
            }

            public final C8145t5 getAd() {
                return this.ad;
            }

            @Override // com.unity3d.ads.adplayer.DeferredAdPlayer.Stage
            public AdPlayer getPlayer() {
                return this.player;
            }

            public /* synthetic */ Loading(C8145t5 c8145t5, AdPlayer adPlayer, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(c8145t5, (i & 2) != 0 ? null : adPlayer);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Ready;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;", "player", "Lcom/unity3d/ads/adplayer/AdPlayer;", "<init>", "(Lcom/unity3d/ads/adplayer/AdPlayer;)V", "getPlayer", "()Lcom/unity3d/ads/adplayer/AdPlayer;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Ready implements Stage {
            private final AdPlayer player;

            public Ready(AdPlayer adPlayer) {
                AbstractC10379bz0.m10865q(adPlayer, "player");
                this.player = adPlayer;
            }

            @Override // com.unity3d.ads.adplayer.DeferredAdPlayer.Stage
            public AdPlayer getPlayer() {
                return this.player;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Selected;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;", "Lt5;", "ad", "<init>", "(Lt5;)V", "Lt5;", "getAd", "()Lt5;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Selected implements Stage {
            private final C8145t5 ad;

            public Selected(C8145t5 c8145t5) {
                AbstractC10379bz0.m10865q(c8145t5, "ad");
                this.ad = c8145t5;
            }

            public final C8145t5 getAd() {
                return this.ad;
            }

            @Override // com.unity3d.ads.adplayer.DeferredAdPlayer.Stage
            public AdPlayer getPlayer() {
                return DefaultImpls.getPlayer(this);
            }
        }

        AdPlayer getPlayer();
    }

    public DeferredAdPlayer(InterfaceC1218SG interfaceC1218SG, C8145t5 c8145t5, InterfaceC9040He0 interfaceC9040He0) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(c8145t5, "initialResponse");
        AbstractC10379bz0.m10865q(interfaceC9040He0, "loadAdViewer");
        this.scope = interfaceC1218SG;
        this.loadAdViewer = interfaceC9040He0;
        this.stage = AbstractC8978Ga2.m2690d(new Stage.Selected(c8145t5));
        this.onShowEvent = new C6556fK(new DeferredAdPlayer$onShowEvent$1(this, null));
        this.onOfferwallEvent = new C6556fK(new DeferredAdPlayer$onOfferwallEvent$1(this, null));
        this.onLoadEvent = new C6556fK(new DeferredAdPlayer$onLoadEvent$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitAdPlayer(p000.InterfaceC8489yF r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$1
            if (r0 == 0) goto L13
            r0 = r6
            com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$1 r0 = (com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$1 r0 = new com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            p000.AbstractC13426uh0.m34954S(r6)
            W31 r6 = r5.stage
            com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$settled$1 r2 = new com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$settled$1
            r4 = 0
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = p000.C90.m1052D(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage r6 = (com.unity3d.ads.adplayer.DeferredAdPlayer.Stage) r6
            boolean r0 = r6 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Ready
            if (r0 == 0) goto L50
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Ready r6 = (com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Ready) r6
            com.unity3d.ads.adplayer.AdPlayer r6 = r6.getPlayer()
            return r6
        L50:
            boolean r0 = r6 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Failed
            if (r0 == 0) goto L5b
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Failed r6 = (com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Failed) r6
            java.lang.Throwable r6 = r6.getCause()
            throw r6
        L5b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "AdPlayer was destroyed"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DeferredAdPlayer.awaitAdPlayer(yF):java.lang.Object");
    }

    private final boolean finishLoading(Stage outcome) {
        C11037g02 c11037g02;
        Object value;
        Stage stage;
        W31 w31 = this.stage;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            stage = (Stage) value;
            if (stage instanceof Stage.Loading) {
                stage = outcome;
            }
        } while (!c11037g02.m29680i(value, stage));
        return value instanceof Stage.Loading;
    }

    private final AdPlayer getCreatedAdPlayer() {
        return ((Stage) ((C11037g02) this.stage).getValue()).getPlayer();
    }

    private final AdPlayer getReadyToShowAdPlayer() {
        Object value = ((C11037g02) this.stage).getValue();
        Stage.Ready ready = value instanceof Stage.Ready ? (Stage.Ready) value : null;
        if (ready != null) {
            return ready.getPlayer();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(2:3|(10:5|6|7|(1:(1:(2:11|12)(2:14|15))(1:16))(2:37|38)|17|18|(1:20)(2:34|35)|21|(3:23|(1:25)(1:32)|(2:29|(1:31)))|33))|7|(0)(0)|17|18|(0)(0)|21|(0)|33) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x004e, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x003a, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0038, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0051, code lost:
    
        r8 = p000.AbstractC13426uh0.m34972o(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b A[Catch: CancellationException -> 0x0063, TryCatch #2 {CancellationException -> 0x0063, blocks: (B:18:0x0055, B:20:0x005b, B:34:0x0065, B:47:0x0051, B:45:0x008b, B:16:0x0034, B:38:0x003f), top: B:7:0x0022, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065 A[Catch: CancellationException -> 0x0063, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0063, blocks: (B:18:0x0055, B:20:0x005b, B:34:0x0065, B:47:0x0051, B:45:0x008b, B:16:0x0034, B:38:0x003f), top: B:7:0x0022, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object load(p000.C8145t5 r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer$load$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.adplayer.DeferredAdPlayer$load$1 r0 = (com.unity3d.ads.adplayer.DeferredAdPlayer$load$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.DeferredAdPlayer$load$1 r0 = new com.unity3d.ads.adplayer.DeferredAdPlayer$load$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p000.AbstractC13426uh0.m34954S(r8)
            return r3
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L38 java.util.concurrent.CancellationException -> L3a
            goto L55
        L38:
            r7 = move-exception
            goto L51
        L3a:
            r7 = move-exception
            goto L8b
        L3c:
            p000.AbstractC13426uh0.m34954S(r8)
            He0 r8 = access$getLoadAdViewer$p(r6)     // Catch: java.lang.Throwable -> L38 java.util.concurrent.CancellationException -> L3a
            com.unity3d.ads.adplayer.DeferredAdPlayer$load$outcome$1$1 r2 = new com.unity3d.ads.adplayer.DeferredAdPlayer$load$outcome$1$1     // Catch: java.lang.Throwable -> L38 java.util.concurrent.CancellationException -> L3a
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L38 java.util.concurrent.CancellationException -> L3a
            r0.label = r5     // Catch: java.lang.Throwable -> L38 java.util.concurrent.CancellationException -> L3a
            java.lang.Object r8 = r8.invoke(r7, r2, r0)     // Catch: java.lang.Throwable -> L38 java.util.concurrent.CancellationException -> L3a
            if (r8 != r1) goto L55
            goto L89
        L51:
            iI1 r8 = p000.AbstractC13426uh0.m34972o(r7)     // Catch: java.util.concurrent.CancellationException -> L63
        L55:
            java.lang.Throwable r7 = p000.C11574jI1.m31478a(r8)     // Catch: java.util.concurrent.CancellationException -> L63
            if (r7 != 0) goto L65
            com.unity3d.ads.adplayer.AdPlayer r8 = (com.unity3d.ads.adplayer.AdPlayer) r8     // Catch: java.util.concurrent.CancellationException -> L63
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Ready r7 = new com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Ready     // Catch: java.util.concurrent.CancellationException -> L63
            r7.<init>(r8)     // Catch: java.util.concurrent.CancellationException -> L63
            goto L6b
        L63:
            r7 = move-exception
            goto L8c
        L65:
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Failed r8 = new com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Failed     // Catch: java.util.concurrent.CancellationException -> L63
            r8.<init>(r7)     // Catch: java.util.concurrent.CancellationException -> L63
            r7 = r8
        L6b:
            boolean r8 = r6.finishLoading(r7)
            if (r8 != 0) goto L8a
            boolean r8 = r7 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Ready
            if (r8 == 0) goto L78
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Ready r7 = (com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Ready) r7
            goto L79
        L78:
            r7 = 0
        L79:
            if (r7 == 0) goto L8a
            com.unity3d.ads.adplayer.AdPlayer r7 = r7.getPlayer()
            if (r7 == 0) goto L8a
            r0.label = r4
            java.lang.Object r7 = r7.destroy(r0)
            if (r7 != r1) goto L8a
        L89:
            return r1
        L8a:
            return r3
        L8b:
            throw r7     // Catch: java.util.concurrent.CancellationException -> L63
        L8c:
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Failed r8 = new com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Failed
            r8.<init>(r7)
            r6.finishLoading(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DeferredAdPlayer.load(t5, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWebViewCreated(AdPlayer player) {
        C11037g02 c11037g02;
        Object value;
        Stage stage;
        W31 w31 = this.stage;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            stage = (Stage) value;
            if (stage instanceof Stage.Loading) {
                stage = new Stage.Loading(((Stage.Loading) stage).getAd(), player);
            }
        } while (!c11037g02.m29680i(value, stage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdPlayer requireAdPlayer() {
        AdPlayer readyToShowAdPlayer = getReadyToShowAdPlayer();
        if (readyToShowAdPlayer != null) {
            return readyToShowAdPlayer;
        }
        throw new IllegalStateException("AdPlayer was not prepared before use");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
    
        if (com.unity3d.ads.adplayer.AdPlayer.DefaultImpls.destroy(r8, r0) != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        if (r9.destroy(r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object destroy(p000.InterfaceC8489yF r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer$destroy$1
            if (r0 == 0) goto L13
            r0 = r9
            com.unity3d.ads.adplayer.DeferredAdPlayer$destroy$1 r0 = (com.unity3d.ads.adplayer.DeferredAdPlayer$destroy$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.DeferredAdPlayer$destroy$1 r0 = new com.unity3d.ads.adplayer.DeferredAdPlayer$destroy$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r9)
            goto L6d
        L2a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L32:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L64
        L36:
            p000.AbstractC13426uh0.m34954S(r9)
            W31 r9 = r8.stage
        L3b:
            r2 = r9
            g02 r2 = (p000.C11037g02) r2
            java.lang.Object r5 = r2.getValue()
            r6 = r5
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage r6 = (com.unity3d.ads.adplayer.DeferredAdPlayer.Stage) r6
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Destroyed r7 = com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Destroyed.INSTANCE
            boolean r2 = r2.m29680i(r5, r7)
            if (r2 == 0) goto L3b
            ZA0 r9 = r8.loading
            if (r9 == 0) goto L55
            r2 = 0
            r9.mo8854c(r2)
        L55:
            com.unity3d.ads.adplayer.AdPlayer r9 = r6.getPlayer()
            if (r9 == 0) goto L64
            r0.label = r4
            java.lang.Object r9 = r9.destroy(r0)
            if (r9 != r1) goto L64
            goto L6c
        L64:
            r0.label = r3
            java.lang.Object r9 = com.unity3d.ads.adplayer.AdPlayer.DefaultImpls.destroy(r8, r0)
            if (r9 != r1) goto L6d
        L6c:
            return r1
        L6d:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DeferredAdPlayer.destroy(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        requireAdPlayer().dispatchShowCompleted();
    }

    public final WebViewContainer getCreatedWebViewContainer() {
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        if (createdAdPlayer != null) {
            return createdAdPlayer.getWebViewContainer();
        }
        return null;
    }

    public final C8145t5 getCurrentAd() {
        Object value = ((C11037g02) this.stage).getValue();
        Stage.Selected selected = value instanceof Stage.Selected ? (Stage.Selected) value : null;
        if (selected != null) {
            return selected.getAd();
        }
        return null;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnLoadEvent() {
        return this.onLoadEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnOfferwallEvent() {
        return this.onOfferwallEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnShowEvent() {
        return this.onShowEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC1218SG getScope() {
        return this.scope;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public WebViewContainer getWebViewContainer() {
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        if (createdAdPlayer != null) {
            return createdAdPlayer.getWebViewContainer();
        }
        throw new IllegalStateException("AdPlayer was not prepared before use");
    }

    public final boolean isCommittedToShow() {
        return !(((C11037g02) this.stage).getValue() instanceof Stage.Selected);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onAllowedPiiChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        Object onAllowedPiiChange;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (onAllowedPiiChange = createdAdPlayer.onAllowedPiiChange(bArr, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : onAllowedPiiChange;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onBroadcastEvent(String str, InterfaceC8489yF interfaceC8489yF) {
        Object onBroadcastEvent;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (onBroadcastEvent = createdAdPlayer.onBroadcastEvent(str, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : onBroadcastEvent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        if (awaitAdPlayer(r0) != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (p000.AbstractC1676ZI.m8934m(r12, r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object prepare(p000.InterfaceC8489yF r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$1
            if (r0 == 0) goto L13
            r0 = r12
            com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$1 r0 = (com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$1 r0 = new com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$1
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L36
            if (r2 == r3) goto L32
            if (r2 != r4) goto L2a
            p000.AbstractC13426uh0.m34954S(r12)
            goto L77
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L32:
            p000.AbstractC13426uh0.m34954S(r12)
            goto L6e
        L36:
            p000.AbstractC13426uh0.m34954S(r12)
            W31 r12 = r11.stage
        L3b:
            r2 = r12
            g02 r2 = (p000.C11037g02) r2
            java.lang.Object r5 = r2.getValue()
            r6 = r5
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage r6 = (com.unity3d.ads.adplayer.DeferredAdPlayer.Stage) r6
            boolean r7 = r6 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Selected
            r8 = 0
            if (r7 == 0) goto L57
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Loading r9 = new com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Loading
            r10 = r6
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage$Selected r10 = (com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Selected) r10
            t5 r10 = r10.getAd()
            r9.<init>(r10, r8, r4, r8)
            goto L58
        L57:
            r9 = r6
        L58:
            boolean r2 = r2.m29680i(r5, r9)
            if (r2 == 0) goto L3b
            if (r7 == 0) goto L6e
            com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2 r12 = new com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2
            r12.<init>(r11, r6, r8)
            r0.label = r3
            java.lang.Object r12 = p000.AbstractC1676ZI.m8934m(r12, r0)
            if (r12 != r1) goto L6e
            goto L76
        L6e:
            r0.label = r4
            java.lang.Object r12 = r11.awaitAdPlayer(r0)
            if (r12 != r1) goto L77
        L76:
            return r1
        L77:
            Ti2 r12 = p000.Ti2.f14964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DeferredAdPlayer.prepare(yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        if (r7.requestShow(r6, r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (prepare(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object requestShow(java.util.Map<java.lang.String, ? extends java.lang.Object> r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer$requestShow$1
            if (r0 == 0) goto L13
            r0 = r7
            com.unity3d.ads.adplayer.DeferredAdPlayer$requestShow$1 r0 = (com.unity3d.ads.adplayer.DeferredAdPlayer$requestShow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.DeferredAdPlayer$requestShow$1 r0 = new com.unity3d.ads.adplayer.DeferredAdPlayer$requestShow$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r7)
            goto L58
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            java.util.Map r6 = (java.util.Map) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L48
        L3a:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.prepare(r0)
            if (r7 != r1) goto L48
            goto L57
        L48:
            com.unity3d.ads.adplayer.AdPlayer r7 = r5.requireAdPlayer()
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r7.requestShow(r6, r0)
            if (r6 != r1) goto L58
        L57:
            return r1
        L58:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DeferredAdPlayer.requestShow(java.util.Map, yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendActivityDestroyed(InterfaceC8489yF interfaceC8489yF) {
        Object sendActivityDestroyed;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendActivityDestroyed = createdAdPlayer.sendActivityDestroyed(interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendActivityDestroyed;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendFocusChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        Object sendFocusChange;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendFocusChange = createdAdPlayer.sendFocusChange(z, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendFocusChange;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendMuteChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        Object sendMuteChange;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendMuteChange = createdAdPlayer.sendMuteChange(z, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendMuteChange;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendOfferwallEvent(OfferwallEvent offerwallEvent, InterfaceC8489yF interfaceC8489yF) {
        Object sendOfferwallEvent;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendOfferwallEvent = createdAdPlayer.sendOfferwallEvent(offerwallEvent, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendOfferwallEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendPrivacyFsmChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        Object sendPrivacyFsmChange;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendPrivacyFsmChange = createdAdPlayer.sendPrivacyFsmChange(bArr, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendPrivacyFsmChange;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendUserConsentChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        Object sendUserConsentChange;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendUserConsentChange = createdAdPlayer.sendUserConsentChange(bArr, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendUserConsentChange;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVisibilityChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        Object sendVisibilityChange;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendVisibilityChange = createdAdPlayer.sendVisibilityChange(z, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendVisibilityChange;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVolumeChange(double d, InterfaceC8489yF interfaceC8489yF) {
        Object sendVolumeChange;
        AdPlayer createdAdPlayer = getCreatedAdPlayer();
        return (createdAdPlayer == null || (sendVolumeChange = createdAdPlayer.sendVolumeChange(d, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : sendVolumeChange;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(ShowOptions showOptions) {
        AbstractC10379bz0.m10865q(showOptions, "showOptions");
        requireAdPlayer().show(showOptions);
    }

    public final boolean tryRefresh(Function1 transform) {
        C11037g02 c11037g02;
        Object value;
        Stage stage;
        boolean z;
        AbstractC10379bz0.m10865q(transform, "transform");
        W31 w31 = this.stage;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            stage = (Stage) value;
            z = stage instanceof Stage.Selected;
            if (z) {
                stage = new Stage.Selected((C8145t5) transform.invoke(((Stage.Selected) stage).getAd()));
            }
        } while (!c11037g02.m29680i(value, stage));
        return z;
    }
}

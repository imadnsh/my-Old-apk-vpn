package com.unity3d.ads.adplayer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ironsource.C5126m4;
import com.ironsource.C5383v8;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.SessionChange;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.core.properties.ClientProperties;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.telnet.TelnetCommand;
import org.json.JSONObject;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.AbstractC8264us;
import p000.C1079QA;
import p000.C11206h22;
import p000.C11411iI1;
import p000.C12859r91;
import p000.C1399V7;
import p000.C7507k0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC10711e02;
import p000.InterfaceC12085mT1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.S31;
import p000.Ti2;
import p000.U51;
import p000.W90;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u0002:\u0002\u0084\u0001Bo\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020!H\u0096@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020!H\u0096A¢\u0006\u0004\b&\u0010%J(\u0010*\u001a\u00020!2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010'H\u0096A¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020!H\u0096\u0001¢\u0006\u0004\b,\u0010-J\u0018\u00100\u001a\u00020!2\u0006\u0010/\u001a\u00020.H\u0096A¢\u0006\u0004\b0\u00101J\u0018\u00103\u001a\u00020!2\u0006\u00102\u001a\u00020.H\u0096A¢\u0006\u0004\b3\u00101J\u0018\u00105\u001a\u00020!2\u0006\u00104\u001a\u00020.H\u0096A¢\u0006\u0004\b5\u00101J\u0010\u00106\u001a\u00020!H\u0096A¢\u0006\u0004\b6\u0010%J\u0018\u00109\u001a\u00020!2\u0006\u00108\u001a\u000207H\u0096A¢\u0006\u0004\b9\u0010:J\u0018\u0010=\u001a\u00020!2\u0006\u0010<\u001a\u00020;H\u0096A¢\u0006\u0004\b=\u0010>J\u0018\u0010?\u001a\u00020!2\u0006\u0010<\u001a\u00020;H\u0096A¢\u0006\u0004\b?\u0010>J\u0018\u0010@\u001a\u00020!2\u0006\u0010<\u001a\u00020;H\u0096A¢\u0006\u0004\b@\u0010>J\u0018\u0010B\u001a\u00020!2\u0006\u0010A\u001a\u00020\u0005H\u0096A¢\u0006\u0004\bB\u0010CJ\u0018\u0010E\u001a\u00020!2\u0006\u0010A\u001a\u00020DH\u0096A¢\u0006\u0004\bE\u0010FJ'\u0010L\u001a\u00020K2\u0006\u0010G\u001a\u00020\u00172\u0006\u0010 \u001a\u00020H2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bL\u0010MJ\u0018\u0010P\u001a\u00020!2\u0006\u0010O\u001a\u00020NH\u0082@¢\u0006\u0004\bP\u0010QJ\u0018\u0010S\u001a\u00020!2\u0006\u0010O\u001a\u00020RH\u0082@¢\u0006\u0004\bS\u0010TJ\u0017\u0010X\u001a\u00020W2\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bX\u0010YR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ZR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010[R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\\\u001a\u0004\b]\u0010^R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010_R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010`R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010aR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010bR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010cR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010dR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010eR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010fR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010gR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010hR\u001d\u0010n\u001a\u0004\u0018\u00010i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010x\u001a\u00020u8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bv\u0010wR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020z0y8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b{\u0010|R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0y8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u007f\u0010|R\u001d\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010y8\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010|¨\u0006\u0085\u0001"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "Lcom/unity3d/ads/adplayer/FullscreenAdPlayer;", "Lcom/unity3d/ads/adplayer/WebViewAdPlayer;", "webViewAdPlayer", "", "opportunityId", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "webViewContainer", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "openMeasurementRepository", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "offerwallManager", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "orientationRepository", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "currentActivityDataSource", "Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;", "displayRecovererFactory", "<init>", "(Lcom/unity3d/ads/adplayer/WebViewAdPlayer;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;Lcom/unity3d/ads/core/data/manager/OfferwallManager;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/data/repository/OrientationRepository;Landroid/content/Context;Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;)V", "Lcom/unity3d/ads/adplayer/ShowOptions;", "showOptions", "LTi2;", "show", "(Lcom/unity3d/ads/adplayer/ShowOptions;)V", "destroy", "(LyF;)Ljava/lang/Object;", "prepare", "", "", "unityAdsShowOptions", "requestShow", "(Ljava/util/Map;LyF;)Ljava/lang/Object;", "dispatchShowCompleted", "()V", "", "isMuted", "sendMuteChange", "(ZLyF;)Ljava/lang/Object;", C5383v8.f38077k, "sendVisibilityChange", "isFocused", "sendFocusChange", "sendActivityDestroyed", "", "volume", "sendVolumeChange", "(DLyF;)Ljava/lang/Object;", "", "value", "sendUserConsentChange", "([BLyF;)Ljava/lang/Object;", "sendPrivacyFsmChange", "onAllowedPiiChange", "event", "onBroadcastEvent", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "Lcom/unity3d/services/ads/offerwall/OfferwallEvent;", "sendOfferwallEvent", "(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;LyF;)Ljava/lang/Object;", "providedContext", "Lcom/unity3d/ads/adplayer/AndroidShowOptions;", "", "intentFlags", "Landroid/content/Intent;", "getIntent", "(Landroid/content/Context;Lcom/unity3d/ads/adplayer/AndroidShowOptions;I)Landroid/content/Intent;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "change", "handleVolumeSettingsChange", "(Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/SessionChange;", "handleSessionChange", "(Lcom/unity3d/ads/core/data/model/SessionChange;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "displayMessage", "LZA0;", "displayEventsRouter", "(Lcom/unity3d/ads/adplayer/DisplayMessage;)LZA0;", "Lcom/unity3d/ads/adplayer/WebViewAdPlayer;", "Ljava/lang/String;", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "getWebViewContainer", "()Lcom/unity3d/ads/adplayer/WebViewContainer;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "Landroid/content/Context;", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject$delegate", "Lkotlin/Lazy;", "getAdObject", "()Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Ljava/util/concurrent/atomic/AtomicBoolean;", "wasDestroyed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/unity3d/ads/adplayer/DisplayRecoverer;", "recoverer", "Lcom/unity3d/ads/adplayer/DisplayRecoverer;", "LSG;", "getScope", "()LSG;", "scope", "Ly90;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "getOnShowEvent", "()Ly90;", "onShowEvent", "Lcom/unity3d/ads/core/data/model/OfferwallShowEvent;", "getOnOfferwallEvent", "onOfferwallEvent", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "getOnLoadEvent", "onLoadEvent", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidFullscreenWebViewAdPlayer implements AdPlayer, FullscreenAdPlayer {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final S31 displayMessages = U51.m7245d(0, 0, null, 7);

    /* renamed from: adObject$delegate, reason: from kotlin metadata */
    private final Lazy adObject;
    private final AdRepository adRepository;
    private final Context context;
    private final CurrentActivityDataSource currentActivityDataSource;
    private final DeviceInfoRepository deviceInfoRepository;
    private final DisplayRecovererFactory displayRecovererFactory;
    private final OfferwallManager offerwallManager;
    private final OpenMeasurementRepository openMeasurementRepository;
    private final String opportunityId;
    private final OrientationRepository orientationRepository;
    private DisplayRecoverer recoverer;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final AtomicBoolean wasDestroyed;
    private final WebViewAdPlayer webViewAdPlayer;
    private final WebViewContainer webViewContainer;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer$Companion;", "", "<init>", "()V", "LS31;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "displayMessages", "LS31;", "getDisplayMessages", "()LS31;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final S31 getDisplayMessages() {
            return AndroidFullscreenWebViewAdPlayer.displayMessages;
        }

        private Companion() {
        }
    }

    public AndroidFullscreenWebViewAdPlayer(WebViewAdPlayer webViewAdPlayer, String str, WebViewContainer webViewContainer, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, OpenMeasurementRepository openMeasurementRepository, OfferwallManager offerwallManager, SendDiagnosticEvent sendDiagnosticEvent, AdRepository adRepository, OrientationRepository orientationRepository, Context context, CurrentActivityDataSource currentActivityDataSource, DisplayRecovererFactory displayRecovererFactory) {
        AbstractC10379bz0.m10865q(webViewAdPlayer, "webViewAdPlayer");
        AbstractC10379bz0.m10865q(str, "opportunityId");
        AbstractC10379bz0.m10865q(webViewContainer, "webViewContainer");
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(openMeasurementRepository, "openMeasurementRepository");
        AbstractC10379bz0.m10865q(offerwallManager, "offerwallManager");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(adRepository, "adRepository");
        AbstractC10379bz0.m10865q(orientationRepository, "orientationRepository");
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(currentActivityDataSource, "currentActivityDataSource");
        AbstractC10379bz0.m10865q(displayRecovererFactory, "displayRecovererFactory");
        this.webViewAdPlayer = webViewAdPlayer;
        this.opportunityId = str;
        this.webViewContainer = webViewContainer;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.openMeasurementRepository = openMeasurementRepository;
        this.offerwallManager = offerwallManager;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.adRepository = adRepository;
        this.orientationRepository = orientationRepository;
        this.context = context;
        this.currentActivityDataSource = currentActivityDataSource;
        this.displayRecovererFactory = displayRecovererFactory;
        this.adObject = AbstractC13019s81.m34078U(new C1399V7(this, 6));
        this.wasDestroyed = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdObject adObject_delegate$lambda$1(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
        Object m34972o;
        try {
            AdRepository adRepository = androidFullscreenWebViewAdPlayer.adRepository;
            UUID fromString = UUID.fromString(androidFullscreenWebViewAdPlayer.opportunityId);
            AbstractC10379bz0.m10864p(fromString, "fromString(...)");
            m34972o = adRepository.getAd(ProtobufExtensionsKt.toByteString(fromString));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (AdObject) m34972o;
    }

    private final ZA0 displayEventsRouter(DisplayMessage displayMessage) {
        return AbstractC13263th0.m34687G(getScope(), null, null, new AndroidFullscreenWebViewAdPlayer$displayEventsRouter$1(displayMessage, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getAdObject() {
        return (AdObject) this.adObject.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent getIntent(Context providedContext, AndroidShowOptions showOptions, int intentFlags) {
        Intent intent = new Intent(providedContext, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map<String, Object> unityAdsShowOptions = showOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(intentFlags);
        intent.putExtra(C5126m4.i.f35979n, ((Number) this.orientationRepository.getResumedActivityOrientation().getValue()).intValue());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSessionChange(SessionChange sessionChange, InterfaceC8489yF interfaceC8489yF) {
        boolean z = sessionChange instanceof SessionChange.UserConsentChange;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            WebViewAdPlayer webViewAdPlayer = this.webViewAdPlayer;
            byte[] m35001r = ((SessionChange.UserConsentChange) sessionChange).getValue().m35001r();
            AbstractC10379bz0.m10864p(m35001r, "toByteArray(...)");
            Object sendUserConsentChange = webViewAdPlayer.sendUserConsentChange(m35001r, interfaceC8489yF);
            return sendUserConsentChange == EnumC1281TG.f14601a ? sendUserConsentChange : ti2;
        }
        if (!(sessionChange instanceof SessionChange.PrivacyFsmChange)) {
            throw new NoWhenBranchMatchedException();
        }
        WebViewAdPlayer webViewAdPlayer2 = this.webViewAdPlayer;
        byte[] m35001r2 = ((SessionChange.PrivacyFsmChange) sessionChange).getValue().m35001r();
        AbstractC10379bz0.m10864p(m35001r2, "toByteArray(...)");
        Object sendPrivacyFsmChange = webViewAdPlayer2.sendPrivacyFsmChange(m35001r2, interfaceC8489yF);
        return sendPrivacyFsmChange == EnumC1281TG.f14601a ? sendPrivacyFsmChange : ti2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleVolumeSettingsChange(VolumeSettingsChange volumeSettingsChange, InterfaceC8489yF interfaceC8489yF) {
        boolean z = volumeSettingsChange instanceof VolumeSettingsChange.MuteChange;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            Object sendMuteChange = this.webViewAdPlayer.sendMuteChange(((VolumeSettingsChange.MuteChange) volumeSettingsChange).isMuted(), interfaceC8489yF);
            return sendMuteChange == EnumC1281TG.f14601a ? sendMuteChange : ti2;
        }
        if (!(volumeSettingsChange instanceof VolumeSettingsChange.VolumeChange)) {
            throw new NoWhenBranchMatchedException();
        }
        Object sendVolumeChange = this.webViewAdPlayer.sendVolumeChange(((VolumeSettingsChange.VolumeChange) volumeSettingsChange).getVolume(), interfaceC8489yF);
        return sendVolumeChange == EnumC1281TG.f14601a ? sendVolumeChange : ti2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object show$displayEventsRouter(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, DisplayMessage displayMessage, InterfaceC8489yF interfaceC8489yF) {
        androidFullscreenWebViewAdPlayer.displayEventsRouter(displayMessage);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 show$lambda$8(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, Throwable th) {
        if (th != null) {
            AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(androidFullscreenWebViewAdPlayer.getScope().getCoroutineContext().plus(C12859r91.f55981a)), null, null, new AndroidFullscreenWebViewAdPlayer$show$12$1(androidFullscreenWebViewAdPlayer, null), 3);
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        if (r10.destroy(r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (p000.FB1.m2152Y(1000, r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0066, code lost:
    
        if (r10.emit(r2, r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object destroy(p000.InterfaceC8489yF r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1
            if (r0 == 0) goto L13
            r0 = r10
            com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1 r0 = (com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1 r0 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L46
            if (r2 == r7) goto L42
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            p000.AbstractC13426uh0.m34954S(r10)
            return r3
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L3a:
            p000.AbstractC13426uh0.m34954S(r10)
            goto L94
        L3e:
            p000.AbstractC13426uh0.m34954S(r10)
            goto L87
        L42:
            p000.AbstractC13426uh0.m34954S(r10)
            goto L69
        L46:
            p000.AbstractC13426uh0.m34954S(r10)
            java.util.concurrent.atomic.AtomicBoolean r10 = r9.wasDestroyed
            boolean r10 = r10.getAndSet(r7)
            if (r10 == 0) goto L52
            goto La4
        L52:
            com.unity3d.ads.adplayer.WebViewAdPlayer r10 = r9.webViewAdPlayer
            r10.dispatchShowCompleted()
            S31 r10 = com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.displayMessages
            com.unity3d.ads.adplayer.DisplayMessage$DisplayFinishRequest r2 = new com.unity3d.ads.adplayer.DisplayMessage$DisplayFinishRequest
            java.lang.String r8 = r9.opportunityId
            r2.<init>(r8)
            r0.label = r7
            java.lang.Object r10 = r10.emit(r2, r0)
            if (r10 != r1) goto L69
            goto La3
        L69:
            com.unity3d.ads.core.data.repository.OpenMeasurementRepository r10 = r9.openMeasurementRepository
            java.lang.String r2 = r9.opportunityId
            java.lang.String r7 = "<this>"
            p000.AbstractC10379bz0.m10865q(r2, r7)
            rs r2 = p000.AbstractC8264us.m35000j(r2)
            boolean r10 = r10.hasSessionFinished(r2)
            if (r10 == 0) goto L87
            r0.label = r6
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r10 = p000.FB1.m2152Y(r6, r0)
            if (r10 != r1) goto L87
            goto La3
        L87:
            com.unity3d.ads.adplayer.WebViewContainer r10 = r9.getWebViewContainer()
            r0.label = r5
            java.lang.Object r10 = r10.destroy(r0)
            if (r10 != r1) goto L94
            goto La3
        L94:
            com.unity3d.ads.adplayer.DisplayRecoverer r10 = r9.recoverer
            if (r10 == 0) goto L9b
            r10.stop()
        L9b:
            r0.label = r4
            java.lang.Object r10 = com.unity3d.ads.adplayer.AdPlayer.DefaultImpls.destroy(r9, r0)
            if (r10 != r1) goto La4
        La3:
            return r1
        La4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.destroy(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        this.webViewAdPlayer.dispatchShowCompleted();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnLoadEvent() {
        return this.webViewAdPlayer.getOnLoadEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnOfferwallEvent() {
        return this.webViewAdPlayer.getOnOfferwallEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC13999y90 getOnShowEvent() {
        return this.webViewAdPlayer.getOnShowEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public InterfaceC1218SG getScope() {
        return this.webViewAdPlayer.getScope();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onAllowedPiiChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.onAllowedPiiChange(bArr, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onBroadcastEvent(String str, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.onBroadcastEvent(str, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object prepare(InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.prepare(interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object requestShow(Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.requestShow(map, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendActivityDestroyed(InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendActivityDestroyed(interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendFocusChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendFocusChange(z, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendMuteChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendMuteChange(z, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendOfferwallEvent(OfferwallEvent offerwallEvent, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendOfferwallEvent(offerwallEvent, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendPrivacyFsmChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendPrivacyFsmChange(bArr, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendUserConsentChange(byte[] bArr, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendUserConsentChange(bArr, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVisibilityChange(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendVisibilityChange(z, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVolumeChange(double d, InterfaceC8489yF interfaceC8489yF) {
        return this.webViewAdPlayer.sendVolumeChange(d, interfaceC8489yF);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(ShowOptions showOptions) {
        Context context;
        AbstractC10379bz0.m10865q(showOptions, "showOptions");
        if (!(showOptions instanceof AndroidShowOptions)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AndroidShowOptions androidShowOptions = (AndroidShowOptions) showOptions;
        this.recoverer = this.displayRecovererFactory.create(this.opportunityId, getAdObject(), androidShowOptions, getScope());
        boolean isOfferwallAd = androidShowOptions.isOfferwallAd();
        C1079QA m1075a = C90.m1075a();
        final C11206h22 c11206h22 = new C11206h22(displayMessages, new AndroidFullscreenWebViewAdPlayer$show$1(m1075a, null));
        int i = 2;
        C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2 */
            public static final class C57022<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2", m28806f = "AndroidFullscreenWebViewAdPlayer.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C57022.this.emit(null, this);
                    }
                }

                public C57022(A90 a90, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = androidFullscreenWebViewAdPlayer;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1.C57022.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2$1 r0 = (com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1.C57022.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2$1 r0 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L50
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        r2 = r6
                        com.unity3d.ads.adplayer.DisplayMessage r2 = (com.unity3d.ads.adplayer.DisplayMessage) r2
                        java.lang.String r2 = r2.getOpportunityId()
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer r4 = r5.this$0
                        java.lang.String r4 = com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.access$getOpportunityId$p(r4)
                        boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r4)
                        if (r2 == 0) goto L50
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L50
                        return r1
                    L50:
                        Ti2 r6 = p000.Ti2.f14964a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1.C57022.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57022(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new AndroidFullscreenWebViewAdPlayer$show$3(this), i), getScope());
        C90.m1066R(new W90(this.deviceInfoRepository.getVolumeSettingsChange(), new AndroidFullscreenWebViewAdPlayer$show$4(this), i), getScope());
        final InterfaceC12085mT1 onShowEvent = this.webViewAdPlayer.getOnShowEvent();
        C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2 */
            public static final class C57032<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2", m28806f = "AndroidFullscreenWebViewAdPlayer.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C57032.this.emit(null, this);
                    }
                }

                public C57032(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2.C57032.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2$1 r0 = (com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2.C57032.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2$1 r0 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L48
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        r2 = r6
                        com.unity3d.ads.core.data.model.ShowEvent r2 = (com.unity3d.ads.core.data.model.ShowEvent) r2
                        boolean r4 = r2 instanceof com.unity3d.ads.core.data.model.ShowEvent.Completed
                        if (r4 != 0) goto L3f
                        boolean r2 = r2 instanceof com.unity3d.ads.core.data.model.ShowEvent.Error
                        if (r2 == 0) goto L48
                    L3f:
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L48
                        return r1
                    L48:
                        Ti2 r6 = p000.Ti2.f14964a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2.C57032.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57032(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new AndroidFullscreenWebViewAdPlayer$show$6(this, null), i), getScope());
        final InterfaceC10711e02 isRenderProcessGone = getWebViewContainer().getIsRenderProcessGone();
        C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2 */
            public static final class C57042<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2", m28806f = "AndroidFullscreenWebViewAdPlayer.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C57042.this.emit(null, this);
                    }
                }

                public C57042(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3.C57042.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2$1 r0 = (com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3.C57042.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2$1 r0 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L46
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        r2 = r5
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        boolean r2 = r2.booleanValue()
                        if (r2 == 0) goto L46
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L46
                        return r1
                    L46:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3.C57042.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57042(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new AndroidFullscreenWebViewAdPlayer$show$8(this, null), i), getScope());
        final InterfaceC12085mT1 onShowEvent2 = this.webViewAdPlayer.getOnShowEvent();
        C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4$2 */
            public static final class C57052<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4$2", m28806f = "AndroidFullscreenWebViewAdPlayer.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C57052.this.emit(null, this);
                    }
                }

                public C57052(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4.C57052.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4$2$1 r0 = (com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4.C57052.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4$2$1 r0 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L44
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        r2 = r5
                        com.unity3d.ads.core.data.model.ShowEvent r2 = (com.unity3d.ads.core.data.model.ShowEvent) r2
                        boolean r2 = r2 instanceof com.unity3d.ads.core.data.model.ShowEvent.Started
                        if (r2 == 0) goto L44
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L44
                        return r1
                    L44:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$4.C57052.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57052(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new AndroidFullscreenWebViewAdPlayer$show$10(this, null), i), getScope());
        C90.m1066R(new W90(this.sessionRepository.getOnChange(), new AndroidFullscreenWebViewAdPlayer$show$11(this), i), getScope());
        AbstractC13426uh0.m34980y(getScope().getCoroutineContext()).mo8849A(new C7507k0(this, 9));
        AdObject adObject = getAdObject();
        WeakReference<Activity> activity = adObject != null ? adObject.getActivity() : null;
        Activity activity2 = activity != null ? activity.get() : null;
        boolean z = activity2 != null;
        if (z) {
            ClientProperties.setActivity(activity2);
        }
        if (activity != null && !z) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_activity_not_available", (Double) null, (Map) null, (Map) null, getAdObject(), (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.ABORT, (Object) null);
        }
        if (isOfferwallAd) {
            AbstractC13263th0.m34687G(getScope(), null, null, new AndroidFullscreenWebViewAdPlayer$show$14(m1075a, this, showOptions, null), 3);
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_ad_viewer_fullscreen", (Double) null, (Map) null, (Map) null, getAdObject(), (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.ABORT, (Object) null);
        int m29715I = this.sessionRepository.getNativeConfiguration().m29715I();
        Integer valueOf = Integer.valueOf(m29715I);
        if (m29715I == 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 268500992;
        if (z) {
            AbstractC10379bz0.m10862n(activity2);
            context = activity2;
        } else {
            context = this.context;
        }
        AbstractC13263th0.m34687G(getScope(), null, null, new AndroidFullscreenWebViewAdPlayer$show$13(m1075a, intValue, 268500992, this, context, showOptions, getIntent(context, androidShowOptions, intValue), null), 3);
    }
}

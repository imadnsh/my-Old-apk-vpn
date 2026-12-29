package com.unity3d.ads.core.domain.adquality;

import android.content.Context;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C4933c7;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.log.LogLevelInternal;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13814x12;
import p000.AbstractC8264us;
import p000.C1399V7;
import p000.C1691ZX;
import p000.C8765Cb2;
import p000.EnumC7960qT;
import p000.InterfaceC13254te0;
import p000.P11;

@Metadata(m32049d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001c\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J \u0010*\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101¨\u00062"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/adquality/AndroidInitializeAdQuality;", "Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/GetGameId;", "getGameId", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/GetGameId;)V", "Landroid/content/Context;", "applicationContextOrReport", "()Landroid/content/Context;", "Lus;", "sessionToken", "Lcom/ironsource/adqualitysdk/sdk/ISAdQualityConfig;", "startInitialization", "(Lus;)Lcom/ironsource/adqualitysdk/sdk/ISAdQualityConfig;", "LCb2;", "startTime", "buildConfig-LaDbsBc", "(JLus;)Lcom/ironsource/adqualitysdk/sdk/ISAdQualityConfig;", "buildConfig", "Lkotlin/Function0;", "LTi2;", "block", "safeRun", "(Lte0;)V", "", "e", "", "fallbackReason", "reportLoadFailure", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "Lcom/unity3d/ads/core/log/LogLevelInternal;", "logLevelInternal", "Lcom/ironsource/adqualitysdk/sdk/ISAdQualityLogLevel;", "mapLogLevel", "(Lcom/unity3d/ads/core/log/LogLevelInternal;)Lcom/ironsource/adqualitysdk/sdk/ISAdQualityLogLevel;", "appKey", "invoke", "(Ljava/lang/String;Lus;)V", "invokeWithGameId", "(Lus;)V", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/domain/GetGameId;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidInitializeAdQuality implements InitializeAdQuality {
    private final ApplicationContextProvider contextProvider;
    private final GetGameId getGameId;
    private final Logger logger;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevelInternal.values().length];
            try {
                iArr[LogLevelInternal.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevelInternal.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevelInternal.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevelInternal.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevelInternal.TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AndroidInitializeAdQuality(ApplicationContextProvider applicationContextProvider, SendDiagnosticEvent sendDiagnosticEvent, Logger logger, GetGameId getGameId) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(getGameId, "getGameId");
        this.contextProvider = applicationContextProvider;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.getGameId = getGameId;
    }

    private final Context applicationContextOrReport() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        Logger.DefaultImpls.error$default(this.logger, "Ad Quality not initialized: application context is not set", null, 2, null);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), AbstractC0804Lz.m4599p("reason", "context_null"), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
        return null;
    }

    /* renamed from: buildConfig-LaDbsBc, reason: not valid java name */
    private final ISAdQualityConfig m36835buildConfigLaDbsBc(final long startTime, AbstractC8264us sessionToken) {
        ISAdQualityConfig.Builder addAdQualityInitListener = new ISAdQualityConfig.Builder().setInitializationSource(C4933c7.f34666V1).setLogLevel(mapLogLevel(this.logger.getLogLevel())).setMetaData("uads_session_token", ProtobufExtensionsKt.toBase64$default(sessionToken, false, 1, null)).addAdQualityInitListener(new ISAdQualityInitListener() { // from class: com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality$buildConfig$configBuilder$1
            @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
            public void adQualitySdkInitFailed(ISAdQualityInitError isAdQualityInitError, String message) {
                SendDiagnosticEvent sendDiagnosticEvent;
                Logger logger;
                AbstractC10379bz0.m10865q(isAdQualityInitError, "isAdQualityInitError");
                AbstractC10379bz0.m10865q(message, "message");
                double m9000f = C1691ZX.m9000f(C8765Cb2.m1258b(startTime));
                sendDiagnosticEvent = this.sendDiagnosticEvent;
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME, Double.valueOf(m9000f), AbstractC10949fW0.m29437j0(new Pair("reason", isAdQualityInitError.name()), new Pair("reason_debug", message)), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
                logger = this.logger;
                Logger.DefaultImpls.error$default(logger, "Ad Quality failed to initialize: ".concat(message), null, 2, null);
            }

            @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
            public void adQualitySdkInitSuccess() {
                SendDiagnosticEvent sendDiagnosticEvent;
                double m9000f = C1691ZX.m9000f(C8765Cb2.m1258b(startTime));
                sendDiagnosticEvent = this.sendDiagnosticEvent;
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME, Double.valueOf(m9000f), (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.WONT, (Object) null);
            }
        });
        String userIdentifier = UnityAds.getUserIdentifier();
        if (userIdentifier != null) {
            addAdQualityInitListener.setUserId(userIdentifier);
        }
        ISAdQualityConfig build = addAdQualityInitListener.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }

    private final ISAdQualityLogLevel mapLogLevel(LogLevelInternal logLevelInternal) {
        int i = WhenMappings.$EnumSwitchMapping$0[logLevelInternal.ordinal()];
        if (i == 1) {
            return ISAdQualityLogLevel.NONE;
        }
        if (i == 2) {
            return ISAdQualityLogLevel.ERROR;
        }
        if (i == 3) {
            return ISAdQualityLogLevel.INFO;
        }
        if (i == 4) {
            return ISAdQualityLogLevel.DEBUG;
        }
        if (i == 5) {
            return ISAdQualityLogLevel.VERBOSE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void reportLoadFailure(Throwable e, String fallbackReason) {
        this.logger.debug(new C1399V7(e, 12));
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Double valueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        String message = e.getMessage();
        if (message == null) {
            message = fallbackReason;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME, valueOf, AbstractC0804Lz.m4599p("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String reportLoadFailure$lambda$4(Throwable th) {
        return "Ad Quality SDK not available: " + th.getMessage();
    }

    private final void safeRun(InterfaceC13254te0 block) {
        try {
            block.invoke();
        } catch (ClassNotFoundException e) {
            reportLoadFailure(e, "ClassNotFoundException");
        } catch (NoClassDefFoundError e2) {
            reportLoadFailure(e2, "NoClassDefFoundError");
        } catch (NoSuchMethodError e3) {
            reportLoadFailure(e3, "NoSuchMethodError");
        } catch (Throwable th) {
            this.logger.error("Ad Quality SDK initialization failed", th);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            Double valueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME, valueOf, AbstractC0804Lz.m4599p("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
        }
    }

    private final ISAdQualityConfig startInitialization(AbstractC8264us sessionToken) {
        long m5486a = P11.m5486a();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.DONT, (Object) null);
        return m36835buildConfigLaDbsBc(m5486a, sessionToken);
    }

    @Override // com.unity3d.ads.core.domain.adquality.InitializeAdQuality
    public void invoke(String appKey, AbstractC8264us sessionToken) {
        AbstractC10379bz0.m10865q(appKey, "appKey");
        AbstractC10379bz0.m10865q(sessionToken, "sessionToken");
        Context applicationContextOrReport = applicationContextOrReport();
        if (applicationContextOrReport == null) {
            return;
        }
        try {
            IronSourceAdQuality.getInstance().initialize(applicationContextOrReport, appKey, startInitialization(sessionToken));
        } catch (ClassNotFoundException e) {
            reportLoadFailure(e, "ClassNotFoundException");
        } catch (NoClassDefFoundError e2) {
            reportLoadFailure(e2, "NoClassDefFoundError");
        } catch (NoSuchMethodError e3) {
            reportLoadFailure(e3, "NoSuchMethodError");
        } catch (Throwable th) {
            this.logger.error("Ad Quality SDK initialization failed", th);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            Double valueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME, valueOf, AbstractC0804Lz.m4599p("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
        }
    }

    @Override // com.unity3d.ads.core.domain.adquality.InitializeAdQuality
    public void invokeWithGameId(AbstractC8264us sessionToken) {
        Context applicationContextOrReport;
        AbstractC10379bz0.m10865q(sessionToken, "sessionToken");
        String invoke = this.getGameId.invoke();
        if (invoke == null || AbstractC13814x12.m35599K0(invoke) || (applicationContextOrReport = applicationContextOrReport()) == null) {
            return;
        }
        try {
            IronSourceAdQuality.getInstance().initializeWithGameId(applicationContextOrReport, invoke, startInitialization(sessionToken));
        } catch (ClassNotFoundException e) {
            reportLoadFailure(e, "ClassNotFoundException");
        } catch (NoClassDefFoundError e2) {
            reportLoadFailure(e2, "NoClassDefFoundError");
        } catch (NoSuchMethodError e3) {
            reportLoadFailure(e3, "NoSuchMethodError");
        } catch (Throwable th) {
            this.logger.error("Ad Quality SDK initialization failed", th);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            Double valueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME, valueOf, AbstractC0804Lz.m4599p("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.f54356EL, (Object) null);
        }
    }
}

package com.unity3d.ads.core.domain.attribution;

import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.ext.SdkExtensions;
import android.p002os.OutcomeReceiver;
import android.view.InputEvent;
import androidx.media3.common.PlaybackException;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.unity3d.services.core.properties.ApplicationContextProviderKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC13106sj0;
import p000.C10112aL1;
import p000.C1399V7;
import p000.EnumC1281TG;
import p000.InterfaceC10711e02;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001d\u0010#\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\r\u0010\"¨\u0006$"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/attribution/AndroidAttribution;", "", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "dispatchers", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/services/core/domain/ISDKDispatchers;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "Landroid/content/Context;", "context", "Landroid/adservices/measurement/MeasurementManager;", "getMeasurementManager", "(Landroid/content/Context;)Landroid/adservices/measurement/MeasurementManager;", "", "baseUrl", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Landroid/net/Uri;", "getUri", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;)Landroid/net/Uri;", "", "isAvailable", "(LyF;)Ljava/lang/Object;", "url", "registerView", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;", "registerClick", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "measurementManager$delegate", "Lkotlin/Lazy;", "()Landroid/adservices/measurement/MeasurementManager;", "measurementManager", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@SuppressLint({"NewApi", "MissingPermission"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidAttribution {
    private final ApplicationContextProvider contextProvider;
    private final ISDKDispatchers dispatchers;

    /* renamed from: measurementManager$delegate, reason: from kotlin metadata */
    private final Lazy measurementManager;
    private final SessionRepository sessionRepository;

    public AndroidAttribution(ApplicationContextProvider applicationContextProvider, ISDKDispatchers iSDKDispatchers, SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(iSDKDispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.contextProvider = applicationContextProvider;
        this.dispatchers = iSDKDispatchers;
        this.sessionRepository = sessionRepository;
        this.measurementManager = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new C1399V7(this, 4));
    }

    private final MeasurementManager getMeasurementManager() {
        return AbstractC13106sj0.m34388d(this.measurementManager.getValue());
    }

    private final Uri getUri(String baseUrl, AdObject adObject) {
        Uri parse = Uri.parse(baseUrl);
        AbstractC10379bz0.m10864p(parse, "parse(this)");
        Uri build = parse.buildUpon().appendQueryParameter("sessionToken", ProtobufExtensionsKt.toBase64$default(this.sessionRepository.getSessionToken(), false, 1, null)).appendQueryParameter(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(adObject.getTrackingToken(), false, 1, null)).build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasurementManager measurementManager_delegate$lambda$0(AndroidAttribution androidAttribution) {
        return androidAttribution.getMeasurementManager(androidAttribution.contextProvider.getApplicationContext());
    }

    public final Object isAvailable(InterfaceC8489yF interfaceC8489yF) {
        int extensionVersion;
        boolean isAdServicesStateEnabled;
        if (Device.getApiLevel() < 33) {
            return Boolean.FALSE;
        }
        extensionVersion = SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        if (extensionVersion >= 4 && getMeasurementManager() != null) {
            isAdServicesStateEnabled = AdServicesState.isAdServicesStateEnabled();
            if (!isAdServicesStateEnabled) {
                return Boolean.FALSE;
            }
            final C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
            MeasurementManager measurementManager = getMeasurementManager();
            if (measurementManager != null) {
                measurementManager.getMeasurementApiStatus(AbstractC11621je0.m31678g(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$isAvailable$2$1
                    public /* bridge */ /* synthetic */ void onResult(Object obj) {
                        onResult(((Number) obj).intValue());
                    }

                    public void onError(Exception error) {
                        AbstractC10379bz0.m10865q(error, "error");
                        InterfaceC8489yF.this.resumeWith(Boolean.FALSE);
                    }

                    public void onResult(int status) {
                        InterfaceC8489yF.this.resumeWith(Boolean.valueOf(status == 1));
                    }
                });
            } else {
                c10112aL1.resumeWith(Boolean.FALSE);
            }
            Object m9239b = c10112aL1.m9239b();
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            return m9239b;
        }
        return Boolean.FALSE;
    }

    public final Object registerClick(String str, AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        WebViewContainer webViewContainer;
        InterfaceC10711e02 lastInputEvent;
        InputEvent inputEvent;
        if (getMeasurementManager() == null) {
            return Boolean.FALSE;
        }
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null || (lastInputEvent = webViewContainer.getLastInputEvent()) == null || (inputEvent = (InputEvent) lastInputEvent.getValue()) == null) {
            return Boolean.FALSE;
        }
        final C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), inputEvent, AbstractC11621je0.m31678g(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerClick$2$1
                public void onResult(Object p0) {
                    AbstractC10379bz0.m10865q(p0, "p0");
                    InterfaceC8489yF.this.resumeWith(Boolean.TRUE);
                }

                public void onError(Exception error) {
                    AbstractC10379bz0.m10865q(error, "error");
                    InterfaceC8489yF.this.resumeWith(Boolean.FALSE);
                }
            });
        } else {
            c10112aL1.resumeWith(Boolean.FALSE);
        }
        Object m9239b = c10112aL1.m9239b();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m9239b;
    }

    public final Object registerView(String str, AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        if (getMeasurementManager() == null) {
            return Boolean.FALSE;
        }
        final C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), null, AbstractC11621je0.m31678g(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerView$2$1
                public void onResult(Object p0) {
                    AbstractC10379bz0.m10865q(p0, "p0");
                    InterfaceC8489yF.this.resumeWith(Boolean.TRUE);
                }

                public void onError(Exception error) {
                    AbstractC10379bz0.m10865q(error, "error");
                    InterfaceC8489yF.this.resumeWith(Boolean.FALSE);
                }
            });
        } else {
            c10112aL1.resumeWith(Boolean.FALSE);
        }
        Object m9239b = c10112aL1.m9239b();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m9239b;
    }

    private final MeasurementManager getMeasurementManager(Context context) {
        int extensionVersion;
        if (context == null || Device.getApiLevel() < 33) {
            return null;
        }
        extensionVersion = SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        if (extensionVersion < 4) {
            return null;
        }
        return AbstractC13106sj0.m34388d(context.getSystemService(AbstractC13106sj0.m34402r()));
    }
}

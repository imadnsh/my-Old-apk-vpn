package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C0009A7;
import p000.C9383Nn1;
import p000.C9437On1;
import p000.C9491Pn1;
import p000.K31;

@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidPrivacyDeviceInfoDataSource;", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/data/datasource/FIdDataSource;", "fIdDataSource", "Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;", "appSetIdDataSource", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/datasource/FIdDataSource;Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;Lcom/unity3d/ads/core/log/Logger;)V", "LTi2;", "initializeAdvertisingIds", "()V", "", "getAdvertisingTrackingId", "()Ljava/lang/String;", "getOpenAdvertisingTrackingId", "warmUp", "LA7;", "allowed", "LPn1;", RemoteConfigComponent.FETCH_FILE_NAME, "(LA7;)LPn1;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/data/datasource/FIdDataSource;", "Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;", "Lcom/unity3d/ads/core/log/Logger;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "idfaInitStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidPrivacyDeviceInfoDataSource implements PrivacyDeviceInfoDataSource {
    private final AndroidAppSetIdDataSource appSetIdDataSource;
    private final ApplicationContextProvider contextProvider;
    private final FIdDataSource fIdDataSource;
    private final AtomicBoolean idfaInitStarted;
    private final Logger logger;

    public AndroidPrivacyDeviceInfoDataSource(ApplicationContextProvider applicationContextProvider, FIdDataSource fIdDataSource, AndroidAppSetIdDataSource androidAppSetIdDataSource, Logger logger) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(fIdDataSource, "fIdDataSource");
        AbstractC10379bz0.m10865q(androidAppSetIdDataSource, "appSetIdDataSource");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.contextProvider = applicationContextProvider;
        this.fIdDataSource = fIdDataSource;
        this.appSetIdDataSource = androidAppSetIdDataSource;
        this.logger = logger;
        this.idfaInitStarted = new AtomicBoolean(false);
    }

    private final String getAdvertisingTrackingId() {
        String advertisingTrackingId = AdvertisingId.getAdvertisingTrackingId();
        return advertisingTrackingId == null ? "" : advertisingTrackingId;
    }

    private final String getOpenAdvertisingTrackingId() {
        String openAdvertisingTrackingId = OpenAdvertisingId.getOpenAdvertisingTrackingId();
        return openAdvertisingTrackingId == null ? "" : openAdvertisingTrackingId;
    }

    private final void initializeAdvertisingIds() {
        if (this.idfaInitStarted.compareAndSet(false, true)) {
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext == null) {
                Logger.DefaultImpls.error$default(this.logger, "initializeAdvertisingIds: ApplicationContext not initialized", null, 2, null);
                this.idfaInitStarted.set(false);
                return;
            }
            boolean init = AdvertisingId.init(applicationContext);
            boolean init2 = OpenAdvertisingId.init(applicationContext);
            if (init || init2) {
                return;
            }
            this.idfaInitStarted.set(false);
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource
    public C9491Pn1 fetch(C0009A7 allowed) {
        String appSetId;
        String invoke;
        AbstractC10379bz0.m10865q(allowed, "allowed");
        initializeAdvertisingIds();
        C9437On1 m5699k = C9491Pn1.m5699k();
        AbstractC10379bz0.m10864p(m5699k, "newBuilder(...)");
        final C9383Nn1 c9383Nn1 = new C9383Nn1(m5699k);
        if (allowed.m97k()) {
            String advertisingTrackingId = getAdvertisingTrackingId();
            if (advertisingTrackingId.length() > 0) {
                UUID fromString = UUID.fromString(advertisingTrackingId);
                AbstractC10379bz0.m10864p(fromString, "fromString(...)");
                AbstractC8264us byteString = ProtobufExtensionsKt.toByteString(fromString);
                AbstractC10379bz0.m10865q(byteString, "value");
                m5699k.m5380d(byteString);
            }
            String openAdvertisingTrackingId = getOpenAdvertisingTrackingId();
            if (openAdvertisingTrackingId.length() > 0) {
                UUID fromString2 = UUID.fromString(openAdvertisingTrackingId);
                AbstractC10379bz0.m10864p(fromString2, "fromString(...)");
                AbstractC8264us byteString2 = ProtobufExtensionsKt.toByteString(fromString2);
                AbstractC10379bz0.m10865q(byteString2, "value");
                m5699k.m5383g(byteString2);
            }
        }
        if (allowed.m96j() && (invoke = this.fIdDataSource.invoke()) != null) {
            if (invoke.length() <= 0) {
                invoke = null;
            }
            if (invoke != null) {
                new K31(c9383Nn1) { // from class: com.unity3d.ads.core.data.datasource.AndroidPrivacyDeviceInfoDataSource$fetch$1$3
                    @Override // p000.InterfaceC10425cF0
                    public Object get() {
                        String m5379c = ((C9383Nn1) this.receiver).f10432a.m5379c();
                        AbstractC10379bz0.m10864p(m5379c, "getFid(...)");
                        return m5379c;
                    }

                    @Override // p000.EE0
                    public void set(Object obj) {
                        C9383Nn1 c9383Nn12 = (C9383Nn1) this.receiver;
                        String str = (String) obj;
                        c9383Nn12.getClass();
                        AbstractC10379bz0.m10865q(str, "value");
                        c9383Nn12.f10432a.m5382f(str);
                    }
                }.set(invoke);
            }
        }
        if (allowed.m95h() && (appSetId = this.appSetIdDataSource.getAppSetId()) != null) {
            String str = appSetId.length() > 0 ? appSetId : null;
            if (str != null) {
                new K31(c9383Nn1) { // from class: com.unity3d.ads.core.data.datasource.AndroidPrivacyDeviceInfoDataSource$fetch$1$6
                    @Override // p000.InterfaceC10425cF0
                    public Object get() {
                        String m5378b = ((C9383Nn1) this.receiver).f10432a.m5378b();
                        AbstractC10379bz0.m10864p(m5378b, "getAppsetId(...)");
                        return m5378b;
                    }

                    @Override // p000.EE0
                    public void set(Object obj) {
                        C9383Nn1 c9383Nn12 = (C9383Nn1) this.receiver;
                        String str2 = (String) obj;
                        c9383Nn12.getClass();
                        AbstractC10379bz0.m10865q(str2, "value");
                        c9383Nn12.f10432a.m5381e(str2);
                    }
                }.set(str);
            }
        }
        AbstractC3086e build = m5699k.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C9491Pn1) build;
    }

    @Override // com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource
    public void warmUp() {
        initializeAdvertisingIds();
    }
}

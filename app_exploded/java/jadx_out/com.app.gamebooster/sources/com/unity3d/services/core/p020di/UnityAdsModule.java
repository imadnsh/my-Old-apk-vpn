package com.unity3d.services.core.p020di;

import android.content.Context;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.ByteStringSerializer;
import com.unity3d.ads.core.data.model.WebViewConfigurationStoreSerializer;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.SDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import kotlin.Metadata;
import p000.AbstractC0624JU;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC11925lV0;
import p000.AbstractC13426uh0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0027AP;
import p000.C0952OG;
import p000.C10072a51;
import p000.C10089aB0;
import p000.C10235b51;
import p000.C10398c51;
import p000.C10562d51;
import p000.C10888f51;
import p000.C11051g51;
import p000.C11441iX1;
import p000.C11540j51;
import p000.C11547j72;
import p000.C11703k51;
import p000.C11866l51;
import p000.C12029m51;
import p000.C12192n51;
import p000.C12355o51;
import p000.ExecutorC0554IO;
import p000.InterfaceC0087BJ;
import p000.InterfaceC0823MG;
import p000.InterfaceC1218SG;
import p000.InterfaceC1284TJ;
import p000.Ti2;
import p000.Uv2;
import p000.V41;
import p000.W41;
import p000.W81;
import p000.ZA0;
import p000.Zi2;

@Metadata(m32049d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J%\u0010\u0015\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0013J%\u0010\u0016\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0013J%\u0010\u0017\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0013J%\u0010\u0018\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0013J%\u0010\u0019\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0013J%\u0010\u001a\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0013J%\u0010\u001b\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0013J%\u0010\u001c\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u0013J%\u0010\u001d\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J#\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b)\u0010(J#\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b*\u0010(J#\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b+\u0010(J1\u0010.\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020&0,¢\u0006\u0004\b.\u0010/J#\u00100\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b0\u0010(J#\u00102\u001a\b\u0012\u0004\u0012\u0002010%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b2\u0010(J\u0015\u00104\u001a\u0002032\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u0002032\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b6\u00105J\u0015\u00107\u001a\u0002032\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b7\u00105J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J\u001b\u0010=\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b=\u0010>J\u001b\u0010)\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b)\u0010>J\u001b\u0010?\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b?\u0010>J\u001b\u0010@\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b@\u0010>J\u001b\u0010*\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b*\u0010>J\u001b\u0010+\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b+\u0010>J\u001b\u0010.\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b.\u0010>J\u001b\u00100\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b0\u0010>J\u001f\u0010C\u001a\u0002032\u0006\u0010B\u001a\u00020A2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bC\u0010DJ\u001d\u0010E\u001a\u00020<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\bE\u0010>J-\u0010H\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bT\u0010U¨\u0006V"}, m32050d2 = {"Lcom/unity3d/services/core/di/UnityAdsModule;", "", "<init>", "()V", "LKG;", "mainDispatcher", "()LKG;", "defaultDispatcher", "ioDispatcher", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "sdkDispatchers", "()Lcom/unity3d/services/core/domain/ISDKDispatchers;", "dispatchers", "LMG;", "errorHandler", "LZA0;", "parentJob", "LSG;", "initCoroutineScope", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;LMG;LZA0;)LSG;", "loadCoroutineScope", "showCoroutineScope", "adRefreshCoroutineScope", "transactionCoroutineScope", "ilrdCoroutineScope", "lifecycleCoroutineScope", "getTokenCoroutineScope", "offerwallSignalsCoroutineScope", "coherenceCoroutineScope", "omidCoroutineScope", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "diagnosticEventRepository", "publicApiJob", "(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;)LZA0;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "applicationContextProvider", "dispatcher", "LTJ;", "Lcom/unity3d/ads/datastore/ByteStringStoreOuterClass$ByteStringStore;", "gatewayDataStore", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)LTJ;", "privacyDataStore", "privacyFsmDataStore", "nativeConfigurationDataStore", "LBJ;", "fetchGLInfo", "glInfoDataStore", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;LBJ;)LTJ;", "iapTransactionDataStore", "Lcom/unity3d/ads/datastore/WebviewConfigurationStore$WebViewConfigurationStore;", "webViewConfigurationDataStore", "Lcom/unity3d/services/core/misc/JsonStorage;", "publicJsonStorage", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;", "privateJsonStorage", "memoryJsonStorage", "Lg51;", "defaultNativeConfiguration", "()Lg51;", "dataStore", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "gatewayCacheDataStore", "(LTJ;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "idfiDataStore", "auidDataStore", "Lcom/unity3d/services/core/device/StorageManager$StorageType;", "storageType", "provideJsonStorage", "(Lcom/unity3d/services/core/device/StorageManager$StorageType;Lcom/unity3d/services/core/properties/ApplicationContextProvider;)Lcom/unity3d/services/core/misc/JsonStorage;", "provideByteStringDataSource", "", "dataStoreFile", "provideByteStringDataStore", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;Ljava/lang/String;)LTJ;", "LW41;", "getDefaultAdOperations", "()LW41;", "Lk51;", "getDefaultRequestPolicy", "()Lk51;", "Lm51;", "getDefaultRequestRetryPolicy", "()Lm51;", "Lo51;", "getDefaultRequestTimeoutPolicy", "()Lo51;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UnityAdsModule {
    private final W41 getDefaultAdOperations() {
        V41 m7831l = W41.m7831l();
        AbstractC10379bz0.m10864p(m7831l, "newBuilder(...)");
        m7831l.m7569c();
        m7831l.m7570d();
        m7831l.m7568b();
        AbstractC3086e build = m7831l.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (W41) build;
    }

    private final C11703k51 getDefaultRequestPolicy() {
        C11540j51 m31840j = C11703k51.m31840j();
        AbstractC10379bz0.m10864p(m31840j, "newBuilder(...)");
        C12029m51 defaultRequestRetryPolicy = getDefaultRequestRetryPolicy();
        AbstractC10379bz0.m10865q(defaultRequestRetryPolicy, "value");
        m31840j.m31435d(defaultRequestRetryPolicy);
        C12355o51 defaultRequestTimeoutPolicy = getDefaultRequestTimeoutPolicy();
        AbstractC10379bz0.m10865q(defaultRequestTimeoutPolicy, "value");
        m31840j.m31436e(defaultRequestTimeoutPolicy);
        AbstractC3086e build = m31840j.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C11703k51) build;
    }

    private final C12029m51 getDefaultRequestRetryPolicy() {
        C11866l51 m32381r = C12029m51.m32381r();
        AbstractC10379bz0.m10864p(m32381r, "newBuilder(...)");
        m32381r.m32144g(120000);
        m32381r.m32148k(500);
        m32381r.m32145h(0.1f);
        m32381r.m32149l();
        m32381r.m32146i(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
        m32381r.m32147j(2.0f);
        AbstractC3086e build = m32381r.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C12029m51) build;
    }

    private final C12355o51 getDefaultRequestTimeoutPolicy() {
        C12192n51 m32937n = C12355o51.m32937n();
        AbstractC10379bz0.m10864p(m32937n, "newBuilder(...)");
        m32937n.m32585f(30000);
        m32937n.m32587h(30000);
        m32937n.m32588i(30000);
        m32937n.m32586g(30000);
        AbstractC3086e build = m32937n.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C12355o51) build;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File glInfoDataStore$lambda$2(ApplicationContextProvider applicationContextProvider) {
        File unityAdsDataStoreFile;
        Context applicationContext = applicationContextProvider.getApplicationContext();
        if (applicationContext == null || (unityAdsDataStoreFile = ContextExtensionsKt.unityAdsDataStoreFile(applicationContext, ServiceProvider.DATA_STORE_GL_INFO)) == null) {
            throw new IllegalStateException("GlInfoDataStore: ApplicationContext not initialized");
        }
        return unityAdsDataStoreFile;
    }

    private final ByteStringDataSource provideByteStringDataSource(InterfaceC1284TJ dataStore) {
        return new AndroidByteStringDataSource(dataStore);
    }

    private final InterfaceC1284TJ provideByteStringDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher, String dataStoreFile) {
        return W81.m7856k(new ByteStringSerializer(), null, null, AbstractC1676ZI.m8923b(dispatcher.plus(AbstractC1609YI.m8520b())), new C11547j72(4, applicationContextProvider, dataStoreFile), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File provideByteStringDataStore$lambda$8(ApplicationContextProvider applicationContextProvider, String str) {
        File unityAdsDataStoreFile;
        Context applicationContext = applicationContextProvider.getApplicationContext();
        if (applicationContext == null || (unityAdsDataStoreFile = ContextExtensionsKt.unityAdsDataStoreFile(applicationContext, str)) == null) {
            throw new IllegalStateException("DataStore: ApplicationContext not initialized");
        }
        return unityAdsDataStoreFile;
    }

    private final JsonStorage provideJsonStorage(StorageManager.StorageType storageType, ApplicationContextProvider applicationContextProvider) {
        Context applicationContext = applicationContextProvider.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("JsonStorage: ApplicationContext not initialized");
        }
        if (!StorageManager.init(applicationContext)) {
            throw new IllegalStateException("StorageManager failed to initialize");
        }
        Storage storage = StorageManager.getStorage(storageType);
        AbstractC10379bz0.m10864p(storage, "getStorage(...)");
        return storage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 publicApiJob$lambda$1$lambda$0(DiagnosticEventRepository diagnosticEventRepository, Throwable th) {
        try {
            diagnosticEventRepository.flush();
        } catch (Throwable th2) {
            DeviceLog.error("Failed to flush diagnostic events", th2);
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File webViewConfigurationDataStore$lambda$3(ApplicationContextProvider applicationContextProvider) {
        File unityAdsDataStoreFile;
        Context applicationContext = applicationContextProvider.getApplicationContext();
        if (applicationContext == null || (unityAdsDataStoreFile = ContextExtensionsKt.unityAdsDataStoreFile(applicationContext, ServiceProvider.DATA_STORE_WEBVIEW_CONFIG)) == null) {
            throw new IllegalStateException("WebViewConfigDataStore: ApplicationContext not initialized");
        }
        return unityAdsDataStoreFile;
    }

    public final InterfaceC1218SG adRefreshCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_AD_REFRESH_SCOPE)).plus(errorHandler));
    }

    public final ByteStringDataSource auidDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final InterfaceC1218SG coherenceCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getIo()).plus(new C0952OG(ServiceProvider.NAMED_COHERENCE_SCOPE)).plus(errorHandler));
    }

    public final AbstractC0685KG defaultDispatcher() {
        return AbstractC0624JU.f7176a;
    }

    public final C11051g51 defaultNativeConfiguration() {
        C10888f51 m29696N = C11051g51.m29696N();
        AbstractC10379bz0.m10864p(m29696N, "newBuilder(...)");
        W41 defaultAdOperations = getDefaultAdOperations();
        AbstractC10379bz0.m10865q(defaultAdOperations, "value");
        m29696N.m29296d(defaultAdOperations);
        C11703k51 defaultRequestPolicy = getDefaultRequestPolicy();
        AbstractC10379bz0.m10865q(defaultRequestPolicy, "value");
        m29696N.m29300h(defaultRequestPolicy);
        C11703k51 defaultRequestPolicy2 = getDefaultRequestPolicy();
        AbstractC10379bz0.m10865q(defaultRequestPolicy2, "value");
        m29696N.m29297e(defaultRequestPolicy2);
        C11703k51 defaultRequestPolicy3 = getDefaultRequestPolicy();
        AbstractC10379bz0.m10865q(defaultRequestPolicy3, "value");
        m29696N.m29303k(defaultRequestPolicy3);
        C11703k51 defaultRequestPolicy4 = getDefaultRequestPolicy();
        AbstractC10379bz0.m10865q(defaultRequestPolicy4, "value");
        m29696N.m29302j(defaultRequestPolicy4);
        C10072a51 m10548o = C10235b51.m10548o();
        AbstractC10379bz0.m10864p(m10548o, "newBuilder(...)");
        m10548o.m9121b();
        m10548o.m9123d();
        m10548o.m9122c();
        m10548o.m9124e();
        AbstractC3086e build = m10548o.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        m29696N.m29298f((C10235b51) build);
        C10398c51 m28693H = C10562d51.m28693H();
        AbstractC10379bz0.m10864p(m28693H, "newBuilder(...)");
        m28693H.m10953b();
        AbstractC3086e build2 = m28693H.build();
        AbstractC10379bz0.m10864p(build2, "build(...)");
        m29696N.m29299g((C10562d51) build2);
        m29696N.m29301i(4);
        AbstractC3086e build3 = m29696N.build();
        AbstractC10379bz0.m10864p(build3, "build(...)");
        return (C11051g51) build3;
    }

    public final ByteStringDataSource gatewayCacheDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final InterfaceC1284TJ gatewayDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(dispatcher, "dispatcher");
        return provideByteStringDataStore(applicationContextProvider, dispatcher, ServiceProvider.DATA_STORE_GATEWAY_CACHE);
    }

    public final InterfaceC1218SG getTokenCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_GET_TOKEN_SCOPE)).plus(errorHandler));
    }

    public final InterfaceC1284TJ glInfoDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher, InterfaceC0087BJ fetchGLInfo) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(dispatcher, "dispatcher");
        AbstractC10379bz0.m10865q(fetchGLInfo, "fetchGLInfo");
        return W81.m7856k(new ByteStringSerializer(), null, Uv2.m7483R(fetchGLInfo), AbstractC1676ZI.m8923b(dispatcher.plus(AbstractC1609YI.m8520b())), new Zi2(applicationContextProvider, 1), 2);
    }

    public final InterfaceC1284TJ iapTransactionDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(dispatcher, "dispatcher");
        return provideByteStringDataStore(applicationContextProvider, dispatcher, ServiceProvider.DATA_STORE_IAP_TRANSACTION);
    }

    public final ByteStringDataSource idfiDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final InterfaceC1218SG ilrdCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_ILRD_SCOPE)).plus(errorHandler));
    }

    public final InterfaceC1218SG initCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_INIT_SCOPE)).plus(errorHandler));
    }

    public final AbstractC0685KG ioDispatcher() {
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return ExecutorC0554IO.f6345b;
    }

    public final InterfaceC1218SG lifecycleCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_LIFECYCLE_SCOPE)).plus(errorHandler));
    }

    public final InterfaceC1218SG loadCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_LOAD_SCOPE)).plus(errorHandler));
    }

    public final AbstractC0685KG mainDispatcher() {
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return AbstractC11925lV0.f51611a;
    }

    public final JsonStorage memoryJsonStorage(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        return provideJsonStorage(StorageManager.StorageType.MEMORY, applicationContextProvider);
    }

    public final InterfaceC1284TJ nativeConfigurationDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(dispatcher, "dispatcher");
        return provideByteStringDataStore(applicationContextProvider, dispatcher, ServiceProvider.DATA_STORE_NATIVE_CONFIG);
    }

    public final InterfaceC1218SG offerwallSignalsCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_OFFERWALL_SCOPE)).plus(errorHandler));
    }

    public final InterfaceC1218SG omidCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_OMID_SCOPE)).plus(errorHandler));
    }

    public final InterfaceC1284TJ privacyDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(dispatcher, "dispatcher");
        return provideByteStringDataStore(applicationContextProvider, dispatcher, ServiceProvider.DATA_STORE_PRIVACY);
    }

    public final InterfaceC1284TJ privacyFsmDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(dispatcher, "dispatcher");
        return provideByteStringDataStore(applicationContextProvider, dispatcher, ServiceProvider.DATA_STORE_PRIVACY_FSM);
    }

    public final JsonStorage privateJsonStorage(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        return provideJsonStorage(StorageManager.StorageType.PRIVATE, applicationContextProvider);
    }

    public final ZA0 publicApiJob(DiagnosticEventRepository diagnosticEventRepository) {
        AbstractC10379bz0.m10865q(diagnosticEventRepository, "diagnosticEventRepository");
        C10089aB0 m34962c = AbstractC13426uh0.m34962c();
        m34962c.mo8849A(new C11441iX1(diagnosticEventRepository, 11));
        return m34962c;
    }

    public final JsonStorage publicJsonStorage(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        return provideJsonStorage(StorageManager.StorageType.PUBLIC, applicationContextProvider);
    }

    public final ISDKDispatchers sdkDispatchers() {
        return new SDKDispatchers();
    }

    public final InterfaceC1218SG showCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_SHOW_SCOPE)).plus(errorHandler));
    }

    public final InterfaceC1218SG transactionCoroutineScope(ISDKDispatchers dispatchers, InterfaceC0823MG errorHandler, ZA0 parentJob) {
        AbstractC10379bz0.m10865q(dispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(errorHandler, "errorHandler");
        AbstractC10379bz0.m10865q(parentJob, "parentJob");
        return AbstractC1676ZI.m8923b(parentJob.plus(dispatchers.getDefault()).plus(new C0952OG(ServiceProvider.NAMED_TRANSACTION_SCOPE)).plus(errorHandler));
    }

    public final InterfaceC1284TJ webViewConfigurationDataStore(ApplicationContextProvider applicationContextProvider, AbstractC0685KG dispatcher) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(dispatcher, "dispatcher");
        return W81.m7856k(new WebViewConfigurationStoreSerializer(), null, null, AbstractC1676ZI.m8923b(dispatcher.plus(AbstractC1609YI.m8520b())), new Zi2(applicationContextProvider, 0), 4);
    }

    public final ByteStringDataSource iapTransactionDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource nativeConfigurationDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource privacyDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource privacyFsmDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource glInfoDataStore(InterfaceC1284TJ dataStore) {
        AbstractC10379bz0.m10865q(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }
}

package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.unity3d.ads.core.data.model.UniversalRequestStoreSerializer;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.InterfaceC1284TJ;
import p000.KN1;
import p000.T41;
import p000.T72;
import p000.W81;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\u0002¢\u0006\u0004\b\f\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;", "", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "applicationContextProvider", "LKG;", "dispatcher", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;LKG;)V", "LTJ;", "Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore;", "createDataStore", "()LTJ;", "invoke", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "getApplicationContextProvider", "()Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "LKG;", "getDispatcher", "()LKG;", "cachedDataStore", "LTJ;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class UniversalRequestDataStoreProvider {
    private final ApplicationContextProvider applicationContextProvider;
    private InterfaceC1284TJ cachedDataStore;
    private final AbstractC0685KG dispatcher;

    public UniversalRequestDataStoreProvider(ApplicationContextProvider applicationContextProvider, AbstractC0685KG abstractC0685KG) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        AbstractC10379bz0.m10865q(abstractC0685KG, "dispatcher");
        this.applicationContextProvider = applicationContextProvider;
        this.dispatcher = abstractC0685KG;
    }

    private final InterfaceC1284TJ createDataStore() {
        return W81.m7856k(new UniversalRequestStoreSerializer(), new T41(new T72(10), 26), null, AbstractC1676ZI.m8923b(this.dispatcher.plus(AbstractC1609YI.m8520b())), new KN1(this, 13), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestStoreOuterClass.UniversalRequestStore createDataStore$lambda$2(CorruptionException corruptionException) {
        AbstractC10379bz0.m10865q(corruptionException, "it");
        return new UniversalRequestStoreSerializer().getDefaultValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File createDataStore$lambda$3(UniversalRequestDataStoreProvider universalRequestDataStoreProvider) {
        File unityAdsDataStoreFile;
        Context applicationContext = universalRequestDataStoreProvider.applicationContextProvider.getApplicationContext();
        if (applicationContext == null || (unityAdsDataStoreFile = ContextExtensionsKt.unityAdsDataStoreFile(applicationContext, ServiceProvider.DATA_STORE_UNIVERSAL_REQUEST)) == null) {
            throw new IllegalStateException("UniversalRequestDataStore: ApplicationContext not initialized");
        }
        return unityAdsDataStoreFile;
    }

    public final ApplicationContextProvider getApplicationContextProvider() {
        return this.applicationContextProvider;
    }

    public final AbstractC0685KG getDispatcher() {
        return this.dispatcher;
    }

    public final InterfaceC1284TJ invoke() {
        synchronized (this) {
            InterfaceC1284TJ interfaceC1284TJ = this.cachedDataStore;
            if (interfaceC1284TJ != null) {
                return interfaceC1284TJ;
            }
            InterfaceC1284TJ createDataStore = createDataStore();
            this.cachedDataStore = createDataStore;
            return createDataStore;
        }
    }
}

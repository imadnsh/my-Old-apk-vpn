package com.unity3d.services.store.gpbl.bridges.billingclient;

import android.content.Context;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.unity3d.services.store.gpbl.bridges.billingclient.p021v8.BillingClientBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.p021v8.QueryProductDetailsResultsBridge;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m32050d2 = {"Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapterFactory;", "", "logger", "Lcom/unity3d/ads/core/log/Logger;", "billingLibraryVersionReader", "Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;", "<init>", "(Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingLibraryVersionReader;)V", "createBillingClientAdapter", "Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapter;", "applicationContextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class BillingClientAdapterFactory {
    private final BillingLibraryVersionReader billingLibraryVersionReader;
    private final Logger logger;

    public BillingClientAdapterFactory(Logger logger, BillingLibraryVersionReader billingLibraryVersionReader) {
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(billingLibraryVersionReader, "billingLibraryVersionReader");
        this.logger = logger;
        this.billingLibraryVersionReader = billingLibraryVersionReader;
    }

    public final BillingClientAdapter createBillingClientAdapter(ApplicationContextProvider applicationContextProvider) {
        Object m34972o;
        AbstractC10379bz0.m10865q(applicationContextProvider, "applicationContextProvider");
        Context applicationContext = applicationContextProvider.getApplicationContext();
        if (applicationContext == null) {
            Logger.DefaultImpls.error$default(this.logger, "BillingClientAdapterFactory: ApplicationContext not initialized", null, 2, null);
            return null;
        }
        try {
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (!new QueryProductDetailsResultsBridge(new Object()).exists()) {
            return null;
        }
        m34972o = new com.unity3d.services.store.gpbl.bridges.billingclient.p021v8.BillingClientAdapter(BillingClientBridge.INSTANCE.newBuilder(applicationContext), this.billingLibraryVersionReader.read());
        return (BillingClientAdapter) (m34972o instanceof C11411iI1 ? null : m34972o);
    }

    public /* synthetic */ BillingClientAdapterFactory(Logger logger, BillingLibraryVersionReader billingLibraryVersionReader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(logger, (i & 2) != 0 ? new BillingLibraryVersionReader(null, 1, null) : billingLibraryVersionReader);
    }
}

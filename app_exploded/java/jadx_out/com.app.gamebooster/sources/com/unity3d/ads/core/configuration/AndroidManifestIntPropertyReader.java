package com.unity3d.ads.core.configuration;

import android.content.Context;
import android.os.Bundle;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.unity3d.services.core.properties.ApplicationContextProviderKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C1401V9;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0002\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/core/configuration/AndroidManifestIntPropertyReader;", "", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "properties", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/Lazy;", "", "getPropertyByName", "propertyName", "(Ljava/lang/String;)Ljava/lang/Integer;", "readProperty", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AndroidManifestIntPropertyReader {
    private final ApplicationContextProvider contextProvider;
    private final ConcurrentHashMap<String, Lazy> properties;

    public AndroidManifestIntPropertyReader(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
        this.properties = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer readProperty(String propertyName) {
        Bundle bundle;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext != null && (bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData) != null) {
            if (!bundle.containsKey(propertyName)) {
                bundle = null;
            }
            if (bundle != null) {
                return Integer.valueOf(bundle.getInt(propertyName));
            }
        }
        return null;
    }

    public final Integer getPropertyByName(String propertyName) {
        Lazy putIfAbsent;
        AbstractC10379bz0.m10865q(propertyName, "propertyName");
        try {
            ConcurrentHashMap<String, Lazy> concurrentHashMap = this.properties;
            Lazy lazy = concurrentHashMap.get(propertyName);
            if (lazy == null && (putIfAbsent = concurrentHashMap.putIfAbsent(propertyName, (lazy = ApplicationContextProviderKt.lazyOnceContextSet(this.contextProvider, new C1401V9(0, this, propertyName))))) != null) {
                lazy = putIfAbsent;
            }
            return (Integer) lazy.getValue();
        } catch (Exception unused) {
            return null;
        }
    }
}

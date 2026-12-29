package com.unity3d.services.core.p020di;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3415H2;
import com.ironsource.C3713Xd;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u00020\t\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\f\u001a\u00020\t\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00042\u0006\u0010\r\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0013J\u001d\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0019R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\""}, m32050d2 = {"Lcom/unity3d/services/core/di/ServicesRegistry;", "Lcom/unity3d/services/core/di/IServicesRegistry;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "named", "Lkotlin/Function0;", C3415H2.f28555p, "Lcom/unity3d/services/core/di/ServiceKey;", C3713Xd.f30193d, "(Ljava/lang/String;Lte0;)Lcom/unity3d/services/core/di/ServiceKey;", "factory", "key", "Lkotlin/Lazy;", "LTi2;", "updateService", "(Lcom/unity3d/services/core/di/ServiceKey;Lkotlin/Lazy;)V", "get", "(Ljava/lang/String;)Ljava/lang/Object;", "LXD0;", "getService", "(Ljava/lang/String;LXD0;)Ljava/lang/Object;", "getOrNull", "resolveService", "(Lcom/unity3d/services/core/di/ServiceKey;)Ljava/lang/Object;", "resolveServiceOrNull", "Ljava/util/concurrent/ConcurrentHashMap;", "_services", "Ljava/util/concurrent/ConcurrentHashMap;", "", "getServices", "()Ljava/util/Map;", "services", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ServicesRegistry implements IServicesRegistry {
    private final ConcurrentHashMap<ServiceKey, Lazy> _services = new ConcurrentHashMap<>();

    public static ServiceKey factory$default(ServicesRegistry servicesRegistry, String str, InterfaceC13254te0 interfaceC13254te0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        AbstractC10379bz0.m10865q(str, "named");
        AbstractC10379bz0.m10865q(interfaceC13254te0, C3415H2.f28555p);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static Object get$default(ServicesRegistry servicesRegistry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        AbstractC10379bz0.m10865q(str, "named");
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static Object getOrNull$default(ServicesRegistry servicesRegistry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        AbstractC10379bz0.m10865q(str, "named");
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static ServiceKey single$default(ServicesRegistry servicesRegistry, String str, InterfaceC13254te0 interfaceC13254te0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        AbstractC10379bz0.m10865q(str, "named");
        AbstractC10379bz0.m10865q(interfaceC13254te0, C3415H2.f28555p);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final <T> ServiceKey factory(String named, InterfaceC13254te0 instance) {
        AbstractC10379bz0.m10865q(named, "named");
        AbstractC10379bz0.m10865q(instance, C3415H2.f28555p);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final <T> T get(String named) {
        AbstractC10379bz0.m10865q(named, "named");
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final <T> T getOrNull(String named) {
        AbstractC10379bz0.m10865q(named, "named");
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    @Override // com.unity3d.services.core.p020di.IServicesRegistry
    public <T> T getService(String named, XD0 instance) {
        AbstractC10379bz0.m10865q(named, "named");
        AbstractC10379bz0.m10865q(instance, C3415H2.f28555p);
        return (T) resolveService(new ServiceKey(named, instance));
    }

    @Override // com.unity3d.services.core.p020di.IServicesRegistry
    public Map<ServiceKey, Lazy> getServices() {
        return this._services;
    }

    @Override // com.unity3d.services.core.p020di.IServicesRegistry
    public <T> T resolveService(ServiceKey key) {
        AbstractC10379bz0.m10865q(key, "key");
        Lazy lazy = getServices().get(key);
        if (lazy != null) {
            return (T) lazy.getValue();
        }
        throw new IllegalStateException("No service instance found for " + key);
    }

    @Override // com.unity3d.services.core.p020di.IServicesRegistry
    public <T> T resolveServiceOrNull(ServiceKey key) {
        AbstractC10379bz0.m10865q(key, "key");
        Lazy lazy = getServices().get(key);
        if (lazy == null) {
            return null;
        }
        return (T) lazy.getValue();
    }

    public final <T> ServiceKey single(String named, InterfaceC13254te0 instance) {
        AbstractC10379bz0.m10865q(named, "named");
        AbstractC10379bz0.m10865q(instance, C3415H2.f28555p);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    @Override // com.unity3d.services.core.p020di.IServicesRegistry
    public <T> void updateService(ServiceKey key, Lazy instance) {
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(instance, C3415H2.f28555p);
        if (!getServices().containsKey(key)) {
            this._services.put(key, instance);
        } else {
            throw new IllegalStateException(("Cannot have multiple identical services: " + key).toString());
        }
    }
}

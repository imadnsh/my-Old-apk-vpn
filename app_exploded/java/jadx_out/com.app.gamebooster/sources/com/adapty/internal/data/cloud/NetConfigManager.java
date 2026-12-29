package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.NetConfig;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/NetConfigManager;", "", "Lcom/adapty/internal/data/cloud/HttpClient;", "httpClient", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/data/cloud/AuxRequestFactory;", "auxRequestFactory", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "netConfigLock", "<init>", "(Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/AuxRequestFactory;Ljava/util/concurrent/locks/ReentrantReadWriteLock;)V", "Lcom/adapty/internal/data/models/NetConfig;", "fetchNetConfig", "()Lcom/adapty/internal/data/models/NetConfig;", "getConfig", "", "getBaseUrl", "()Ljava/lang/String;", "fromBaseUrl", "LTi2;", "switch", "(Ljava/lang/String;)V", "Lcom/adapty/internal/data/cloud/HttpClient;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/data/cloud/AuxRequestFactory;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NetConfigManager {
    private final AuxRequestFactory auxRequestFactory;
    private final CacheRepository cacheRepository;
    private final HttpClient httpClient;
    private final ReentrantReadWriteLock netConfigLock;

    public NetConfigManager(HttpClient httpClient, CacheRepository cacheRepository, AuxRequestFactory auxRequestFactory, ReentrantReadWriteLock reentrantReadWriteLock) {
        AbstractC10379bz0.m10865q(httpClient, "httpClient");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(auxRequestFactory, "auxRequestFactory");
        AbstractC10379bz0.m10865q(reentrantReadWriteLock, "netConfigLock");
        this.httpClient = httpClient;
        this.cacheRepository = cacheRepository;
        this.auxRequestFactory = auxRequestFactory;
        this.netConfigLock = reentrantReadWriteLock;
    }

    private final NetConfig fetchNetConfig() {
        return (NetConfig) this.httpClient.newCall(this.auxRequestFactory.fetchNetConfigRequest(), NetConfig.class).getData();
    }

    public final String getBaseUrl() {
        String currentEndpointOrNull = getConfig().getCurrentEndpointOrNull();
        if (currentEndpointOrNull != null) {
            return currentEndpointOrNull;
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "Request can't be processed: no valid endpoint available", logger.getLogExecutor());
        }
        throw new AdaptyError(null, "Request can't be processed: no valid endpoint available", AdaptyErrorCode.BAD_REQUEST, 1, null);
    }

    public final NetConfig getConfig() {
        Object obj;
        Object obj2;
        ReentrantReadWriteLock.ReadLock readLock = this.netConfigLock.readLock();
        AbstractC10379bz0.m10864p(readLock, "netConfigLock.readLock()");
        try {
            readLock.lock();
            NetConfig netConfig = this.cacheRepository.getNetConfig();
            if (System.currentTimeMillis() < netConfig.getExpiresAt()) {
                return netConfig;
            }
            UtilsKt.unlockQuietly(readLock);
            ReentrantReadWriteLock.WriteLock writeLock = this.netConfigLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock, "netConfigLock.writeLock()");
            try {
                writeLock.lock();
                NetConfig netConfig2 = this.cacheRepository.getNetConfig();
                if (System.currentTimeMillis() < netConfig2.getExpiresAt()) {
                    return netConfig2;
                }
                try {
                    NetConfig fetchNetConfig = fetchNetConfig();
                    this.cacheRepository.setNetConfig(fetchNetConfig);
                    obj = fetchNetConfig;
                } catch (Throwable th) {
                    obj = AbstractC13426uh0.m34972o(th);
                }
                if (C11574jI1.m31478a(obj) == null) {
                    obj2 = obj;
                } else {
                    NetConfig netConfig3 = this.cacheRepository.getNetConfig();
                    netConfig3.extend();
                    obj2 = netConfig3;
                }
                return (NetConfig) obj2;
            } finally {
                UtilsKt.unlockQuietly(writeLock);
            }
        } finally {
            UtilsKt.unlockQuietly(readLock);
        }
    }

    /* renamed from: switch, reason: not valid java name */
    public final void m36444switch(String fromBaseUrl) {
        AbstractC10379bz0.m10865q(fromBaseUrl, "fromBaseUrl");
        ReentrantReadWriteLock.WriteLock writeLock = this.netConfigLock.writeLock();
        AbstractC10379bz0.m10864p(writeLock, "netConfigLock.writeLock()");
        try {
            writeLock.lock();
            NetConfig netConfig = this.cacheRepository.getNetConfig();
            if (!AbstractC10379bz0.m10859k(netConfig.getCurrentEndpointOrNull(), fromBaseUrl)) {
                netConfig = null;
            }
            if (netConfig != null) {
                netConfig.m36445switch();
            }
        } finally {
            UtilsKt.unlockQuietly(writeLock);
        }
    }
}

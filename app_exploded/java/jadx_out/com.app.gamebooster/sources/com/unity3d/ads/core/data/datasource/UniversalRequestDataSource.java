package com.unity3d.ads.core.data.datasource;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataSource;", "", "Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;", "universalRequestStoreProvider", "<init>", "(Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;)V", "Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore;", "get", "(LyF;)Ljava/lang/Object;", "", "key", "Lus;", "data", "LTi2;", "set", "(Ljava/lang/String;Lus;LyF;)Ljava/lang/Object;", "remove", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataStoreProvider;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UniversalRequestDataSource {
    private final UniversalRequestDataStoreProvider universalRequestStoreProvider;

    public UniversalRequestDataSource(UniversalRequestDataStoreProvider universalRequestDataStoreProvider) {
        AbstractC10379bz0.m10865q(universalRequestDataStoreProvider, "universalRequestStoreProvider");
        this.universalRequestStoreProvider = universalRequestDataStoreProvider;
    }

    public final Object get(InterfaceC8489yF interfaceC8489yF) {
        return C90.m1051C(new J90(this.universalRequestStoreProvider.invoke().getData(), new UniversalRequestDataSource$get$2(null)), interfaceC8489yF);
    }

    public final Object remove(String str, InterfaceC8489yF interfaceC8489yF) {
        Object mo142a = this.universalRequestStoreProvider.invoke().mo142a(new UniversalRequestDataSource$remove$2(str, null), interfaceC8489yF);
        return mo142a == EnumC1281TG.f14601a ? mo142a : Ti2.f14964a;
    }

    public final Object set(String str, AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        Object mo142a = this.universalRequestStoreProvider.invoke().mo142a(new UniversalRequestDataSource$set$2(str, abstractC8264us, null), interfaceC8489yF);
        return mo142a == EnumC1281TG.f14601a ? mo142a : Ti2.f14964a;
    }
}

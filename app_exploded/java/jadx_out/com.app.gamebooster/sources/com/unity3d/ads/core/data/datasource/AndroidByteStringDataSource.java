package com.unity3d.ads.core.data.datasource;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1284TJ;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidByteStringDataSource;", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "LTJ;", "Lcom/unity3d/ads/datastore/ByteStringStoreOuterClass$ByteStringStore;", "dataStore", "<init>", "(LTJ;)V", "get", "(LyF;)Ljava/lang/Object;", "Lus;", "data", "LTi2;", "set", "(Lus;LyF;)Ljava/lang/Object;", "LTJ;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidByteStringDataSource implements ByteStringDataSource {
    private final InterfaceC1284TJ dataStore;

    public AndroidByteStringDataSource(InterfaceC1284TJ interfaceC1284TJ) {
        AbstractC10379bz0.m10865q(interfaceC1284TJ, "dataStore");
        this.dataStore = interfaceC1284TJ;
    }

    @Override // com.unity3d.ads.core.data.datasource.ByteStringDataSource
    public Object get(InterfaceC8489yF interfaceC8489yF) {
        return C90.m1051C(new J90(this.dataStore.getData(), new AndroidByteStringDataSource$get$2(null)), interfaceC8489yF);
    }

    @Override // com.unity3d.ads.core.data.datasource.ByteStringDataSource
    public Object set(AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        Object mo142a = this.dataStore.mo142a(new AndroidByteStringDataSource$set$2(abstractC8264us, null), interfaceC8489yF);
        return mo142a == EnumC1281TG.f14601a ? mo142a : Ti2.f14964a;
    }
}

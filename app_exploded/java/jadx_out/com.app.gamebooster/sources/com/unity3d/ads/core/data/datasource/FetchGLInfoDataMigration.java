package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.domain.GetOpenGLRendererInfo;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.InterfaceC0087BJ;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/FetchGLInfoDataMigration;", "LBJ;", "Lcom/unity3d/ads/datastore/ByteStringStoreOuterClass$ByteStringStore;", "Lcom/unity3d/ads/core/domain/GetOpenGLRendererInfo;", "getOpenGLRendererInfo", "<init>", "(Lcom/unity3d/ads/core/domain/GetOpenGLRendererInfo;)V", "Lus;", "gatherOpenGLRendererInfo", "()Lus;", "LTi2;", "cleanUp", "(LyF;)Ljava/lang/Object;", "currentData", "", "shouldMigrate", "(Lcom/unity3d/ads/datastore/ByteStringStoreOuterClass$ByteStringStore;LyF;)Ljava/lang/Object;", "migrate", "Lcom/unity3d/ads/core/domain/GetOpenGLRendererInfo;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FetchGLInfoDataMigration implements InterfaceC0087BJ {
    private final GetOpenGLRendererInfo getOpenGLRendererInfo;

    public FetchGLInfoDataMigration(GetOpenGLRendererInfo getOpenGLRendererInfo) {
        AbstractC10379bz0.m10865q(getOpenGLRendererInfo, "getOpenGLRendererInfo");
        this.getOpenGLRendererInfo = getOpenGLRendererInfo;
    }

    private final AbstractC8264us gatherOpenGLRendererInfo() {
        return this.getOpenGLRendererInfo.invoke();
    }

    @Override // p000.InterfaceC0087BJ
    public Object cleanUp(InterfaceC8489yF interfaceC8489yF) {
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC0087BJ
    public Object migrate(ByteStringStoreOuterClass.ByteStringStore byteStringStore, InterfaceC8489yF interfaceC8489yF) {
        AbstractC8264us abstractC8264us;
        try {
            abstractC8264us = gatherOpenGLRendererInfo();
        } catch (Exception unused) {
            abstractC8264us = AbstractC8264us.f58684b;
            AbstractC10379bz0.m10862n(abstractC8264us);
        }
        AbstractC3086e build = ByteStringStoreOuterClass.ByteStringStore.newBuilder().setData(abstractC8264us).build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }

    @Override // p000.InterfaceC0087BJ
    public Object shouldMigrate(ByteStringStoreOuterClass.ByteStringStore byteStringStore, InterfaceC8489yF interfaceC8489yF) {
        return Boolean.valueOf(byteStringStore.getData().isEmpty());
    }
}

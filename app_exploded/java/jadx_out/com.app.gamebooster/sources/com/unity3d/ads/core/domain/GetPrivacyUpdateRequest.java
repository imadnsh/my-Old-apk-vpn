package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C11175gs1;
import p000.C11338hs1;
import p000.C11638jj2;
import p000.C11801kj2;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/GetPrivacyUpdateRequest;", "", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "getUniversalRequestForPayLoad", "<init>", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;)V", "", "privacyUpdateVersion", "Lus;", "privacyUpdateContent", "Lnj2;", "invoke", "(ILus;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class GetPrivacyUpdateRequest {
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;

    public GetPrivacyUpdateRequest(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad) {
        AbstractC10379bz0.m10865q(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
    }

    public final Object invoke(int i, AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        C11175gs1 m30133g = C11338hs1.m30133g();
        AbstractC10379bz0.m10864p(m30133g, "newBuilder(...)");
        m30133g.m29855c(i);
        AbstractC10379bz0.m10865q(abstractC8264us, "value");
        m30133g.m29854b(abstractC8264us);
        AbstractC3086e build = m30133g.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        C11638jj2 m32032u = C11801kj2.m32032u();
        AbstractC10379bz0.m10864p(m32032u, "newBuilder(...)");
        m32032u.m31757m((C11338hs1) build);
        AbstractC3086e build2 = m32032u.build();
        AbstractC10379bz0.m10864p(build2, "build(...)");
        return this.getUniversalRequestForPayLoad.invoke((C11801kj2) build2, interfaceC8489yF);
    }
}

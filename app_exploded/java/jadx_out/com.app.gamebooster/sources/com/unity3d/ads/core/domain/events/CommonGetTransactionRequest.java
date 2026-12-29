package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u000e\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096B¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/CommonGetTransactionRequest;", "Lcom/unity3d/ads/core/domain/events/GetTransactionRequest;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "<init>", "(Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;)V", "", "Lod2;", "transactionDataList", "", "googlePlayBillingLibraryVersion", "Lrd2;", "transactionOrigin", "Lqd2;", "invoke", "(Ljava/util/List;Ljava/lang/String;Lrd2;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CommonGetTransactionRequest implements GetTransactionRequest {
    private final DeviceInfoRepository deviceInfoRepository;

    public CommonGetTransactionRequest(DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        this.deviceInfoRepository = deviceInfoRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.domain.events.GetTransactionRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.util.List<p000.C12437od2> r6, java.lang.String r7, p000.EnumC12927rd2 r8, p000.InterfaceC8489yF r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.unity3d.ads.core.domain.events.CommonGetTransactionRequest$invoke$1
            if (r0 == 0) goto L13
            r0 = r9
            com.unity3d.ads.core.domain.events.CommonGetTransactionRequest$invoke$1 r0 = (com.unity3d.ads.core.domain.events.CommonGetTransactionRequest$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.events.CommonGetTransactionRequest$invoke$1 r0 = new com.unity3d.ads.core.domain.events.CommonGetTransactionRequest$invoke$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L4b
            if (r2 != r3) goto L43
            java.lang.Object r6 = r0.L$5
            ld2 r6 = (p000.C11946ld2) r6
            java.lang.Object r7 = r0.L$4
            ld2 r7 = (p000.C11946ld2) r7
            java.lang.Object r8 = r0.L$3
            ld2 r8 = (p000.C11946ld2) r8
            java.lang.Object r1 = r0.L$2
            rd2 r1 = (p000.EnumC12927rd2) r1
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            p000.AbstractC13426uh0.m34954S(r9)
            r4 = r9
            r9 = r8
            r8 = r1
            r1 = r4
            goto L79
        L43:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L4b:
            p000.AbstractC13426uh0.m34954S(r9)
            pd2 r9 = p000.C12764qd2.m33561l()
            java.lang.String r2 = "newBuilder(...)"
            p000.AbstractC10379bz0.m10864p(r9, r2)
            ld2 r2 = new ld2
            r2.<init>(r9)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r9 = r5.deviceInfoRepository
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r2
            r0.L$4 = r2
            r0.L$5 = r2
            r0.label = r3
            java.lang.Object r9 = r9.staticDeviceInfo(r0)
            if (r9 != r1) goto L73
            return r1
        L73:
            r0 = r6
            r1 = r9
            r6 = r2
            r9 = r6
            r2 = r7
            r7 = r9
        L79:
            A02 r1 = (p000.A02) r1
            r6.getClass()
            java.lang.String r3 = "value"
            p000.AbstractC10379bz0.m10865q(r1, r3)
            pd2 r6 = r6.f51676a
            r6.m33324h(r1)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r6 = r5.deviceInfoRepository
            BY r6 = r6.getDynamicDeviceInfo()
            r7.getClass()
            pd2 r7 = r7.f51676a
            p000.AbstractC10379bz0.m10865q(r6, r3)
            r7.m33321e(r6)
            r7.m33320d()
            p000.AbstractC10379bz0.m10865q(r2, r3)
            r7.m33322f(r2)
            p000.AbstractC10379bz0.m10865q(r8, r3)
            r7.m33323g(r8)
            java.util.List r6 = r7.m33319c()
            java.lang.String r8 = "getTransactionDataList(...)"
            p000.AbstractC10379bz0.m10864p(r6, r8)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r6 = "values"
            p000.AbstractC10379bz0.m10865q(r0, r6)
            r7.m33318b(r0)
            pd2 r6 = r9.f51676a
            com.google.protobuf.e r6 = r6.build()
            java.lang.String r7 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r6, r7)
            qd2 r6 = (p000.C12764qd2) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.CommonGetTransactionRequest.invoke(java.util.List, java.lang.String, rd2, yF):java.lang.Object");
    }
}

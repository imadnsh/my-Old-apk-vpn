package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C9992Yv0;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CommonSharedInitializationRequestPayload;", "Lcom/unity3d/ads/core/domain/SharedInitializationRequestPayload;", "Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;", "getInitializationRequestPayload", "<init>", "(Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;)V", "LYv0;", "build", "(LyF;)Ljava/lang/Object;", "latest", "()LYv0;", "Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;", "Ljava/util/concurrent/atomic/AtomicReference;", "latestPayload", "Ljava/util/concurrent/atomic/AtomicReference;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CommonSharedInitializationRequestPayload implements SharedInitializationRequestPayload {
    private final GetInitializationRequestPayload getInitializationRequestPayload;
    private final AtomicReference<C9992Yv0> latestPayload;

    public CommonSharedInitializationRequestPayload(GetInitializationRequestPayload getInitializationRequestPayload) {
        AbstractC10379bz0.m10865q(getInitializationRequestPayload, "getInitializationRequestPayload");
        this.getInitializationRequestPayload = getInitializationRequestPayload;
        this.latestPayload = new AtomicReference<>(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.domain.SharedInitializationRequestPayload
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object build(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.unity3d.ads.core.domain.CommonSharedInitializationRequestPayload$build$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.ads.core.domain.CommonSharedInitializationRequestPayload$build$1 r0 = (com.unity3d.ads.core.domain.CommonSharedInitializationRequestPayload$build$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.CommonSharedInitializationRequestPayload$build$1 r0 = new com.unity3d.ads.core.domain.CommonSharedInitializationRequestPayload$build$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.unity3d.ads.core.domain.GetInitializationRequestPayload r5 = r4.getInitializationRequestPayload
            r0.label = r3
            java.lang.Object r5 = r5.invoke(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            r0 = r5
            Yv0 r0 = (p000.C9992Yv0) r0
            java.util.concurrent.atomic.AtomicReference<Yv0> r1 = r4.latestPayload
            r1.set(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CommonSharedInitializationRequestPayload.build(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.domain.SharedInitializationRequestPayload
    public C9992Yv0 latest() {
        return this.latestPayload.get();
    }
}

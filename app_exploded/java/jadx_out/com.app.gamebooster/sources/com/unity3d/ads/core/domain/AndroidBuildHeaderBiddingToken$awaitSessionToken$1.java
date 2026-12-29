package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken", m28806f = "AndroidBuildHeaderBiddingToken.kt", m28807l = {155}, m28808m = "awaitSessionToken")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidBuildHeaderBiddingToken$awaitSessionToken$1 extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidBuildHeaderBiddingToken this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBuildHeaderBiddingToken$awaitSessionToken$1(AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = androidBuildHeaderBiddingToken;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object awaitSessionToken;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        awaitSessionToken = this.this$0.awaitSessionToken(null, 0, this);
        return awaitSessionToken;
    }
}

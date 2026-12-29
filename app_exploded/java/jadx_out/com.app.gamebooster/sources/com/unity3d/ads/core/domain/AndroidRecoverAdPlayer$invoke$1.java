package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer", m28806f = "AndroidRecoverAdPlayer.kt", m28807l = {168, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_CACHE_HIT_VALUE, Sdk.SDKMetric.SDKMetricType.AD_UNPLAYED_AT_CLEANUP_VALUE, 107, 109, 112}, m28808m = "invoke")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidRecoverAdPlayer$invoke$1 extends AbstractC0017AF {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidRecoverAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRecoverAdPlayer$invoke$1(AndroidRecoverAdPlayer androidRecoverAdPlayer, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = androidRecoverAdPlayer;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke(null, this);
    }
}

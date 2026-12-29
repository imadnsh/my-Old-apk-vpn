package com.unity3d.ads.adplayer.probe;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe", m28806f = "AndroidWebViewProbe.kt", m28807l = {108, 110, 120}, m28808m = "runProbe")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidWebViewProbe$runProbe$1 extends AbstractC0017AF {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidWebViewProbe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebViewProbe$runProbe$1(AndroidWebViewProbe androidWebViewProbe, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = androidWebViewProbe;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object runProbe;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        runProbe = this.this$0.runProbe(this);
        return runProbe;
    }
}

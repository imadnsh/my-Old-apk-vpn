package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.DeferredAdPlayer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DeferredAdPlayer$awaitAdPlayer$settled$1", m28806f = "DeferredAdPlayer.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m32050d2 = {"<anonymous>", "", "it", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;"}, m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DeferredAdPlayer$awaitAdPlayer$settled$1 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public DeferredAdPlayer$awaitAdPlayer$settled$1(InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        DeferredAdPlayer$awaitAdPlayer$settled$1 deferredAdPlayer$awaitAdPlayer$settled$1 = new DeferredAdPlayer$awaitAdPlayer$settled$1(interfaceC8489yF);
        deferredAdPlayer$awaitAdPlayer$settled$1.L$0 = obj;
        return deferredAdPlayer$awaitAdPlayer$settled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(DeferredAdPlayer.Stage stage, InterfaceC8489yF interfaceC8489yF) {
        return ((DeferredAdPlayer$awaitAdPlayer$settled$1) create(stage, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        DeferredAdPlayer.Stage stage = (DeferredAdPlayer.Stage) this.L$0;
        return Boolean.valueOf(((stage instanceof DeferredAdPlayer.Stage.Selected) || (stage instanceof DeferredAdPlayer.Stage.Loading)) ? false : true);
    }
}

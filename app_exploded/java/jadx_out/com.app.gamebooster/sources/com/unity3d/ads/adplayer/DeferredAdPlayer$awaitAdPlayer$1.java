package com.unity3d.ads.adplayer;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DeferredAdPlayer", m28806f = "DeferredAdPlayer.kt", m28807l = {107}, m28808m = "awaitAdPlayer")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DeferredAdPlayer$awaitAdPlayer$1 extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeferredAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeferredAdPlayer$awaitAdPlayer$1(DeferredAdPlayer deferredAdPlayer, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = deferredAdPlayer;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object awaitAdPlayer;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        awaitAdPlayer = this.this$0.awaitAdPlayer(this);
        return awaitAdPlayer;
    }
}

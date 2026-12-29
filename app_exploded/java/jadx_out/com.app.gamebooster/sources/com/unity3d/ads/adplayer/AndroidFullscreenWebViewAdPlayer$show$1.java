package com.unity3d.ads.adplayer;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C1079QA;
import p000.EnumC1281TG;
import p000.InterfaceC1012PA;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$1", m28806f = "AndroidFullscreenWebViewAdPlayer.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidFullscreenWebViewAdPlayer$show$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC1012PA $listenerStarted;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidFullscreenWebViewAdPlayer$show$1(InterfaceC1012PA interfaceC1012PA, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$listenerStarted = interfaceC1012PA;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidFullscreenWebViewAdPlayer$show$1(this.$listenerStarted, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidFullscreenWebViewAdPlayer$show$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        C1079QA c1079qa = (C1079QA) this.$listenerStarted;
        Ti2 ti2 = Ti2.f14964a;
        c1079qa.m32623T(ti2);
        return ti2;
    }
}

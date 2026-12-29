package com.unity3d.ads.adplayer;

import android.os.SystemClock;
import com.unity3d.ads.adplayer.DisplayMessage;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$2", m28806f = "DisplayRecoverer.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DisplayMessage$VisibilityChanged;", "message", "LTi2;", "<anonymous>", "(Lcom/unity3d/ads/adplayer/DisplayMessage$VisibilityChanged;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DisplayRecoverer$start$2 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$start$2(DisplayRecoverer displayRecoverer, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = displayRecoverer;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        DisplayRecoverer$start$2 displayRecoverer$start$2 = new DisplayRecoverer$start$2(this.this$0, interfaceC8489yF);
        displayRecoverer$start$2.L$0 = obj;
        return displayRecoverer$start$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(DisplayMessage.VisibilityChanged visibilityChanged, InterfaceC8489yF interfaceC8489yF) {
        return ((DisplayRecoverer$start$2) create(visibilityChanged, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AtomicLong atomicLong;
        AtomicLong atomicLong2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        if (((DisplayMessage.VisibilityChanged) this.L$0).getIsVisible()) {
            atomicLong2 = this.this$0.displayHiddenAtMs;
            atomicLong2.set(0L);
        } else {
            atomicLong = this.this$0.displayHiddenAtMs;
            atomicLong.compareAndSet(0L, SystemClock.elapsedRealtime());
        }
        return Ti2.f14964a;
    }
}

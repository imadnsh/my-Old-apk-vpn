package com.unity3d.ads.core.extensions;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C13786ws1;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC14273zs1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$upstream$1", m28806f = "FlowExtensions.kt", m28807l = {10}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FlowExtensionsKt$timeoutAfter$1$upstream$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC14273zs1 $$this$channelFlow;
    final /* synthetic */ InterfaceC13999y90 $this_timeoutAfter;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtensionsKt$timeoutAfter$1$upstream$1(InterfaceC13999y90 interfaceC13999y90, InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$this_timeoutAfter = interfaceC13999y90;
        this.$$this$channelFlow = interfaceC14273zs1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new FlowExtensionsKt$timeoutAfter$1$upstream$1(this.$this_timeoutAfter, this.$$this$channelFlow, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((FlowExtensionsKt$timeoutAfter$1$upstream$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC13999y90 interfaceC13999y90 = this.$this_timeoutAfter;
            final InterfaceC14273zs1 interfaceC14273zs1 = this.$$this$channelFlow;
            A90 a90 = new A90() { // from class: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$upstream$1.1
                @Override // p000.A90
                public final Object emit(T t, InterfaceC8489yF interfaceC8489yF) {
                    Object mo30058b = ((C13786ws1) InterfaceC14273zs1.this).f59996d.mo30058b(interfaceC8489yF, t);
                    return mo30058b == EnumC1281TG.f14601a ? mo30058b : Ti2.f14964a;
                }
            };
            this.label = 1;
            if (interfaceC13999y90.collect(a90, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        ((C13786ws1) this.$$this$channelFlow).m35514j0(null);
        return Ti2.f14964a;
    }
}

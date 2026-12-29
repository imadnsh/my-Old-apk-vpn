package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11512iw0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$5", m28806f = "AndroidHandleGatewayInitializationResponse.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidHandleGatewayInitializationResponse$invoke$5 extends P32 implements Function2 {
    final /* synthetic */ C11512iw0 $initResponse;
    int label;
    final /* synthetic */ AndroidHandleGatewayInitializationResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHandleGatewayInitializationResponse$invoke$5(AndroidHandleGatewayInitializationResponse androidHandleGatewayInitializationResponse, C11512iw0 c11512iw0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidHandleGatewayInitializationResponse;
        this.$initResponse = c11512iw0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidHandleGatewayInitializationResponse$invoke$5(this.this$0, this.$initResponse, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidHandleGatewayInitializationResponse$invoke$5) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CoherenceLibraryManager coherenceLibraryManager;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        coherenceLibraryManager = this.this$0.coherenceLibraryManager;
        byte[] m35001r = this.$initResponse.m31350h().m29726s().m35001r();
        AbstractC10379bz0.m10864p(m35001r, "toByteArray(...)");
        coherenceLibraryManager.initialize(m35001r);
        return Ti2.f14964a;
    }
}

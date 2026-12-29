package com.adapty.internal.domain;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.FlowInteractor$getViewConfiguration$viewConfigurationId$1", m28806f = "FlowInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "", "", "", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowInteractor$getViewConfiguration$viewConfigurationId$1 extends P32 implements Function2 {
    int label;

    public FlowInteractor$getViewConfiguration$viewConfigurationId$1(InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new FlowInteractor$getViewConfiguration$viewConfigurationId$1(interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((FlowInteractor$getViewConfiguration$viewConfigurationId$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        throw new AdaptyError(null, "View configuration has not been found for the requested flow", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
    }
}

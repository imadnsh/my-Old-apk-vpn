package com.adapty.internal.domain;

import com.adapty.internal.data.models.InstallData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$handleNewSession$2", m28806f = "UserAcquisitionInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/InstallData;", "installData", "Ly90;", "LTi2;", "<anonymous>", "(Lcom/adapty/internal/data/models/InstallData;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor$handleNewSession$2 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserAcquisitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAcquisitionInteractor$handleNewSession$2(UserAcquisitionInteractor userAcquisitionInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = userAcquisitionInteractor;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        UserAcquisitionInteractor$handleNewSession$2 userAcquisitionInteractor$handleNewSession$2 = new UserAcquisitionInteractor$handleNewSession$2(this.this$0, interfaceC8489yF);
        userAcquisitionInteractor$handleNewSession$2.L$0 = obj;
        return userAcquisitionInteractor$handleNewSession$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InstallData installData, InterfaceC8489yF interfaceC8489yF) {
        return ((UserAcquisitionInteractor$handleNewSession$2) create(installData, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC13999y90 registerInstall;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        registerInstall = this.this$0.registerInstall((InstallData) this.L$0);
        return registerInstall;
    }
}

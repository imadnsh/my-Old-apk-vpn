package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.utils.UtilsKt;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$5", m28806f = "UserAcquisitionInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "error", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor$registerInstall$5 extends P32 implements InterfaceC9040He0 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserAcquisitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAcquisitionInteractor$registerInstall$5(UserAcquisitionInteractor userAcquisitionInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.this$0 = userAcquisitionInteractor;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        UserAcquisitionInteractor$registerInstall$5 userAcquisitionInteractor$registerInstall$5 = new UserAcquisitionInteractor$registerInstall$5(this.this$0, interfaceC8489yF);
        userAcquisitionInteractor$registerInstall$5.L$0 = th;
        return userAcquisitionInteractor$registerInstall$5.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        InterfaceC10122aQ1 interfaceC10122aQ1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Throwable th = (Throwable) this.L$0;
        cacheRepository = this.this$0.cacheRepository;
        cacheRepository.saveInstallRegistrationResponseError(UtilsKt.asAdaptyError(th));
        interfaceC10122aQ1 = this.this$0.registerInstallSemaphore;
        UtilsKt.releaseQuietly(interfaceC10122aQ1);
        return Ti2.f14964a;
    }
}

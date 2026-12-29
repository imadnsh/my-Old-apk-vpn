package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.Response;
import com.adapty.internal.data.models.ProfileDto;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C13081sa2;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$getProfile$baseProfileFlow$3", m28806f = "ProfileInteractor.kt", m28807l = {42}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/ProfileDto;", "", "error", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProfileInteractor$getProfile$baseProfileFlow$3 extends P32 implements InterfaceC9040He0 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ProfileInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileInteractor$getProfile$baseProfileFlow$3(ProfileInteractor profileInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.this$0 = profileInteractor;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        ProfileInteractor$getProfile$baseProfileFlow$3 profileInteractor$getProfile$baseProfileFlow$3 = new ProfileInteractor$getProfile$baseProfileFlow$3(this.this$0, interfaceC8489yF);
        profileInteractor$getProfile$baseProfileFlow$3.L$0 = a90;
        profileInteractor$getProfile$baseProfileFlow$3.L$1 = th;
        return profileInteractor$getProfile$baseProfileFlow$3.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        int responseCode;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        A90 a90 = (A90) this.L$0;
        Throwable th = (Throwable) this.L$1;
        if (th instanceof Response.Error) {
            Response.Error error = (Response.Error) th;
            if (error.getBackendError() != null && 400 <= (responseCode = error.getBackendError().getResponseCode()) && responseCode < 407) {
                throw th;
            }
        }
        cacheRepository = this.this$0.cacheRepository;
        ProfileDto profile = cacheRepository.getProfile();
        if (profile == null) {
            throw th;
        }
        this.L$0 = null;
        this.label = 1;
        if (a90 instanceof C13081sa2) {
            throw ((C13081sa2) a90).f57071a;
        }
        Object emit = a90.emit(profile, this);
        if (emit != enumC1281TG) {
            emit = ti2;
        }
        if (emit != enumC1281TG) {
            emit = ti2;
        }
        return emit == enumC1281TG ? enumC1281TG : ti2;
    }
}

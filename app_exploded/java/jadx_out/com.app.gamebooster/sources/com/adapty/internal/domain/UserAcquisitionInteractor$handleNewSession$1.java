package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.InstallData;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$handleNewSession$1", m28806f = "UserAcquisitionInteractor.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE, 62}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/InstallData;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor$handleNewSession$1 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserAcquisitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAcquisitionInteractor$handleNewSession$1(UserAcquisitionInteractor userAcquisitionInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = userAcquisitionInteractor;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        UserAcquisitionInteractor$handleNewSession$1 userAcquisitionInteractor$handleNewSession$1 = new UserAcquisitionInteractor$handleNewSession$1(this.this$0, interfaceC8489yF);
        userAcquisitionInteractor$handleNewSession$1.L$0 = obj;
        return userAcquisitionInteractor$handleNewSession$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((UserAcquisitionInteractor$handleNewSession$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        CacheRepository cacheRepository2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i == 1) {
                AbstractC13426uh0.m34954S(obj);
                return ti2;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        A90 a90 = (A90) this.L$0;
        cacheRepository = this.this$0.cacheRepository;
        InstallData installData = cacheRepository.getInstallData();
        if (installData == null) {
            this.label = 1;
            if (a90.emit(null, this) != enumC1281TG) {
                return ti2;
            }
        } else {
            cacheRepository2 = this.this$0.cacheRepository;
            cacheRepository2.incrementSessionCount();
            this.label = 2;
            if (a90.emit(installData, this) != enumC1281TG) {
                return ti2;
            }
        }
        return enumC1281TG;
    }
}

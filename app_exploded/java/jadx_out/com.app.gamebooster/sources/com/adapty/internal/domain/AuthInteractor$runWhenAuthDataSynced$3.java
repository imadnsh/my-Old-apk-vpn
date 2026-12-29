package com.adapty.internal.domain;

import com.adapty.internal.domain.models.ProfileRequestResult;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.AuthInteractor$runWhenAuthDataSynced$3", m28806f = "AuthInteractor.kt", m28807l = {142}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m32050d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "result", "Lcom/adapty/internal/domain/models/ProfileRequestResult;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AuthInteractor$runWhenAuthDataSynced$3 extends P32 implements Function2 {
    final /* synthetic */ Function1 $call;
    final /* synthetic */ InterfaceC13254te0 $switchIfProfileCreationFailed;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthInteractor$runWhenAuthDataSynced$3(InterfaceC13254te0 interfaceC13254te0, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$switchIfProfileCreationFailed = interfaceC13254te0;
        this.$call = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AuthInteractor$runWhenAuthDataSynced$3 authInteractor$runWhenAuthDataSynced$3 = new AuthInteractor$runWhenAuthDataSynced$3(this.$switchIfProfileCreationFailed, this.$call, interfaceC8489yF);
        authInteractor$runWhenAuthDataSynced$3.L$0 = obj;
        return authInteractor$runWhenAuthDataSynced$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProfileRequestResult profileRequestResult, InterfaceC8489yF interfaceC8489yF) {
        return ((AuthInteractor$runWhenAuthDataSynced$3) create(profileRequestResult, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        ProfileRequestResult profileRequestResult = (ProfileRequestResult) this.L$0;
        if (!(profileRequestResult instanceof ProfileRequestResult.ProfileNotCreated)) {
            Function1 function1 = this.$call;
            this.label = 1;
            Object invoke2 = function1.invoke(this);
            return invoke2 == enumC1281TG ? enumC1281TG : invoke2;
        }
        InterfaceC13254te0 interfaceC13254te0 = this.$switchIfProfileCreationFailed;
        if (interfaceC13254te0 == null || (invoke = interfaceC13254te0.invoke()) == null) {
            throw ((ProfileRequestResult.ProfileNotCreated) profileRequestResult).getError();
        }
        return invoke;
    }
}

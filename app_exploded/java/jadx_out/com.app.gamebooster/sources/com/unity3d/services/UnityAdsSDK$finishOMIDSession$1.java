package com.unity3d.services;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.p018om.OmFinishSession;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.services.UnityAdsSDK$finishOMIDSession$1", m28806f = "UnityAdsSDK.kt", m28807l = {264}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UnityAdsSDK$finishOMIDSession$1 extends P32 implements Function2 {
    final /* synthetic */ Lazy $getAdObject$delegate;
    final /* synthetic */ Lazy $omFinishSession$delegate;
    final /* synthetic */ InterfaceC1218SG $omidScope;
    final /* synthetic */ String $opportunityId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$finishOMIDSession$1(String str, InterfaceC1218SG interfaceC1218SG, Lazy lazy, Lazy lazy2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$opportunityId = str;
        this.$omidScope = interfaceC1218SG;
        this.$getAdObject$delegate = lazy;
        this.$omFinishSession$delegate = lazy2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new UnityAdsSDK$finishOMIDSession$1(this.$opportunityId, this.$omidScope, this.$getAdObject$delegate, this.$omFinishSession$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((UnityAdsSDK$finishOMIDSession$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        GetAdObject finishOMIDSession$lambda$22;
        OmFinishSession finishOMIDSession$lambda$23;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            finishOMIDSession$lambda$22 = UnityAdsSDK.finishOMIDSession$lambda$22(this.$getAdObject$delegate);
            AdObject invoke = finishOMIDSession$lambda$22.invoke(this.$opportunityId);
            if (invoke != null) {
                finishOMIDSession$lambda$23 = UnityAdsSDK.finishOMIDSession$lambda$23(this.$omFinishSession$delegate);
                this.label = 1;
                if (finishOMIDSession$lambda$23.invoke(invoke, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        AbstractC1676ZI.m8932k(this.$omidScope, null);
        return Ti2.f14964a;
    }
}

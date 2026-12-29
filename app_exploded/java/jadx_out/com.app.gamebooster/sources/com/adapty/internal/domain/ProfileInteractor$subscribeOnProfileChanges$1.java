package com.adapty.internal.domain;

import com.adapty.internal.data.models.ProductPALMappings;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.internal.utils.ProfileMapper;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$1", m28806f = "ProfileInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/models/AdaptyProfile;", "profile", "Lcom/adapty/internal/data/models/ProfileDto;", "localPALData", "Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProfileInteractor$subscribeOnProfileChanges$1 extends P32 implements InterfaceC9040He0 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ProfileInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileInteractor$subscribeOnProfileChanges$1(ProfileInteractor profileInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.this$0 = profileInteractor;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(ProfileDto profileDto, ProductPALMappings.ItemExtended itemExtended, InterfaceC8489yF interfaceC8489yF) {
        ProfileInteractor$subscribeOnProfileChanges$1 profileInteractor$subscribeOnProfileChanges$1 = new ProfileInteractor$subscribeOnProfileChanges$1(this.this$0, interfaceC8489yF);
        profileInteractor$subscribeOnProfileChanges$1.L$0 = profileDto;
        profileInteractor$subscribeOnProfileChanges$1.L$1 = itemExtended;
        return profileInteractor$subscribeOnProfileChanges$1.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ProfileMapper profileMapper;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        ProfileDto profileDto = (ProfileDto) this.L$0;
        ProductPALMappings.ItemExtended itemExtended = (ProductPALMappings.ItemExtended) this.L$1;
        profileMapper = this.this$0.profileMapper;
        return profileMapper.map(profileDto, itemExtended);
    }
}

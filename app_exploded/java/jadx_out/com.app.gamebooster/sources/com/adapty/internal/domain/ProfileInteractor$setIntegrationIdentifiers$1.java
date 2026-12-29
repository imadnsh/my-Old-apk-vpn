package com.adapty.internal.domain;

import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyIntegrationIdentifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$setIntegrationIdentifiers$1", m28806f = "ProfileInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "<anonymous>", "()V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProfileInteractor$setIntegrationIdentifiers$1 extends P32 implements Function1 {
    final /* synthetic */ List<AdaptyIntegrationIdentifier> $identifiers;
    int label;
    final /* synthetic */ ProfileInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileInteractor$setIntegrationIdentifiers$1(ProfileInteractor profileInteractor, List<AdaptyIntegrationIdentifier> list, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.this$0 = profileInteractor;
        this.$identifiers = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new ProfileInteractor$setIntegrationIdentifiers$1(this.this$0, this.$identifiers, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return ((ProfileInteractor$setIntegrationIdentifiers$1) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CloudRepository cloudRepository;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        cloudRepository = this.this$0.cloudRepository;
        cloudRepository.setIntegrationIdentifiers(UtilsKt.toKeyValueMap(this.$identifiers));
        return Ti2.f14964a;
    }
}

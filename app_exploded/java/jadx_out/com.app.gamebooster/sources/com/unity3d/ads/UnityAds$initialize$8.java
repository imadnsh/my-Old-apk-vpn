package com.unity3d.ads;

import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityServices;
import com.unity3d.services.core.properties.ClientProperties;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.UnityAds$initialize$8", m28806f = "UnityAds.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UnityAds$initialize$8 extends P32 implements Function2 {
    final /* synthetic */ InitializationConfiguration $configuration;
    final /* synthetic */ InitializationListener $listener;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAds$initialize$8(InitializationConfiguration initializationConfiguration, InitializationListener initializationListener, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$configuration = initializationConfiguration;
        this.$listener = initializationListener;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new UnityAds$initialize$8(this.$configuration, this.$listener, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((UnityAds$initialize$8) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        if (this.$configuration.getMediationInfo() != null) {
            MediationMetaData mediationMetaData = new MediationMetaData(ClientProperties.getApplicationContext());
            InitializationConfiguration initializationConfiguration = this.$configuration;
            mediationMetaData.setName(initializationConfiguration.getMediationInfo().getName());
            mediationMetaData.setVersion(initializationConfiguration.getMediationInfo().getVersion());
            mediationMetaData.set("adapter_version", initializationConfiguration.getMediationInfo().getAdapterVersion());
            mediationMetaData.commit();
        }
        UnityServices.initialize(ClientProperties.getApplicationContext(), this.$configuration.getGameId(), this.$configuration.getIsTestModeEnabled(), this.$configuration, this.$listener);
        return Ti2.f14964a;
    }
}

package com.google.firebase.remoteconfig;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC14273zs1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.LV1;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.google.firebase.remoteconfig.RemoteConfigKt$configUpdates$1", m28806f = "RemoteConfig.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lzs1;", "Lcom/google/firebase/remoteconfig/ConfigUpdate;", "LTi2;", "<anonymous>", "(Lzs1;)V"}, m32051k = 3, m32052mv = {2, 0, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RemoteConfigKt$configUpdates$1 extends P32 implements Function2 {
    final /* synthetic */ FirebaseRemoteConfig $this_configUpdates;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteConfigKt$configUpdates$1(FirebaseRemoteConfig firebaseRemoteConfig, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$this_configUpdates = firebaseRemoteConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invokeSuspend$lambda$0(ConfigUpdateListenerRegistration configUpdateListenerRegistration) {
        configUpdateListenerRegistration.remove();
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        RemoteConfigKt$configUpdates$1 remoteConfigKt$configUpdates$1 = new RemoteConfigKt$configUpdates$1(this.$this_configUpdates, interfaceC8489yF);
        remoteConfigKt$configUpdates$1.L$0 = obj;
        return remoteConfigKt$configUpdates$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        return ((RemoteConfigKt$configUpdates$1) create(interfaceC14273zs1, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC14273zs1 interfaceC14273zs1 = (InterfaceC14273zs1) this.L$0;
            FirebaseRemoteConfig firebaseRemoteConfig = this.$this_configUpdates;
            final ConfigUpdateListenerRegistration addOnConfigUpdateListener = firebaseRemoteConfig.addOnConfigUpdateListener(new RemoteConfigKt$configUpdates$1$registration$1(firebaseRemoteConfig, interfaceC14273zs1));
            AbstractC10379bz0.m10864p(addOnConfigUpdateListener, "addOnConfigUpdateListener(...)");
            InterfaceC13254te0 interfaceC13254te0 = new InterfaceC13254te0() { // from class: com.google.firebase.remoteconfig.a
                @Override // p000.InterfaceC13254te0
                public final Object invoke() {
                    Ti2 invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = RemoteConfigKt$configUpdates$1.invokeSuspend$lambda$0(ConfigUpdateListenerRegistration.this);
                    return invokeSuspend$lambda$0;
                }
            };
            this.label = 1;
            if (LV1.m4387j(interfaceC14273zs1, interfaceC13254te0, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}

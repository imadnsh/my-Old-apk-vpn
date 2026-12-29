package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAdsInitModuleListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC13426uh0;
import p000.C11512iw0;
import p000.C11537j41;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidDeliverModuleConfigs$invoke$1$1", m28806f = "AndroidDeliverModuleConfigs.kt", m28807l = {196}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidDeliverModuleConfigs$invoke$1$1 extends P32 implements Function2 {
    final /* synthetic */ Map<String, Object> $extraData;
    final /* synthetic */ C11512iw0 $initResponse;
    final /* synthetic */ UnityAdsInitModuleListener $listener;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AndroidDeliverModuleConfigs this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDeliverModuleConfigs$invoke$1$1(AndroidDeliverModuleConfigs androidDeliverModuleConfigs, UnityAdsInitModuleListener unityAdsInitModuleListener, C11512iw0 c11512iw0, Map<String, ? extends Object> map, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidDeliverModuleConfigs;
        this.$listener = unityAdsInitModuleListener;
        this.$initResponse = c11512iw0;
        this.$extraData = map;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidDeliverModuleConfigs$invoke$1$1(this.this$0, this.$listener, this.$initResponse, this.$extraData, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidDeliverModuleConfigs$invoke$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Mutex lockFor;
        AndroidDeliverModuleConfigs androidDeliverModuleConfigs;
        UnityAdsInitModuleListener unityAdsInitModuleListener;
        C11512iw0 c11512iw0;
        Map<String, Object> map;
        Mutex mutex;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            lockFor = this.this$0.lockFor(this.$listener);
            androidDeliverModuleConfigs = this.this$0;
            UnityAdsInitModuleListener unityAdsInitModuleListener2 = this.$listener;
            C11512iw0 c11512iw02 = this.$initResponse;
            Map<String, Object> map2 = this.$extraData;
            this.L$0 = lockFor;
            this.L$1 = androidDeliverModuleConfigs;
            this.L$2 = unityAdsInitModuleListener2;
            this.L$3 = c11512iw02;
            this.L$4 = map2;
            this.label = 1;
            C11537j41 c11537j41 = (C11537j41) lockFor;
            if (c11537j41.m31419e(this) == enumC1281TG) {
                return enumC1281TG;
            }
            unityAdsInitModuleListener = unityAdsInitModuleListener2;
            c11512iw0 = c11512iw02;
            map = map2;
            mutex = c11537j41;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) this.L$4;
            c11512iw0 = (C11512iw0) this.L$3;
            unityAdsInitModuleListener = (UnityAdsInitModuleListener) this.L$2;
            androidDeliverModuleConfigs = (AndroidDeliverModuleConfigs) this.L$1;
            mutex = (Mutex) this.L$0;
            AbstractC13426uh0.m34954S(obj);
        }
        try {
            androidDeliverModuleConfigs.deliver(unityAdsInitModuleListener, c11512iw0, map);
            ((C11537j41) mutex).m31421g(null);
            return Ti2.f14964a;
        } catch (Throwable th) {
            ((C11537j41) mutex).m31421g(null);
            throw th;
        }
    }
}

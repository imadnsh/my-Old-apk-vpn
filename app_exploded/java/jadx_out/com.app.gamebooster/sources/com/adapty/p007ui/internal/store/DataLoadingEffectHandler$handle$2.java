package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$2", m28806f = "DataLoadingEffectHandler.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_FALLBACK_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DataLoadingEffectHandler$handle$2 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ Effect $effect;
    int label;
    final /* synthetic */ DataLoadingEffectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataLoadingEffectHandler$handle$2(DataLoadingEffectHandler dataLoadingEffectHandler, Effect effect, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = dataLoadingEffectHandler;
        this.$effect = effect;
        this.$dispatch = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DataLoadingEffectHandler$handle$2(this.this$0, this.$effect, this.$dispatch, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DataLoadingEffectHandler$handle$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                DataLoadingEffectHandler dataLoadingEffectHandler = this.this$0;
                AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage = ((Effect.LoadRemoteImage) this.$effect).getRemoteImage();
                this.label = 1;
                obj = dataLoadingEffectHandler.loadImage(remoteImage, this);
                if (obj == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            this.$dispatch.invoke(new Message.AssetLoaded(((Effect.LoadRemoteImage) this.$effect).getAssetId(), (AdaptyUI.FlowConfiguration.Asset.Image) obj));
        } catch (Exception unused) {
        }
        return Ti2.f14964a;
    }
}

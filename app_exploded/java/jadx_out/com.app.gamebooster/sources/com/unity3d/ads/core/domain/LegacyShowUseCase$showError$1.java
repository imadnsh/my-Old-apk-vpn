package com.unity3d.ads.core.domain;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.EnumC1281TG;
import p000.EnumC7960qT;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9202Ke0;
import p000.InterfaceC9248La2;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1", m28806f = "LegacyShowUseCase.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\t\u0010\n"}, m32050d2 = {"", "diagnosticReason", "Lcom/unity3d/ads/UnityAds$UnityAdsShowError;", "reason", "message", "", BackendInternalErrorDeserializer.CODE, "debugMessage", "LTi2;", "<anonymous>", "(Ljava/lang/String;Lcom/unity3d/ads/UnityAds$UnityAdsShowError;Ljava/lang/String;ILjava/lang/String;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyShowUseCase$showError$1 extends P32 implements InterfaceC9202Ke0 {
    final /* synthetic */ Listeners $listeners;
    final /* synthetic */ String $opportunityId;
    final /* synthetic */ String $placement;
    final /* synthetic */ UnityAdsShowOptions $showOptions;
    final /* synthetic */ InterfaceC9248La2 $startTime;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    /* synthetic */ Object L$4;
    int label;
    final /* synthetic */ LegacyShowUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyShowUseCase$showError$1(LegacyShowUseCase legacyShowUseCase, String str, InterfaceC9248La2 interfaceC9248La2, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, String str2, InterfaceC8489yF interfaceC8489yF) {
        super(6, interfaceC8489yF);
        this.this$0 = legacyShowUseCase;
        this.$opportunityId = str;
        this.$startTime = interfaceC9248La2;
        this.$showOptions = unityAdsShowOptions;
        this.$listeners = listeners;
        this.$placement = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invokeSuspend$lambda$0(Listeners listeners, String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
        listeners.onError(str, unityAdsShowError, str2);
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Logger logger;
        String adInfoString;
        AdObject adObject;
        SendDiagnosticEvent sendDiagnosticEvent;
        Map tags;
        SafeCallbackInvoke safeCallbackInvoke;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        String str = (String) this.L$0;
        final UnityAds.UnityAdsShowError unityAdsShowError = (UnityAds.UnityAdsShowError) this.L$1;
        final String str2 = (String) this.L$2;
        Integer num = (Integer) this.L$3;
        String str3 = (String) this.L$4;
        logger = this.this$0.logger;
        StringBuilder sb = new StringBuilder("Failed to show ad ");
        adInfoString = this.this$0.getAdInfoString();
        sb.append(adInfoString);
        sb.append(", error: ");
        sb.append(str2);
        Logger.DefaultImpls.error$default(logger, sb.toString(), null, 2, null);
        adObject = this.this$0.adObject;
        if (adObject == null) {
            adObject = this.this$0.getTmpAdObject(this.$opportunityId);
        }
        AdObject adObject2 = adObject;
        sendDiagnosticEvent = this.this$0.sendDiagnosticEvent;
        Double d = new Double(TimeExtensionsKt.elapsedMillis(this.$startTime));
        tags = this.this$0.getTags(str, num, str3, this.$showOptions);
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME, d, tags, (Map) null, adObject2, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 232, (Object) null);
        safeCallbackInvoke = this.this$0.safeCallbackInvoke;
        final Listeners listeners = this.$listeners;
        final String str4 = this.$placement;
        safeCallbackInvoke.invoke(new InterfaceC13254te0() { // from class: com.unity3d.ads.core.domain.e
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Ti2 invokeSuspend$lambda$0;
                invokeSuspend$lambda$0 = LegacyShowUseCase$showError$1.invokeSuspend$lambda$0(Listeners.this, str4, unityAdsShowError, str2);
                return invokeSuspend$lambda$0;
            }
        });
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC9202Ke0
    public final Object invoke(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2, Integer num, String str3, InterfaceC8489yF interfaceC8489yF) {
        LegacyShowUseCase$showError$1 legacyShowUseCase$showError$1 = new LegacyShowUseCase$showError$1(this.this$0, this.$opportunityId, this.$startTime, this.$showOptions, this.$listeners, this.$placement, interfaceC8489yF);
        legacyShowUseCase$showError$1.L$0 = str;
        legacyShowUseCase$showError$1.L$1 = unityAdsShowError;
        legacyShowUseCase$showError$1.L$2 = str2;
        legacyShowUseCase$showError$1.L$3 = num;
        legacyShowUseCase$showError$1.L$4 = str3;
        return legacyShowUseCase$showError$1.invokeSuspend(Ti2.f14964a);
    }
}

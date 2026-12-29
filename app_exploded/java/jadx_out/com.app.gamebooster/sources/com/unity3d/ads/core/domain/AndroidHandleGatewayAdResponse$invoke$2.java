package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C8145t5;
import p000.EnumC1281TG;
import p000.EnumC7472jT;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2", m28806f = "AndroidHandleGatewayAdResponse.kt", m28807l = {176}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"Lt5;", "data", "Lkotlin/Function1;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "LTi2;", "onCreated", "<anonymous>", "(Lt5;Lkotlin/jvm/functions/Function1;)Lcom/unity3d/ads/adplayer/AdPlayer;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidHandleGatewayAdResponse$invoke$2 extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ EnumC7472jT $adType;
    final /* synthetic */ String $webViewUrl;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHandleGatewayAdResponse$invoke$2(AdObject adObject, AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, String str, EnumC7472jT enumC7472jT, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.$adObject = adObject;
        this.this$0 = androidHandleGatewayAdResponse;
        this.$webViewUrl = str;
        this.$adType = enumC7472jT;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(C8145t5 c8145t5, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        AndroidHandleGatewayAdResponse$invoke$2 androidHandleGatewayAdResponse$invoke$2 = new AndroidHandleGatewayAdResponse$invoke$2(this.$adObject, this.this$0, this.$webViewUrl, this.$adType, interfaceC8489yF);
        androidHandleGatewayAdResponse$invoke$2.L$0 = c8145t5;
        androidHandleGatewayAdResponse$invoke$2.L$1 = function1;
        return androidHandleGatewayAdResponse$invoke$2.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        LoadAdViewer loadAdViewer;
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
        C8145t5 c8145t5 = (C8145t5) this.L$0;
        Function1 function1 = (Function1) this.L$1;
        AdObject adObject = this.$adObject;
        AbstractC8264us m34569t = c8145t5.m34569t();
        AbstractC10379bz0.m10864p(m34569t, "getTrackingToken(...)");
        adObject.setTrackingToken(m34569t);
        loadAdViewer = this.this$0.loadAdViewer;
        AdObject adObject2 = this.$adObject;
        String str = this.$webViewUrl;
        EnumC7472jT enumC7472jT = this.$adType;
        this.L$0 = null;
        this.label = 1;
        Object invoke = loadAdViewer.invoke(adObject2, c8145t5, str, enumC7472jT, function1, this);
        return invoke == enumC1281TG ? enumC1281TG : invoke;
    }
}

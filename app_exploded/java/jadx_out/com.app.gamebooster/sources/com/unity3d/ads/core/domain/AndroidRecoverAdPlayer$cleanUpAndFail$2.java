package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$2", m28806f = "AndroidRecoverAdPlayer.kt", m28807l = {Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidRecoverAdPlayer$cleanUpAndFail$2 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC1218SG $adPlayerScope;
    final /* synthetic */ WebViewContainer $newContainer;
    final /* synthetic */ AdPlayer $newPlayer;
    int label;
    final /* synthetic */ AndroidRecoverAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRecoverAdPlayer$cleanUpAndFail$2(AndroidRecoverAdPlayer androidRecoverAdPlayer, AdPlayer adPlayer, WebViewContainer webViewContainer, InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidRecoverAdPlayer;
        this.$newPlayer = adPlayer;
        this.$newContainer = webViewContainer;
        this.$adPlayerScope = interfaceC1218SG;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidRecoverAdPlayer$cleanUpAndFail$2(this.this$0, this.$newPlayer, this.$newContainer, this.$adPlayerScope, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidRecoverAdPlayer$cleanUpAndFail$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object destroy;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            AndroidRecoverAdPlayer androidRecoverAdPlayer = this.this$0;
            AdPlayer adPlayer = this.$newPlayer;
            WebViewContainer webViewContainer = this.$newContainer;
            InterfaceC1218SG interfaceC1218SG = this.$adPlayerScope;
            this.label = 1;
            destroy = androidRecoverAdPlayer.destroy(adPlayer, webViewContainer, interfaceC1218SG, this);
            if (destroy == enumC1281TG) {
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

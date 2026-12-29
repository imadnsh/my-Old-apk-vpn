package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;
import p000.KN0;
import p000.P32;
import p000.S31;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1", m28806f = "FullScreenWebViewDisplay.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC7640lu $continuation;
    int label;
    final /* synthetic */ FullScreenWebViewDisplay this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1", m28806f = "FullScreenWebViewDisplay.kt", m28807l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1 */
    public static final class C57211 extends P32 implements Function2 {
        final /* synthetic */ InterfaceC7640lu $continuation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57211(FullScreenWebViewDisplay fullScreenWebViewDisplay, InterfaceC7640lu interfaceC7640lu, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = fullScreenWebViewDisplay;
            this.$continuation = interfaceC7640lu;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C57211 c57211 = new C57211(this.this$0, this.$continuation, interfaceC8489yF);
            c57211.L$0 = obj;
            return c57211;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C57211) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            String str;
            InterfaceC1218SG interfaceC1218SG;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC1218SG interfaceC1218SG2 = (InterfaceC1218SG) this.L$0;
                S31 displayMessages = AndroidFullscreenWebViewAdPlayer.INSTANCE.getDisplayMessages();
                str = this.this$0.opportunityId;
                DisplayMessage.WebViewInstanceRequest webViewInstanceRequest = new DisplayMessage.WebViewInstanceRequest(str);
                this.L$0 = interfaceC1218SG2;
                this.label = 1;
                if (displayMessages.emit(webViewInstanceRequest, this) == enumC1281TG) {
                    return enumC1281TG;
                }
                interfaceC1218SG = interfaceC1218SG2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1218SG = (InterfaceC1218SG) this.L$0;
                AbstractC13426uh0.m34954S(obj);
            }
            AbstractC13426uh0.m34977v(interfaceC1218SG.getCoroutineContext());
            InterfaceC7640lu interfaceC7640lu = this.$continuation;
            Ti2 ti2 = Ti2.f14964a;
            interfaceC7640lu.resumeWith(ti2);
            return ti2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(FullScreenWebViewDisplay fullScreenWebViewDisplay, InterfaceC7640lu interfaceC7640lu, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = fullScreenWebViewDisplay;
        this.$continuation = interfaceC7640lu;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this.this$0, this.$continuation, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ISDKDispatchers dispatchers;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        KN0 m1062N = C90.m1062N(this.this$0);
        dispatchers = this.this$0.getDispatchers();
        AbstractC13263th0.m34687G(m1062N, dispatchers.getDefault(), null, new C57211(this.this$0, this.$continuation, null), 2);
        return Ti2.f14964a;
    }
}

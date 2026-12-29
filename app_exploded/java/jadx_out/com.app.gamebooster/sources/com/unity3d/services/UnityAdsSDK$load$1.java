package com.unity3d.services;

import android.content.Context;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.p020di.IServiceComponent;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.EnumC1281TG;
import p000.IF1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.M10;
import p000.OM0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.services.UnityAdsSDK$load$1", m28806f = "UnityAdsSDK.kt", m28807l = {163}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UnityAdsSDK$load$1 extends P32 implements Function2 {
    final /* synthetic */ UnityBannerSize $bannerSize;
    final /* synthetic */ Lazy $contextProvider$delegate;
    final /* synthetic */ InternalLoadListener $listener;
    final /* synthetic */ UnityAdsLoadOptions $loadOptions;
    final /* synthetic */ InterfaceC1218SG $loadScope;
    final /* synthetic */ String $placementId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UnityAdsSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$load$1(UnityAdsSDK unityAdsSDK, String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, InterfaceC1218SG interfaceC1218SG, Lazy lazy, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = unityAdsSDK;
        this.$placementId = str;
        this.$loadOptions = unityAdsLoadOptions;
        this.$listener = internalLoadListener;
        this.$bannerSize = unityBannerSize;
        this.$loadScope = interfaceC1218SG;
        this.$contextProvider$delegate = lazy;
    }

    private static final Logger invokeSuspend$lambda$2$lambda$0(Lazy lazy) {
        return (Logger) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invokeSuspend$lambda$2$lambda$1(InternalLoadListener internalLoadListener) {
        if (internalLoadListener != null) {
            internalLoadListener.onAdLoadFail(new UnityAdsError(M10.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED.getNumber(), UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED));
        }
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        UnityAdsSDK$load$1 unityAdsSDK$load$1 = new UnityAdsSDK$load$1(this.this$0, this.$placementId, this.$loadOptions, this.$listener, this.$bannerSize, this.$loadScope, this.$contextProvider$delegate, interfaceC8489yF);
        unityAdsSDK$load$1.L$0 = obj;
        return unityAdsSDK$load$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((UnityAdsSDK$load$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ApplicationContextProvider load$lambda$9;
        UnityAdsSDK$load$1 unityAdsSDK$load$1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            load$lambda$9 = UnityAdsSDK.load$lambda$9(this.$contextProvider$delegate);
            Context applicationContext = load$lambda$9.getApplicationContext();
            final String str = "";
            if (applicationContext == null) {
                final UnityAdsSDK unityAdsSDK = this.this$0;
                InterfaceC1218SG interfaceC1218SG = this.$loadScope;
                final InternalLoadListener internalLoadListener = this.$listener;
                Logger.DefaultImpls.error$default(invokeSuspend$lambda$2$lambda$0(AbstractC13019s81.m34079V(OM0.f10863c, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$load$1$invokeSuspend$lambda$2$$inlined$inject$default$1
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
                    @Override // p000.InterfaceC13254te0
                    public final Logger invoke() {
                        IServiceComponent iServiceComponent = IServiceComponent.this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(Logger.class));
                    }
                })), "load: ApplicationContext not initialized", null, 2, null);
                ((SafeCallbackInvoke) unityAdsSDK.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SafeCallbackInvoke.class))).invoke(new InterfaceC13254te0() { // from class: com.unity3d.services.a
                    @Override // p000.InterfaceC13254te0
                    public final Object invoke() {
                        Ti2 invokeSuspend$lambda$2$lambda$1;
                        invokeSuspend$lambda$2$lambda$1 = UnityAdsSDK$load$1.invokeSuspend$lambda$2$lambda$1(InternalLoadListener.this);
                        return invokeSuspend$lambda$2$lambda$1;
                    }
                });
                AbstractC1676ZI.m8932k(interfaceC1218SG, null);
                return ti2;
            }
            LegacyLoadUseCase legacyLoadUseCase = (LegacyLoadUseCase) this.this$0.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(LegacyLoadUseCase.class));
            String str2 = this.$placementId;
            UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
            InternalLoadListener internalLoadListener2 = this.$listener;
            UnityBannerSize unityBannerSize = this.$bannerSize;
            this.label = 1;
            unityAdsSDK$load$1 = this;
            if (legacyLoadUseCase.invoke(applicationContext, str2, unityAdsLoadOptions, internalLoadListener2, unityBannerSize, unityAdsSDK$load$1) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            unityAdsSDK$load$1 = this;
        }
        AbstractC1676ZI.m8932k(unityAdsSDK$load$1.$loadScope, null);
        return ti2;
    }
}

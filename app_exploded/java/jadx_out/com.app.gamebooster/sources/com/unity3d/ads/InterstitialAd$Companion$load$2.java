package com.unity3d.ads;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.services.ads.UnityAdsImplementation;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.p020di.ServiceKey;
import com.unity3d.services.core.p020di.ServiceProvider;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.EnumC1281TG;
import p000.IF1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.InterstitialAd$Companion$load$2", m28806f = "InterstitialAd.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class InterstitialAd$Companion$load$2 extends P32 implements Function2 {
    final /* synthetic */ LoadConfiguration $configuration;
    final /* synthetic */ LoadListener<InterstitialAd> $listener;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterstitialAd$Companion$load$2(LoadConfiguration loadConfiguration, LoadListener<InterstitialAd> loadListener, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$configuration = loadConfiguration;
        this.$listener = loadListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$lambda$2(LoadListener loadListener, Throwable th) {
        UnityAdsError unexpectedLoadError;
        unexpectedLoadError = InterstitialAd.INSTANCE.unexpectedLoadError(th);
        loadListener.onAdLoaded(null, unexpectedLoadError);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        InterstitialAd$Companion$load$2 interstitialAd$Companion$load$2 = new InterstitialAd$Companion$load$2(this.$configuration, this.$listener, interfaceC8489yF);
        interstitialAd$Companion$load$2.L$0 = obj;
        return interstitialAd$Companion$load$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((InterstitialAd$Companion$load$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object m34972o;
        Ti2 ti2 = Ti2.f14964a;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        LoadConfiguration loadConfiguration = this.$configuration;
        final LoadListener<InterstitialAd> loadListener = this.$listener;
        try {
            LoadConfigurationInternal loadConfigurationInternal = new LoadConfigurationInternal(loadConfiguration.getPlacementId(), loadConfiguration.getAdMarkup(), loadConfiguration.getMediationAdUnitId(), loadConfiguration.getMediationInfo(), AbstractC10949fW0.m29448u0(loadConfiguration.getExtras()), null, AdFormat.INTERSTITIAL, 32, null);
            UUID randomUUID = UUID.randomUUID();
            UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
            unityAdsLoadOptions.setObjectId(randomUUID.toString());
            unityAdsLoadOptions.setAdMarkup(loadConfiguration.getAdMarkup());
            unityAdsLoadOptions.loadConfiguration = loadConfigurationInternal;
            UnityAdsImplementation.getInstance().load(loadConfiguration.getPlacementId(), unityAdsLoadOptions, new InternalLoadListener() { // from class: com.unity3d.ads.InterstitialAd$Companion$load$2$1$1
                @Override // com.unity3d.ads.core.domain.InternalLoadListener
                public void onAdLoadFail(UnityAdsError error) {
                    AbstractC10379bz0.m10865q(error, "error");
                    loadListener.onAdLoaded(null, error);
                }

                @Override // com.unity3d.ads.core.domain.InternalLoadListener
                public void onAdLoaded(AdObject adObject) {
                    AbstractC10379bz0.m10865q(adObject, "adObject");
                    loadListener.onAdLoaded(new InterstitialAd(adObject, (SafeCallbackInvoke) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(null, IF1.f6249a.mo3768b(SafeCallbackInvoke.class), 1, null))), null);
                }
            });
            m34972o = ti2;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        LoadListener<InterstitialAd> loadListener2 = this.$listener;
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            Utilities.wrapCustomerListener(new RunnableC5738b(loadListener2, m31478a, 0));
        }
        return ti2;
    }
}

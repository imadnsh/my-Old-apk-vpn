package com.unity3d.ads;

import android.app.Activity;
import android.content.Context;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.ShowConfigurationInternal;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.UnityAdsSDK;
import com.unity3d.services.core.p020di.IServicesRegistry;
import com.unity3d.services.core.p020di.ServiceKey;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C13157t00;
import p000.EnumC1281TG;
import p000.IF1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.JF1;
import p000.M10;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.RewardedOffersAd$show$2", m28806f = "RewardedOffersAd.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RewardedOffersAd$show$2 extends P32 implements Function2 {
    final /* synthetic */ ShowConfiguration $configuration;
    final /* synthetic */ Context $context;
    final /* synthetic */ RewardedOffersShowListener $listener;
    int label;
    final /* synthetic */ RewardedOffersAd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedOffersAd$show$2(ShowConfiguration showConfiguration, RewardedOffersAd rewardedOffersAd, Context context, RewardedOffersShowListener rewardedOffersShowListener, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$configuration = showConfiguration;
        this.this$0 = rewardedOffersAd;
        this.$context = context;
        this.$listener = rewardedOffersShowListener;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new RewardedOffersAd$show$2(this.$configuration, this.this$0, this.$context, this.$listener, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((RewardedOffersAd$show$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Map<String, String> map;
        AdObject adObject;
        AdObject adObject2;
        AdObject adObject3;
        AdObject adObject4;
        AdObject adObject5;
        AdObject adObject6;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        ShowConfiguration showConfiguration = this.$configuration;
        String customRewardString = showConfiguration != null ? showConfiguration.getCustomRewardString() : null;
        ShowConfiguration showConfiguration2 = this.$configuration;
        if (showConfiguration2 == null || (map = showConfiguration2.getExtras()) == null) {
            map = C13157t00.f57499a;
        }
        ShowConfigurationInternal showConfigurationInternal = new ShowConfigurationInternal(customRewardString, map);
        UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
        adObject = this.this$0.adObject;
        unityAdsShowOptions.setObjectId(ProtobufExtensionsKt.toUUID(adObject.getOpportunityId()).toString());
        unityAdsShowOptions.showConfiguration = showConfigurationInternal;
        adObject2 = this.this$0.adObject;
        adObject2.setShowConfiguration(this.$configuration);
        adObject3 = this.this$0.adObject;
        ShowConfiguration showConfiguration3 = this.$configuration;
        adObject3.setPlayerServerId(showConfiguration3 != null ? showConfiguration3.getCustomRewardString() : null);
        ServiceProvider serviceProvider = ServiceProvider.INSTANCE;
        IServicesRegistry registry = serviceProvider.getRegistry();
        JF1 jf1 = IF1.f6249a;
        CurrentActivityDataSource currentActivityDataSource = (CurrentActivityDataSource) registry.resolveService(new ServiceKey(null, jf1.mo3768b(CurrentActivityDataSource.class), 1, null));
        SendDiagnosticEvent sendDiagnosticEvent = (SendDiagnosticEvent) serviceProvider.getRegistry().resolveService(new ServiceKey(null, jf1.mo3768b(SendDiagnosticEvent.class), 1, null));
        SessionRepository sessionRepository = (SessionRepository) serviceProvider.getRegistry().resolveService(new ServiceKey(null, jf1.mo3768b(SessionRepository.class), 1, null));
        Activity currentActivity = currentActivityDataSource.getCurrentActivity();
        ShowActivityResolverKt.commitExtras(this.$context, currentActivity, this.$configuration);
        Context context = this.$context;
        adObject4 = this.this$0.adObject;
        Activity resolveEffectiveActivity = ShowActivityResolverKt.resolveEffectiveActivity(context, currentActivity, adObject4, sendDiagnosticEvent, sessionRepository);
        adObject5 = this.this$0.adObject;
        adObject5.setActivity(resolveEffectiveActivity != null ? new WeakReference<>(resolveEffectiveActivity) : null);
        UnityAdsSDK unityAdsSDK = new UnityAdsSDK(null, 1, null);
        adObject6 = this.this$0.adObject;
        String placementId = adObject6.getPlacementId();
        final RewardedOffersShowListener rewardedOffersShowListener = this.$listener;
        final RewardedOffersAd rewardedOffersAd = this.this$0;
        unityAdsSDK.show(placementId, unityAdsShowOptions, new Listeners() { // from class: com.unity3d.ads.RewardedOffersAd$show$2.2

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.RewardedOffersAd$show$2$2$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[UnityAds.UnityAdsShowError.values().length];
                    try {
                        iArr[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[UnityAds.UnityAdsShowError.EXPIRED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[UnityAds.UnityAdsShowCompletionState.values().length];
                    try {
                        iArr2[UnityAds.UnityAdsShowCompletionState.COMPLETED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr2[UnityAds.UnityAdsShowCompletionState.SKIPPED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused5) {
                    }
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            @Override // com.unity3d.ads.core.data.model.Listeners
            public void onClick(String placementId2) {
                AbstractC10379bz0.m10865q(placementId2, "placementId");
                RewardedOffersShowListener rewardedOffersShowListener2 = RewardedOffersShowListener.this;
                if (rewardedOffersShowListener2 != null) {
                    rewardedOffersShowListener2.onClicked(rewardedOffersAd);
                }
            }

            @Override // com.unity3d.ads.core.data.model.Listeners
            public void onComplete(String placementId2, UnityAds.UnityAdsShowCompletionState state) {
                ShowFinishState showFinishState;
                AbstractC10379bz0.m10865q(placementId2, "placementId");
                AbstractC10379bz0.m10865q(state, "state");
                int i = WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
                if (i == 1) {
                    showFinishState = ShowFinishState.COMPLETED;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    showFinishState = ShowFinishState.SKIPPED;
                }
                RewardedOffersShowListener rewardedOffersShowListener2 = RewardedOffersShowListener.this;
                if (rewardedOffersShowListener2 != null) {
                    rewardedOffersShowListener2.onCompleted(rewardedOffersAd, showFinishState);
                }
            }

            @Override // com.unity3d.ads.core.data.model.Listeners
            public void onError(String placementId2, UnityAds.UnityAdsShowError error, String message) {
                AbstractC10379bz0.m10865q(placementId2, "placementId");
                AbstractC10379bz0.m10865q(error, "error");
                AbstractC10379bz0.m10865q(message, "message");
                int i = WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
                M10 m10 = i != 1 ? i != 2 ? i != 3 ? M10.PUBLIC_ERROR_CODE_SHOW_INTERNAL : M10.PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN : M10.PUBLIC_ERROR_CODE_SHOW_EXPIRED : M10.PUBLIC_ERROR_CODE_TIMEOUT;
                RewardedOffersShowListener rewardedOffersShowListener2 = RewardedOffersShowListener.this;
                if (rewardedOffersShowListener2 != null) {
                    rewardedOffersShowListener2.onFailed(rewardedOffersAd, new UnityAdsError(m10.getNumber(), UnityAdsErrorKt.getShowErrorMsg(m10)));
                }
            }

            @Override // com.unity3d.ads.core.data.model.Listeners
            public void onLeftApplication(String placementId2) {
                AbstractC10379bz0.m10865q(placementId2, "placementId");
            }

            @Override // com.unity3d.ads.core.data.model.Listeners
            public void onRewarded(String placementId2) {
                AbstractC10379bz0.m10865q(placementId2, "placementId");
            }

            @Override // com.unity3d.ads.core.data.model.Listeners
            public void onStart(String placementId2) {
                AbstractC10379bz0.m10865q(placementId2, "placementId");
                RewardedOffersShowListener rewardedOffersShowListener2 = RewardedOffersShowListener.this;
                if (rewardedOffersShowListener2 != null) {
                    rewardedOffersShowListener2.onStarted(rewardedOffersAd);
                }
            }
        });
        return Ti2.f14964a;
    }
}

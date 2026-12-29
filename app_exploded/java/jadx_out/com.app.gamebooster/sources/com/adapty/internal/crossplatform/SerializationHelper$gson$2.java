package com.adapty.internal.crossplatform;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.models.AdaptyAttributionSource;
import com.adapty.models.AdaptyConfig;
import com.adapty.models.AdaptyEligibility;
import com.adapty.models.AdaptyInstallationDetails;
import com.adapty.models.AdaptyPeriodUnit;
import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.adapty.models.AdaptyProductDiscountPhase;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.ImmutableList;
import com.adapty.utils.TimeInterval;
import java.util.ArrayList;
import kotlin.Metadata;
import p000.C9696Ti0;
import p000.C9750Ui0;
import p000.EI0;
import p000.G60;
import p000.InterfaceC13254te0;
import p000.M20;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LTi0;", "kotlin.jvm.PlatformType", "invoke", "()LTi0;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class SerializationHelper$gson$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ SerializationHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerializationHelper$gson$2(SerializationHelper serializationHelper) {
        super(0);
        this.this$0 = serializationHelper;
    }

    @Override // p000.InterfaceC13254te0
    public final C9696Ti0 invoke() {
        FileLocationTransformer fileLocationTransformer;
        boolean z = UtilsKt.getClassForNameOrNull("com.adapty.ui.AdaptyUI") != null;
        C9750Ui0 c9750Ui0 = new C9750Ui0();
        c9750Ui0.f15663c = G60.f4778b;
        c9750Ui0.f15663c = new SerializationFieldNamingStrategy(z ? new SerializationFieldNamingStrategyUiHelper() : null);
        SerializationExclusionStrategy serializationExclusionStrategy = new SerializationExclusionStrategy();
        M20 m20 = c9750Ui0.f15661a;
        M20 clone = m20.clone();
        ArrayList arrayList = new ArrayList(m20.f9140a);
        clone.f9140a = arrayList;
        arrayList.add(serializationExclusionStrategy);
        c9750Ui0.f15661a = clone;
        AdaptyPaywallProductTypeAdapterFactory adaptyPaywallProductTypeAdapterFactory = new AdaptyPaywallProductTypeAdapterFactory();
        ArrayList arrayList2 = c9750Ui0.f15665e;
        arrayList2.add(adaptyPaywallProductTypeAdapterFactory);
        arrayList2.add(new AdaptyProfileTypeAdapterFactory());
        arrayList2.add(new AdaptyProductSubscriptionDetailsTypeAdapterFactory());
        arrayList2.add(new AdaptyImmutableMapTypeAdapterFactory());
        arrayList2.add(new AdaptyFlowPaywallTypeAdapterFactory());
        arrayList2.add(new AdaptyPurchaseParametersTypeAdapterFactory());
        arrayList2.add(new AdaptyResultTypeAdapterFactory());
        arrayList2.add(new AdaptyPurchaseResultTypeAdapterFactory());
        arrayList2.add(new AdaptyProductTypeTypeAdapterFactory());
        arrayList2.add(new CrossplatformConfigTypeAdapterFactory(z));
        arrayList2.add(new IdentifyArgsTypeAdapterFactory());
        arrayList2.add(new SetIntegrationIdArgsTypeAdapterFactory());
        arrayList2.add(new UpdateAttributionArgsTypeAdapterFactory());
        arrayList2.add(new WebPurchaseArgsTypeAdapterFactory());
        arrayList2.add(new AdaptyWebPresentationTypeAdapterFactory());
        arrayList2.add(new AdaptyInstallationStatusTypeAdapterFactory());
        fileLocationTransformer = this.this$0.transformFileLocation;
        arrayList2.add(new AdaptyCustomAssetTypeAdapterFactory(fileLocationTransformer));
        c9750Ui0.m7403b(FileLocationArgs.class, new FileLocationArgsDeserializer());
        c9750Ui0.m7403b(AdaptyAttributionSource.class, new AdaptyAttributionSourceSerializer());
        c9750Ui0.m7403b(AdaptyPeriodUnit.class, new AdaptyPeriodUnitSerializer());
        c9750Ui0.m7403b(AdaptyProductDiscountPhase.PaymentMode.class, new AdaptyPaymentModeSerializer());
        c9750Ui0.m7403b(AdaptyEligibility.class, new AdaptyEligibilityAdapter());
        c9750Ui0.m7403b(AdaptyProductSubscriptionDetails.RenewalType.class, new AdaptyRenewalTypeAdapter());
        c9750Ui0.m7403b(AdaptyPlacementFetchPolicy.class, new AdaptyPlacementFetchPolicyDeserializer());
        c9750Ui0.m7403b(AdaptySubscriptionUpdateParameters.class, new AdaptySubscriptionUpdateParametersDeserializer());
        c9750Ui0.m7403b(AdaptySubscriptionUpdateParameters.ReplacementMode.class, new AdaptyReplacementModeDeserializer());
        c9750Ui0.m7403b(TimeInterval.class, new TimeIntervalDeserializer());
        c9750Ui0.m7403b(AdaptyCustomAssets.class, new AdaptyCustomAssetsDeserializer());
        c9750Ui0.m7403b(AdaptyInstallationDetails.Payload.class, new AdaptyInstallationDetailsPayloadSerializer());
        c9750Ui0.m7403b(AdaptyConfig.ServerCluster.class, new AdaptyConfigServerClusterDeserializer());
        c9750Ui0.m7403b(ImmutableList.class, new AdaptyImmutableListSerializer());
        c9750Ui0.m7403b(AdaptyLogLevel.class, new AdaptyLogLevelDeserializer());
        arrayList2.add(new AdaptyErrorTypeAdapterFactory());
        c9750Ui0.m7403b(AdaptyErrorCode.class, new AdaptyErrorCodeSerializer());
        if (z) {
            try {
                arrayList2.add(new AdaptyUIActionTypeAdapterFactory());
                arrayList2.add(new CreateFlowViewArgsTypeAdapterFactory());
                c9750Ui0.m7404c(new AndroidUriAdapter());
                c9750Ui0.m7403b(AdaptyUI.MediaCacheConfiguration.class, new AdaptyUIMediaCacheConfigurationDeserializer());
            } catch (Throwable unused) {
            }
        }
        return c9750Ui0.m7402a();
    }
}

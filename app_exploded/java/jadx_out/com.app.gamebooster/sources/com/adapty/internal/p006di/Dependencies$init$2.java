package com.adapty.internal.p006di;

import com.adapty.internal.data.models.AnalyticsData;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.models.BackendError;
import com.adapty.internal.data.models.CrossPlacementInfo;
import com.adapty.internal.data.models.FallbackVariations;
import com.adapty.internal.data.models.FlowDto;
import com.adapty.internal.data.models.InstallRegistrationResponseData;
import com.adapty.internal.data.models.NetConfig;
import com.adapty.internal.data.models.Onboarding;
import com.adapty.internal.data.models.ProductDto;
import com.adapty.internal.data.models.ProductPALMappings;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.internal.data.models.RemoteConfigDto;
import com.adapty.internal.data.models.ValidationResult;
import com.adapty.internal.data.models.Variation;
import com.adapty.internal.data.models.Variations;
import com.adapty.internal.data.models.requests.SendEventRequest;
import com.adapty.internal.data.serialization.AdaptyResponseTypeAdapterFactory;
import com.adapty.internal.data.serialization.AnalyticsDataTypeAdapter;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adapty.internal.data.serialization.BigDecimalDeserializer;
import com.adapty.internal.data.serialization.CacheEntityTypeAdapterFactory;
import com.adapty.internal.data.serialization.CreateOrUpdateProfileRequestTypeAdapterFactory;
import com.adapty.internal.data.serialization.RemoteConfigDtoDeserializer;
import com.adapty.internal.data.serialization.SendEventRequestSerializer;
import com.adapty.internal.data.serialization.extractors.FallbackVariationsExtractor;
import com.adapty.internal.data.serialization.extractors.NetConfigExtractor;
import com.adapty.internal.data.serialization.extractors.ProductPALMappingsExtractor;
import com.adapty.internal.data.serialization.extractors.ProfileExtractor;
import com.adapty.internal.data.serialization.extractors.ResponseDataExtractor;
import com.adapty.internal.data.serialization.extractors.SingleVariationExtractor;
import com.adapty.internal.data.serialization.extractors.VariationsExtractor;
import com.adapty.internal.utils.SingleVariationExtractHelper;
import com.adapty.models.AdaptyConfig;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C12541pC0;
import p000.C14167zB0;
import p000.C9696Ti0;
import p000.C9750Ui0;
import p000.EI0;
import p000.HC0;
import p000.InterfaceC13254te0;
import p000.InterfaceC9040He0;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LTi0;", "kotlin.jvm.PlatformType", "invoke", "()LTi0;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyConfig $config;

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\b2\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m32050d2 = {"LRg2;", "Lcom/adapty/internal/data/models/Variation;", "kotlin.jvm.PlatformType", "typeToken", "LTi0;", "gson", "Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;", "typeAdapterFactory", "Lpf2;", "invoke", "(LRg2;LTi0;Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;)Lpf2;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.di.Dependencies$init$2$1 */
    public static final class C21191 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ SingleVariationExtractor $singleVariationExtractor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21191(SingleVariationExtractor singleVariationExtractor) {
            super(3);
            this.$singleVariationExtractor = singleVariationExtractor;
        }

        @Override // p000.InterfaceC9040He0
        public final AbstractC12607pf2 invoke(Rg2<Variation> rg2, C9696Ti0 c9696Ti0, AdaptyResponseTypeAdapterFactory<Variation> adaptyResponseTypeAdapterFactory) {
            AbstractC10379bz0.m10865q(rg2, "typeToken");
            AbstractC10379bz0.m10865q(c9696Ti0, "gson");
            AbstractC10379bz0.m10865q(adaptyResponseTypeAdapterFactory, "typeAdapterFactory");
            final AbstractC12607pf2 m7078h = c9696Ti0.m7078h(adaptyResponseTypeAdapterFactory, Rg2.get(Onboarding.class));
            final AbstractC12607pf2 m7078h2 = c9696Ti0.m7078h(adaptyResponseTypeAdapterFactory, Rg2.get(FlowDto.class));
            final AbstractC12607pf2 m7077g = c9696Ti0.m7077g(PB0.class);
            final SingleVariationExtractor singleVariationExtractor = this.$singleVariationExtractor;
            AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.di.Dependencies$init$2$1$result$1
                @Override // p000.AbstractC12607pf2
                public Variation read(C12541pC0 in) {
                    AbstractC10379bz0.m10865q(in, "in");
                    PB0 pb0 = (PB0) m7077g.read(in);
                    if (pb0 != null) {
                        PB0 extract = singleVariationExtractor.extract(pb0);
                        if (extract != null) {
                            pb0 = extract;
                        }
                    } else {
                        pb0 = null;
                    }
                    C11071gC0 c11071gC0 = pb0 instanceof C11071gC0 ? (C11071gC0) pb0 : null;
                    return (Variation) ((c11071gC0 == null || !c11071gC0.f45433a.containsKey("onboarding_id")) ? m7078h2 : AbstractC12607pf2.this).fromJsonTree(pb0);
                }

                @Override // p000.AbstractC12607pf2
                public void write(HC0 out, Variation value) {
                    AbstractC10379bz0.m10865q(out, "out");
                    AbstractC10379bz0.m10865q(value, "value");
                    if (value instanceof Onboarding) {
                        AbstractC12607pf2.this.write(out, value);
                    } else if (value instanceof FlowDto) {
                        m7078h2.write(out, value);
                    }
                }
            }.nullSafe();
            AbstractC10379bz0.m10864p(nullSafe, "result");
            return nullSafe;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$2(AdaptyConfig adaptyConfig) {
        super(0);
        this.$config = adaptyConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PB0 invoke$lambda$0(String str, PB0 pb0) {
        AbstractC10379bz0.m10865q(str, "$dataKey");
        AbstractC10379bz0.m10865q(pb0, "jsonElement");
        C11071gC0 c11071gC0 = pb0 instanceof C11071gC0 ? (C11071gC0) pb0 : null;
        PB0 m29753t = c11071gC0 != null ? c11071gC0.m29753t(str) : null;
        if (m29753t instanceof C14167zB0) {
            return (C14167zB0) m29753t;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PB0 invoke$lambda$1(String str, PB0 pb0) {
        AbstractC10379bz0.m10865q(str, "$dataKey");
        AbstractC10379bz0.m10865q(pb0, "jsonElement");
        C11071gC0 c11071gC0 = pb0 instanceof C11071gC0 ? (C11071gC0) pb0 : null;
        PB0 m29753t = c11071gC0 != null ? c11071gC0.m29753t(str) : null;
        if (m29753t instanceof C11071gC0) {
            return (C11071gC0) m29753t;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PB0 invoke$lambda$4(String str, String str2, String str3, String str4, PB0 pb0) {
        AbstractC10379bz0.m10865q(str, "$dataKey");
        AbstractC10379bz0.m10865q(str2, "$attributesKey");
        AbstractC10379bz0.m10865q(str3, "$errorsKey");
        AbstractC10379bz0.m10865q(str4, "$profileKey");
        AbstractC10379bz0.m10865q(pb0, "jsonElement");
        C11071gC0 c11071gC0 = pb0 instanceof C11071gC0 ? (C11071gC0) pb0 : null;
        PB0 m29753t = c11071gC0 != null ? c11071gC0.m29753t(str) : null;
        C11071gC0 c11071gC02 = m29753t instanceof C11071gC0 ? (C11071gC0) m29753t : null;
        PB0 m29753t2 = c11071gC02 != null ? c11071gC02.m29753t(str2) : null;
        C11071gC0 c11071gC03 = m29753t2 instanceof C11071gC0 ? (C11071gC0) m29753t2 : null;
        if (c11071gC03 == null) {
            return null;
        }
        PB0 m29757x = c11071gC03.m29757x(str3);
        C14167zB0 c14167zB0 = m29757x instanceof C14167zB0 ? (C14167zB0) m29757x : null;
        if (c14167zB0 == null) {
            c14167zB0 = new C14167zB0();
        }
        C11071gC0 c11071gC04 = new C11071gC0();
        c11071gC04.m29749o(str4, c11071gC03);
        c11071gC04.m29749o(str3, c14167zB0);
        return c11071gC04;
    }

    @Override // p000.InterfaceC13254te0
    public final C9696Ti0 invoke() {
        final int i = 0;
        ResponseDataExtractor responseDataExtractor = new ResponseDataExtractor() { // from class: com.adapty.internal.di.a
            @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
            public final PB0 extract(PB0 pb0) {
                PB0 invoke$lambda$0;
                PB0 invoke$lambda$1;
                PB0 invoke$lambda$4;
                switch (i) {
                    case 0:
                        invoke$lambda$0 = Dependencies$init$2.invoke$lambda$0("data", pb0);
                        return invoke$lambda$0;
                    case 1:
                        invoke$lambda$1 = Dependencies$init$2.invoke$lambda$1("data", pb0);
                        return invoke$lambda$1;
                    default:
                        invoke$lambda$4 = Dependencies$init$2.invoke$lambda$4("data", "attributes", BackendInternalErrorDeserializer.ERRORS, "profile", pb0);
                        return invoke$lambda$4;
                }
            }
        };
        final int i2 = 1;
        ResponseDataExtractor responseDataExtractor2 = new ResponseDataExtractor() { // from class: com.adapty.internal.di.a
            @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
            public final PB0 extract(PB0 pb0) {
                PB0 invoke$lambda$0;
                PB0 invoke$lambda$1;
                PB0 invoke$lambda$4;
                switch (i2) {
                    case 0:
                        invoke$lambda$0 = Dependencies$init$2.invoke$lambda$0("data", pb0);
                        return invoke$lambda$0;
                    case 1:
                        invoke$lambda$1 = Dependencies$init$2.invoke$lambda$1("data", pb0);
                        return invoke$lambda$1;
                    default:
                        invoke$lambda$4 = Dependencies$init$2.invoke$lambda$4("data", "attributes", BackendInternalErrorDeserializer.ERRORS, "profile", pb0);
                        return invoke$lambda$4;
                }
            }
        };
        final int i3 = 2;
        ResponseDataExtractor responseDataExtractor3 = new ResponseDataExtractor() { // from class: com.adapty.internal.di.a
            @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
            public final PB0 extract(PB0 pb0) {
                PB0 invoke$lambda$0;
                PB0 invoke$lambda$1;
                PB0 invoke$lambda$4;
                switch (i3) {
                    case 0:
                        invoke$lambda$0 = Dependencies$init$2.invoke$lambda$0("data", pb0);
                        return invoke$lambda$0;
                    case 1:
                        invoke$lambda$1 = Dependencies$init$2.invoke$lambda$1("data", pb0);
                        return invoke$lambda$1;
                    default:
                        invoke$lambda$4 = Dependencies$init$2.invoke$lambda$4("data", "attributes", BackendInternalErrorDeserializer.ERRORS, "profile", pb0);
                        return invoke$lambda$4;
                }
            }
        };
        SingleVariationExtractHelper singleVariationExtractHelper = new SingleVariationExtractHelper();
        VariationsExtractor variationsExtractor = new VariationsExtractor(singleVariationExtractHelper);
        SingleVariationExtractor singleVariationExtractor = new SingleVariationExtractor(singleVariationExtractHelper);
        C9750Ui0 c9750Ui0 = new C9750Ui0();
        Rg2 rg2 = Rg2.get(Variations.class);
        AbstractC10379bz0.m10864p(rg2, "get(Variations::class.java)");
        AdaptyResponseTypeAdapterFactory adaptyResponseTypeAdapterFactory = new AdaptyResponseTypeAdapterFactory(rg2, variationsExtractor);
        ArrayList arrayList = c9750Ui0.f15665e;
        arrayList.add(adaptyResponseTypeAdapterFactory);
        Rg2 rg22 = Rg2.get(NetConfig.class);
        AbstractC10379bz0.m10864p(rg22, "get(NetConfig::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg22, new NetConfigExtractor(this.$config.getServerCluster())));
        Rg2 rg23 = Rg2.get(ProfileDto.class);
        AbstractC10379bz0.m10864p(rg23, "get(ProfileDto::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg23, new ProfileExtractor()));
        Rg2 rg24 = Rg2.get(CrossPlacementInfo.class);
        AbstractC10379bz0.m10864p(rg24, "get(CrossPlacementInfo::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg24, responseDataExtractor2));
        Rg2 rg25 = Rg2.get(InstallRegistrationResponseData.class);
        AbstractC10379bz0.m10864p(rg25, "get(InstallRegistrationResponseData::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg25, responseDataExtractor2));
        Rg2 rg26 = Rg2.get(Variation.class);
        AbstractC10379bz0.m10864p(rg26, "get(Variation::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg26, new C21191(singleVariationExtractor)));
        arrayList.add(new AdaptyResponseTypeAdapterFactory(new Rg2<ArrayList<ProductDto>>() { // from class: com.adapty.internal.di.Dependencies$init$2.2
        }, responseDataExtractor));
        arrayList.add(new AdaptyResponseTypeAdapterFactory(new Rg2<ArrayList<String>>() { // from class: com.adapty.internal.di.Dependencies$init$2.3
        }, responseDataExtractor));
        Rg2 rg27 = Rg2.get(FallbackVariations.class);
        AbstractC10379bz0.m10864p(rg27, "get(FallbackVariations::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg27, new FallbackVariationsExtractor(singleVariationExtractHelper)));
        Rg2 rg28 = Rg2.get(ProductPALMappings.class);
        AbstractC10379bz0.m10864p(rg28, "get(ProductPALMappings::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg28, new ProductPALMappingsExtractor()));
        Rg2 rg29 = Rg2.get(ValidationResult.class);
        AbstractC10379bz0.m10864p(rg29, "get(ValidationResult::class.java)");
        arrayList.add(new AdaptyResponseTypeAdapterFactory(rg29, responseDataExtractor3));
        arrayList.add(new CacheEntityTypeAdapterFactory());
        arrayList.add(new CreateOrUpdateProfileRequestTypeAdapterFactory());
        c9750Ui0.m7403b(new Rg2<Set<? extends BackendError.InternalError>>() { // from class: com.adapty.internal.di.Dependencies$init$2.4
        }.getType(), new BackendInternalErrorDeserializer());
        c9750Ui0.m7403b(RemoteConfigDto.class, new RemoteConfigDtoDeserializer());
        c9750Ui0.m7403b(SendEventRequest.class, new SendEventRequestSerializer());
        c9750Ui0.m7403b(AnalyticsEvent.class, new AnalyticsEventTypeAdapter());
        c9750Ui0.m7403b(AnalyticsData.class, new AnalyticsDataTypeAdapter());
        c9750Ui0.m7403b(BigDecimal.class, new BigDecimalDeserializer());
        return c9750Ui0.m7402a();
    }
}

package com.adapty.p007ui.internal.text;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.utils.PriceFormatter;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPeriodUnit;
import com.adapty.models.AdaptyProductDiscountPhase;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.models.AdaptyProductSubscriptionPeriod;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13814x12;
import p000.C6548fC;
import p000.InterfaceC1537XB;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u001e\b\u0002\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JO\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b.\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b/\u0010-Ja\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u000200\u0018\u00010\u00172\b\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`52\u0006\u0010\t\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b:\u0010;J]\u0010?\u001a\u0004\u0018\u0001092\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010<\u001a\u0004\u0018\u00010\u000b2\b\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`52\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u0017j\u0002`=H\u0007¢\u0006\u0004\b?\u0010@J;\u0010A\u001a\u0004\u0018\u0001092\u0006\u0010\u0011\u001a\u00020\u00102\b\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`5H\u0007¢\u0006\u0004\bA\u0010BJA\u0010D\u001a\u0002092\u0006\u0010\u0011\u001a\u00020\u00102\b\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`52\u0006\u0010C\u001a\u000207H\u0007¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010GR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010MR*\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010N¨\u0006O"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagResolver;", "", "Lcom/adapty/internal/utils/PriceFormatter;", "priceFormatter", "Lcom/adapty/ui/internal/text/PriceConverter;", "priceConverter", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "customTagResolver", "Ljava/util/Locale;", "locale", "Lkotlin/Function2;", "", "Lcom/adapty/ui/internal/text/MissingTagKind;", "missingTagHandler", "<init>", "(Lcom/adapty/internal/utils/PriceFormatter;Lcom/adapty/ui/internal/text/PriceConverter;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Ljava/util/Locale;Lkotlin/jvm/functions/Function2;)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;", "item", "Lcom/adapty/ui/internal/text/ConverterSpec;", "defaultConverter", "Lcom/adapty/ui/internal/text/TagConverter;", "resolveConverter", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/text/ConverterSpec;)Lcom/adapty/ui/internal/text/TagConverter;", "", "base", "override", "mergeParams", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "Lcom/adapty/models/AdaptyPeriodUnit;", "targetUnit", "createPricePerPeriodText", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;", "Lcom/adapty/models/AdaptyProductDiscountPhase;", "offer", "createOfferPricePerPeriodText", "(Lcom/adapty/models/AdaptyProductDiscountPhase;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;", "currencyCode", "", "fractionDigitsForCurrency", "(Ljava/lang/String;)I", "Lcom/adapty/models/AdaptyPaywallProduct$Price;", "price", "formatPriceAmount", "(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;", "formatPriceAmountInteger", "formatPriceAmountFraction", "Lcom/adapty/ui/internal/text/TagValueSource;", "tagValues", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "textElementAttrs", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "", "literalOnly", "Lcom/adapty/ui/internal/text/StringWrapper$Str;", "tryResolveInlineTag", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Ljava/util/Map;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Locale;ZLXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "Lcom/adapty/ui/internal/mapping/element/Products;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "tryResolveProductTag", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Ljava/lang/String;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;", "tryResolveCustomTagOrNull", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;", "ignoreMissingCustomTag", "tryResolveMissingTag", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;ZLXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;", "Lcom/adapty/internal/utils/PriceFormatter;", "Lcom/adapty/ui/internal/text/PriceConverter;", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "getCustomTagResolver", "()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "setCustomTagResolver", "(Lcom/adapty/ui/listeners/AdaptyUiTagResolver;)V", "Ljava/util/Locale;", "Lkotlin/jvm/functions/Function2;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TagResolver {
    private AdaptyUiTagResolver customTagResolver;
    private final Locale locale;
    private final Function2 missingTagHandler;
    private final PriceConverter priceConverter;
    private final PriceFormatter priceFormatter;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdaptyPeriodUnit.values().length];
            try {
                iArr[AdaptyPeriodUnit.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptyPeriodUnit.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptyPeriodUnit.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AdaptyProductDiscountPhase.PaymentMode.values().length];
            try {
                iArr2[AdaptyProductDiscountPhase.PaymentMode.FREE_TRIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AdaptyProductDiscountPhase.PaymentMode.PAY_UPFRONT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public TagResolver(PriceFormatter priceFormatter, PriceConverter priceConverter, AdaptyUiTagResolver adaptyUiTagResolver, Locale locale, Function2 function2) {
        AbstractC10379bz0.m10865q(priceFormatter, "priceFormatter");
        AbstractC10379bz0.m10865q(priceConverter, "priceConverter");
        AbstractC10379bz0.m10865q(adaptyUiTagResolver, "customTagResolver");
        AbstractC10379bz0.m10865q(locale, "locale");
        this.priceFormatter = priceFormatter;
        this.priceConverter = priceConverter;
        this.customTagResolver = adaptyUiTagResolver;
        this.locale = locale;
        this.missingTagHandler = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String createOfferPricePerPeriodText(com.adapty.models.AdaptyProductDiscountPhase r10, com.adapty.models.AdaptyPeriodUnit r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            com.adapty.models.AdaptyProductSubscriptionPeriod r1 = r10.getSubscriptionPeriod()
            com.adapty.models.AdaptyPeriodUnit r2 = r1.getUnit()
            com.adapty.models.AdaptyPeriodUnit r3 = com.adapty.models.AdaptyPeriodUnit.DAY
            com.adapty.models.AdaptyPeriodUnit r4 = com.adapty.models.AdaptyPeriodUnit.WEEK
            com.adapty.models.AdaptyPeriodUnit r5 = com.adapty.models.AdaptyPeriodUnit.MONTH
            com.adapty.models.AdaptyPeriodUnit r6 = com.adapty.models.AdaptyPeriodUnit.YEAR
            com.adapty.models.AdaptyPeriodUnit[] r3 = new com.adapty.models.AdaptyPeriodUnit[]{r3, r4, r5, r6}
            java.util.List r3 = p000.Uv2.m7484S(r3)
            boolean r3 = r3.contains(r2)
            if (r3 == 0) goto L23
            goto L24
        L23:
            r2 = r0
        L24:
            if (r2 != 0) goto L27
            return r0
        L27:
            int r1 = r1.getNumberOfUnits()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r3 = r1.intValue()
            if (r3 <= 0) goto L36
            goto L37
        L36:
            r1 = r0
        L37:
            if (r1 == 0) goto Lea
            int r0 = r1.intValue()
            com.adapty.models.AdaptyProductDiscountPhase$PaymentMode r1 = r10.getPaymentMode()
            int[] r3 = com.adapty.ui.internal.text.TagResolver.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r3[r1]
            java.lang.String r3 = "ZERO"
            r4 = 2
            r5 = 1
            if (r1 == r5) goto L68
            if (r1 == r4) goto L5b
            com.adapty.models.AdaptyPaywallProduct$Price r1 = r10.getPrice()
            java.math.BigDecimal r1 = r1.getAmount()
        L59:
            r6 = r5
            goto L6e
        L5b:
            com.adapty.models.AdaptyPaywallProduct$Price r1 = r10.getPrice()
            java.math.BigDecimal r1 = r1.getAmount()
            int r6 = r10.getNumberOfPeriods()
            goto L6e
        L68:
            java.math.BigDecimal r1 = java.math.BigDecimal.ZERO
            p000.AbstractC10379bz0.m10864p(r1, r3)
            goto L59
        L6e:
            java.math.BigDecimal r7 = java.math.BigDecimal.ZERO
            int r8 = r1.compareTo(r7)
            if (r8 != 0) goto L88
            com.adapty.internal.utils.PriceFormatter r11 = r9.priceFormatter
            p000.AbstractC10379bz0.m10864p(r7, r3)
            com.adapty.models.AdaptyPaywallProduct$Price r10 = r10.getPrice()
            java.lang.String r10 = r10.getLocalizedString()
            java.lang.String r10 = r11.format(r7, r10)
            return r10
        L88:
            int[] r3 = com.adapty.ui.internal.text.TagResolver.WhenMappings.$EnumSwitchMapping$0
            int r7 = r11.ordinal()
            r3 = r3[r7]
            r7 = 4
            java.lang.String r8 = "valueOf(...)"
            if (r11 != r2) goto La4
            long r2 = (long) r0
            java.math.BigDecimal r11 = java.math.BigDecimal.valueOf(r2)
            p000.AbstractC10379bz0.m10864p(r11, r8)
            java.math.RoundingMode r0 = java.math.RoundingMode.CEILING
            java.math.BigDecimal r11 = r1.divide(r11, r7, r0)
            goto Lc6
        La4:
            if (r3 != r5) goto Lad
            com.adapty.ui.internal.text.PriceConverter r11 = r9.priceConverter
            java.math.BigDecimal r11 = r11.toDaily(r1, r2, r0)
            goto Lc6
        Lad:
            if (r3 != r4) goto Lb6
            com.adapty.ui.internal.text.PriceConverter r11 = r9.priceConverter
            java.math.BigDecimal r11 = r11.toWeekly(r1, r2, r0)
            goto Lc6
        Lb6:
            r11 = 3
            if (r3 != r11) goto Lc0
            com.adapty.ui.internal.text.PriceConverter r11 = r9.priceConverter
            java.math.BigDecimal r11 = r11.toMonthly(r1, r2, r0)
            goto Lc6
        Lc0:
            com.adapty.ui.internal.text.PriceConverter r11 = r9.priceConverter
            java.math.BigDecimal r11 = r11.toYearly(r1, r2, r0)
        Lc6:
            if (r6 <= r5) goto Ld6
            long r0 = (long) r6
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r0)
            p000.AbstractC10379bz0.m10864p(r0, r8)
            java.math.RoundingMode r1 = java.math.RoundingMode.CEILING
            java.math.BigDecimal r11 = r11.divide(r0, r7, r1)
        Ld6:
            com.adapty.internal.utils.PriceFormatter r0 = r9.priceFormatter
            java.lang.String r1 = "pricePerPeriod"
            p000.AbstractC10379bz0.m10864p(r11, r1)
            com.adapty.models.AdaptyPaywallProduct$Price r10 = r10.getPrice()
            java.lang.String r10 = r10.getLocalizedString()
            java.lang.String r10 = r0.format(r11, r10)
            return r10
        Lea:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.text.TagResolver.createOfferPricePerPeriodText(com.adapty.models.AdaptyProductDiscountPhase, com.adapty.models.AdaptyPeriodUnit):java.lang.String");
    }

    private final String createPricePerPeriodText(AdaptyPaywallProduct product, AdaptyPeriodUnit targetUnit) {
        AdaptyPeriodUnit unit;
        BigDecimal daily;
        AdaptyProductSubscriptionDetails subscriptionDetails = product.getSubscriptionDetails();
        AdaptyProductSubscriptionPeriod subscriptionPeriod = subscriptionDetails != null ? subscriptionDetails.getSubscriptionPeriod() : null;
        AdaptyPaywallProduct.Price price = product.getPrice();
        if (subscriptionPeriod != null && (unit = subscriptionPeriod.getUnit()) != null) {
            if (!Uv2.m7484S(AdaptyPeriodUnit.DAY, AdaptyPeriodUnit.WEEK, AdaptyPeriodUnit.MONTH, AdaptyPeriodUnit.YEAR).contains(unit)) {
                unit = null;
            }
            if (unit != null) {
                Integer valueOf = Integer.valueOf(subscriptionPeriod.getNumberOfUnits());
                if (valueOf.intValue() <= 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    int intValue = valueOf.intValue();
                    String localizedString = price.getLocalizedString();
                    if (unit == targetUnit && intValue == 1) {
                        return localizedString;
                    }
                    int i = WhenMappings.$EnumSwitchMapping$0[targetUnit.ordinal()];
                    if (targetUnit == unit) {
                        BigDecimal amount = price.getAmount();
                        BigDecimal valueOf2 = BigDecimal.valueOf(intValue);
                        AbstractC10379bz0.m10864p(valueOf2, "valueOf(...)");
                        daily = amount.divide(valueOf2, 4, RoundingMode.CEILING);
                    } else {
                        daily = i == 1 ? this.priceConverter.toDaily(price.getAmount(), unit, intValue) : i == 2 ? this.priceConverter.toWeekly(price.getAmount(), unit, intValue) : i == 3 ? this.priceConverter.toMonthly(price.getAmount(), unit, intValue) : this.priceConverter.toYearly(price.getAmount(), unit, intValue);
                    }
                    PriceFormatter priceFormatter = this.priceFormatter;
                    AbstractC10379bz0.m10864p(daily, "pricePerPeriod");
                    return priceFormatter.format(daily, localizedString);
                }
            }
        }
        return null;
    }

    private final String formatPriceAmount(AdaptyPaywallProduct.Price price) {
        int fractionDigitsForCurrency = fractionDigitsForCurrency(price.getCurrencyCode());
        NumberFormat numberFormat = NumberFormat.getInstance(this.locale);
        numberFormat.setMinimumFractionDigits(fractionDigitsForCurrency);
        numberFormat.setMaximumFractionDigits(fractionDigitsForCurrency);
        numberFormat.setGroupingUsed(true);
        String format = numberFormat.format(price.getAmount());
        AbstractC10379bz0.m10864p(format, "formatter.format(price.amount)");
        return format;
    }

    private final String formatPriceAmountFraction(AdaptyPaywallProduct.Price price) {
        int fractionDigitsForCurrency = fractionDigitsForCurrency(price.getCurrencyCode());
        if (fractionDigitsForCurrency <= 0) {
            return null;
        }
        BigDecimal pow = BigDecimal.TEN.pow(fractionDigitsForCurrency);
        String bigInteger = price.getAmount().multiply(pow).setScale(0, RoundingMode.HALF_UP).toBigInteger().abs().mod(pow.toBigInteger()).toString();
        AbstractC10379bz0.m10864p(bigInteger, "fraction.toString()");
        return AbstractC13814x12.m35604P0(fractionDigitsForCurrency, bigInteger);
    }

    private final String formatPriceAmountInteger(AdaptyPaywallProduct.Price price) {
        NumberFormat numberFormat = NumberFormat.getInstance(this.locale);
        numberFormat.setMaximumFractionDigits(0);
        numberFormat.setRoundingMode(RoundingMode.DOWN);
        numberFormat.setGroupingUsed(true);
        String format = numberFormat.format(price.getAmount());
        AbstractC10379bz0.m10864p(format, "formatter.format(price.amount)");
        return format;
    }

    private final int fractionDigitsForCurrency(String currencyCode) {
        try {
            return Currency.getInstance(currencyCode).getDefaultFractionDigits();
        } catch (Exception unused) {
            return 2;
        }
    }

    private final Map<String, Object> mergeParams(Map<String, ? extends Object> base, Map<String, ? extends Object> override) {
        return (base == null || base.isEmpty()) ? override : (override == null || override.isEmpty()) ? base : AbstractC10949fW0.m29441n0(base, override);
    }

    private final TagConverter resolveConverter(AdaptyUI.FlowConfiguration.RichText.Item.Tag item, ConverterSpec defaultConverter) {
        Map<String, Object> mergeParams;
        String converterName = item.getConverterName();
        if (converterName == null) {
            converterName = defaultConverter != null ? defaultConverter.getName() : null;
            if (converterName == null) {
                return null;
            }
        }
        if (item.getConverterName() != null) {
            mergeParams = item.getConverterParams$adapty_ui_release();
        } else {
            mergeParams = mergeParams(defaultConverter != null ? defaultConverter.getParams() : null, item.getConverterParams$adapty_ui_release());
        }
        return TagConverter.INSTANCE.fromJson(new ConverterSpec(converterName, mergeParams));
    }

    public final AdaptyUiTagResolver getCustomTagResolver() {
        return this.customTagResolver;
    }

    public final void setCustomTagResolver(AdaptyUiTagResolver adaptyUiTagResolver) {
        AbstractC10379bz0.m10865q(adaptyUiTagResolver, "<set-?>");
        this.customTagResolver = adaptyUiTagResolver;
    }

    public final StringWrapper.Str tryResolveCustomTagOrNull(AdaptyUI.FlowConfiguration.RichText.Item.Tag tag, BaseTextElement.Attributes attributes, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(tag, "item");
        AbstractC10379bz0.m10865q(map, ViewConfigurationMapper.ASSETS);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1218045752);
        String replacement = this.customTagResolver.replacement(tag.getTag());
        if (replacement == null) {
            c6548fC.m29367p(false);
            return null;
        }
        AdaptyUI.FlowConfiguration.RichText.Attributes attrs = tag.getAttrs();
        StringWrapper.Str str = new StringWrapper.Str(replacement, attrs != null ? ComposeTextAttrs.INSTANCE.from(attrs, attributes, map, c6548fC, 3656) : null, tag.getActions$adapty_ui_release());
        c6548fC.m29367p(false);
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r7 == null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.ui.internal.text.StringWrapper.Str tryResolveInlineTag(com.adapty.ui.AdaptyUI.FlowConfiguration.RichText.Item.Tag r3, java.util.Map<java.lang.String, ? extends com.adapty.p007ui.internal.text.TagValueSource> r4, com.adapty.ui.internal.ui.element.BaseTextElement.Attributes r5, java.util.Map<java.lang.String, ? extends com.adapty.ui.AdaptyUI.FlowConfiguration.Asset> r6, java.util.Locale r7, boolean r8, p000.InterfaceC1537XB r9, int r10) {
        /*
            r2 = this;
            java.lang.String r10 = "item"
            p000.AbstractC10379bz0.m10865q(r3, r10)
            java.lang.String r10 = "assets"
            p000.AbstractC10379bz0.m10865q(r6, r10)
            java.lang.String r10 = "locale"
            p000.AbstractC10379bz0.m10865q(r7, r10)
            fC r9 = (p000.C6548fC) r9
            r10 = 812459982(0x306d27ce, float:8.6276664E-10)
            r9.m29338Z(r10)
            r10 = 0
            r0 = 0
            if (r4 == 0) goto L27
            java.lang.String r1 = r3.getTag()
            java.lang.Object r4 = r4.get(r1)
            com.adapty.ui.internal.text.TagValueSource r4 = (com.adapty.p007ui.internal.text.TagValueSource) r4
            if (r4 != 0) goto L2a
        L27:
            r8 = r9
            goto L99
        L2a:
            boolean r1 = r4 instanceof com.adapty.ui.internal.text.TagValueSource.Literal
            if (r1 == r8) goto L32
            r9.m29367p(r10)
            return r0
        L32:
            java.lang.Object r8 = com.adapty.p007ui.internal.text.TagValueSourceKt.resolve(r4, r9, r10)
            if (r8 == 0) goto L5c
            boolean r1 = r4 instanceof com.adapty.ui.internal.text.TagValueSource.Binding
            if (r1 == 0) goto L42
            boolean r1 = r8 instanceof java.lang.String
            if (r1 == 0) goto L42
            r1 = r0
            goto L4a
        L42:
            com.adapty.ui.internal.text.ConverterSpec r1 = r4.getDefaultConverter()
            com.adapty.ui.internal.text.TagConverter r1 = r2.resolveConverter(r3, r1)
        L4a:
            if (r1 == 0) goto L51
            java.lang.String r7 = r1.format(r8, r7)
            goto L55
        L51:
            java.lang.String r7 = com.adapty.p007ui.internal.text.TagResolverKt.access$toTagString(r8)
        L55:
            if (r7 != 0) goto L58
            goto L5c
        L58:
            r1 = r7
            r7 = r6
            r6 = r5
            goto L7b
        L5c:
            boolean r4 = r4 instanceof com.adapty.ui.internal.text.TagValueSource.Binding
            if (r4 == 0) goto L63
            com.adapty.ui.internal.text.MissingTagKind r4 = com.adapty.p007ui.internal.text.MissingTagKind.EMPTY_VARIABLE
            goto L65
        L63:
            com.adapty.ui.internal.text.MissingTagKind r4 = com.adapty.p007ui.internal.text.MissingTagKind.UNKNOWN_TAG
        L65:
            kotlin.jvm.functions.Function2 r7 = r2.missingTagHandler
            if (r7 == 0) goto L75
            java.lang.String r8 = r3.getTag()
            java.lang.Object r4 = r7.invoke(r8, r4)
            java.lang.String r4 = (java.lang.String) r4
            r7 = r4
            goto L76
        L75:
            r7 = r0
        L76:
            if (r7 != 0) goto L58
            java.lang.String r7 = ""
            goto L58
        L7b:
            com.adapty.ui.AdaptyUI$FlowConfiguration$RichText$Attributes r5 = r3.getAttrs()
            if (r5 != 0) goto L83
            r8 = r9
            goto L8c
        L83:
            com.adapty.ui.internal.text.ComposeTextAttrs$Companion r4 = com.adapty.p007ui.internal.text.ComposeTextAttrs.INSTANCE
            r8 = r9
            r9 = 3656(0xe48, float:5.123E-42)
            com.adapty.ui.internal.text.ComposeTextAttrs r0 = r4.from(r5, r6, r7, r8, r9)
        L8c:
            java.util.List r3 = r3.getActions$adapty_ui_release()
            com.adapty.ui.internal.text.StringWrapper$Str r4 = new com.adapty.ui.internal.text.StringWrapper$Str
            r4.<init>(r1, r0, r3)
            r8.m29367p(r10)
            return r4
        L99:
            r8.m29367p(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.text.TagResolver.tryResolveInlineTag(com.adapty.ui.AdaptyUI$FlowConfiguration$RichText$Item$Tag, java.util.Map, com.adapty.ui.internal.ui.element.BaseTextElement$Attributes, java.util.Map, java.util.Locale, boolean, XB, int):com.adapty.ui.internal.text.StringWrapper$Str");
    }

    public final StringWrapper.Str tryResolveMissingTag(AdaptyUI.FlowConfiguration.RichText.Item.Tag tag, BaseTextElement.Attributes attributes, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(tag, "item");
        AbstractC10379bz0.m10865q(map, ViewConfigurationMapper.ASSETS);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1320554277);
        if (!z) {
            StringWrapper.Str custom_tag_not_found = StringWrapper.INSTANCE.getCUSTOM_TAG_NOT_FOUND();
            c6548fC.m29367p(false);
            return custom_tag_not_found;
        }
        Function2 function2 = this.missingTagHandler;
        String str = function2 != null ? (String) function2.invoke(tag.getTag(), MissingTagKind.UNKNOWN_TAG) : null;
        if (str == null) {
            StringWrapper.Str empty = StringWrapper.INSTANCE.getEMPTY();
            c6548fC.m29367p(false);
            return empty;
        }
        AdaptyUI.FlowConfiguration.RichText.Attributes attrs = tag.getAttrs();
        StringWrapper.Str str2 = new StringWrapper.Str(str, attrs != null ? ComposeTextAttrs.INSTANCE.from(attrs, attributes, map, c6548fC, 3656) : null, tag.getActions$adapty_ui_release());
        c6548fC.m29367p(false);
        return str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final StringWrapper.Str tryResolveProductTag(AdaptyUI.FlowConfiguration.RichText.Item.Tag tag, String str, BaseTextElement.Attributes attributes, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, Map<String, AdaptyPaywallProduct> map2, InterfaceC1537XB interfaceC1537XB, int i) {
        String str2;
        AdaptyPaywallProduct.Price price;
        AbstractC10379bz0.m10865q(tag, "item");
        AbstractC10379bz0.m10865q(map, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(map2, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(161125597);
        if (!ProductTags.INSTANCE.getAll().contains(tag.getTag())) {
            c6548fC.m29367p(false);
            return null;
        }
        if (str == null) {
            str = "";
        }
        AdaptyPaywallProduct adaptyPaywallProduct = map2.get(str);
        if (adaptyPaywallProduct == null) {
            StringWrapper.Str product_not_found = StringWrapper.INSTANCE.getPRODUCT_NOT_FOUND();
            c6548fC.m29367p(false);
            return product_not_found;
        }
        AdaptyProductDiscountPhase firstDiscountOfferOrNull = UtilsKt.firstDiscountOfferOrNull(adaptyPaywallProduct);
        String tag2 = tag.getTag();
        switch (tag2.hashCode()) {
            case -1787025567:
                if (tag2.equals(ProductTags.offerPricePerDay)) {
                    str2 = createOfferPricePerPeriodText(firstDiscountOfferOrNull, AdaptyPeriodUnit.DAY);
                    break;
                }
                str2 = "";
                break;
            case -1542612946:
                if (tag2.equals(ProductTags.priceAmount)) {
                    str2 = formatPriceAmount(adaptyPaywallProduct.getPrice());
                    break;
                }
                str2 = "";
                break;
            case -1185792499:
                if (tag2.equals(ProductTags.priceAmountInteger)) {
                    str2 = formatPriceAmountInteger(adaptyPaywallProduct.getPrice());
                    break;
                }
                str2 = "";
                break;
            case -512188058:
                if (tag2.equals(ProductTags.offerPrice)) {
                    if (firstDiscountOfferOrNull != null && (price = firstDiscountOfferOrNull.getPrice()) != null) {
                        str2 = price.getLocalizedString();
                        break;
                    }
                    str2 = null;
                    break;
                }
                str2 = "";
                break;
            case -374682588:
                if (tag2.equals(ProductTags.pricePerDay)) {
                    str2 = createPricePerPeriodText(adaptyPaywallProduct, AdaptyPeriodUnit.DAY);
                    break;
                }
                str2 = "";
                break;
            case -328687885:
                if (tag2.equals(ProductTags.priceAmountFraction)) {
                    str2 = formatPriceAmountFraction(adaptyPaywallProduct.getPrice());
                    break;
                }
                str2 = "";
                break;
            case -40443557:
                if (tag2.equals(ProductTags.currencyCode)) {
                    str2 = adaptyPaywallProduct.getPrice().getCurrencyCode();
                    break;
                }
                str2 = "";
                break;
            case 76396841:
                if (tag2.equals(ProductTags.price)) {
                    str2 = adaptyPaywallProduct.getPrice().getLocalizedString();
                    break;
                }
                str2 = "";
                break;
            case 79833656:
                if (tag2.equals(ProductTags.title)) {
                    str2 = adaptyPaywallProduct.getLocalizedTitle();
                    break;
                }
                str2 = "";
                break;
            case 256016774:
                if (tag2.equals(ProductTags.currencySymbol)) {
                    str2 = adaptyPaywallProduct.getPrice().getCurrencySymbol();
                    break;
                }
                str2 = "";
                break;
            case 428414940:
                if (tag2.equals(ProductTags.description)) {
                    str2 = adaptyPaywallProduct.getLocalizedDescription();
                    break;
                }
                str2 = "";
                break;
            case 437351599:
                if (tag2.equals(ProductTags.offerPricePerWeek)) {
                    str2 = createOfferPricePerPeriodText(firstDiscountOfferOrNull, AdaptyPeriodUnit.WEEK);
                    break;
                }
                str2 = "";
                break;
            case 437411064:
                if (tag2.equals(ProductTags.offerPricePerYear)) {
                    str2 = createOfferPricePerPeriodText(firstDiscountOfferOrNull, AdaptyPeriodUnit.YEAR);
                    break;
                }
                str2 = "";
                break;
            case 664069381:
                if (tag2.equals(ProductTags.offerPricePerMonth)) {
                    str2 = createOfferPricePerPeriodText(firstDiscountOfferOrNull, AdaptyPeriodUnit.MONTH);
                    break;
                }
                str2 = "";
                break;
            case 716006664:
                if (tag2.equals(ProductTags.pricePerMonth)) {
                    str2 = createPricePerPeriodText(adaptyPaywallProduct, AdaptyPeriodUnit.MONTH);
                    break;
                }
                str2 = "";
                break;
            case 1119361827:
                if (tag2.equals(ProductTags.subscriptionPeriod)) {
                    AdaptyProductSubscriptionDetails subscriptionDetails = adaptyPaywallProduct.getSubscriptionDetails();
                    if (subscriptionDetails != null) {
                        str2 = subscriptionDetails.getLocalizedSubscriptionPeriod();
                        break;
                    }
                    str2 = null;
                    break;
                }
                str2 = "";
                break;
            case 1270310988:
                if (tag2.equals(ProductTags.pricePerWeek)) {
                    str2 = createPricePerPeriodText(adaptyPaywallProduct, AdaptyPeriodUnit.WEEK);
                    break;
                }
                str2 = "";
                break;
            case 1270370453:
                if (tag2.equals(ProductTags.pricePerYear)) {
                    str2 = createPricePerPeriodText(adaptyPaywallProduct, AdaptyPeriodUnit.YEAR);
                    break;
                }
                str2 = "";
                break;
            case 1290307876:
                if (tag2.equals(ProductTags.offerPeriod)) {
                    if (firstDiscountOfferOrNull != null) {
                        str2 = firstDiscountOfferOrNull.getLocalizedSubscriptionPeriod();
                        break;
                    }
                    str2 = null;
                    break;
                }
                str2 = "";
                break;
            case 1607233366:
                if (tag2.equals(ProductTags.offerNumberOfPeriods)) {
                    if (firstDiscountOfferOrNull != null) {
                        str2 = firstDiscountOfferOrNull.getLocalizedNumberOfPeriods();
                        break;
                    }
                    str2 = null;
                    break;
                }
                str2 = "";
                break;
            default:
                str2 = "";
                break;
        }
        String str3 = str2 != null ? str2 : "";
        AdaptyUI.FlowConfiguration.RichText.Attributes attrs = tag.getAttrs();
        StringWrapper.Str str4 = new StringWrapper.Str(str3, attrs != null ? ComposeTextAttrs.INSTANCE.from(attrs, attributes, map, c6548fC, 3656) : null, tag.getActions$adapty_ui_release());
        c6548fC.m29367p(false);
        return str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ TagResolver(com.adapty.internal.utils.PriceFormatter r7, com.adapty.p007ui.internal.text.PriceConverter r8, com.adapty.p007ui.listeners.AdaptyUiTagResolver r9, java.util.Locale r10, kotlin.jvm.functions.Function2 r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r6 = this;
            r13 = r12 & 8
            if (r13 == 0) goto Ld
            java.util.Locale r10 = java.util.Locale.getDefault()
            java.lang.String r13 = "getDefault()"
            p000.AbstractC10379bz0.m10864p(r10, r13)
        Ld:
            r4 = r10
            r10 = r12 & 16
            if (r10 == 0) goto L13
            r11 = 0
        L13:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.text.TagResolver.<init>(com.adapty.internal.utils.PriceFormatter, com.adapty.ui.internal.text.PriceConverter, com.adapty.ui.listeners.AdaptyUiTagResolver, java.util.Locale, kotlin.jvm.functions.Function2, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

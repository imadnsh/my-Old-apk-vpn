package com.adapty.internal.utils;

import android.content.Context;
import androidx.media3.common.C1848C;
import com.adapty.C2043R;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory;
import com.adapty.internal.data.models.ProductDto;
import com.adapty.internal.data.models.PurchaseRecordModel;
import com.adapty.internal.data.models.RestoreProductInfo;
import com.adapty.internal.data.models.SyncedPurchase;
import com.adapty.internal.data.models.requests.PurchasedProductDetails;
import com.adapty.internal.domain.models.BackendProduct;
import com.adapty.internal.domain.models.ProductType;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPeriodUnit;
import com.adapty.models.AdaptyProductDiscountPhase;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.models.AdaptyProductSubscriptionPeriod;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.ImmutableList;
import com.android.billingclient.api.ProductDetails;
import com.vungle.ads.internal.protos.Sdk;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13186t92;
import p000.AbstractC13386uQ1;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.B70;
import p000.C10265bG1;
import p000.C10428cG1;
import p000.C1401V9;
import p000.C1691ZX;
import p000.Pd2;

@Metadata(m32049d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\nH\u0002J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0018H\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ<\u0010\u0019\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000eJ6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020 0\b2\u0006\u0010(\u001a\u00020)J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u001e\u0010+\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010-\u001a\u00020.J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000e\u00103\u001a\u0002042\u0006\u00101\u001a\u000202J\u0018\u00105\u001a\n 7*\u0004\u0018\u000106062\u0006\u00108\u001a\u000209H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, m32050d2 = {"Lcom/adapty/internal/utils/ProductMapper;", "", "context", "Landroid/content/Context;", "priceFormatter", "Lcom/adapty/internal/utils/PriceFormatter;", "(Landroid/content/Context;Lcom/adapty/internal/utils/PriceFormatter;)V", "discountPeriodMultipliers", "", "", "", "findCurrentOffer", "Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;", "subOfferDetails", "", "subData", "Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;", "getPeriodNumberOfUnits", "period", "getPeriodUnit", "Lcom/adapty/models/AdaptyPeriodUnit;", "localize", "unit", "numberOfUnits", "Lcom/adapty/models/AdaptyProductSubscriptionPeriod;", AdaptyImmutableMapTypeAdapterFactory.MAP, "Lcom/adapty/internal/domain/models/BackendProduct;", "productDto", "Lcom/adapty/internal/data/models/ProductDto;", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "paywallName", "paywallABTestName", "variationId", "webPurchaseUrl", "productDtos", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "billingInfo", WebPurchaseArgsTypeAdapterFactory.PAYWALL, "Lcom/adapty/models/AdaptyFlowPaywall;", "mapSubscriptionPeriod", "mapToPurchaseableProduct", "Lcom/adapty/internal/domain/models/PurchaseableProduct;", "isOfferPersonalized", "", "mapToRestore", "Lcom/adapty/internal/data/models/RestoreProductInfo;", "purchaseRecord", "Lcom/adapty/internal/data/models/PurchaseRecordModel;", "mapToSyncedPurchase", "Lcom/adapty/internal/data/models/SyncedPurchase;", "priceFromMicros", "Ljava/math/BigDecimal;", "kotlin.jvm.PlatformType", "priceAmountMicros", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProductMapper {
    private final Context context;
    private final Map<String, Integer> discountPeriodMultipliers;
    private final PriceFormatter priceFormatter;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
            try {
                iArr[AdaptyPeriodUnit.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProductMapper(Context context, PriceFormatter priceFormatter) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(priceFormatter, "priceFormatter");
        this.context = context;
        this.priceFormatter = priceFormatter;
        this.discountPeriodMultipliers = AbstractC10949fW0.m29437j0(new Pair("Y", 365), new Pair("M", 30), new Pair("W", 7), new Pair("D", 1));
    }

    private final ProductDetails.SubscriptionOfferDetails findCurrentOffer(List<ProductDetails.SubscriptionOfferDetails> subOfferDetails, BackendProduct.SubscriptionData subData) {
        String basePlanId = subData.getBasePlanId();
        String offerId = subData.getOfferId();
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails = null;
        for (ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 : subOfferDetails) {
            if (AbstractC10379bz0.m10859k(subscriptionOfferDetails2.getBasePlanId(), basePlanId)) {
                if (AbstractC10379bz0.m10859k(subscriptionOfferDetails2.getOfferId(), offerId)) {
                    return subscriptionOfferDetails2;
                }
                if (subscriptionOfferDetails2.getOfferId() == null) {
                    subscriptionOfferDetails = subscriptionOfferDetails2;
                }
            }
        }
        return subscriptionOfferDetails;
    }

    private final int getPeriodNumberOfUnits(String period) {
        Integer num = null;
        if (period.length() != 0) {
            if (AbstractC13814x12.m35600L0(period) == 'D') {
                C10428cG1 c10428cG1 = new C10428cG1("\\d+[a-zA-Z]");
                if (period.length() < 0) {
                    throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + period.length());
                }
                Pd2 m34898o0 = AbstractC13386uQ1.m34898o0(new B70(new C1401V9(29, c10428cG1, period), C10265bG1.f21729b), new ProductMapper$getPeriodNumberOfUnits$1(this));
                Integer num2 = 0;
                Iterator it = m34898o0.f11726a.iterator();
                while (it.hasNext()) {
                    num2 = Integer.valueOf(num2.intValue() + ((Number) m34898o0.f11727b.invoke(it.next())).intValue());
                }
                if (num2.intValue() > 0) {
                    num = num2;
                }
            } else {
                Pattern compile = Pattern.compile("[^0-9]");
                AbstractC10379bz0.m10864p(compile, "compile(...)");
                String replaceAll = compile.matcher(period).replaceAll("");
                AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
                if (replaceAll.length() <= 0) {
                    replaceAll = null;
                }
                if (replaceAll != null) {
                    num = Integer.valueOf(Integer.parseInt(replaceAll));
                }
            }
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final AdaptyPeriodUnit getPeriodUnit(String period) {
        AbstractC10379bz0.m10865q(period, "<this>");
        Character valueOf = period.length() == 0 ? null : Character.valueOf(period.charAt(period.length() - 1));
        return ((valueOf != null && valueOf.charValue() == 'D') || (valueOf != null && valueOf.charValue() == 'd')) ? AdaptyPeriodUnit.DAY : ((valueOf != null && valueOf.charValue() == 'W') || (valueOf != null && valueOf.charValue() == 'w')) ? AdaptyPeriodUnit.WEEK : ((valueOf != null && valueOf.charValue() == 'M') || (valueOf != null && valueOf.charValue() == 'm')) ? AdaptyPeriodUnit.MONTH : ((valueOf != null && valueOf.charValue() == 'Y') || (valueOf != null && valueOf.charValue() == 'y')) ? AdaptyPeriodUnit.YEAR : AdaptyPeriodUnit.UNKNOWN;
    }

    private final String localize(AdaptyProductSubscriptionPeriod period) {
        return localize(period.getUnit(), period.getNumberOfUnits());
    }

    private final AdaptyProductSubscriptionPeriod mapSubscriptionPeriod(String period) {
        AdaptyPeriodUnit periodUnit = getPeriodUnit(period);
        int periodNumberOfUnits = getPeriodNumberOfUnits(period);
        AdaptyPeriodUnit adaptyPeriodUnit = periodNumberOfUnits == 0 ? AdaptyPeriodUnit.UNKNOWN : periodUnit;
        if (periodUnit == AdaptyPeriodUnit.UNKNOWN) {
            periodNumberOfUnits = 0;
        }
        return new AdaptyProductSubscriptionPeriod(adaptyPeriodUnit, periodNumberOfUnits);
    }

    private final BigDecimal priceFromMicros(long priceAmountMicros) {
        Long valueOf = Long.valueOf(priceAmountMicros);
        if (valueOf.longValue() <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            BigDecimal valueOf2 = BigDecimal.valueOf(valueOf.longValue());
            AbstractC10379bz0.m10864p(valueOf2, "valueOf(this)");
            BigDecimal divide = valueOf2.divide(BigDecimal.valueOf(C1848C.MICROS_PER_SECOND));
            if (divide != null) {
                return divide;
            }
        }
        return BigDecimal.ZERO;
    }

    public final List<AdaptyPaywallProduct> map(List<BackendProduct> products, Map<String, ProductDetails> billingInfo, AdaptyFlowPaywall paywall) {
        AbstractC10379bz0.m10865q(products, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        AbstractC10379bz0.m10865q(billingInfo, "billingInfo");
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        ArrayList arrayList = new ArrayList();
        for (BackendProduct backendProduct : products) {
            ProductDetails productDetails = billingInfo.get(backendProduct.getVendorProductId());
            AdaptyPaywallProduct map = productDetails != null ? map(backendProduct, productDetails, paywall.getName(), paywall.getPlacement().getAbTestName(), paywall.getVariationId(), paywall.getWebPurchaseUrl()) : null;
            if (map != null) {
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public final PurchaseableProduct mapToPurchaseableProduct(AdaptyPaywallProduct product, ProductDetails productDetails, boolean isOfferPersonalized) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(productDetails, "productDetails");
        BackendProduct.SubscriptionData subscriptionData = product.getPayloadData().getSubscriptionData();
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
        return new PurchaseableProduct(product.getVendorProductId(), product.getPayloadData().getType(), product.getPayloadData().getPriceAmountMicros(), product.getPayloadData().getCurrencyCode(), product.getVariationId(), (subscriptionOfferDetails == null || subscriptionData == null) ? null : findCurrentOffer(subscriptionOfferDetails, subscriptionData), isOfferPersonalized, productDetails);
    }

    public final RestoreProductInfo mapToRestore(PurchaseRecordModel purchaseRecord, ProductDetails productDetails) {
        AbstractC10379bz0.m10865q(purchaseRecord, "purchaseRecord");
        return new RestoreProductInfo(Boolean.valueOf(AbstractC10379bz0.m10859k(purchaseRecord.getType(), "subs")), (String) AbstractC8207tz.m34797S0(purchaseRecord.getProducts()), purchaseRecord.getPurchaseToken(), productDetails != null ? PurchasedProductDetails.INSTANCE.create(productDetails) : null);
    }

    public final SyncedPurchase mapToSyncedPurchase(PurchaseRecordModel purchaseRecord) {
        AbstractC10379bz0.m10865q(purchaseRecord, "purchaseRecord");
        return new SyncedPurchase(purchaseRecord.getPurchaseToken(), Long.valueOf(purchaseRecord.getPurchaseTime()));
    }

    private final String localize(AdaptyPeriodUnit unit, int numberOfUnits) {
        int i;
        int i2 = WhenMappings.$EnumSwitchMapping$0[unit.ordinal()];
        if (i2 == 1) {
            i = C2043R.plurals.adapty_day;
        } else if (i2 == 2) {
            i = C2043R.plurals.adapty_week;
        } else if (i2 == 3) {
            i = C2043R.plurals.adapty_month;
        } else {
            if (i2 != 4) {
                return "";
            }
            i = C2043R.plurals.adapty_year;
        }
        String quantityString = this.context.getResources().getQuantityString(i, numberOfUnits, Integer.valueOf(numberOfUnits));
        AbstractC10379bz0.m10864p(quantityString, "context.resources.getQua…erOfUnits, numberOfUnits)");
        return quantityString;
    }

    private final AdaptyPaywallProduct map(BackendProduct product, ProductDetails productDetails, String paywallName, String paywallABTestName, String variationId, String webPurchaseUrl) {
        String priceCurrencyCode;
        String formatCurrencySymbol;
        BackendProduct.SubscriptionData subscriptionData;
        long j;
        AdaptyProductSubscriptionDetails adaptyProductSubscriptionDetails;
        String str;
        AdaptyProductSubscriptionDetails.RenewalType renewalType;
        AdaptyProductDiscountPhase.PaymentMode paymentMode;
        String m4812s;
        if (product.getType() instanceof ProductType.Subscription) {
            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
            if (subscriptionOfferDetails == null) {
                Logger logger = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
                if (logger.canLog(adaptyLogLevel.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35202m("Subscription data was not found for the product ", product.getVendorProductId()), logger.getLogExecutor());
                }
                return null;
            }
            BackendProduct.SubscriptionData subscriptionData2 = ((ProductType.Subscription) product.getType()).getSubscriptionData();
            String basePlanId = subscriptionData2.getBasePlanId();
            String offerId = subscriptionData2.getOfferId();
            ProductDetails.SubscriptionOfferDetails findCurrentOffer = findCurrentOffer(subscriptionOfferDetails, subscriptionData2);
            if (findCurrentOffer == null) {
                Logger logger2 = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.ERROR;
                if (logger2.canLog(adaptyLogLevel2.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel2, AbstractC9327Mm1.m4812s("Base plan ", basePlanId, " was not found for the product ", product.getVendorProductId()), logger2.getLogExecutor());
                }
                return null;
            }
            if (findCurrentOffer.getOfferId() == null && offerId != null) {
                Logger logger3 = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel3 = AdaptyLogLevel.WARN;
                if (logger3.canLog(adaptyLogLevel3.value)) {
                    String vendorProductId = product.getVendorProductId();
                    StringBuilder m34593k = AbstractC13186t92.m34593k("Offer ", offerId, " was not found for the base plan ", basePlanId, " for the product ");
                    m34593k.append(vendorProductId);
                    AbstractC0804Lz.m4603t(adaptyLogLevel3, m34593k.toString(), logger3.getLogExecutor());
                }
            }
            List<ProductDetails.PricingPhase> pricingPhaseList = findCurrentOffer.getPricingPhases().getPricingPhaseList();
            AbstractC10379bz0.m10864p(pricingPhaseList, "offer.pricingPhases.pricingPhaseList");
            ProductDetails.PricingPhase pricingPhase = (ProductDetails.PricingPhase) AbstractC8207tz.m34806b1(pricingPhaseList);
            if (pricingPhase == null) {
                Logger logger4 = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel4 = AdaptyLogLevel.ERROR;
                if (logger4.canLog(adaptyLogLevel4.value)) {
                    if (offerId == null) {
                        m4812s = AbstractC8323vk.m35202m("base plan ", basePlanId);
                    } else {
                        m4812s = AbstractC9327Mm1.m4812s("offer ", basePlanId, ":", offerId);
                    }
                    AbstractC0804Lz.m4603t(adaptyLogLevel4, AbstractC9327Mm1.m4812s("Subscription price was not found for the ", m4812s, " for the product ", product.getVendorProductId()), logger4.getLogExecutor());
                }
                return null;
            }
            long priceAmountMicros = pricingPhase.getPriceAmountMicros();
            str = this.priceFormatter.format(pricingPhase);
            priceCurrencyCode = pricingPhase.getPriceCurrencyCode();
            AbstractC10379bz0.m10864p(priceCurrencyCode, "basePriceInfo.priceCurrencyCode");
            formatCurrencySymbol = this.priceFormatter.formatCurrencySymbol(pricingPhase);
            String basePlanId2 = findCurrentOffer.getBasePlanId();
            AbstractC10379bz0.m10864p(basePlanId2, "offer.basePlanId");
            BackendProduct.SubscriptionData subscriptionData3 = new BackendProduct.SubscriptionData(basePlanId2, findCurrentOffer.getOfferId());
            String billingPeriod = pricingPhase.getBillingPeriod();
            AbstractC10379bz0.m10864p(billingPeriod, "basePriceInfo.billingPeriod");
            AdaptyProductSubscriptionPeriod mapSubscriptionPeriod = mapSubscriptionPeriod(billingPeriod);
            List<String> offerTags = findCurrentOffer.getOfferTags();
            AbstractC10379bz0.m10864p(offerTags, "offer.offerTags");
            ImmutableList immutableWithInterop = UtilsKt.immutableWithInterop(offerTags);
            if (pricingPhase.getRecurrenceMode() == 3) {
                renewalType = AdaptyProductSubscriptionDetails.RenewalType.PREPAID;
            } else {
                renewalType = AdaptyProductSubscriptionDetails.RenewalType.AUTORENEWABLE;
            }
            String localize = localize(mapSubscriptionPeriod);
            List<ProductDetails.PricingPhase> pricingPhaseList2 = findCurrentOffer.getPricingPhases().getPricingPhaseList();
            AbstractC10379bz0.m10864p(pricingPhaseList2, "offer.pricingPhases.pricingPhaseList");
            List m34793O0 = AbstractC8207tz.m34793O0(1, pricingPhaseList2);
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m34793O0, 10));
            Iterator it = m34793O0.iterator();
            while (it.hasNext()) {
                ProductDetails.PricingPhase pricingPhase2 = (ProductDetails.PricingPhase) it.next();
                Iterator it2 = it;
                String billingPeriod2 = pricingPhase2.getBillingPeriod();
                String str2 = str;
                AbstractC10379bz0.m10864p(billingPeriod2, "phase.billingPeriod");
                AdaptyProductSubscriptionPeriod mapSubscriptionPeriod2 = mapSubscriptionPeriod(billingPeriod2);
                int billingCycleCount = pricingPhase2.getBillingCycleCount();
                AdaptyProductSubscriptionDetails.RenewalType renewalType2 = renewalType;
                BackendProduct.SubscriptionData subscriptionData4 = subscriptionData3;
                BigDecimal priceFromMicros = priceFromMicros(pricingPhase2.getPriceAmountMicros());
                AbstractC10379bz0.m10864p(priceFromMicros, "priceFromMicros(phase.priceAmountMicros)");
                String format = this.priceFormatter.format(pricingPhase2);
                String str3 = basePlanId;
                String priceCurrencyCode2 = pricingPhase2.getPriceCurrencyCode();
                String str4 = offerId;
                AbstractC10379bz0.m10864p(priceCurrencyCode2, "phase.priceCurrencyCode");
                AdaptyPaywallProduct.Price price = new AdaptyPaywallProduct.Price(priceFromMicros, format, priceCurrencyCode2, formatCurrencySymbol);
                if (pricingPhase2.getPriceAmountMicros() == 0) {
                    paymentMode = AdaptyProductDiscountPhase.PaymentMode.FREE_TRIAL;
                } else {
                    paymentMode = pricingPhase2.getBillingCycleCount() > 1 ? AdaptyProductDiscountPhase.PaymentMode.PAY_AS_YOU_GO : AdaptyProductDiscountPhase.PaymentMode.PAY_UPFRONT;
                }
                arrayList.add(new AdaptyProductDiscountPhase(price, billingCycleCount, paymentMode, localize(mapSubscriptionPeriod2.getUnit(), mapSubscriptionPeriod2.getNumberOfUnits() * billingCycleCount), mapSubscriptionPeriod2, localize(mapSubscriptionPeriod2)));
                it = it2;
                str = str2;
                subscriptionData3 = subscriptionData4;
                renewalType = renewalType2;
                basePlanId = str3;
                offerId = str4;
            }
            BackendProduct.SubscriptionData subscriptionData5 = subscriptionData3;
            adaptyProductSubscriptionDetails = new AdaptyProductSubscriptionDetails(basePlanId, offerId, immutableWithInterop, renewalType, mapSubscriptionPeriod, localize, UtilsKt.immutableWithInterop(arrayList));
            j = priceAmountMicros;
            subscriptionData = subscriptionData5;
        } else {
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
            if (oneTimePurchaseOfferDetails == null) {
                Logger logger5 = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel5 = AdaptyLogLevel.ERROR;
                if (logger5.canLog(adaptyLogLevel5.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel5, AbstractC8323vk.m35202m("In-app data was not found for the product ", product.getVendorProductId()), logger5.getLogExecutor());
                }
                return null;
            }
            long priceAmountMicros2 = oneTimePurchaseOfferDetails.getPriceAmountMicros();
            String format2 = this.priceFormatter.format(oneTimePurchaseOfferDetails);
            priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode();
            AbstractC10379bz0.m10864p(priceCurrencyCode, "inappDetails.priceCurrencyCode");
            formatCurrencySymbol = this.priceFormatter.formatCurrencySymbol(oneTimePurchaseOfferDetails);
            subscriptionData = null;
            j = priceAmountMicros2;
            adaptyProductSubscriptionDetails = null;
            str = format2;
        }
        String str5 = priceCurrencyCode;
        String vendorProductId2 = product.getVendorProductId();
        String name = productDetails.getName();
        AbstractC10379bz0.m10864p(name, "productDetails.name");
        String description = productDetails.getDescription();
        AbstractC10379bz0.m10864p(description, "productDetails.description");
        String accessLevelId = product.getAccessLevelId();
        String declaredProductType = product.getDeclaredProductType();
        BigDecimal priceFromMicros2 = priceFromMicros(j);
        AbstractC10379bz0.m10864p(priceFromMicros2, "priceFromMicros(priceAmountMicros)");
        return new AdaptyPaywallProduct(vendorProductId2, name, description, paywallName, paywallABTestName, variationId, accessLevelId, declaredProductType, new AdaptyPaywallProduct.Price(priceFromMicros2, str, str5, formatCurrencySymbol), adaptyProductSubscriptionDetails, productDetails, webPurchaseUrl, new AdaptyPaywallProduct.Payload(j, str5, product.getType().toString(), subscriptionData, product.getPaywallProductIndex(), product.getId(), product.getFlowProductId()));
    }

    public final List<BackendProduct> map(List<ProductDto> productDtos) {
        AbstractC10379bz0.m10865q(productDtos, "productDtos");
        List<ProductDto> list = productDtos;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(map((ProductDto) it.next()));
        }
        return arrayList;
    }

    public final BackendProduct map(ProductDto productDto) {
        ProductType productType;
        AbstractC10379bz0.m10865q(productDto, "productDto");
        String id = productDto.getId();
        if (id != null) {
            String vendorProductId = productDto.getVendorProductId();
            if (vendorProductId != null) {
                int paywallProductIndex = productDto.getPaywallProductIndex();
                if (productDto.getBasePlanId() != null) {
                    productType = new ProductType.Subscription(new BackendProduct.SubscriptionData(productDto.getBasePlanId(), productDto.getOfferId()));
                } else {
                    productType = AbstractC10379bz0.m10859k(productDto.getProductType(), "consumable") ? ProductType.Consumable.INSTANCE : ProductType.NonConsumable.INSTANCE;
                }
                return new BackendProduct(id, vendorProductId, paywallProductIndex, UtilsKt.orDefault$default(productDto.getTimestamp(), 0L, 1, null), productType, productDto.getAccessLevelId(), productDto.getProductType(), UtilsKt.fromProductType(C1691ZX.f19391b, productDto.getProductType()), productDto.getFlowProductId(), null);
            }
            throw new AdaptyError(null, "vendorProductId in Product should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        throw new AdaptyError(null, "id in Product should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }
}

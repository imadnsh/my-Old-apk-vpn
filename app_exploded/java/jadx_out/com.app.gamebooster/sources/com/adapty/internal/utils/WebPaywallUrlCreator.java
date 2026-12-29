package com.adapty.internal.utils;

import android.net.Uri;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyPaywallProductTypeAdapterFactory;
import com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProductDiscountPhase;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.utils.ImmutableList;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.AbstractC8432xM;
import p000.C11574jI1;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/utils/WebPaywallUrlCreator;", "", "cacheRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "(Lcom/adapty/internal/data/cache/CacheRepository;)V", "buildUri", "Landroid/net/Uri;", "webPurchaseUrl", "", "variationId", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "create", WebPurchaseArgsTypeAdapterFactory.PAYWALL, "Lcom/adapty/models/AdaptyFlowPaywall;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WebPaywallUrlCreator {
    private final CacheRepository cacheRepository;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptyProductDiscountPhase.PaymentMode.values().length];
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.FREE_TRIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.PAY_AS_YOU_GO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.PAY_UPFRONT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WebPaywallUrlCreator(CacheRepository cacheRepository) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        this.cacheRepository = cacheRepository;
    }

    private final Uri buildUri(String webPurchaseUrl, String variationId, AdaptyPaywallProduct product) {
        Object m34972o;
        ImmutableList<AdaptyProductDiscountPhase> introductoryOfferPhases;
        AdaptyProductDiscountPhase adaptyProductDiscountPhase;
        String str;
        try {
            m34972o = Uri.parse(webPurchaseUrl);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (C11574jI1.m31478a(m34972o) != null) {
            throw new AdaptyError(null, "Web purchase URL is invalid", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
        }
        Uri.Builder buildUpon = ((Uri) m34972o).buildUpon();
        buildUpon.appendQueryParameter("adapty_profile_id", this.cacheRepository.getProfileId());
        buildUpon.appendQueryParameter("adapty_variation_id", variationId);
        if (product != null) {
            buildUpon.appendQueryParameter(AdaptyPaywallProductTypeAdapterFactory.ADAPTY_PRODUCT_ID, product.getPayloadData().getAdaptyProductId());
            buildUpon.appendQueryParameter("adapty_chosen_product_idx", String.valueOf(product.getPayloadData().getPaywallProductIndex()));
            AdaptyProductSubscriptionDetails subscriptionDetails = product.getSubscriptionDetails();
            if (subscriptionDetails != null && (introductoryOfferPhases = subscriptionDetails.getIntroductoryOfferPhases()) != null && (adaptyProductDiscountPhase = (AdaptyProductDiscountPhase) AbstractC8207tz.m34796R0(introductoryOfferPhases)) != null) {
                buildUpon.appendQueryParameter("adapty_offer_category", "introductory");
                int i = WhenMappings.$EnumSwitchMapping$0[adaptyProductDiscountPhase.getPaymentMode().ordinal()];
                if (i == 1) {
                    str = FirebaseAnalytics.Param.FREE_TRIAL;
                } else if (i == 2) {
                    str = "pay_as_you_go";
                } else if (i == 3) {
                    str = "pay_up_front";
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "unknown";
                }
                buildUpon.appendQueryParameter("adapty_offer_type", str);
                String name = adaptyProductDiscountPhase.getSubscriptionPeriod().getUnit().name();
                Locale locale = Locale.ENGLISH;
                buildUpon.appendQueryParameter("adapty_offer_period_units", AbstractC8432xM.m35723i(locale, "ENGLISH", name, locale, "this as java.lang.String).toLowerCase(locale)"));
                buildUpon.appendQueryParameter("adapty_offer_number_of_units", String.valueOf(adaptyProductDiscountPhase.getSubscriptionPeriod().getNumberOfUnits()));
            }
        }
        Uri build = buildUpon.build();
        AbstractC10379bz0.m10864p(build, "runCatching { Uri.parse(…   }\n            .build()");
        return build;
    }

    public final Uri create(AdaptyPaywallProduct product) {
        AbstractC10379bz0.m10865q(product, "product");
        String webPurchaseUrl = product.getWebPurchaseUrl();
        if (webPurchaseUrl != null) {
            return buildUri(webPurchaseUrl, product.getVariationId(), product);
        }
        throw new AdaptyError(null, "Web purchase URL is missing", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
    }

    public final Uri create(AdaptyFlowPaywall paywall) {
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        String webPurchaseUrl = paywall.getWebPurchaseUrl();
        if (webPurchaseUrl != null) {
            return buildUri(webPurchaseUrl, paywall.getVariationId(), null);
        }
        throw new AdaptyError(null, "Web purchase URL is missing", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
    }
}

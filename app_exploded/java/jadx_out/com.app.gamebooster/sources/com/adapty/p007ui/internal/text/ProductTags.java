package com.adapty.p007ui.internal.text;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Set;
import kotlin.Metadata;
import p000.AbstractC7626li;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0017\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/text/ProductTags;", "", "()V", "all", "", "", "getAll", "()Ljava/util/Set;", "currencyCode", "currencySymbol", "description", "offerNumberOfPeriods", "offerPeriod", "offerPrice", "offerPricePerDay", "offerPricePerMonth", "offerPricePerWeek", "offerPricePerYear", "price", "priceAmount", "priceAmountFraction", "priceAmountInteger", "pricePerDay", "pricePerMonth", "pricePerWeek", "pricePerYear", "subscriptionPeriod", C5126m4.i.f35925G0, "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class ProductTags {
    public static final ProductTags INSTANCE = new ProductTags();
    public static final String title = "TITLE";
    public static final String description = "DESCRIPTION";
    public static final String price = "PRICE";
    public static final String priceAmount = "PRICE_AMOUNT";
    public static final String priceAmountInteger = "PRICE_AMOUNT_INTEGER";
    public static final String priceAmountFraction = "PRICE_AMOUNT_FRACTION";
    public static final String currencyCode = "CURRENCY_CODE";
    public static final String currencySymbol = "CURRENCY_SYMBOL";
    public static final String subscriptionPeriod = "SUBSCRIPTION_PERIOD";
    public static final String pricePerDay = "PRICE_PER_DAY";
    public static final String pricePerWeek = "PRICE_PER_WEEK";
    public static final String pricePerMonth = "PRICE_PER_MONTH";
    public static final String pricePerYear = "PRICE_PER_YEAR";
    public static final String offerPrice = "OFFER_PRICE";
    public static final String offerPeriod = "OFFER_PERIOD";
    public static final String offerNumberOfPeriods = "OFFER_NUMBER_OF_PERIOD";
    public static final String offerPricePerDay = "OFFER_PRICE_PER_DAY";
    public static final String offerPricePerWeek = "OFFER_PRICE_PER_WEEK";
    public static final String offerPricePerMonth = "OFFER_PRICE_PER_MONTH";
    public static final String offerPricePerYear = "OFFER_PRICE_PER_YEAR";
    private static final Set<String> all = AbstractC7626li.m32280R0(new String[]{title, description, price, priceAmount, priceAmountInteger, priceAmountFraction, currencyCode, currencySymbol, subscriptionPeriod, pricePerDay, pricePerWeek, pricePerMonth, pricePerYear, offerPrice, offerPeriod, offerNumberOfPeriods, offerPricePerDay, offerPricePerWeek, offerPricePerMonth, offerPricePerYear});

    private ProductTags() {
    }

    public final Set<String> getAll() {
        return all;
    }
}

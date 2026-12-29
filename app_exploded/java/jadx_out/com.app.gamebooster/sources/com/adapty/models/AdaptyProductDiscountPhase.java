package com.adapty.models;

import com.adapty.models.AdaptyPaywallProduct;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001eB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/models/AdaptyProductDiscountPhase;", "", "price", "Lcom/adapty/models/AdaptyPaywallProduct$Price;", "numberOfPeriods", "", "paymentMode", "Lcom/adapty/models/AdaptyProductDiscountPhase$PaymentMode;", "localizedNumberOfPeriods", "", "subscriptionPeriod", "Lcom/adapty/models/AdaptyProductSubscriptionPeriod;", "localizedSubscriptionPeriod", "(Lcom/adapty/models/AdaptyPaywallProduct$Price;ILcom/adapty/models/AdaptyProductDiscountPhase$PaymentMode;Ljava/lang/String;Lcom/adapty/models/AdaptyProductSubscriptionPeriod;Ljava/lang/String;)V", "getLocalizedNumberOfPeriods", "()Ljava/lang/String;", "getLocalizedSubscriptionPeriod", "getNumberOfPeriods", "()I", "getPaymentMode", "()Lcom/adapty/models/AdaptyProductDiscountPhase$PaymentMode;", "getPrice", "()Lcom/adapty/models/AdaptyPaywallProduct$Price;", "getSubscriptionPeriod", "()Lcom/adapty/models/AdaptyProductSubscriptionPeriod;", "equals", "", C5266r2.f37146d, "hashCode", "toString", "PaymentMode", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyProductDiscountPhase {
    private final String localizedNumberOfPeriods;
    private final String localizedSubscriptionPeriod;
    private final int numberOfPeriods;
    private final PaymentMode paymentMode;
    private final AdaptyPaywallProduct.Price price;
    private final AdaptyProductSubscriptionPeriod subscriptionPeriod;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/models/AdaptyProductDiscountPhase$PaymentMode;", "", "(Ljava/lang/String;I)V", "PAY_AS_YOU_GO", "PAY_UPFRONT", "FREE_TRIAL", "UNKNOWN", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum PaymentMode {
        PAY_AS_YOU_GO,
        PAY_UPFRONT,
        FREE_TRIAL,
        UNKNOWN
    }

    public AdaptyProductDiscountPhase(AdaptyPaywallProduct.Price price, int i, PaymentMode paymentMode, String str, AdaptyProductSubscriptionPeriod adaptyProductSubscriptionPeriod, String str2) {
        AbstractC10379bz0.m10865q(price, "price");
        AbstractC10379bz0.m10865q(paymentMode, "paymentMode");
        AbstractC10379bz0.m10865q(str, "localizedNumberOfPeriods");
        AbstractC10379bz0.m10865q(adaptyProductSubscriptionPeriod, "subscriptionPeriod");
        AbstractC10379bz0.m10865q(str2, "localizedSubscriptionPeriod");
        this.price = price;
        this.numberOfPeriods = i;
        this.paymentMode = paymentMode;
        this.localizedNumberOfPeriods = str;
        this.subscriptionPeriod = adaptyProductSubscriptionPeriod;
        this.localizedSubscriptionPeriod = str2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyProductDiscountPhase.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyProductDiscountPhase");
        AdaptyProductDiscountPhase adaptyProductDiscountPhase = (AdaptyProductDiscountPhase) other;
        return AbstractC10379bz0.m10859k(this.price, adaptyProductDiscountPhase.price) && this.numberOfPeriods == adaptyProductDiscountPhase.numberOfPeriods && this.paymentMode == adaptyProductDiscountPhase.paymentMode && AbstractC10379bz0.m10859k(this.localizedNumberOfPeriods, adaptyProductDiscountPhase.localizedNumberOfPeriods) && AbstractC10379bz0.m10859k(this.subscriptionPeriod, adaptyProductDiscountPhase.subscriptionPeriod) && AbstractC10379bz0.m10859k(this.localizedSubscriptionPeriod, adaptyProductDiscountPhase.localizedSubscriptionPeriod);
    }

    public final String getLocalizedNumberOfPeriods() {
        return this.localizedNumberOfPeriods;
    }

    public final String getLocalizedSubscriptionPeriod() {
        return this.localizedSubscriptionPeriod;
    }

    public final int getNumberOfPeriods() {
        return this.numberOfPeriods;
    }

    public final PaymentMode getPaymentMode() {
        return this.paymentMode;
    }

    public final AdaptyPaywallProduct.Price getPrice() {
        return this.price;
    }

    public final AdaptyProductSubscriptionPeriod getSubscriptionPeriod() {
        return this.subscriptionPeriod;
    }

    public int hashCode() {
        return this.localizedSubscriptionPeriod.hashCode() + ((this.subscriptionPeriod.hashCode() + AbstractC13186t92.m34585c((this.paymentMode.hashCode() + (((this.price.hashCode() * 31) + this.numberOfPeriods) * 31)) * 31, 31, this.localizedNumberOfPeriods)) * 31);
    }

    public String toString() {
        return "AdaptySubscriptionPhase(price=" + this.price + ", numberOfPeriods=" + this.numberOfPeriods + ", paymentMode=" + this.paymentMode + ", localizedNumberOfPeriods=" + this.localizedNumberOfPeriods + ", subscriptionPeriod=" + this.subscriptionPeriod + ", localizedSubscriptionPeriod=" + this.localizedSubscriptionPeriod + ")";
    }
}

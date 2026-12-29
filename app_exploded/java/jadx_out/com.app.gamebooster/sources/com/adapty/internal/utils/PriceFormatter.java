package com.adapty.internal.utils;

import androidx.media3.common.C1848C;
import com.android.billingclient.api.ProductDetails;
import com.vungle.ads.internal.protos.Sdk;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.C8754Bx0;
import p000.E12;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010'\u001a\u00020\n2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b'\u0010+J\u001d\u0010'\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b'\u0010\u0012J\u0015\u0010\f\u001a\u00020\n2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b\f\u0010(J\u0015\u0010\f\u001a\u00020\n2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b\f\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010,¨\u0006."}, m32050d2 = {"Lcom/adapty/internal/utils/PriceFormatter;", "", "Ljava/text/NumberFormat;", "intNumberFormat", "decimalNumberFormat", "<init>", "(Ljava/text/NumberFormat;Ljava/text/NumberFormat;)V", "Ljava/util/Locale;", "locale", "(Ljava/util/Locale;)V", "", "formattedPrice", "formatCurrencySymbol", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/math/BigDecimal;", "newPriceValue", "originalFormattedPrice", "formatBigDecimal", "(Ljava/math/BigDecimal;Ljava/lang/String;)Ljava/lang/String;", "Ljava/math/BigInteger;", "formatBigInt", "(Ljava/math/BigInteger;Ljava/lang/String;)Ljava/lang/String;", "", "priceMicros", "formatPriceMicrosExcludingZero", "(JLjava/lang/String;)Ljava/lang/String;", "formatPriceMicros", "formattedNumber", "replacePrice", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "LBx0;", "findPriceValueRange", "(Ljava/lang/String;)LBx0;", "", "", "isDirectionMark", "(C)Z", "Lcom/android/billingclient/api/ProductDetails$PricingPhase;", "pricingPhase", "format", "(Lcom/android/billingclient/api/ProductDetails$PricingPhase;)Ljava/lang/String;", "Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;", "oneTimeOfferDetails", "(Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;)Ljava/lang/String;", "Ljava/text/NumberFormat;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PriceFormatter {
    private final NumberFormat decimalNumberFormat;
    private final NumberFormat intNumberFormat;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final BigDecimal DIVIDER = BigDecimal.valueOf(C1848C.MICROS_PER_SECOND);

    @Deprecated
    private static final Set<Character> DIRECTION_MARKS = AbstractC7626li.m32280R0(new Character[]{8207, 8206, 1564});

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/utils/PriceFormatter$Companion;", "", "()V", "DIRECTION_MARKS", "", "", "getDIRECTION_MARKS", "()Ljava/util/Set;", "DIVIDER", "Ljava/math/BigDecimal;", "kotlin.jvm.PlatformType", "getDIVIDER", "()Ljava/math/BigDecimal;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<Character> getDIRECTION_MARKS() {
            return PriceFormatter.DIRECTION_MARKS;
        }

        public final BigDecimal getDIVIDER() {
            return PriceFormatter.DIVIDER;
        }

        private Companion() {
        }
    }

    public PriceFormatter(NumberFormat numberFormat, NumberFormat numberFormat2) {
        AbstractC10379bz0.m10865q(numberFormat, "intNumberFormat");
        AbstractC10379bz0.m10865q(numberFormat2, "decimalNumberFormat");
        this.intNumberFormat = numberFormat;
        this.decimalNumberFormat = numberFormat2;
    }

    private final C8754Bx0 findPriceValueRange(String originalFormattedPrice) {
        int length = originalFormattedPrice.length();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (Character.isDigit(originalFormattedPrice.charAt(i3))) {
                if (i == -1) {
                    i = i3;
                }
                i2 = i3;
            }
        }
        return new C8754Bx0(i, i2, 1);
    }

    private final String formatBigDecimal(BigDecimal newPriceValue, String originalFormattedPrice) {
        String format = this.decimalNumberFormat.format(newPriceValue.setScale(2, RoundingMode.CEILING));
        AbstractC10379bz0.m10864p(format, "formattedNumber");
        return replacePrice(format, originalFormattedPrice);
    }

    private final String formatBigInt(BigInteger newPriceValue, String originalFormattedPrice) {
        String format = this.intNumberFormat.format(newPriceValue);
        AbstractC10379bz0.m10864p(format, "formattedNumber");
        return replacePrice(format, originalFormattedPrice);
    }

    private final String formatPriceMicros(long priceMicros, String originalFormattedPrice) {
        BigDecimal divide = BigDecimal.valueOf(priceMicros).divide(DIVIDER);
        AbstractC10379bz0.m10864p(divide, "priceValue");
        return format(divide, originalFormattedPrice);
    }

    private final String formatPriceMicrosExcludingZero(long priceMicros, String originalFormattedPrice) {
        return priceMicros == 0 ? originalFormattedPrice : formatPriceMicros(priceMicros, originalFormattedPrice);
    }

    private final boolean isDirectionMark(char c) {
        return DIRECTION_MARKS.contains(Character.valueOf(c));
    }

    private final String replacePrice(String formattedNumber, String originalFormattedPrice) {
        C8754Bx0 findPriceValueRange = findPriceValueRange(originalFormattedPrice);
        int i = findPriceValueRange.f62137a;
        int i2 = findPriceValueRange.f62138b;
        if (i > -1) {
            int length = originalFormattedPrice.length();
            if (i <= i2 && i2 < length) {
                String substring = originalFormattedPrice.substring(findPriceValueRange.f62137a, i2 + 1);
                AbstractC10379bz0.m10864p(substring, "substring(...)");
                return E12.m1732s0(originalFormattedPrice, substring, formattedNumber);
            }
        }
        return originalFormattedPrice;
    }

    public final String format(ProductDetails.PricingPhase pricingPhase) {
        AbstractC10379bz0.m10865q(pricingPhase, "pricingPhase");
        long priceAmountMicros = pricingPhase.getPriceAmountMicros();
        String formattedPrice = pricingPhase.getFormattedPrice();
        AbstractC10379bz0.m10864p(formattedPrice, "pricingPhase.formattedPrice");
        return formatPriceMicrosExcludingZero(priceAmountMicros, formattedPrice);
    }

    public final String formatCurrencySymbol(ProductDetails.PricingPhase pricingPhase) {
        AbstractC10379bz0.m10865q(pricingPhase, "pricingPhase");
        String formattedPrice = pricingPhase.getFormattedPrice();
        AbstractC10379bz0.m10864p(formattedPrice, "pricingPhase.formattedPrice");
        return formatCurrencySymbol(formattedPrice);
    }

    public final String formatCurrencySymbol(ProductDetails.OneTimePurchaseOfferDetails oneTimeOfferDetails) {
        AbstractC10379bz0.m10865q(oneTimeOfferDetails, "oneTimeOfferDetails");
        String formattedPrice = oneTimeOfferDetails.getFormattedPrice();
        AbstractC10379bz0.m10864p(formattedPrice, "oneTimeOfferDetails.formattedPrice");
        return formatCurrencySymbol(formattedPrice);
    }

    private final String formatCurrencySymbol(String formattedPrice) {
        CharSequence charSequence;
        C8754Bx0 findPriceValueRange = findPriceValueRange(formattedPrice);
        AbstractC10379bz0.m10865q(formattedPrice, "<this>");
        AbstractC10379bz0.m10865q(findPriceValueRange, "range");
        int i = findPriceValueRange.f62137a;
        int i2 = findPriceValueRange.f62138b + 1;
        if (i2 >= i) {
            if (i2 == i) {
                charSequence = formattedPrice.subSequence(0, formattedPrice.length());
            } else {
                StringBuilder sb = new StringBuilder(formattedPrice.length() - (i2 - i));
                sb.append((CharSequence) formattedPrice, 0, i);
                sb.append((CharSequence) formattedPrice, i2, formattedPrice.length());
                charSequence = sb;
            }
            String obj = charSequence.toString();
            int length = obj.length() - 1;
            int i3 = 0;
            boolean z = false;
            while (i3 <= length) {
                char charAt = obj.charAt(!z ? i3 : length);
                boolean z2 = AbstractC10379bz0.m10830M(charAt) || isDirectionMark(charAt);
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i3++;
                } else {
                    z = true;
                }
            }
            return obj.subSequence(i3, length + 1).toString();
        }
        throw new IndexOutOfBoundsException(GD0.m2525g(i2, "End index (", i, ") is less than start index (", ")."));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PriceFormatter(java.util.Locale r4) {
        /*
            r3 = this;
            java.lang.String r0 = "locale"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.text.NumberFormat r0 = java.text.NumberFormat.getInstance(r4)
            r1 = 0
            r0.setMaximumFractionDigits(r1)
            r1 = 1
            r0.setGroupingUsed(r1)
            java.text.NumberFormat r4 = java.text.NumberFormat.getInstance(r4)
            r2 = 2
            r4.setMinimumFractionDigits(r2)
            r4.setGroupingUsed(r1)
            r3.<init>(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.PriceFormatter.<init>(java.util.Locale):void");
    }

    public final String format(ProductDetails.OneTimePurchaseOfferDetails oneTimeOfferDetails) {
        AbstractC10379bz0.m10865q(oneTimeOfferDetails, "oneTimeOfferDetails");
        long priceAmountMicros = oneTimeOfferDetails.getPriceAmountMicros();
        String formattedPrice = oneTimeOfferDetails.getFormattedPrice();
        AbstractC10379bz0.m10864p(formattedPrice, "oneTimeOfferDetails.formattedPrice");
        return formatPriceMicrosExcludingZero(priceAmountMicros, formattedPrice);
    }

    public final String format(BigDecimal newPriceValue, String originalFormattedPrice) {
        AbstractC10379bz0.m10865q(newPriceValue, "newPriceValue");
        AbstractC10379bz0.m10865q(originalFormattedPrice, "originalFormattedPrice");
        try {
            BigInteger bigIntegerExact = newPriceValue.toBigIntegerExact();
            AbstractC10379bz0.m10864p(bigIntegerExact, "newPriceBigInt");
            return formatBigInt(bigIntegerExact, originalFormattedPrice);
        } catch (ArithmeticException unused) {
            return formatBigDecimal(newPriceValue, originalFormattedPrice);
        }
    }
}

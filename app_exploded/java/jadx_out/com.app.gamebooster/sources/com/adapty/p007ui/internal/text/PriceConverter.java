package com.adapty.p007ui.internal.text;

import com.adapty.models.AdaptyPeriodUnit;
import com.vungle.ads.internal.protos.Sdk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/internal/text/PriceConverter;", "", "()V", "toDaily", "Ljava/math/BigDecimal;", "amount", "unit", "Lcom/adapty/models/AdaptyPeriodUnit;", "numberOfUnits", "", "toMonthly", "toWeekly", "toYearly", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PriceConverter {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptyPeriodUnit.values().length];
            try {
                iArr[AdaptyPeriodUnit.YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptyPeriodUnit.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptyPeriodUnit.WEEK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final BigDecimal toDaily(BigDecimal amount, AdaptyPeriodUnit unit, int numberOfUnits) {
        AbstractC10379bz0.m10865q(amount, "amount");
        AbstractC10379bz0.m10865q(unit, "unit");
        int i = WhenMappings.$EnumSwitchMapping$0[unit.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 365;
        } else if (i == 2) {
            i2 = 30;
        } else if (i == 3) {
            i2 = 7;
        }
        BigDecimal valueOf = BigDecimal.valueOf(i2 * numberOfUnits);
        AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
        BigDecimal divide = amount.divide(valueOf, 4, RoundingMode.CEILING);
        AbstractC10379bz0.m10864p(divide, "amount.divide(divisor, 4, RoundingMode.CEILING)");
        return divide;
    }

    public final BigDecimal toMonthly(BigDecimal amount, AdaptyPeriodUnit unit, int numberOfUnits) {
        BigDecimal valueOf;
        BigDecimal bigDecimal;
        AbstractC10379bz0.m10865q(amount, "amount");
        AbstractC10379bz0.m10865q(unit, "unit");
        int i = WhenMappings.$EnumSwitchMapping$0[unit.ordinal()];
        if (i == 1) {
            valueOf = BigDecimal.valueOf(numberOfUnits * 12);
            AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
            bigDecimal = BigDecimal.ONE;
            AbstractC10379bz0.m10864p(bigDecimal, "ONE");
        } else if (i == 2) {
            valueOf = BigDecimal.valueOf(numberOfUnits);
            AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
            bigDecimal = BigDecimal.ONE;
            AbstractC10379bz0.m10864p(bigDecimal, "ONE");
        } else if (i != 3) {
            valueOf = BigDecimal.valueOf(numberOfUnits);
            AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
            bigDecimal = BigDecimal.valueOf(30);
            AbstractC10379bz0.m10864p(bigDecimal, "valueOf(...)");
        } else {
            valueOf = BigDecimal.valueOf(numberOfUnits * 7);
            AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
            bigDecimal = BigDecimal.valueOf(30);
            AbstractC10379bz0.m10864p(bigDecimal, "valueOf(...)");
        }
        BigDecimal divide = amount.divide(valueOf, 4, RoundingMode.CEILING);
        AbstractC10379bz0.m10864p(divide, "amount.divide(divisor, 4, RoundingMode.CEILING)");
        BigDecimal multiply = divide.multiply(bigDecimal);
        AbstractC10379bz0.m10864p(multiply, "multiply(...)");
        return multiply;
    }

    public final BigDecimal toWeekly(BigDecimal amount, AdaptyPeriodUnit unit, int numberOfUnits) {
        AbstractC10379bz0.m10865q(amount, "amount");
        AbstractC10379bz0.m10865q(unit, "unit");
        if (unit == AdaptyPeriodUnit.DAY) {
            BigDecimal multiply = amount.multiply(new BigDecimal(7));
            BigDecimal valueOf = BigDecimal.valueOf(numberOfUnits);
            AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
            BigDecimal divide = multiply.divide(valueOf, 4, RoundingMode.CEILING);
            AbstractC10379bz0.m10864p(divide, "amount.multiply(BigDecim… 4, RoundingMode.CEILING)");
            return divide;
        }
        if (unit != AdaptyPeriodUnit.MONTH) {
            BigDecimal valueOf2 = BigDecimal.valueOf((WhenMappings.$EnumSwitchMapping$0[unit.ordinal()] == 1 ? 52 : 1) * numberOfUnits);
            AbstractC10379bz0.m10864p(valueOf2, "valueOf(...)");
            BigDecimal divide2 = amount.divide(valueOf2, 4, RoundingMode.CEILING);
            AbstractC10379bz0.m10864p(divide2, "amount.divide(divisor, 4, RoundingMode.CEILING)");
            return divide2;
        }
        BigDecimal multiply2 = amount.multiply(new BigDecimal(7));
        BigDecimal valueOf3 = BigDecimal.valueOf(numberOfUnits * 30);
        AbstractC10379bz0.m10864p(valueOf3, "valueOf(...)");
        BigDecimal divide3 = multiply2.divide(valueOf3, 4, RoundingMode.CEILING);
        AbstractC10379bz0.m10864p(divide3, "amount.multiply(BigDecim… 4, RoundingMode.CEILING)");
        return divide3;
    }

    public final BigDecimal toYearly(BigDecimal amount, AdaptyPeriodUnit unit, int numberOfUnits) {
        AbstractC10379bz0.m10865q(amount, "amount");
        AbstractC10379bz0.m10865q(unit, "unit");
        int i = WhenMappings.$EnumSwitchMapping$0[unit.ordinal()];
        int i2 = i != 1 ? i != 2 ? i != 3 ? 365 : 52 : 12 : 1;
        BigDecimal valueOf = BigDecimal.valueOf(numberOfUnits);
        AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
        BigDecimal valueOf2 = BigDecimal.valueOf(i2);
        AbstractC10379bz0.m10864p(valueOf2, "valueOf(...)");
        BigDecimal divide = amount.divide(valueOf, 4, RoundingMode.CEILING);
        AbstractC10379bz0.m10864p(divide, "amount.divide(divisor, 4, RoundingMode.CEILING)");
        BigDecimal multiply = divide.multiply(valueOf2);
        AbstractC10379bz0.m10864p(multiply, "multiply(...)");
        return multiply;
    }
}

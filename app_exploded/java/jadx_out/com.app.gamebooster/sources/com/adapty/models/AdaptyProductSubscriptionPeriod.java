package com.adapty.models;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/models/AdaptyProductSubscriptionPeriod;", "", "unit", "Lcom/adapty/models/AdaptyPeriodUnit;", "numberOfUnits", "", "(Lcom/adapty/models/AdaptyPeriodUnit;I)V", "getNumberOfUnits", "()I", "getUnit", "()Lcom/adapty/models/AdaptyPeriodUnit;", "equals", "", C5266r2.f37146d, "hashCode", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptyProductSubscriptionPeriod {
    private final int numberOfUnits;
    private final AdaptyPeriodUnit unit;

    public AdaptyProductSubscriptionPeriod(AdaptyPeriodUnit adaptyPeriodUnit, int i) {
        AbstractC10379bz0.m10865q(adaptyPeriodUnit, "unit");
        this.unit = adaptyPeriodUnit;
        this.numberOfUnits = i;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyProductSubscriptionPeriod.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyProductSubscriptionPeriod");
        AdaptyProductSubscriptionPeriod adaptyProductSubscriptionPeriod = (AdaptyProductSubscriptionPeriod) other;
        return this.unit == adaptyProductSubscriptionPeriod.unit && this.numberOfUnits == adaptyProductSubscriptionPeriod.numberOfUnits;
    }

    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    public final AdaptyPeriodUnit getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return (this.unit.hashCode() * 31) + this.numberOfUnits;
    }

    public String toString() {
        return "AdaptyProductSubscriptionPeriod(unit=" + this.unit + ", numberOfUnits=" + this.numberOfUnits + ")";
    }
}

package com.adapty.models;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/models/AdaptyAttributionSource;", "", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyAttributionSource {
    private final String value;
    public static final AdaptyAttributionSource APPLE_ADS = new AdaptyAttributionSource("apple_search_ads");
    public static final AdaptyAttributionSource ADJUST = new AdaptyAttributionSource("adjust");
    public static final AdaptyAttributionSource APPSFLYER = new AdaptyAttributionSource("appsflyer");
    public static final AdaptyAttributionSource BRANCH = new AdaptyAttributionSource("branch");
    public static final AdaptyAttributionSource TENJIN = new AdaptyAttributionSource("tenjin");

    public AdaptyAttributionSource(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        this.value = AbstractC13814x12.m35628n1(str).toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyAttributionSource.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyAttributionSource");
        return AbstractC10379bz0.m10859k(this.value, ((AdaptyAttributionSource) other).value);
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        return this.value;
    }
}

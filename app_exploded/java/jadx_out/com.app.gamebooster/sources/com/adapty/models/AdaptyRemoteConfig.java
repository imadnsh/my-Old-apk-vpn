package com.adapty.models;

import com.adapty.utils.ImmutableMap;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/models/AdaptyRemoteConfig;", "", "locale", "", "jsonString", "dataMap", "Lcom/adapty/utils/ImmutableMap;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ImmutableMap;)V", "getDataMap", "()Lcom/adapty/utils/ImmutableMap;", "getJsonString", "()Ljava/lang/String;", "getLocale", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdaptyRemoteConfig {
    private final ImmutableMap<String, Object> dataMap;
    private final String jsonString;
    private final String locale;

    public AdaptyRemoteConfig(String str, String str2, ImmutableMap<String, Object> immutableMap) {
        AbstractC10379bz0.m10865q(str, "locale");
        AbstractC10379bz0.m10865q(str2, "jsonString");
        AbstractC10379bz0.m10865q(immutableMap, "dataMap");
        this.locale = str;
        this.jsonString = str2;
        this.dataMap = immutableMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyRemoteConfig.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyRemoteConfig");
        AdaptyRemoteConfig adaptyRemoteConfig = (AdaptyRemoteConfig) other;
        return AbstractC10379bz0.m10859k(this.locale, adaptyRemoteConfig.locale) && AbstractC10379bz0.m10859k(this.jsonString, adaptyRemoteConfig.jsonString) && AbstractC10379bz0.m10859k(this.dataMap, adaptyRemoteConfig.dataMap);
    }

    public final ImmutableMap<String, Object> getDataMap() {
        return this.dataMap;
    }

    public final String getJsonString() {
        return this.jsonString;
    }

    public final String getLocale() {
        return this.locale;
    }

    public int hashCode() {
        return this.dataMap.hashCode() + AbstractC13186t92.m34585c(this.locale.hashCode() * 31, 31, this.jsonString);
    }

    public String toString() {
        return "AdaptyRemoteConfig(locale=" + this.locale + ", dataMap=" + this.dataMap + ")";
    }
}

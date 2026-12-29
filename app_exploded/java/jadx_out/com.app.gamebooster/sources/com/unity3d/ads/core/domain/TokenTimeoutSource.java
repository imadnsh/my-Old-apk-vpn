package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/TokenTimeoutSource;", "", "<init>", "(Ljava/lang/String;I)V", "OVERRIDE", "BASE", "DEFAULT", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TokenTimeoutSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TokenTimeoutSource[] $VALUES;
    public static final TokenTimeoutSource OVERRIDE = new TokenTimeoutSource("OVERRIDE", 0);
    public static final TokenTimeoutSource BASE = new TokenTimeoutSource("BASE", 1);
    public static final TokenTimeoutSource DEFAULT = new TokenTimeoutSource("DEFAULT", 2);

    private static final /* synthetic */ TokenTimeoutSource[] $values() {
        return new TokenTimeoutSource[]{OVERRIDE, BASE, DEFAULT};
    }

    static {
        TokenTimeoutSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private TokenTimeoutSource(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TokenTimeoutSource valueOf(String str) {
        return (TokenTimeoutSource) Enum.valueOf(TokenTimeoutSource.class, str);
    }

    public static TokenTimeoutSource[] values() {
        return (TokenTimeoutSource[]) $VALUES.clone();
    }
}

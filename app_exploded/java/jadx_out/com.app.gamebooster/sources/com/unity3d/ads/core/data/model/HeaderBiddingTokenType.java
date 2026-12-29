package com.unity3d.ads.core.data.model;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p000.AbstractC8432xM;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;", "", "<init>", "(Ljava/lang/String;I)V", "FULL", "INIT", "LIMITED", "toString", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class HeaderBiddingTokenType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HeaderBiddingTokenType[] $VALUES;
    public static final HeaderBiddingTokenType FULL = new HeaderBiddingTokenType("FULL", 0);
    public static final HeaderBiddingTokenType INIT = new HeaderBiddingTokenType("INIT", 1);
    public static final HeaderBiddingTokenType LIMITED = new HeaderBiddingTokenType("LIMITED", 2);

    private static final /* synthetic */ HeaderBiddingTokenType[] $values() {
        return new HeaderBiddingTokenType[]{FULL, INIT, LIMITED};
    }

    static {
        HeaderBiddingTokenType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private HeaderBiddingTokenType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HeaderBiddingTokenType valueOf(String str) {
        return (HeaderBiddingTokenType) Enum.valueOf(HeaderBiddingTokenType.class, str);
    }

    public static HeaderBiddingTokenType[] values() {
        return (HeaderBiddingTokenType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        String name = name();
        Locale locale = Locale.ROOT;
        return AbstractC8432xM.m35723i(locale, "ROOT", name, locale, "toLowerCase(...)");
    }
}

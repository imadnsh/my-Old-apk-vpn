package com.unity3d.ads.core.data.model;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/LoadAdType;", "", "<init>", "(Ljava/lang/String;I)V", "FULLSCREEN", "REWARDED_OFFERS", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LoadAdType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoadAdType[] $VALUES;
    public static final LoadAdType FULLSCREEN = new LoadAdType("FULLSCREEN", 0);
    public static final LoadAdType REWARDED_OFFERS = new LoadAdType("REWARDED_OFFERS", 1);

    private static final /* synthetic */ LoadAdType[] $values() {
        return new LoadAdType[]{FULLSCREEN, REWARDED_OFFERS};
    }

    static {
        LoadAdType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private LoadAdType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LoadAdType valueOf(String str) {
        return (LoadAdType) Enum.valueOf(LoadAdType.class, str);
    }

    public static LoadAdType[] values() {
        return (LoadAdType[]) $VALUES.clone();
    }
}

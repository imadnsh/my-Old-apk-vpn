package com.unity3d.ads.core.data.model;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p000.AbstractC8432xM;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0016"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/OperationType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "INITIALIZATION", "LOAD", "LOAD_HEADER_BIDDING", "SHOW", "REFRESH", "AD_VIEWER_REQUEST", "PRIVACY_UPDATE", "INITIALIZATION_COMPLETED", "TRANSACTION_EVENT", "AD_REVENUE_EVENT", "LIFECYCLE_EVENT", "GET_TOKEN", "DIAGNOSTIC_EVENT", "OPERATIVE_EVENT", "UNIVERSAL_EVENT", "toString", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OperationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType UNKNOWN = new OperationType("UNKNOWN", 0);
    public static final OperationType INITIALIZATION = new OperationType("INITIALIZATION", 1);
    public static final OperationType LOAD = new OperationType("LOAD", 2);
    public static final OperationType LOAD_HEADER_BIDDING = new OperationType("LOAD_HEADER_BIDDING", 3);
    public static final OperationType SHOW = new OperationType("SHOW", 4);
    public static final OperationType REFRESH = new OperationType("REFRESH", 5);
    public static final OperationType AD_VIEWER_REQUEST = new OperationType("AD_VIEWER_REQUEST", 6);
    public static final OperationType PRIVACY_UPDATE = new OperationType("PRIVACY_UPDATE", 7);
    public static final OperationType INITIALIZATION_COMPLETED = new OperationType("INITIALIZATION_COMPLETED", 8);
    public static final OperationType TRANSACTION_EVENT = new OperationType("TRANSACTION_EVENT", 9);
    public static final OperationType AD_REVENUE_EVENT = new OperationType("AD_REVENUE_EVENT", 10);
    public static final OperationType LIFECYCLE_EVENT = new OperationType("LIFECYCLE_EVENT", 11);
    public static final OperationType GET_TOKEN = new OperationType("GET_TOKEN", 12);
    public static final OperationType DIAGNOSTIC_EVENT = new OperationType("DIAGNOSTIC_EVENT", 13);
    public static final OperationType OPERATIVE_EVENT = new OperationType("OPERATIVE_EVENT", 14);
    public static final OperationType UNIVERSAL_EVENT = new OperationType("UNIVERSAL_EVENT", 15);

    private static final /* synthetic */ OperationType[] $values() {
        return new OperationType[]{UNKNOWN, INITIALIZATION, LOAD, LOAD_HEADER_BIDDING, SHOW, REFRESH, AD_VIEWER_REQUEST, PRIVACY_UPDATE, INITIALIZATION_COMPLETED, TRANSACTION_EVENT, AD_REVENUE_EVENT, LIFECYCLE_EVENT, GET_TOKEN, DIAGNOSTIC_EVENT, OPERATIVE_EVENT, UNIVERSAL_EVENT};
    }

    static {
        OperationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private OperationType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OperationType valueOf(String str) {
        return (OperationType) Enum.valueOf(OperationType.class, str);
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        String str = super.toString();
        Locale locale = Locale.ROOT;
        return AbstractC8432xM.m35723i(locale, "ROOT", str, locale, "toLowerCase(...)");
    }
}

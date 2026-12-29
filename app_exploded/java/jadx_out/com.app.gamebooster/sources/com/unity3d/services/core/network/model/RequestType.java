package com.unity3d.services.core.network.model;

import com.ironsource.C3335Cc;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/unity3d/services/core/network/model/RequestType;", "", "<init>", "(Ljava/lang/String;I)V", "POST", C3335Cc.f28222a, "HEAD", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RequestType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RequestType[] $VALUES;
    public static final RequestType POST = new RequestType("POST", 0);
    public static final RequestType GET = new RequestType(C3335Cc.f28222a, 1);
    public static final RequestType HEAD = new RequestType("HEAD", 2);

    private static final /* synthetic */ RequestType[] $values() {
        return new RequestType[]{POST, GET, HEAD};
    }

    static {
        RequestType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private RequestType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RequestType valueOf(String str) {
        return (RequestType) Enum.valueOf(RequestType.class, str);
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }
}

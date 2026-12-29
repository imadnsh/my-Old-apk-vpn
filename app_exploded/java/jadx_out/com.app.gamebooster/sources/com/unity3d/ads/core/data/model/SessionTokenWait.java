package com.unity3d.ads.core.data.model;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p000.AbstractC8432xM;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/SessionTokenWait;", "", "<init>", "(Ljava/lang/String;I)V", "STORED", "ARRIVED", "INIT_FINISHED", "DEADLINE", "toString", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SessionTokenWait {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SessionTokenWait[] $VALUES;
    public static final SessionTokenWait STORED = new SessionTokenWait("STORED", 0);
    public static final SessionTokenWait ARRIVED = new SessionTokenWait("ARRIVED", 1);
    public static final SessionTokenWait INIT_FINISHED = new SessionTokenWait("INIT_FINISHED", 2);
    public static final SessionTokenWait DEADLINE = new SessionTokenWait("DEADLINE", 3);

    private static final /* synthetic */ SessionTokenWait[] $values() {
        return new SessionTokenWait[]{STORED, ARRIVED, INIT_FINISHED, DEADLINE};
    }

    static {
        SessionTokenWait[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private SessionTokenWait(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SessionTokenWait valueOf(String str) {
        return (SessionTokenWait) Enum.valueOf(SessionTokenWait.class, str);
    }

    public static SessionTokenWait[] values() {
        return (SessionTokenWait[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        String name = name();
        Locale locale = Locale.ROOT;
        return AbstractC8432xM.m35723i(locale, "ROOT", name, locale, "toLowerCase(...)");
    }
}

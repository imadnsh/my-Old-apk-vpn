package com.applovin.sdk;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.C5651d;
import java.util.Locale;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AppLovinAdSize {
    public static final int SPAN = -1;

    /* renamed from: a */
    private final String f26532a;

    /* renamed from: b */
    private final int f26533b;

    /* renamed from: c */
    private final int f26534c;
    public static final AppLovinAdSize BANNER = new AppLovinAdSize(-1, 50, "BANNER");
    public static final AppLovinAdSize LEADER = new AppLovinAdSize(-1, 90, BrandSafetyUtils.f38780n);
    public static final AppLovinAdSize MREC = new AppLovinAdSize(C5651d.f40912a, 250, BrandSafetyUtils.f38781o);
    public static final AppLovinAdSize INTERSTITIAL = new AppLovinAdSize(-1, -1, BrandSafetyUtils.f38776j);
    public static final AppLovinAdSize NATIVE = new AppLovinAdSize(-1, -1, "NATIVE");

    private AppLovinAdSize(int i, int i2, String str) {
        this.f26533b = i;
        this.f26534c = i2;
        this.f26532a = str;
    }

    public static AppLovinAdSize fromString(String str) {
        if ("BANNER".equalsIgnoreCase(str)) {
            return BANNER;
        }
        if (BrandSafetyUtils.f38781o.equalsIgnoreCase(str)) {
            return MREC;
        }
        if (BrandSafetyUtils.f38780n.equalsIgnoreCase(str)) {
            return LEADER;
        }
        if ("INTERSTITIAL".equalsIgnoreCase(str) || BrandSafetyUtils.f38776j.equalsIgnoreCase(str)) {
            return INTERSTITIAL;
        }
        if ("NATIVE".equalsIgnoreCase(str)) {
            return NATIVE;
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown Ad Size: ", str));
    }

    public int getHeight() {
        return this.f26534c;
    }

    public String getLabel() {
        return this.f26532a.toUpperCase(Locale.ENGLISH);
    }

    public int getWidth() {
        return this.f26533b;
    }

    public String toString() {
        return getLabel();
    }
}

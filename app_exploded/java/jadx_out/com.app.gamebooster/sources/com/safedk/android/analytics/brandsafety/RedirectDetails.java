package com.safedk.android.analytics.brandsafety;

import android.os.SystemClock;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RedirectDetails {

    /* renamed from: a */
    public Long f39065a = Long.valueOf(System.currentTimeMillis());

    /* renamed from: b */
    public Long f39066b = Long.valueOf(SystemClock.elapsedRealtime());

    /* renamed from: c */
    public String f39067c;

    /* renamed from: d */
    public BrandSafetyUtils.AdType f39068d;

    /* renamed from: e */
    public RedirectType f39069e;

    /* renamed from: f */
    public String f39070f;

    /* renamed from: g */
    public String f39071g;

    /* renamed from: h */
    public String f39072h;

    /* renamed from: i */
    public RedirectDetails f39073i;

    public enum RedirectType {
        REDIRECT,
        EXPAND
    }

    public RedirectDetails(String sdkPackageName, BrandSafetyUtils.AdType adType, RedirectType type, String viewAddress, String requestedUrl, String originatedMethod, RedirectDetails previousRedirectDetails) {
        this.f39067c = sdkPackageName;
        this.f39068d = adType;
        this.f39069e = type;
        this.f39070f = viewAddress;
        this.f39071g = requestedUrl;
        this.f39072h = originatedMethod;
        this.f39073i = previousRedirectDetails;
    }

    public String toString() {
        return "RedirectDetails{ " + this.f39066b + ", " + this.f39067c + ", " + this.f39068d + ", " + this.f39069e + ", " + this.f39070f + ", " + this.f39071g + ", " + this.f39072h + " }";
    }
}

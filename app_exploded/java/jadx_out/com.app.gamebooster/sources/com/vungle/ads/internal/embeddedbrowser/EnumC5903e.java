package com.vungle.ads.internal.embeddedbrowser;

import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.RedirectEvent;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum EnumC5903e {
    CLICK_URL(BrandSafetyEvent.f40601a),
    REDIRECT(RedirectEvent.f40724b),
    USER_TAP("user_tap"),
    CUSTOM_SCHEME("custom_scheme"),
    STORE_FALLBACK("store_fallback");


    /* renamed from: a */
    public final String f41730a;

    EnumC5903e(String str) {
        this.f41730a = str;
    }

    /* renamed from: a */
    public final String m27708a() {
        return this.f41730a;
    }
}

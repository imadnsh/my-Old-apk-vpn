package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;

/* renamed from: com.ironsource.sdk.controller.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
class C5324r {

    /* renamed from: a */
    private C5325s f37589a;

    /* renamed from: b */
    private boolean f37590b = false;

    public C5324r(C5325s c5325s) {
        this.f37589a = c5325s;
    }

    @JavascriptInterface
    public String getTokenForMessaging() {
        if (this.f37590b) {
            return "";
        }
        this.f37590b = true;
        return this.f37589a.m23914b();
    }
}

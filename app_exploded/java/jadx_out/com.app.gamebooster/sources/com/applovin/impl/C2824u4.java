package com.applovin.impl;

import android.content.Context;

/* renamed from: com.applovin.impl.u4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2824u4 {

    /* renamed from: a */
    private final String f26029a;

    /* renamed from: b */
    private final String f26030b;

    /* renamed from: c */
    private final boolean f26031c;

    public C2824u4(String str, String str2, Context context) {
        this.f26029a = str.replace("android.permission.", "");
        this.f26030b = str2;
        this.f26031c = AbstractC2710p0.m13651a(str, context);
    }

    /* renamed from: a */
    public String m15283a() {
        return this.f26030b;
    }

    /* renamed from: b */
    public String m15284b() {
        return this.f26029a;
    }

    /* renamed from: c */
    public boolean m15285c() {
        return this.f26031c;
    }
}

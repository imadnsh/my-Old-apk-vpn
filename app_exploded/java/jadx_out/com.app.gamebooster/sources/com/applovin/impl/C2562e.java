package com.applovin.impl;

import java.util.Map;

/* renamed from: com.applovin.impl.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2562e {

    /* renamed from: a */
    private final String f23961a;

    /* renamed from: b */
    private final String f23962b;

    /* renamed from: c */
    private final Map f23963c;

    /* renamed from: d */
    private final boolean f23964d;

    public C2562e(String str, String str2) {
        this(str, str2, null, false);
    }

    /* renamed from: a */
    public String m12120a() {
        return this.f23962b;
    }

    /* renamed from: b */
    public Map m12121b() {
        return this.f23963c;
    }

    /* renamed from: c */
    public String m12122c() {
        return this.f23961a;
    }

    /* renamed from: d */
    public boolean m12123d() {
        return this.f23964d;
    }

    public String toString() {
        return "AdEventPostback{url='" + this.f23961a + "', backupUrl='" + this.f23962b + "', headers='" + this.f23963c + "', shouldFireInWebView='" + this.f23964d + "'}";
    }

    public C2562e(String str, String str2, Map map, boolean z) {
        this.f23961a = str;
        this.f23962b = str2;
        this.f23963c = map;
        this.f23964d = z;
    }
}

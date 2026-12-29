package com.applovin.impl;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2592h {

    /* renamed from: a */
    private final int f24227a;

    /* renamed from: b */
    private final int f24228b;

    /* renamed from: c */
    private final int f24229c;

    /* renamed from: d */
    private final int f24230d;

    public C2592h(int i, int i2, int i3, int i4) {
        this.f24227a = i;
        this.f24228b = i2;
        this.f24229c = i3;
        this.f24230d = i4;
    }

    /* renamed from: a */
    public boolean m12459a(Object obj) {
        return obj instanceof C2592h;
    }

    /* renamed from: b */
    public int m12460b() {
        return this.f24229c;
    }

    /* renamed from: c */
    public int m12461c() {
        return this.f24228b;
    }

    /* renamed from: d */
    public int m12462d() {
        return this.f24227a;
    }

    /* renamed from: e */
    public Map m12463e() {
        HashMap hashMap = new HashMap(4);
        hashMap.put("asr_num", Integer.valueOf(this.f24227a));
        hashMap.put("air_num", Integer.valueOf(this.f24228b));
        hashMap.put("fsr_num", Integer.valueOf(this.f24229c));
        hashMap.put("fir_num", Integer.valueOf(this.f24230d));
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2592h)) {
            return false;
        }
        C2592h c2592h = (C2592h) obj;
        return c2592h.m12459a(this) && m12462d() == c2592h.m12462d() && m12461c() == c2592h.m12461c() && m12460b() == c2592h.m12460b() && m12458a() == c2592h.m12458a();
    }

    public int hashCode() {
        return m12458a() + ((m12460b() + ((m12461c() + ((m12462d() + 59) * 59)) * 59)) * 59);
    }

    public String toString() {
        return "AdRequestNumberInfo(adUnitSessionAdRequestNumber=" + m12462d() + ", adUnitInstallAdRequestNumber=" + m12461c() + ", adFormatSessionAdRequestNumber=" + m12460b() + ", adFormatInstallAdRequestNumber=" + m12458a() + ")";
    }

    /* renamed from: a */
    public int m12458a() {
        return this.f24230d;
    }
}

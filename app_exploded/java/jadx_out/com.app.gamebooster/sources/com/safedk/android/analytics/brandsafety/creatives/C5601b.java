package com.safedk.android.analytics.brandsafety.creatives;

import android.os.Bundle;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5601b {

    /* renamed from: a */
    private Bundle f39446a = new Bundle();

    /* renamed from: a */
    public boolean m25994a(AdNetworkConfiguration adNetworkConfiguration) {
        return this.f39446a.containsKey(adNetworkConfiguration.name());
    }

    /* renamed from: b */
    public boolean m25998b(AdNetworkConfiguration adNetworkConfiguration) {
        return this.f39446a.getBoolean(adNetworkConfiguration.name());
    }

    /* renamed from: a */
    public boolean m25995a(AdNetworkConfiguration adNetworkConfiguration, boolean z) {
        return this.f39446a.getBoolean(adNetworkConfiguration.name(), z);
    }

    /* renamed from: c */
    public String m25999c(AdNetworkConfiguration adNetworkConfiguration) {
        return this.f39446a.getString(adNetworkConfiguration.name());
    }

    /* renamed from: a */
    public String m25991a(AdNetworkConfiguration adNetworkConfiguration, String str) {
        return this.f39446a.getString(adNetworkConfiguration.name(), str);
    }

    /* renamed from: d */
    public float m26000d(AdNetworkConfiguration adNetworkConfiguration) {
        return this.f39446a.getFloat(adNetworkConfiguration.name());
    }

    /* renamed from: e */
    public long m26001e(AdNetworkConfiguration adNetworkConfiguration) {
        return this.f39446a.getLong(adNetworkConfiguration.name());
    }

    /* renamed from: b */
    public void m25997b(AdNetworkConfiguration adNetworkConfiguration, boolean z) {
        this.f39446a.putBoolean(adNetworkConfiguration.name(), z);
    }

    /* renamed from: b */
    public void m25996b(AdNetworkConfiguration adNetworkConfiguration, String str) {
        this.f39446a.putString(adNetworkConfiguration.name(), str);
    }

    /* renamed from: a */
    public void m25992a(AdNetworkConfiguration adNetworkConfiguration, float f) {
        this.f39446a.putFloat(adNetworkConfiguration.name(), f);
    }

    /* renamed from: a */
    public void m25993a(AdNetworkConfiguration adNetworkConfiguration, long j) {
        this.f39446a.putLong(adNetworkConfiguration.name(), j);
    }

    public String toString() {
        return this.f39446a.toString();
    }
}

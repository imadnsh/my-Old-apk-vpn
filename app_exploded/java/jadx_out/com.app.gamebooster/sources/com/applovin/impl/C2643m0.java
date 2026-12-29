package com.applovin.impl;

import com.applovin.sdk.AppLovinSdkConfiguration;

/* renamed from: com.applovin.impl.m0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2643m0 {

    /* renamed from: a */
    private final AppLovinSdkConfiguration.ConsentFlowUserGeography f24744a;

    public C2643m0(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography) {
        this.f24744a = consentFlowUserGeography;
    }

    /* renamed from: a */
    public boolean m12969a(Object obj) {
        return obj instanceof C2643m0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2643m0)) {
            return false;
        }
        C2643m0 c2643m0 = (C2643m0) obj;
        if (!c2643m0.m12969a(this)) {
            return false;
        }
        AppLovinSdkConfiguration.ConsentFlowUserGeography m12968a = m12968a();
        AppLovinSdkConfiguration.ConsentFlowUserGeography m12968a2 = c2643m0.m12968a();
        return m12968a != null ? m12968a.equals(m12968a2) : m12968a2 == null;
    }

    public int hashCode() {
        AppLovinSdkConfiguration.ConsentFlowUserGeography m12968a = m12968a();
        return (m12968a == null ? 43 : m12968a.hashCode()) + 59;
    }

    public String toString() {
        return "CmpAdapterParameters(debugUserGeography=" + m12968a() + ")";
    }

    /* renamed from: a */
    public AppLovinSdkConfiguration.ConsentFlowUserGeography m12968a() {
        return this.f24744a;
    }
}

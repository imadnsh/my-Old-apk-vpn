package com.speedchecker.android.sdk.Models.Netflix;

import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NetflixClient {

    @JQ1("asn")
    private String asn;

    /* renamed from: ip */
    @JQ1("ip")
    private String f41259ip;

    @JQ1("isp")
    private String isp;

    public String getAsn() {
        return this.asn;
    }

    public String getIp() {
        return this.f41259ip;
    }

    public String getIsp() {
        return this.isp;
    }

    public void setAsn(String str) {
        this.asn = str;
    }

    public void setIp(String str) {
        this.f41259ip = str;
    }

    public void setIsp(String str) {
        this.isp = str;
    }
}

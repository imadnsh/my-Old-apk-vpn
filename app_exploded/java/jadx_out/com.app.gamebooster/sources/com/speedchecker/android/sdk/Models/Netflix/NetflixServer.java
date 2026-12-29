package com.speedchecker.android.sdk.Models.Netflix;

import com.google.firebase.analytics.FirebaseAnalytics;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NetflixServer {

    @JQ1(FirebaseAnalytics.Param.LOCATION)
    private NetflixServerLocation location;

    @JQ1("name")
    private String name;

    @JQ1("url")
    private String url;

    public NetflixServerLocation getLocation() {
        return this.location;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public void setLocation(NetflixServerLocation netflixServerLocation) {
        this.location = netflixServerLocation;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}

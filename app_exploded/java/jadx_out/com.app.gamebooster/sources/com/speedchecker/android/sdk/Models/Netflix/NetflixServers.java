package com.speedchecker.android.sdk.Models.Netflix;

import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NetflixServers {

    @JQ1("client")
    private NetflixClient client;

    @JQ1("targets")
    private List<NetflixServer> targets = null;

    public NetflixClient getClient() {
        return this.client;
    }

    public List<NetflixServer> getTargets() {
        return this.targets;
    }

    public void setClient(NetflixClient netflixClient) {
        this.client = netflixClient;
    }

    public void setTargets(List<NetflixServer> list) {
        this.targets = list;
    }
}

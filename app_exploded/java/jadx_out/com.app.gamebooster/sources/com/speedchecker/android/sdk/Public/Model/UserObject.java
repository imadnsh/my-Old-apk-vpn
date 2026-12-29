package com.speedchecker.android.sdk.Public.Model;

import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class UserObject {

    @JQ1("Client")
    public Client Client;

    /* renamed from: Id */
    @JQ1("Id")
    public Integer f41265Id;

    @JQ1("Location")
    public Location Location;

    public UserObject(Integer num, Client client, Location location) {
        this.f41265Id = num;
        this.Client = client;
        this.Location = location;
    }
}

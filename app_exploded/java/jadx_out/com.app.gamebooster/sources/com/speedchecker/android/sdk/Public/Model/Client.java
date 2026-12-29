package com.speedchecker.android.sdk.Public.Model;

import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class Client {

    @JQ1("ApplicationHash")
    public String ApplicationHash;

    /* renamed from: Id */
    @JQ1("Id")
    public int f41263Id;

    @JQ1("LicenseId")
    public long LicenseId = 542;

    public Client(int i) {
        this.f41263Id = i;
        if (i == 47) {
            this.ApplicationHash = "21089d9a169e7b7bed8ee88029d2ff65";
        } else {
            this.ApplicationHash = null;
        }
    }
}

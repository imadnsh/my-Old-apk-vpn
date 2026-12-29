package com.speedchecker.android.sdk.Models.Probe;

import com.unity3d.ads.BuildConfig;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ServerSpeedTestCmd {

    @JQ1("DownloadURL")
    private String downloadURL;

    @JQ1("NOID")
    private String nOID = BuildConfig.FLAVOR;

    @JQ1("PingHostname")
    private String pingHostname = "";

    @JQ1("UploadURL")
    private String uploadURL;

    public String getDownloadURL() {
        return this.downloadURL;
    }

    public String getNOID() {
        return this.nOID;
    }

    public String getPingHostname() {
        return this.pingHostname;
    }

    public String getUploadURL() {
        return this.uploadURL;
    }

    public void setDownloadURL(String str) {
        this.downloadURL = str;
    }

    public void setNOID(String str) {
        this.nOID = str;
    }

    public void setPingHostname(String str) {
        this.pingHostname = str;
    }

    public void setUploadURL(String str) {
        this.uploadURL = str;
    }
}

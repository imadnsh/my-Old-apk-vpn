package com.speedchecker.android.sdk.Models.Config;

import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class IgnoreArea {

    @JQ1("latitude")
    private double latitude;

    @JQ1("longitude")
    private double longitude;

    @JQ1("radius")
    private long radius;

    public IgnoreArea() {
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public long getRadius() {
        return this.radius;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public void setRadius(long j) {
        this.radius = j;
    }

    public IgnoreArea(double d, double d2, long j) {
        this.latitude = d;
        this.longitude = d2;
        this.radius = j;
    }
}

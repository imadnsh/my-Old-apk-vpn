package com.speedchecker.android.sdk.Models.Config;

import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ExGeofence {

    /* renamed from: id */
    private String f41257id;
    private double lat;
    private double lon;
    private long radius;

    public ExGeofence() {
    }

    public String getId() {
        return this.f41257id;
    }

    public double getLat() {
        return this.lat;
    }

    public double getLon() {
        return this.lon;
    }

    public long getRadius() {
        return this.radius;
    }

    public void setId(String str) {
        this.f41257id = str;
    }

    public void setLat(double d) {
        this.lat = d;
    }

    public void setLon(double d) {
        this.lon = d;
    }

    public void setRadius(long j) {
        this.radius = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ExGeofence{id='");
        sb.append(this.f41257id);
        sb.append("', lat=");
        sb.append(this.lat);
        sb.append(", lon=");
        sb.append(this.lon);
        sb.append(", radius=");
        return AbstractC8432xM.m35721g(sb, this.radius, '}');
    }

    public ExGeofence(String str, double d, double d2, long j) {
        this.f41257id = str;
        this.lat = d;
        this.lon = d2;
        this.radius = j;
    }
}

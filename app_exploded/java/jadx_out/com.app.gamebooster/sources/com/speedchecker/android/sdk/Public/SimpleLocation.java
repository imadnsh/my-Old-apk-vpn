package com.speedchecker.android.sdk.Public;

import android.location.Location;
import p000.Sw2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SimpleLocation {
    private Float acc;
    private Double alt;
    private Double lat;
    private Double lon;
    private String provider;
    private Float speed;
    private Long time;

    public SimpleLocation(double d, double d2, float f, String str, long j, float f2, double d3) {
        this.lat = Double.valueOf(d);
        this.lon = Double.valueOf(d2);
        this.acc = Float.valueOf(f);
        this.provider = str;
        this.time = Long.valueOf(j);
        this.speed = Float.valueOf(f2);
        this.alt = Double.valueOf(d3);
    }

    public static SimpleLocation create(Location location) {
        if (location == null) {
            return null;
        }
        try {
            return new SimpleLocation(location.getLatitude(), location.getLongitude(), location.getAccuracy(), location.getProvider(), location.getTime(), location.getSpeed(), Sw2.m6836a(3, location.getAltitude()));
        } catch (Exception e) {
            EDebug.m27038l("@ SimpleLocation::create() -> " + e.getMessage());
            return null;
        }
    }

    public Location generateLocation() {
        try {
            if (this.lat != null && this.lon != null && this.acc != null && this.provider != null && this.time != null) {
                Location location = new Location(this.provider);
                location.setLatitude(this.lat.doubleValue());
                location.setLongitude(this.lon.doubleValue());
                location.setAccuracy(this.acc.floatValue());
                location.setTime(this.time.longValue());
                location.setAltitude(this.alt.doubleValue());
                Float f = this.speed;
                if (f == null) {
                    return location;
                }
                location.setSpeed(f.floatValue());
                return location;
            }
            return null;
        } catch (Exception e) {
            EDebug.m27038l("@ SimpleLocation::generateLocation() -> " + e.getMessage());
            return null;
        }
    }

    public String toString() {
        return "SimpleLocation{lat=" + this.lat + ", lon=" + this.lon + ", acc=" + this.acc + ", provider='" + this.provider + "', time=" + this.time + ", alt =" + this.alt + ", speed=" + this.speed + '}';
    }
}

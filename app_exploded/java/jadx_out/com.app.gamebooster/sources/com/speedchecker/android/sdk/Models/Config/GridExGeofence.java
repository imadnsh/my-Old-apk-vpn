package com.speedchecker.android.sdk.Models.Config;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class GridExGeofence extends ExGeofence {
    private String gridIndex;

    public GridExGeofence(ExGeofence exGeofence, String str) {
        super(exGeofence.getId(), exGeofence.getLat(), exGeofence.getLon(), exGeofence.getRadius());
        this.gridIndex = str;
    }

    public String getGridIndex() {
        return this.gridIndex;
    }

    public void setGridIndex(String str) {
        this.gridIndex = str;
    }

    public GridExGeofence(String str, double d, double d2, long j, String str2) {
        super(str, d, d2, j);
        this.gridIndex = str2;
    }
}

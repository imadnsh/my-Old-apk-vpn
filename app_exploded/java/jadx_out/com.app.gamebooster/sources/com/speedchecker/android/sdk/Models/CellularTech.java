package com.speedchecker.android.sdk.Models;

import p000.Sw2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class CellularTech {
    private static final int _2G = 0;
    private static final int _3G = 1;
    private static final int _4G = 2;
    private static final int _5G = 3;
    private static final int _UNKNOWN = -1;
    private int currentTech;

    public CellularTech(int i) {
        if (Sw2.m6855t(i)) {
            this.currentTech = 0;
            return;
        }
        if (Sw2.m6816A(i)) {
            this.currentTech = 1;
            return;
        }
        if (Sw2.m6823H(i)) {
            this.currentTech = 2;
        } else if (Sw2.m6828M(i)) {
            this.currentTech = 3;
        } else {
            this.currentTech = -1;
        }
    }

    public int getTech() {
        return this.currentTech;
    }

    public String getTechStr() {
        int i = this.currentTech;
        return i == 0 ? "2G" : i == 1 ? "3G" : i == 2 ? "4G" : i == 3 ? "5G" : "UNKNOWN";
    }

    public boolean isEqual(CellularTech cellularTech) {
        return cellularTech != null && this.currentTech == cellularTech.getTech();
    }
}

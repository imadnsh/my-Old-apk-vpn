package com.speedchecker.android.sdk.Models.Config;

import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Settings {

    @JQ1("general")
    private General general;

    @JQ1("passiveMeasurement")
    private PassiveMeasurement passiveMeasurement = null;

    @JQ1("getServers")
    private GetServers getServers = null;

    @JQ1("locationHelper")
    private LocationHelper locationHelper = null;

    @JQ1("sendingResults")
    private SendingResults sendingResults = null;

    @JQ1("debug")
    private Debug debug = null;

    @JQ1("foregroundModeInterval")
    private Integer foregroundModeInterval = null;

    public Debug getDebug() {
        return this.debug;
    }

    public Integer getForegroundModeInterval() {
        return this.foregroundModeInterval;
    }

    public General getGeneral() {
        return this.general;
    }

    public GetServers getGetServers() {
        return this.getServers;
    }

    public LocationHelper getLocationHelper() {
        return this.locationHelper;
    }

    public PassiveMeasurement getPassiveMeasurement() {
        return this.passiveMeasurement;
    }

    public SendingResults getSendingResults() {
        return this.sendingResults;
    }

    public void setDebug(Debug debug) {
        this.debug = debug;
    }

    public void setForegroundModeInterval(Integer num) {
        this.foregroundModeInterval = num;
    }

    public void setGeneral(General general) {
        this.general = general;
    }

    public void setGetServers(GetServers getServers) {
        this.getServers = getServers;
    }

    public void setLocationHelper(LocationHelper locationHelper) {
        this.locationHelper = locationHelper;
    }

    public void setPassiveMeasurement(PassiveMeasurement passiveMeasurement) {
        this.passiveMeasurement = passiveMeasurement;
    }

    public void setSendingResults(SendingResults sendingResults) {
        this.sendingResults = sendingResults;
    }

    public String toString() {
        return "Settings{passiveMeasurement=" + this.passiveMeasurement + ", getServers=" + this.getServers + ", locationHelper=" + this.locationHelper + ", sendingResults=" + this.sendingResults + ", foregroundModeInterval=" + this.foregroundModeInterval + ", debug=" + this.debug + '}';
    }
}

package com.speedchecker.android.sdk.Models;

import p000.AbstractC8432xM;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class GeofenceTestAction {

    @JQ1("gInd")
    private String gridIndex;

    @JQ1("idC")
    private String idCommand;

    @JQ1("idJ")
    private String idJob;

    @JQ1("t")
    private long timestamp;

    public GeofenceTestAction() {
    }

    public String getGridIndex() {
        return this.gridIndex;
    }

    public String getIdCommand() {
        return this.idCommand;
    }

    public String getIdJob() {
        return this.idJob;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setGridIndex(String str) {
        this.gridIndex = str;
    }

    public void setIdCommand(String str) {
        this.idCommand = str;
    }

    public void setIdJob(String str) {
        this.idJob = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GeofenceTestAction{idJob='");
        sb.append(this.idJob);
        sb.append("', gridIndex='");
        sb.append(this.gridIndex);
        sb.append("', idCommand='");
        sb.append(this.idCommand);
        sb.append("', timestamp=");
        return AbstractC8432xM.m35721g(sb, this.timestamp, '}');
    }

    public GeofenceTestAction(String str, String str2, String str3, long j) {
        this.idJob = str;
        this.gridIndex = str2;
        this.idCommand = str3;
        this.timestamp = j;
    }
}

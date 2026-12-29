package com.speedchecker.android.sdk.Models;

import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class DebugCounters {
    long dbClearLogC;
    long dbClearLogPM;
    long dbClearLogS;
    long dbLogC;
    long dbLogPM;
    long dbLogS;
    long sentLogC;
    long sentLogPM;
    long sentLogS;

    public enum Counter {
        DB_CLEAR_LOG_PM,
        DB_CLEAR_LOG_C,
        DB_CLEAR_LOG_S,
        DB_LOG_PM,
        DB_LOG_C,
        DB_LOG_S,
        SENT_LOG_PM,
        SENT_LOG_C,
        SENT_LOG_S
    }

    public long getDbClearLogC() {
        return this.dbClearLogC;
    }

    public long getDbClearLogPM() {
        return this.dbClearLogPM;
    }

    public long getDbClearLogS() {
        return this.dbClearLogS;
    }

    public long getDbLogC() {
        return this.dbLogC;
    }

    public long getDbLogPM() {
        return this.dbLogPM;
    }

    public long getDbLogS() {
        return this.dbLogS;
    }

    public long getSentLogC() {
        return this.sentLogC;
    }

    public long getSentLogPM() {
        return this.sentLogPM;
    }

    public long getSentLogS() {
        return this.sentLogS;
    }

    public String objDb2params() {
        return this.dbLogS + "-" + this.dbLogC + "-" + this.dbLogPM;
    }

    public String objDbClear2params() {
        return this.dbClearLogS + "-" + this.dbClearLogC + "-" + this.dbClearLogPM;
    }

    public String objSent2params() {
        return this.sentLogS + "-" + this.sentLogC + "-" + this.sentLogPM;
    }

    public void setDbClearLogC(long j) {
        this.dbClearLogC = j;
    }

    public void setDbClearLogPM(long j) {
        this.dbClearLogPM = j;
    }

    public void setDbClearLogS(long j) {
        this.dbClearLogS = j;
    }

    public void setDbLogC(long j) {
        this.dbLogC = j;
    }

    public void setDbLogPM(long j) {
        this.dbLogPM = j;
    }

    public void setDbLogS(long j) {
        this.dbLogS = j;
    }

    public void setSentLogC(long j) {
        this.sentLogC = j;
    }

    public void setSentLogPM(long j) {
        this.sentLogPM = j;
    }

    public void setSentLogS(long j) {
        this.sentLogS = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DebugCounters{dbLogPM=");
        sb.append(this.dbLogPM);
        sb.append(", dbLogC=");
        sb.append(this.dbLogC);
        sb.append(", dbLogS=");
        sb.append(this.dbLogS);
        sb.append(", sentLogPM=");
        sb.append(this.sentLogPM);
        sb.append(", sentLogC=");
        sb.append(this.sentLogC);
        sb.append(", sentLogS=");
        sb.append(this.sentLogS);
        sb.append(", dbClearLogPM=");
        sb.append(this.dbClearLogPM);
        sb.append(", dbClearLogC=");
        sb.append(this.dbClearLogC);
        sb.append(", dbClearLogS=");
        return AbstractC8432xM.m35721g(sb, this.dbClearLogS, '}');
    }
}

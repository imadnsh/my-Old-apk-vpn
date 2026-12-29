package com.speedchecker.android.sdk.Public;

import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class VoIPCallResult {
    private Long callSetupTime;

    /* renamed from: id */
    private int f41268id;
    private VoIPCallResultState resultState;
    private String errorMessages = "";
    private RtpResult uploadRtpResult = null;
    private RtpResult downloadRtpResult = null;

    public enum VoIPCallResultState {
        OK,
        ERROR,
        TIMEOUT
    }

    public void appendErrorMessages(String str) {
        this.errorMessages = AbstractC0804Lz.m4595l(this.errorMessages, str, new StringBuilder());
    }

    public Long getCallSetupTime() {
        return this.callSetupTime;
    }

    public RtpResult getDownloadRtpResult() {
        return this.downloadRtpResult;
    }

    public String getErrorMessages() {
        return this.errorMessages;
    }

    public int getId() {
        return this.f41268id;
    }

    public VoIPCallResultState getResultState() {
        return this.resultState;
    }

    public RtpResult getUploadRtpResult() {
        return this.uploadRtpResult;
    }

    public void setCallSetupTime(Long l) {
        this.callSetupTime = l;
    }

    public void setDownloadRtpResult(RtpResult rtpResult) {
        this.downloadRtpResult = rtpResult;
    }

    public void setErrorMessages(String str) {
        this.errorMessages = str;
    }

    public void setId(int i) {
        this.f41268id = i;
    }

    public void setResultState(VoIPCallResultState voIPCallResultState) {
        this.resultState = voIPCallResultState;
    }

    public void setUploadRtpResult(RtpResult rtpResult) {
        this.uploadRtpResult = rtpResult;
    }

    public String toString() {
        return "VoIPCallResult{id=" + this.f41268id + ", resultState=" + this.resultState + ", downloadRtpResult=" + this.downloadRtpResult.toString() + ", uploadRtpResult=" + this.uploadRtpResult.toString() + ", errorMessages='" + this.errorMessages + "', callSetupTime='" + this.callSetupTime + "'}";
    }
}

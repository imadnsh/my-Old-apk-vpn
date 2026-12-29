package com.speedchecker.android.sdk.Public;

import com.speedchecker.android.sdk.Public.VoIPCallResult;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class VoIPCallTaskResult {
    private int callCompletionSuccessCount;
    List<VoIPCallResult> callResultList;
    private int callSetupSuccessCount;
    private int taskCallAttemptCount;
    private long taskCallDuration;
    private PayloadType taskPayloadType;
    private long taskRtpTimeout;
    private long taskSipTimeout;

    public Long getAverageCallSetupTime() {
        int i = 0;
        Long l = 0L;
        for (VoIPCallResult voIPCallResult : this.callResultList) {
            if (voIPCallResult.getResultState() == VoIPCallResult.VoIPCallResultState.OK) {
                i++;
                l = Long.valueOf(voIPCallResult.getCallSetupTime().longValue() + l.longValue());
            }
        }
        if (i > 0) {
            return Long.valueOf(l.longValue() / i);
        }
        return 0L;
    }

    public int getCallCompletionSuccessCount() {
        return this.callCompletionSuccessCount;
    }

    public List<VoIPCallResult> getCallResultList() {
        return this.callResultList;
    }

    public int getCallSetupSuccessCount() {
        return this.callSetupSuccessCount;
    }

    public int getTaskCallAttemptCount() {
        return this.taskCallAttemptCount;
    }

    public long getTaskCallDuration() {
        return this.taskCallDuration;
    }

    public PayloadType getTaskPayloadType() {
        return this.taskPayloadType;
    }

    public long getTaskRtpTimeout() {
        return this.taskRtpTimeout;
    }

    public long getTaskSipTimeout() {
        return this.taskSipTimeout;
    }

    public void setCallCompletionSuccessCount(int i) {
        this.callCompletionSuccessCount = i;
    }

    public void setCallResultList(List<VoIPCallResult> list) {
        this.callResultList = list;
    }

    public void setCallSetupSuccessCount(int i) {
        this.callSetupSuccessCount = i;
    }

    public void setTaskCallAttemptCount(int i) {
        this.taskCallAttemptCount = i;
    }

    public void setTaskCallDuration(long j) {
        this.taskCallDuration = j;
    }

    public void setTaskPayloadType(PayloadType payloadType) {
        this.taskPayloadType = payloadType;
    }

    public void setTaskRtpTimeout(long j) {
        this.taskRtpTimeout = j;
    }

    public void setTaskSipTimeout(long j) {
        this.taskSipTimeout = j;
    }

    public String toString() {
        return "VoIPCallTaskResult{taskCallAttemptCount=" + this.taskCallAttemptCount + ", taskCallDuration=" + this.taskCallDuration + ", taskRtpTimeout=" + this.taskRtpTimeout + ", taskSipTimeout=" + this.taskSipTimeout + ", taskPayloadType=" + this.taskPayloadType + ", callCompletionSuccessCount=" + this.callCompletionSuccessCount + ", callSetupSuccessCount=" + this.callSetupSuccessCount + ", callResultList=" + this.callResultList + ", callAverageSetupTime=" + getAverageCallSetupTime() + '}';
    }
}

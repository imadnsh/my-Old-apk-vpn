package com.speedchecker.android.sdk.Public;

import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class RtpResult {
    private float MOS;
    private long avgStallTime;
    private float maxJitter;
    private int maxSequential;
    private float meanJitter;
    private int minSequential;
    private int numPackets;
    private int numberOfStalls;
    private int outOfOrder;
    private int receivedPackets;

    public RtpResult(int i, float f, float f2, int i2, int i3, int i4, int i5, long j, int i6, float f3) {
        this.receivedPackets = i;
        this.maxJitter = f;
        this.meanJitter = f2;
        this.outOfOrder = i2;
        this.minSequential = i3;
        this.maxSequential = i4;
        this.numberOfStalls = i5;
        this.avgStallTime = j;
        this.numPackets = i6;
        this.MOS = f3;
    }

    public long getAvgStallTime() {
        return this.avgStallTime;
    }

    public float getMOS() {
        return this.MOS;
    }

    public float getMaxJitter() {
        return this.maxJitter;
    }

    public int getMaxSequential() {
        return this.maxSequential;
    }

    public float getMeanJitter() {
        return this.meanJitter;
    }

    public int getMinSequential() {
        return this.minSequential;
    }

    public int getNumPackets() {
        return this.numPackets;
    }

    public int getNumberOfStalls() {
        return this.numberOfStalls;
    }

    public int getOutOfOrder() {
        return this.outOfOrder;
    }

    public float getPacketLossPercentage() {
        int i = this.numPackets;
        return i == 0 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (1.0f - (this.receivedPackets / i)) * 100.0f;
    }

    public int getReceivedPackets() {
        return this.receivedPackets;
    }

    public void setAvgStallTime(long j) {
        this.avgStallTime = j;
    }

    public void setMOS(float f) {
        this.MOS = f;
    }

    public void setMaxJitter(float f) {
        this.maxJitter = f;
    }

    public void setMaxSequential(int i) {
        this.maxSequential = i;
    }

    public void setMeanJitter(float f) {
        this.meanJitter = f;
    }

    public void setMinSequential(int i) {
        this.minSequential = i;
    }

    public void setNumPackets(int i) {
        this.numPackets = i;
    }

    public void setNumberOfStalls(int i) {
        this.numberOfStalls = i;
    }

    public void setOutOfOrder(int i) {
        this.outOfOrder = i;
    }

    public void setReceivedPackets(int i) {
        this.receivedPackets = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RtpResult{receivedPackets=");
        sb.append(this.receivedPackets);
        sb.append(", maxJitter=");
        sb.append(this.maxJitter);
        sb.append(", meanJitter=");
        sb.append(this.meanJitter);
        sb.append(", outOfOrder=");
        sb.append(this.outOfOrder);
        sb.append(", minSequential=");
        sb.append(this.minSequential);
        sb.append(", maxSequential=");
        sb.append(this.maxSequential);
        sb.append(", numberOfStalls=");
        sb.append(this.numberOfStalls);
        sb.append(", avgStallTime=");
        sb.append(this.avgStallTime);
        sb.append(", numPackets=");
        sb.append(this.numPackets);
        sb.append(", MOS=");
        return AbstractC0804Lz.m4596m(sb, this.MOS, '}');
    }
}

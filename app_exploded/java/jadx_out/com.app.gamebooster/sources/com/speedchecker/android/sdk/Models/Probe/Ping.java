package com.speedchecker.android.sdk.Models.Probe;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import java.util.Vector;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Ping {
    public double StandardDeviation;
    public String Address = "";
    public String Hostname = "";
    public String ReplyAddress = "";
    public String ReplyHostname = "";
    public String RTTL = "";
    public List<String> Times = new Vector();
    public List<Double> PingTimes = new Vector();
    public String Statistics = "";
    public String Status = "";
    public String Result = "";
    public double MinPing = -1.0d;
    public double AveragePing = -1.0d;
    public double MaxPing = -1.0d;
    public int Sent = 0;
    public int Received = 0;
    public String Error = "";
    public int outOfOrderCount = 0;
    public double packetDiscard = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
}

package com.speedchecker.android.sdk.Public.Model;

import com.ironsource.C5126m4;
import p000.AbstractC8323vk;
import p000.InterfaceC13353uB0;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SCellInfo {

    @JQ1("isFromDataSim")
    boolean isFromDataSim = true;

    @JQ1("isFromCallSim")
    boolean isFromCallSim = true;

    @JQ1("networkOperator")
    private String networkOperator = null;

    @JQ1("networkOperatorName")
    private String networkOperatorName = null;

    @JQ1(C5126m4.j.f36023R)
    private String simOperator = null;

    @JQ1("simOperatorName")
    private String simOperatorName = null;

    @JQ1("type")
    private String type = null;

    @JQ1("cellId")
    @InterfaceC13353uB0(IgnoreMaxLongAdapter.class)
    private long cellId = 2147483647L;

    @JQ1("lac")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int LAC = Integer.MAX_VALUE;

    @JQ1("tac")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int TAC = Integer.MAX_VALUE;

    @JQ1("mcc")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int MCC = Integer.MAX_VALUE;

    @JQ1("mnc")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int MNC = Integer.MAX_VALUE;

    @JQ1("channelNumber")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int channelNumber = Integer.MAX_VALUE;

    @JQ1("gsmRssi")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int GsmRSSI = Integer.MAX_VALUE;

    @JQ1("wcdmaRscp")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int WcdmaRSCP = Integer.MAX_VALUE;

    @JQ1("lteRsrp")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int LteRSRP = Integer.MAX_VALUE;

    @JQ1("lteRssnr")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int LteRSSNR = Integer.MAX_VALUE;

    @JQ1("lteCqi")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int LteCQI = Integer.MAX_VALUE;

    @JQ1("lteRsrq")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int LteRSRQ = Integer.MAX_VALUE;

    @JQ1("nrRsrp")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int NrRSRP = Integer.MAX_VALUE;

    @JQ1("nrRsrq")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int NrRSRQ = Integer.MAX_VALUE;

    @JQ1("nrSinr")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int NrSINR = Integer.MAX_VALUE;

    @JQ1("wcdmaPsc")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int WcdmaPsc = Integer.MAX_VALUE;

    @JQ1("gsmBer")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private Integer GsmBer = Integer.MAX_VALUE;

    @JQ1("lteTimingAdvance")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private Integer LteTimingAdvance = Integer.MAX_VALUE;

    @JQ1("lteRssi")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private int LteRssi = Integer.MAX_VALUE;

    @JQ1("wcdmaEcNo")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private Integer WcdmaEcNo = Integer.MAX_VALUE;

    @JQ1("cellBandwidths")
    private int[] cellBandwidths = null;

    @JQ1("roaming")
    private boolean isRoaming = false;

    @JQ1("ltePci")
    @InterfaceC13353uB0(IgnoreMaxIntAdapter.class)
    private Integer LtePci = Integer.MAX_VALUE;

    public int[] getCellBandwidths() {
        return this.cellBandwidths;
    }

    public long getCellId() {
        return this.cellId;
    }

    public int getChannelNumber() {
        return this.channelNumber;
    }

    public Integer getGsmBer() {
        return this.GsmBer;
    }

    public int getGsmRSSI() {
        return this.GsmRSSI;
    }

    public int getLAC() {
        return this.LAC;
    }

    public int getLteCQI() {
        return this.LteCQI;
    }

    public Integer getLtePci() {
        return this.LtePci;
    }

    public int getLteRSRP() {
        return this.LteRSRP;
    }

    public int getLteRSRQ() {
        return this.LteRSRQ;
    }

    public int getLteRSSNR() {
        return this.LteRSSNR;
    }

    public int getLteRssi() {
        return this.LteRssi;
    }

    public Integer getLteTimingAdvance() {
        return this.LteTimingAdvance;
    }

    public int getMCC() {
        return this.MCC;
    }

    public int getMNC() {
        return this.MNC;
    }

    public String getNetworkOperator() {
        return this.networkOperator;
    }

    public String getNetworkOperatorName() {
        return this.networkOperatorName;
    }

    public int getNrRSRP() {
        return this.NrRSRP;
    }

    public int getNrRSRQ() {
        return this.NrRSRQ;
    }

    public int getNrSINR() {
        return this.NrSINR;
    }

    public String getSimOperator() {
        return this.simOperator;
    }

    public String getSimOperatorName() {
        return this.simOperatorName;
    }

    public int getTAC() {
        return this.TAC;
    }

    public String getType() {
        return this.type;
    }

    public Integer getWcdmaEcNo() {
        return this.WcdmaEcNo;
    }

    public int getWcdmaPsc() {
        return this.WcdmaPsc;
    }

    public int getWcdmaRSCP() {
        return this.WcdmaRSCP;
    }

    public boolean isFromCallSim() {
        return this.isFromCallSim;
    }

    public boolean isFromDataSim() {
        return this.isFromDataSim;
    }

    public boolean isRoaming() {
        return this.isRoaming;
    }

    public void setCellBandwidths(int[] iArr) {
        this.cellBandwidths = iArr;
    }

    public void setCellId(long j) {
        this.cellId = j;
    }

    public void setChannelNumber(int i) {
        this.channelNumber = i;
    }

    public void setFromCallSim(boolean z) {
        this.isFromCallSim = z;
    }

    public void setFromDataSim(boolean z) {
        this.isFromDataSim = z;
    }

    public void setGsmBer(Integer num) {
        this.GsmBer = num;
    }

    public void setGsmRSSI(int i) {
        this.GsmRSSI = i;
    }

    public void setLAC(int i) {
        this.LAC = i;
    }

    public void setLteCQI(int i) {
        this.LteCQI = i;
    }

    public void setLtePci(Integer num) {
        this.LtePci = num;
    }

    public void setLteRSRP(int i) {
        this.LteRSRP = i;
    }

    public void setLteRSRQ(int i) {
        this.LteRSRQ = i;
    }

    public void setLteRSSNR(int i) {
        this.LteRSSNR = i;
    }

    public void setLteRssi(int i) {
        this.LteRssi = i;
    }

    public void setLteTimingAdvance(Integer num) {
        this.LteTimingAdvance = num;
    }

    public void setMCC(int i) {
        this.MCC = i;
    }

    public void setMNC(int i) {
        this.MNC = i;
    }

    public void setNetworkOperator(String str) {
        this.networkOperator = str;
    }

    public void setNetworkOperatorName(String str) {
        this.networkOperatorName = str;
    }

    public void setNrRSRP(int i) {
        this.NrRSRP = i;
    }

    public void setNrRSRQ(int i) {
        this.NrRSRQ = i;
    }

    public void setNrSINR(int i) {
        this.NrSINR = i;
    }

    public void setRoaming(boolean z) {
        this.isRoaming = z;
    }

    public void setSimOperator(String str) {
        this.simOperator = str;
    }

    public void setSimOperatorName(String str) {
        this.simOperatorName = str;
    }

    public void setTAC(int i) {
        this.TAC = i;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWcdmaEcNo(Integer num) {
        this.WcdmaEcNo = num;
    }

    public void setWcdmaPsc(int i) {
        this.WcdmaPsc = i;
    }

    public void setWcdmaRSCP(int i) {
        this.WcdmaRSCP = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SCellInfo{isFromDataSim=");
        sb.append(this.isFromDataSim);
        sb.append(", isFromCallSim=");
        sb.append(this.isFromCallSim);
        sb.append(", networkOperator='");
        sb.append(this.networkOperator);
        sb.append("', networkOperatorName='");
        sb.append(this.networkOperatorName);
        sb.append("', type='");
        sb.append(this.type);
        sb.append("', cellId=");
        sb.append(this.cellId);
        sb.append(", LAC=");
        sb.append(this.LAC);
        sb.append(", TAC=");
        sb.append(this.TAC);
        sb.append(", MCC=");
        sb.append(this.MCC);
        sb.append(", MNC=");
        sb.append(this.MNC);
        sb.append(", channelNumber=");
        sb.append(this.channelNumber);
        sb.append(", GsmRSSI=");
        sb.append(this.GsmRSSI);
        sb.append(", WcdmaRSCP=");
        sb.append(this.WcdmaRSCP);
        sb.append(", LteRSRP=");
        sb.append(this.LteRSRP);
        sb.append(", LteRSSNR=");
        sb.append(this.LteRSSNR);
        sb.append(", LteCQI=");
        sb.append(this.LteCQI);
        sb.append(", LteRSRQ=");
        sb.append(this.LteRSRQ);
        sb.append(", NrRSRP=");
        sb.append(this.NrRSRP);
        sb.append(", NrRSRQ=");
        sb.append(this.NrRSRQ);
        sb.append(", NrSINR=");
        return AbstractC8323vk.m35204o(sb, this.NrSINR, '}');
    }
}

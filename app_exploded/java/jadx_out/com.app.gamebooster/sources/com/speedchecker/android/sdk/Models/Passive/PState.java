package com.speedchecker.android.sdk.Models.Passive;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Models.CellularTech;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.Model.SCellInfo;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;
import p000.C10381bz2;
import p000.C9645Sj1;
import p000.GD0;
import p000.Sw2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class PState {
    public static final String SUB_PREFIX_STR = "subId_";
    public int SNR;
    private volatile long callStateChangedTimestamp;
    private volatile long dataConnectionStateChangedTimestamp;
    public int defaultSubscriptionId;
    private volatile long generateNewStateTimestamp;
    public int lCDMA_ECIO;
    public int lCDMA_LEVEL;
    public int lCDMA_dBm;
    public int lCallState;
    public int[] lCellBandwidths;
    public int lChNumber;
    public int lDataConnection;
    public String lDuplexMode;
    public int lEVDO_SNR;
    public int lGSM_BER;
    public int lGSM_BER_RAW;
    public int lGSM_LEVEL;
    public int lGSM_RSSI;
    public int lGSM_RSSI_RAW;
    public int lGSM_TIMING_ADVANCE;
    public int lLTE_CQI;
    public int lLTE_LEVEL;
    public int lLTE_RSRP;
    public int lLTE_RSRP_RAW;
    public int lLTE_RSRQ;
    public int lLTE_RSRQ_RAW;
    public int lLTE_RSSI;
    public int lLTE_RSSNR;
    public int lLTE_TIMING_ADVANCE;
    public int lNR_CSI_RSRP;
    public int lNR_CSI_RSRQ;
    public int lNR_CSI_SINR;
    public int lNR_LEVEL;
    public int lNR_SS_RSRP;
    public int lNR_SS_RSRQ;
    public int lNR_SS_SINR;
    public int lServiceState;
    public volatile String lServiceStateStr;
    public SignalStrength lSignalStrength;
    public volatile String lSignalStrengthStr;
    public int lTDSCDMA_LEVEL;
    public int lTDSCDMA_RSRP;
    public int lWCDMA_ECNO;
    public int lWCDMA_RSCP;
    public int lWCDMA_RSCP_RAW;
    private long lastListenerUpdateTime;
    final Looper[] listenersLooperForPState;
    private PhoneStateListener pStateListener;
    private Thread pStateListenerTimeoutThread;
    private volatile long serviceStateChangedTimestamp;
    private volatile long signalStrengthsChangedTimestamp;
    public int subscriptionId;
    public String t5GMode;
    public String tActiveConnection;
    public int tCallState;
    public int tCellID;
    public List<CellInfo> tCellInfoList;
    public int tChNumber;
    public int tDataState;
    public boolean tIsDataEnabled;
    public boolean tIsRoaming;
    public String tNetworkCountryIso;
    public String tNetworkOperator;
    public String tNetworkOperatorName;
    public int tNetworkType;
    public String tPhoneTypeStr;
    public PCellInfo tServingCellInfo;
    public String tSimCountryIso;
    public String tSimOperator;
    public String tSimOperatorName;
    private TelephonyManager telephonyManager;

    public PState(PState pState) {
        this.lCallState = Integer.MAX_VALUE;
        this.lDataConnection = Integer.MAX_VALUE;
        this.lServiceState = Integer.MAX_VALUE;
        this.lServiceStateStr = null;
        this.lSignalStrengthStr = null;
        this.lSignalStrength = null;
        this.SNR = 0;
        this.lTDSCDMA_RSRP = Integer.MAX_VALUE;
        this.lTDSCDMA_LEVEL = Integer.MAX_VALUE;
        this.lGSM_RSSI = Integer.MAX_VALUE;
        this.lWCDMA_ECNO = Integer.MAX_VALUE;
        this.lGSM_BER = Integer.MAX_VALUE;
        this.lGSM_LEVEL = Integer.MAX_VALUE;
        this.lGSM_TIMING_ADVANCE = Integer.MAX_VALUE;
        this.lCDMA_dBm = Integer.MAX_VALUE;
        this.lCDMA_ECIO = Integer.MAX_VALUE;
        this.lEVDO_SNR = Integer.MAX_VALUE;
        this.lCDMA_LEVEL = Integer.MAX_VALUE;
        this.lLTE_RSRP = Integer.MAX_VALUE;
        this.lLTE_RSRQ = Integer.MAX_VALUE;
        this.lLTE_RSSNR = Integer.MAX_VALUE;
        this.lLTE_CQI = Integer.MAX_VALUE;
        this.lLTE_RSSI = Integer.MAX_VALUE;
        this.lLTE_LEVEL = Integer.MAX_VALUE;
        this.lLTE_TIMING_ADVANCE = Integer.MAX_VALUE;
        this.lWCDMA_RSCP = Integer.MAX_VALUE;
        this.lNR_SS_SINR = Integer.MAX_VALUE;
        this.lNR_SS_RSRQ = Integer.MAX_VALUE;
        this.lNR_SS_RSRP = Integer.MAX_VALUE;
        this.lNR_CSI_SINR = Integer.MAX_VALUE;
        this.lNR_CSI_RSRQ = Integer.MAX_VALUE;
        this.lNR_CSI_RSRP = Integer.MAX_VALUE;
        this.lNR_LEVEL = Integer.MAX_VALUE;
        this.lLTE_RSRP_RAW = Integer.MAX_VALUE;
        this.lLTE_RSRQ_RAW = Integer.MAX_VALUE;
        this.lGSM_BER_RAW = Integer.MAX_VALUE;
        this.lGSM_RSSI_RAW = Integer.MAX_VALUE;
        this.lWCDMA_RSCP_RAW = Integer.MAX_VALUE;
        this.t5GMode = null;
        this.tActiveConnection = null;
        this.tPhoneTypeStr = null;
        this.tNetworkOperator = null;
        this.tNetworkOperatorName = null;
        this.tSimOperator = null;
        this.tNetworkCountryIso = null;
        this.tSimCountryIso = null;
        this.tIsDataEnabled = false;
        this.tDataState = Integer.MAX_VALUE;
        this.tNetworkType = Integer.MAX_VALUE;
        this.tCallState = Integer.MAX_VALUE;
        this.tCellID = Integer.MAX_VALUE;
        this.tChNumber = Integer.MAX_VALUE;
        this.lDuplexMode = null;
        this.lChNumber = Integer.MAX_VALUE;
        this.lCellBandwidths = null;
        this.tServingCellInfo = null;
        this.tSimOperatorName = null;
        this.pStateListener = null;
        this.pStateListenerTimeoutThread = null;
        this.listenersLooperForPState = new Looper[1];
        this.subscriptionId = Integer.MAX_VALUE;
        this.defaultSubscriptionId = Integer.MAX_VALUE;
        this.tIsRoaming = false;
        copy(pState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _registerListenersForPState(boolean z) {
        C9645Sj1 c9645Sj1 = new C9645Sj1(this, 0);
        this.pStateListener = c9645Sj1;
        try {
            this.telephonyManager.listen(c9645Sj1, z ? 353 : Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE);
            startPStateListenersTimeoutThread();
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    public static List<PState> getPStatePerSIMList(Context context) {
        ArrayList arrayList = new ArrayList();
        C10381bz2.m10882t().getClass();
        TelephonyManager m10886x = C10381bz2.m10886x(context);
        try {
            C10381bz2.m10882t().getClass();
            HashSet m10885w = C10381bz2.m10885w();
            if (!m10885w.isEmpty()) {
                Iterator it = m10885w.iterator();
                while (it.hasNext()) {
                    int intValue = ((Integer) it.next()).intValue();
                    arrayList.add(new PState(m10886x.createForSubscriptionId(intValue), intValue));
                }
            }
        } catch (Exception unused) {
            EDebug.m27038l("No READ_PHONE_STATE permission");
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new PState(m10886x, 0));
        }
        return arrayList;
    }

    public static boolean isChanged(Context context, PState pState, PState pState2) {
        String str;
        String str2;
        String str3;
        CellularTech cellularTech = new CellularTech(pState.tNetworkType);
        CellularTech cellularTech2 = new CellularTech(pState2.tNetworkType);
        if (pState2.tCellID == pState.tCellID && cellularTech2.isEqual(cellularTech) && pState2.tChNumber == pState.tChNumber && ((str2 = pState2.tActiveConnection) == null || (str3 = pState.tActiveConnection) == null || str2.contentEquals(str3))) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (pState2.tCellID != pState.tCellID) {
            bundle.putString("state", "MHT_CID_CHANGED");
        } else if (!cellularTech2.isEqual(cellularTech)) {
            bundle.putString("state", "MHT_NT_CHANGED");
        } else if (pState2.tChNumber != pState.tChNumber) {
            bundle.putString("state", "MHT_CH_NUM_CHANGED");
        } else {
            String str4 = pState2.tActiveConnection;
            if (str4 != null && (str = pState.tActiveConnection) != null && !str4.contentEquals(str)) {
                bundle.putString("state", "MHT_AC_CHANGED");
            }
        }
        Sw2.m6850o(context, bundle);
        return true;
    }

    private void registerListenersForPState(boolean z) {
        if (this.pStateListener != null) {
            return;
        }
        if (this.telephonyManager == null) {
            EDebug.m27038l("PState::registerListenersForPState: telephonyManager == null");
            return;
        }
        Thread thread = new Thread(new RunnableC5674a(this, z));
        thread.setName("PState_Listener_" + new Random().nextInt(100));
        thread.start();
    }

    private void startPStateListenersTimeoutThread() {
        Thread thread = this.pStateListenerTimeoutThread;
        if (thread != null) {
            thread.interrupt();
        }
        Thread thread2 = new Thread(new RunnableC5675b(this));
        this.pStateListenerTimeoutThread = thread2;
        thread2.setName("PStateListenerTimeoutThread");
        this.pStateListenerTimeoutThread.start();
    }

    public void copy(PState pState) {
        this.tSimOperatorName = pState.tSimOperatorName;
        this.lCallState = pState.lCallState;
        this.lDataConnection = pState.lDataConnection;
        this.lServiceState = pState.lServiceState;
        this.lSignalStrengthStr = pState.lSignalStrengthStr;
        this.lSignalStrength = pState.lSignalStrength;
        this.lServiceStateStr = pState.lServiceStateStr;
        this.lTDSCDMA_LEVEL = pState.lTDSCDMA_LEVEL;
        this.lTDSCDMA_RSRP = pState.lTDSCDMA_RSRP;
        this.lGSM_TIMING_ADVANCE = pState.lGSM_TIMING_ADVANCE;
        this.lGSM_LEVEL = pState.lGSM_LEVEL;
        this.lGSM_RSSI = pState.lGSM_RSSI;
        this.lGSM_BER = pState.lGSM_BER;
        this.lCDMA_dBm = pState.lCDMA_dBm;
        this.lCDMA_ECIO = pState.lCDMA_ECIO;
        this.lEVDO_SNR = pState.lEVDO_SNR;
        this.lCDMA_LEVEL = pState.lCDMA_LEVEL;
        this.lLTE_RSRP = pState.lLTE_RSRP;
        this.lLTE_RSRQ = pState.lLTE_RSRQ;
        this.lLTE_RSSNR = pState.lLTE_RSSNR;
        this.lLTE_CQI = pState.lLTE_CQI;
        this.lLTE_TIMING_ADVANCE = pState.lLTE_TIMING_ADVANCE;
        this.lLTE_LEVEL = pState.lLTE_LEVEL;
        this.lLTE_RSSI = pState.lLTE_RSSI;
        this.lWCDMA_RSCP = pState.lWCDMA_RSCP;
        this.lWCDMA_ECNO = pState.lWCDMA_ECNO;
        this.lNR_SS_SINR = pState.lNR_SS_SINR;
        this.lNR_SS_RSRQ = pState.lNR_SS_RSRQ;
        this.lNR_SS_RSRP = pState.lNR_SS_RSRP;
        this.lNR_CSI_SINR = pState.lNR_CSI_SINR;
        this.lNR_CSI_RSRQ = pState.lNR_CSI_RSRQ;
        this.lNR_CSI_RSRP = pState.lNR_CSI_RSRP;
        this.lNR_LEVEL = pState.lNR_LEVEL;
        this.lLTE_RSRP_RAW = pState.lLTE_RSRP_RAW;
        this.lLTE_RSRQ_RAW = pState.lLTE_RSRQ_RAW;
        this.lGSM_BER_RAW = pState.lGSM_BER_RAW;
        this.lGSM_RSSI_RAW = pState.lGSM_RSSI_RAW;
        this.lWCDMA_RSCP_RAW = pState.lWCDMA_RSCP_RAW;
        this.t5GMode = pState.t5GMode;
        this.tActiveConnection = pState.tActiveConnection;
        this.tPhoneTypeStr = pState.tPhoneTypeStr;
        this.tNetworkOperator = pState.tNetworkOperator;
        this.tNetworkOperatorName = pState.tNetworkOperatorName;
        this.tSimOperator = pState.tSimOperator;
        this.tNetworkCountryIso = pState.tNetworkCountryIso;
        this.tSimCountryIso = pState.tSimCountryIso;
        try {
            this.tCellInfoList = new ArrayList(pState.tCellInfoList);
        } catch (Exception unused) {
            this.tCellInfoList = null;
        }
        this.tIsDataEnabled = pState.tIsDataEnabled;
        this.tDataState = pState.tDataState;
        this.tNetworkType = pState.tNetworkType;
        this.tCallState = pState.tCallState;
        this.tCellID = pState.tCellID;
        this.tChNumber = pState.tChNumber;
        this.lDuplexMode = pState.lDuplexMode;
        this.lChNumber = pState.lChNumber;
        int[] iArr = pState.lCellBandwidths;
        if (iArr != null) {
            this.lCellBandwidths = Arrays.copyOf(iArr, iArr.length);
        }
        this.tServingCellInfo = PCellInfo.copy(pState.tServingCellInfo);
        this.subscriptionId = pState.subscriptionId;
        this.defaultSubscriptionId = pState.defaultSubscriptionId;
        this.lastListenerUpdateTime = pState.lastListenerUpdateTime;
        this.tIsRoaming = pState.tIsRoaming;
        this.telephonyManager = pState.telephonyManager;
    }

    public void detect5GMode(Integer num) {
        int i;
        if (num.intValue() != 20 || (i = this.tCellID) == Integer.MAX_VALUE || i <= 0) {
            this.t5GMode = "NSA";
        } else {
            this.t5GMode = "SA";
        }
    }

    public JSONObject fillJson(JSONObject jSONObject) {
        return fillJson(jSONObject, false);
    }

    public void generateNewState(Context context) {
        Integer m6829N;
        Integer num = 20;
        this.tSimOperatorName = null;
        this.tNetworkOperatorName = null;
        this.tSimCountryIso = null;
        this.tNetworkCountryIso = null;
        this.tSimOperator = null;
        this.tNetworkOperator = null;
        this.tPhoneTypeStr = null;
        this.t5GMode = null;
        this.tActiveConnection = null;
        this.tDataState = Integer.MAX_VALUE;
        this.tChNumber = Integer.MAX_VALUE;
        this.tCellID = Integer.MAX_VALUE;
        this.tCallState = Integer.MAX_VALUE;
        this.tNetworkType = Integer.MAX_VALUE;
        this.tCellInfoList = null;
        this.tIsRoaming = false;
        this.tIsDataEnabled = false;
        TelephonyManager telephonyManager = this.telephonyManager;
        boolean z = context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0;
        this.generateNewStateTimestamp = System.currentTimeMillis();
        registerListenersForPState(z);
        this.tDataState = telephonyManager.getDataState();
        try {
            this.tCallState = telephonyManager.getCallState();
            this.tIsDataEnabled = telephonyManager.isDataEnabled();
        } catch (Exception unused) {
        }
        this.tCellInfoList = PCellInfo.getCellListSupportBGAndroid10(context, this.telephonyManager);
        if (telephonyManager.getNetworkOperator() != null && !telephonyManager.getNetworkOperator().isEmpty()) {
            this.tNetworkOperator = telephonyManager.getNetworkOperator();
        }
        if (telephonyManager.getNetworkOperatorName() != null && !telephonyManager.getNetworkOperatorName().isEmpty()) {
            this.tNetworkOperatorName = telephonyManager.getNetworkOperatorName();
        }
        if (telephonyManager.getSimOperator() != null && !telephonyManager.getSimOperator().isEmpty()) {
            this.tSimOperator = telephonyManager.getSimOperator();
        }
        if (telephonyManager.getSimOperatorName() != null && !telephonyManager.getSimOperatorName().isEmpty()) {
            this.tSimOperatorName = telephonyManager.getSimOperatorName();
        }
        if (telephonyManager.getNetworkCountryIso() != null && !telephonyManager.getNetworkCountryIso().isEmpty()) {
            this.tNetworkCountryIso = telephonyManager.getNetworkCountryIso();
        }
        if (telephonyManager.getSimCountryIso() != null && !telephonyManager.getSimCountryIso().isEmpty()) {
            this.tSimCountryIso = telephonyManager.getSimCountryIso();
        }
        this.tIsRoaming = Sw2.m6818C(context, telephonyManager);
        if (telephonyManager.getPhoneType() == 0) {
            this.tPhoneTypeStr = "NONE";
        } else if (telephonyManager.getPhoneType() == 1) {
            this.tPhoneTypeStr = "GSM";
        } else if (telephonyManager.getPhoneType() == 2) {
            this.tPhoneTypeStr = "CDMA";
        } else if (telephonyManager.getPhoneType() == 3) {
            this.tPhoneTypeStr = "SIP";
        } else {
            this.tPhoneTypeStr = "UNKNOWN_" + telephonyManager.getPhoneType();
        }
        PCellInfo servingCellInfo = PCellInfo.getServingCellInfo(this.tCellInfoList);
        this.tServingCellInfo = servingCellInfo;
        if (servingCellInfo != null) {
            this.tCellID = (int) servingCellInfo.getCellId();
            this.tChNumber = this.tServingCellInfo.getChannelNumber();
        }
        PCellInfo pCellInfo = this.tServingCellInfo;
        if (pCellInfo == null || pCellInfo.getType() == null) {
            try {
                int networkType = telephonyManager.getNetworkType();
                this.tNetworkType = networkType;
                if (Sw2.m6823H(networkType) && (m6829N = Sw2.m6829N(context, this.telephonyManager)) != null) {
                    this.tNetworkType = m6829N.intValue();
                }
            } catch (Exception unused2) {
                this.tNetworkType = Integer.MAX_VALUE;
            }
            int i = this.tNetworkType;
            if (i == 0 || i == Integer.MAX_VALUE) {
                Integer m6827L = Sw2.m6827L(context, this.telephonyManager);
                if (m6827L == null || !(m6827L.intValue() == 100 || m6827L.intValue() == 101 || m6827L.intValue() == 20)) {
                    num = m6827L;
                } else {
                    detect5GMode(m6827L);
                }
                this.tNetworkType = num != null ? num.intValue() : 0;
            }
            if (Sw2.m6824I(context)) {
                this.tActiveConnection = "WIFI";
                return;
            } else {
                this.tActiveConnection = Sw2.m6833R(this.tNetworkType);
                return;
            }
        }
        String type = this.tServingCellInfo.getType();
        Integer m6827L2 = Sw2.m6827L(context, this.telephonyManager);
        if (m6827L2 != null && m6827L2.intValue() == 18) {
            this.tNetworkType = 18;
        } else if (type.contentEquals("Gsm")) {
            this.tNetworkType = 1;
        } else if (type.contentEquals("Cdma")) {
            this.tNetworkType = 4;
        } else if (type.contentEquals("Tdscdma")) {
            this.tNetworkType = 17;
        } else if (type.contentEquals("Wcdma")) {
            this.tNetworkType = 3;
        } else if (type.contentEquals("Lte")) {
            this.tNetworkType = 13;
            if (Sw2.m6829N(context, this.telephonyManager) != null) {
                detect5GMode(Integer.valueOf(this.tNetworkType));
                this.tNetworkType = 20;
            }
        } else if (type.contentEquals("Nr")) {
            this.tNetworkType = 20;
            detect5GMode(num);
        }
        if (Sw2.m6824I(context)) {
            this.tActiveConnection = "WIFI";
        } else {
            this.tActiveConnection = Sw2.m6833R(this.tNetworkType);
        }
    }

    public Integer getLac() {
        return getSCellInfo().getLAC() != Integer.MAX_VALUE ? Integer.valueOf(getSCellInfo().getLAC()) : Integer.valueOf(getSCellInfo().getTAC());
    }

    public SCellInfo getSCellInfo() {
        SCellInfo sCellInfo = new SCellInfo();
        PCellInfo pCellInfo = this.tServingCellInfo;
        if (pCellInfo != null) {
            sCellInfo.setLAC(pCellInfo.getLAC());
            sCellInfo.setTAC(this.tServingCellInfo.getTAC());
            sCellInfo.setCellId(this.tServingCellInfo.getCellId());
            sCellInfo.setMCC(this.tServingCellInfo.getMCC());
            sCellInfo.setMNC(this.tServingCellInfo.getMNC());
            sCellInfo.setChannelNumber(this.tServingCellInfo.getChannelNumber());
            sCellInfo.setType(this.tServingCellInfo.getType());
            if (this.tServingCellInfo.getGsmRssi() != null) {
                sCellInfo.setGsmRSSI(this.tServingCellInfo.getGsmRssi().intValue());
            } else if (this.tServingCellInfo.getWcdmaRscp() != null) {
                sCellInfo.setWcdmaRSCP(this.tServingCellInfo.getWcdmaRscp().intValue());
            } else if (this.tServingCellInfo.getLteRsrp() != null) {
                sCellInfo.setLteRSRP(this.tServingCellInfo.getLteRsrp().intValue());
            } else if (this.tServingCellInfo.getNrSsRsrp() != null) {
                sCellInfo.setNrRSRP(this.tServingCellInfo.getNrSsRsrp().intValue());
            }
            if (this.tServingCellInfo.getLteRssnr() != null) {
                sCellInfo.setLteRSSNR(this.tServingCellInfo.getLteRssnr().intValue());
            }
            if (this.tServingCellInfo.getLteCqi() != null) {
                sCellInfo.setLteCQI(this.tServingCellInfo.getLteCqi().intValue());
            }
            if (this.tServingCellInfo.getLteRsrq() != null) {
                sCellInfo.setLteRSRQ(this.tServingCellInfo.getLteRsrq().intValue());
            }
            if (this.tServingCellInfo.getNrSsRsrq() != null) {
                sCellInfo.setLteRSRQ(this.tServingCellInfo.getNrSsRsrq().intValue());
            }
            if (this.tServingCellInfo.getNrSsSinr() != null) {
                sCellInfo.setNrSINR(this.tServingCellInfo.getNrSsSinr().intValue());
            }
        }
        sCellInfo.setNetworkOperator(this.tNetworkOperator);
        sCellInfo.setNetworkOperatorName(this.tNetworkOperatorName);
        sCellInfo.setSimOperator(this.tSimOperator);
        sCellInfo.setSimOperatorName(this.tSimOperatorName);
        C10381bz2.m10882t().getClass();
        Integer m10887y = C10381bz2.m10887y();
        Integer m10877B = C10381bz2.m10877B();
        sCellInfo.setFromCallSim(this.subscriptionId == m10887y.intValue());
        sCellInfo.setFromDataSim(this.subscriptionId == m10877B.intValue());
        sCellInfo.setRoaming(this.tIsRoaming);
        return sCellInfo;
    }

    public Integer getSignalLevel() {
        return Sw2.m6855t(this.tNetworkType) ? Integer.valueOf(this.lGSM_RSSI) : Sw2.m6816A(this.tNetworkType) ? Integer.valueOf(this.lWCDMA_RSCP) : Integer.valueOf(this.lLTE_RSRP);
    }

    public Integer getSignalQuality() {
        return Sw2.m6855t(this.tNetworkType) ? Integer.valueOf(this.lGSM_BER) : Sw2.m6816A(this.tNetworkType) ? Integer.valueOf(this.lWCDMA_ECNO) : Integer.valueOf(this.lLTE_RSRQ);
    }

    public TelephonyManager getTelephonyManager() {
        return this.telephonyManager;
    }

    public void resetSignals() {
        this.lWCDMA_RSCP_RAW = Integer.MAX_VALUE;
        this.lGSM_RSSI_RAW = Integer.MAX_VALUE;
        this.lGSM_BER_RAW = Integer.MAX_VALUE;
        this.lLTE_RSRQ_RAW = Integer.MAX_VALUE;
        this.lLTE_RSRP_RAW = Integer.MAX_VALUE;
        this.lNR_LEVEL = Integer.MAX_VALUE;
        this.lNR_CSI_RSRP = Integer.MAX_VALUE;
        this.lNR_CSI_RSRQ = Integer.MAX_VALUE;
        this.lNR_CSI_SINR = Integer.MAX_VALUE;
        this.lNR_SS_RSRP = Integer.MAX_VALUE;
        this.lNR_SS_RSRQ = Integer.MAX_VALUE;
        this.lNR_SS_SINR = Integer.MAX_VALUE;
        this.lWCDMA_RSCP = Integer.MAX_VALUE;
        this.lLTE_TIMING_ADVANCE = Integer.MAX_VALUE;
        this.lLTE_LEVEL = Integer.MAX_VALUE;
        this.lLTE_RSSI = Integer.MAX_VALUE;
        this.lLTE_CQI = Integer.MAX_VALUE;
        this.lLTE_RSSNR = Integer.MAX_VALUE;
        this.lLTE_RSRQ = Integer.MAX_VALUE;
        this.lLTE_RSRP = Integer.MAX_VALUE;
        this.lCDMA_LEVEL = Integer.MAX_VALUE;
        this.lEVDO_SNR = Integer.MAX_VALUE;
        this.lCDMA_ECIO = Integer.MAX_VALUE;
        this.lCDMA_dBm = Integer.MAX_VALUE;
        this.lWCDMA_ECNO = Integer.MAX_VALUE;
        this.lGSM_TIMING_ADVANCE = Integer.MAX_VALUE;
        this.lGSM_LEVEL = Integer.MAX_VALUE;
        this.lGSM_BER = Integer.MAX_VALUE;
        this.lGSM_RSSI = Integer.MAX_VALUE;
        this.lTDSCDMA_LEVEL = Integer.MAX_VALUE;
        this.lTDSCDMA_RSRP = Integer.MAX_VALUE;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PState{lCallState=");
        sb.append(this.lCallState);
        sb.append(", lDataConnection=");
        sb.append(this.lDataConnection);
        sb.append(", lServiceState=");
        sb.append(this.lServiceState);
        sb.append(", lServiceStateStr='");
        sb.append(this.lServiceStateStr);
        sb.append("', lSignalStrengthStr='");
        sb.append(this.lSignalStrengthStr);
        sb.append("', lTDSCDMA_RSRP=");
        sb.append(this.lTDSCDMA_RSRP);
        sb.append(", lTDSCDMA_LEVEL=");
        sb.append(this.lTDSCDMA_LEVEL);
        sb.append(", lGSM_RSSI=");
        sb.append(this.lGSM_RSSI);
        sb.append(", lGSM_BER=");
        sb.append(this.lGSM_BER);
        sb.append(", lGSM_LEVEL=");
        sb.append(this.lGSM_LEVEL);
        sb.append(", lGSM_TIMING_ADVANCE=");
        sb.append(this.lGSM_TIMING_ADVANCE);
        sb.append(", lCDMA_dBm=");
        sb.append(this.lCDMA_dBm);
        sb.append(", lCDMA_ECIO=");
        sb.append(this.lCDMA_ECIO);
        sb.append(", lEVDO_SNR=");
        sb.append(this.lEVDO_SNR);
        sb.append(", lCDMA_LEVEL=");
        sb.append(this.lCDMA_LEVEL);
        sb.append(", lLTE_RSRP=");
        sb.append(this.lLTE_RSRP);
        sb.append(", lLTE_RSRQ=");
        sb.append(this.lLTE_RSRQ);
        sb.append(", lLTE_RSSNR=");
        sb.append(this.lLTE_RSSNR);
        sb.append(", lLTE_CQI=");
        sb.append(this.lLTE_CQI);
        sb.append(", lLTE_RSSI=");
        sb.append(this.lLTE_RSSI);
        sb.append(", lLTE_LEVEL=");
        sb.append(this.lLTE_LEVEL);
        sb.append(", lLTE_TIMING_ADVANCE=");
        sb.append(this.lLTE_TIMING_ADVANCE);
        sb.append(", lWCDMA_RSCP=");
        sb.append(this.lWCDMA_RSCP);
        sb.append(", lNR_SS_SINR=");
        sb.append(this.lNR_SS_SINR);
        sb.append(", lNR_SS_RSRQ=");
        sb.append(this.lNR_SS_RSRQ);
        sb.append(", lNR_SS_RSRP=");
        sb.append(this.lNR_SS_RSRP);
        sb.append(", lNR_CSI_SINR=");
        sb.append(this.lNR_CSI_SINR);
        sb.append(", lNR_CSI_RSRQ=");
        sb.append(this.lNR_CSI_RSRQ);
        sb.append(", lNR_CSI_RSRP=");
        sb.append(this.lNR_CSI_RSRP);
        sb.append(", lNR_LEVEL=");
        sb.append(this.lNR_LEVEL);
        sb.append(", lLTE_RSRP_RAW=");
        sb.append(this.lLTE_RSRP_RAW);
        sb.append(", lLTE_RSRQ_RAW=");
        sb.append(this.lLTE_RSRQ_RAW);
        sb.append(", lGSM_BER_RAW=");
        sb.append(this.lGSM_BER_RAW);
        sb.append(", lGSM_RSSI_RAW=");
        sb.append(this.lGSM_RSSI_RAW);
        sb.append(", lWCDMA_RSCP_RAW=");
        sb.append(this.lWCDMA_RSCP_RAW);
        sb.append(", t5GMode='");
        sb.append(this.t5GMode);
        sb.append("', tActiveConnection='");
        sb.append(this.tActiveConnection);
        sb.append("', tPhoneTypeStr='");
        sb.append(this.tPhoneTypeStr);
        sb.append("', tNetworkOperator='");
        sb.append(this.tNetworkOperator);
        sb.append("', tNetworkOperatorName='");
        sb.append(this.tNetworkOperatorName);
        sb.append("', tSimOperator='");
        sb.append(this.tSimOperator);
        sb.append("', tNetworkCountryIso='");
        sb.append(this.tNetworkCountryIso);
        sb.append("', tSimCountryIso='");
        sb.append(this.tSimCountryIso);
        sb.append("', tCellInfoList=");
        sb.append(this.tCellInfoList);
        sb.append(", tIsDataEnabled=");
        sb.append(this.tIsDataEnabled);
        sb.append(", tDataState=");
        sb.append(this.tDataState);
        sb.append(", tNetworkType=");
        sb.append(this.tNetworkType);
        sb.append(", tCallState=");
        sb.append(this.tCallState);
        sb.append(", tCellID=");
        sb.append(this.tCellID);
        sb.append(", tChNumber=");
        sb.append(this.tChNumber);
        sb.append(", lDuplexMode='");
        sb.append(this.lDuplexMode);
        sb.append("', lChNumber=");
        sb.append(this.lChNumber);
        sb.append(", lCellBandwidths=");
        sb.append(Arrays.toString(this.lCellBandwidths));
        sb.append(", tServingCellInfo=");
        sb.append(this.tServingCellInfo);
        sb.append(", subscriptionId=");
        sb.append(this.subscriptionId);
        sb.append(", defaultSubscriptionId=");
        sb.append(this.defaultSubscriptionId);
        sb.append(", tIsRoaming=");
        return GD0.m2532n(sb, this.tIsRoaming, '}');
    }

    public JSONObject fillJson(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            String m6833R = Sw2.m6833R(this.tNetworkType);
            PCellInfo pCellInfo = this.tServingCellInfo;
            if (pCellInfo != null) {
                jSONObject2.put("Timestamp", pCellInfo.timeStamp);
                int[] iArr = this.tServingCellInfo.bands;
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i : this.tServingCellInfo.bands) {
                        sb.append(i + C5626m.f40461ad);
                    }
                    jSONObject2.put("Bands", sb.toString().substring(0, sb.length() - 1));
                }
                if (this.tServingCellInfo.getMCC() != Integer.MAX_VALUE) {
                    jSONObject2.put("MCC", this.tServingCellInfo.getMCC());
                } else if (this.tServingCellInfo.getMCCStr() != null) {
                    jSONObject2.put("MCC", this.tServingCellInfo.getMCCStr());
                }
                if (this.tServingCellInfo.getMNC() != Integer.MAX_VALUE) {
                    jSONObject2.put("MNC", this.tServingCellInfo.getMNC());
                } else if (this.tServingCellInfo.getMNCStr() != null) {
                    jSONObject2.put("MNC", this.tServingCellInfo.getMNCStr());
                }
                if (this.tServingCellInfo.getLAC() != Integer.MAX_VALUE) {
                    jSONObject2.put("LAC", this.tServingCellInfo.getLAC());
                }
                if (this.tServingCellInfo.getTAC() != Integer.MAX_VALUE) {
                    jSONObject2.put("TAC", this.tServingCellInfo.getTAC());
                }
            }
            int i2 = this.tCellID;
            if (i2 != Integer.MAX_VALUE) {
                jSONObject2.put("CellID", i2);
            }
            if (!m6833R.isEmpty()) {
                jSONObject2.put("NetworkType", m6833R);
            }
            String str = this.t5GMode;
            if (str != null && !str.isEmpty()) {
                jSONObject2.put("5GMode", this.t5GMode);
            }
            String str2 = this.tActiveConnection;
            if (str2 != null && !str2.isEmpty()) {
                jSONObject2.put("ActiveConnType", this.tActiveConnection);
            }
            int i3 = this.tChNumber;
            if (i3 != Integer.MAX_VALUE) {
                jSONObject2.put("ChNumber", i3);
            }
            int[] iArr2 = this.lCellBandwidths;
            if (iArr2 != null && iArr2.length > 0) {
                jSONObject2.put("CellBandwidths", Arrays.toString(iArr2));
            }
            String str3 = this.tNetworkOperator;
            if (str3 != null && !str3.isEmpty()) {
                jSONObject2.put("NetworkOperator", this.tNetworkOperator);
            }
            String str4 = this.tNetworkOperatorName;
            if (str4 != null && !str4.isEmpty()) {
                jSONObject2.put("NetworkOperatorName", this.tNetworkOperatorName);
            }
            String str5 = this.tSimOperator;
            if (str5 != null && !str5.isEmpty()) {
                jSONObject2.put("SimOperator", this.tSimOperator);
            }
            String str6 = this.tNetworkCountryIso;
            if (str6 != null && !str6.isEmpty()) {
                jSONObject2.put("NetworkCountryIso", this.tNetworkCountryIso);
            }
            String str7 = this.tSimCountryIso;
            if (str7 != null && !str7.isEmpty()) {
                jSONObject2.put("SimCountryIso", this.tSimCountryIso);
            }
            String str8 = this.tPhoneTypeStr;
            if (str8 != null && !str8.isEmpty()) {
                jSONObject2.put("PhoneType", this.tPhoneTypeStr);
            }
            String str9 = this.lDuplexMode;
            if (str9 != null && !str9.isEmpty()) {
                jSONObject2.put("DuplexMode", this.lDuplexMode);
            }
            jSONObject2.put("Roaming", this.tIsRoaming);
            if (z) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    PCellInfo servingCellInfo = PCellInfo.getServingCellInfo(this.tCellInfoList);
                    List<PCellInfo> neighborCellInfoList = PCellInfo.getNeighborCellInfoList(this.tCellInfoList);
                    if (servingCellInfo != null) {
                        jSONObject3.put("Servers", new JSONObject().put("0", servingCellInfo.getJsonObject(true)));
                    }
                    if (neighborCellInfoList != null && !neighborCellInfoList.isEmpty()) {
                        JSONObject jSONObject4 = new JSONObject();
                        Integer num = 0;
                        Iterator<PCellInfo> it = neighborCellInfoList.iterator();
                        while (it.hasNext()) {
                            jSONObject4.put(num.toString(), it.next().getJsonObject(true));
                            num = Integer.valueOf(num.intValue() + 1);
                        }
                        jSONObject3.put("Neighbours", jSONObject4);
                    }
                    jSONObject2.put("CellList", jSONObject3);
                } catch (Exception unused) {
                }
            }
            jSONObject.put(SUB_PREFIX_STR + this.subscriptionId, jSONObject2);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    public PState(TelephonyManager telephonyManager, int i) {
        this.lCallState = Integer.MAX_VALUE;
        this.lDataConnection = Integer.MAX_VALUE;
        this.lServiceState = Integer.MAX_VALUE;
        this.lServiceStateStr = null;
        this.lSignalStrengthStr = null;
        this.lSignalStrength = null;
        this.SNR = 0;
        this.lTDSCDMA_RSRP = Integer.MAX_VALUE;
        this.lTDSCDMA_LEVEL = Integer.MAX_VALUE;
        this.lGSM_RSSI = Integer.MAX_VALUE;
        this.lWCDMA_ECNO = Integer.MAX_VALUE;
        this.lGSM_BER = Integer.MAX_VALUE;
        this.lGSM_LEVEL = Integer.MAX_VALUE;
        this.lGSM_TIMING_ADVANCE = Integer.MAX_VALUE;
        this.lCDMA_dBm = Integer.MAX_VALUE;
        this.lCDMA_ECIO = Integer.MAX_VALUE;
        this.lEVDO_SNR = Integer.MAX_VALUE;
        this.lCDMA_LEVEL = Integer.MAX_VALUE;
        this.lLTE_RSRP = Integer.MAX_VALUE;
        this.lLTE_RSRQ = Integer.MAX_VALUE;
        this.lLTE_RSSNR = Integer.MAX_VALUE;
        this.lLTE_CQI = Integer.MAX_VALUE;
        this.lLTE_RSSI = Integer.MAX_VALUE;
        this.lLTE_LEVEL = Integer.MAX_VALUE;
        this.lLTE_TIMING_ADVANCE = Integer.MAX_VALUE;
        this.lWCDMA_RSCP = Integer.MAX_VALUE;
        this.lNR_SS_SINR = Integer.MAX_VALUE;
        this.lNR_SS_RSRQ = Integer.MAX_VALUE;
        this.lNR_SS_RSRP = Integer.MAX_VALUE;
        this.lNR_CSI_SINR = Integer.MAX_VALUE;
        this.lNR_CSI_RSRQ = Integer.MAX_VALUE;
        this.lNR_CSI_RSRP = Integer.MAX_VALUE;
        this.lNR_LEVEL = Integer.MAX_VALUE;
        this.lLTE_RSRP_RAW = Integer.MAX_VALUE;
        this.lLTE_RSRQ_RAW = Integer.MAX_VALUE;
        this.lGSM_BER_RAW = Integer.MAX_VALUE;
        this.lGSM_RSSI_RAW = Integer.MAX_VALUE;
        this.lWCDMA_RSCP_RAW = Integer.MAX_VALUE;
        this.t5GMode = null;
        this.tActiveConnection = null;
        this.tPhoneTypeStr = null;
        this.tNetworkOperator = null;
        this.tNetworkOperatorName = null;
        this.tSimOperator = null;
        this.tNetworkCountryIso = null;
        this.tSimCountryIso = null;
        this.tIsDataEnabled = false;
        this.tDataState = Integer.MAX_VALUE;
        this.tNetworkType = Integer.MAX_VALUE;
        this.tCallState = Integer.MAX_VALUE;
        this.tCellID = Integer.MAX_VALUE;
        this.tChNumber = Integer.MAX_VALUE;
        this.lDuplexMode = null;
        this.lChNumber = Integer.MAX_VALUE;
        this.lCellBandwidths = null;
        this.tServingCellInfo = null;
        this.tSimOperatorName = null;
        this.pStateListener = null;
        this.pStateListenerTimeoutThread = null;
        this.listenersLooperForPState = new Looper[1];
        this.defaultSubscriptionId = Integer.MAX_VALUE;
        this.tIsRoaming = false;
        this.telephonyManager = telephonyManager;
        this.subscriptionId = i;
        C10381bz2.m10882t().getClass();
        this.defaultSubscriptionId = C10381bz2.m10887y().intValue();
    }
}

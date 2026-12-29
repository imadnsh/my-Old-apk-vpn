package com.speedchecker.android.sdk.Models.Passive;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.CellIdentity;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.util.SparseIntArray;
import androidx.media3.common.C1848C;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p000.AbstractC10693du2;
import p000.AbstractC13627vt2;
import p000.AbstractC8323vk;
import p000.AbstractC9429Oj1;
import p000.C9483Pj1;
import p000.Gu2;
import p000.Ku2;
import p000.Nt2;
import p000.OX0;
import p000.Sw2;
import p000.Vt2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class PCellInfo {
    private int CdmaNetworkId;
    private int CdmaSystemId;
    private int GSMBsic;
    private int LAC;
    private int LTEPci;
    private int MCC;
    private String MCCStr;
    private int MNC;
    private String MNCStr;
    private int NrPci;
    private int TAC;
    private int TdscdmaCpid;
    private int WcdmaPsc;
    public int[] bands;
    private List<Integer> cdmaDbm;
    private List<Integer> cdmaEcio;
    private List<Integer> cdmaLevel;
    private long cellId;
    private int channelNumber;
    private int connected;
    private List<Integer> evdoSnr;
    private List<Integer> gsmBer;
    private List<Integer> gsmLevel;
    private List<Integer> gsmRssi;
    private List<Integer> gsmTimingAdvance;
    private List<Integer> lteCqi;
    private long lteENBId;
    private List<Integer> lteLevel;
    private List<Integer> lteRsrp;
    private List<Integer> lteRsrq;
    private List<Integer> lteRssi;
    private List<Integer> lteRssnr;
    private long lteSectorId;
    private List<Integer> lteTimingAdvance;
    private long nrCellId;
    private List<Integer> nrCsiRsrp;
    private List<Integer> nrCsiRsrq;
    private List<Integer> nrCsiSinr;
    private long nrENBId;
    private List<Integer> nrLevel;
    private List<Integer> nrSsRsrp;
    private List<Integer> nrSsRsrq;
    private List<Integer> nrSsSinr;
    private int primaryServingConn;
    private int secondaryServingConn;
    private List<Integer> tdscdmaLevel;
    private List<Integer> tdscdmaRsrp;
    public Long timeStamp;
    private String type;
    private int vis;
    private long wcdmaCellId;
    private long wcdmaRnc;
    private List<Integer> wcdmaRscp;

    public interface ICellListCallback {
        void onCellListUpdate(List<CellInfo> list);
    }

    public PCellInfo() {
        this(2147483647L, null, Integer.MAX_VALUE);
    }

    private SparseIntArray convertListToSparseIntArray(List<Integer> list) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        if (list != null) {
            try {
                for (Integer num : list) {
                    int i = sparseIntArray.get(num.intValue(), Integer.MAX_VALUE);
                    if (i == Integer.MAX_VALUE) {
                        sparseIntArray.put(num.intValue(), 1);
                    } else {
                        sparseIntArray.put(num.intValue(), i + 1);
                    }
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
                return sparseIntArray;
            }
        }
        return sparseIntArray;
    }

    public static PCellInfo copy(PCellInfo pCellInfo) {
        if (pCellInfo == null) {
            return null;
        }
        PCellInfo pCellInfo2 = new PCellInfo(pCellInfo.cellId, pCellInfo.type, pCellInfo.channelNumber);
        pCellInfo2.timeStamp = pCellInfo.timeStamp;
        pCellInfo2.vis = pCellInfo.vis;
        pCellInfo2.connected = pCellInfo.connected;
        pCellInfo2.cellId = pCellInfo.cellId;
        pCellInfo2.channelNumber = pCellInfo.channelNumber;
        pCellInfo2.type = pCellInfo.type;
        pCellInfo2.MCC = pCellInfo.MCC;
        pCellInfo2.MNC = pCellInfo.MNC;
        pCellInfo2.LAC = pCellInfo.LAC;
        pCellInfo2.primaryServingConn = pCellInfo.primaryServingConn;
        pCellInfo2.secondaryServingConn = pCellInfo.secondaryServingConn;
        pCellInfo2.TAC = pCellInfo.TAC;
        pCellInfo2.MCCStr = pCellInfo.MCCStr;
        pCellInfo2.MNCStr = pCellInfo.MNCStr;
        pCellInfo2.NrPci = pCellInfo.NrPci;
        pCellInfo2.gsmRssi = new ArrayList(pCellInfo.gsmRssi);
        pCellInfo2.tdscdmaRsrp = new ArrayList(pCellInfo.tdscdmaRsrp);
        pCellInfo2.tdscdmaLevel = new ArrayList(pCellInfo.tdscdmaLevel);
        pCellInfo2.gsmBer = new ArrayList(pCellInfo.gsmBer);
        pCellInfo2.gsmLevel = new ArrayList(pCellInfo.gsmLevel);
        pCellInfo2.gsmTimingAdvance = new ArrayList(pCellInfo.gsmTimingAdvance);
        pCellInfo2.cdmaDbm = new ArrayList(pCellInfo.cdmaDbm);
        pCellInfo2.cdmaEcio = new ArrayList(pCellInfo.cdmaEcio);
        pCellInfo2.evdoSnr = new ArrayList(pCellInfo.evdoSnr);
        pCellInfo2.cdmaLevel = new ArrayList(pCellInfo.cdmaLevel);
        pCellInfo2.lteRsrp = new ArrayList(pCellInfo.lteRsrp);
        pCellInfo2.lteRsrq = new ArrayList(pCellInfo.lteRsrq);
        pCellInfo2.lteRssnr = new ArrayList(pCellInfo.lteRssnr);
        pCellInfo2.lteCqi = new ArrayList(pCellInfo.lteCqi);
        pCellInfo2.lteRssi = new ArrayList(pCellInfo.lteRssi);
        pCellInfo2.lteLevel = new ArrayList(pCellInfo.lteLevel);
        pCellInfo2.lteTimingAdvance = new ArrayList(pCellInfo.lteTimingAdvance);
        pCellInfo2.wcdmaRscp = new ArrayList(pCellInfo.wcdmaRscp);
        pCellInfo2.nrSsSinr = new ArrayList(pCellInfo.nrSsSinr);
        pCellInfo2.nrSsRsrq = new ArrayList(pCellInfo.nrSsRsrq);
        pCellInfo2.nrCsiSinr = new ArrayList(pCellInfo.nrCsiSinr);
        pCellInfo2.nrCsiRsrq = new ArrayList(pCellInfo.nrCsiRsrq);
        pCellInfo2.nrLevel = new ArrayList(pCellInfo.nrLevel);
        pCellInfo2.nrCsiRsrp = new ArrayList(pCellInfo.nrCsiRsrp);
        pCellInfo2.nrSsRsrp = new ArrayList(pCellInfo.nrSsRsrp);
        pCellInfo2.wcdmaCellId = pCellInfo.wcdmaCellId;
        pCellInfo2.wcdmaRnc = pCellInfo.wcdmaRnc;
        return pCellInfo2;
    }

    public static void fillPCellInfo(CellInfo cellInfo, PCellInfo pCellInfo) {
        CellIdentityTdscdma cellIdentity;
        int uarfcn;
        int lac;
        String mccString;
        String mncString;
        CellSignalStrengthTdscdma cellSignalStrength;
        int cid;
        int cpid;
        int rscp;
        int dbm;
        int dbm2;
        int level;
        int level2;
        int rscp2;
        CellIdentity cellIdentity2;
        int nrarfcn;
        int tac;
        String mccString2;
        String mncString2;
        CellSignalStrength cellSignalStrength2;
        long nci;
        int pci;
        int ssSinr;
        int ssRsrq;
        int ssRsrp;
        int dbm3;
        int dbm4;
        int csiSinr;
        int csiRsrq;
        int csiRsrp;
        int level3;
        int level4;
        int csiRsrp2;
        int csiRsrq2;
        int csiSinr2;
        int ssRsrp2;
        int ssRsrq2;
        int ssSinr2;
        int rssi;
        int rssi2;
        int[] bands;
        int bitErrorRate;
        int bitErrorRate2;
        pCellInfo.timeStamp = Long.valueOf(System.currentTimeMillis() - ((SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / C1848C.MICROS_PER_SECOND));
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity3 = cellInfoGsm.getCellIdentity();
            int i = Build.VERSION.SDK_INT;
            pCellInfo.setChannelNumber(cellIdentity3.getArfcn());
            pCellInfo.setGSMBsic(cellIdentity3.getBsic());
            CellSignalStrengthGsm cellSignalStrength3 = cellInfoGsm.getCellSignalStrength();
            pCellInfo.setLAC(cellIdentity3.getLac());
            pCellInfo.setMCC(cellIdentity3.getMcc());
            pCellInfo.setMNC(cellIdentity3.getMnc());
            pCellInfo.setType("Gsm");
            pCellInfo.setCellId(cellIdentity3.getCid());
            if (Nt2.m5056c(cellSignalStrength3.getDbm()) != null) {
                pCellInfo.putGsmRssi(cellSignalStrength3.getDbm());
            } else if (Nt2.m5054a(cellSignalStrength3.getAsuLevel()) != null) {
                pCellInfo.putGsmRssi(Nt2.m5054a(cellSignalStrength3.getAsuLevel()).intValue());
            }
            if (i >= 29) {
                bitErrorRate = cellSignalStrength3.getBitErrorRate();
                if (Nt2.m5055b(bitErrorRate) != null) {
                    bitErrorRate2 = cellSignalStrength3.getBitErrorRate();
                    pCellInfo.putGsmBer(bitErrorRate2);
                }
            }
            if (Nt2.m5057d(cellSignalStrength3.getLevel()) != null) {
                pCellInfo.putGsmLevel(cellSignalStrength3.getLevel());
            }
            if (Nt2.m5058e(cellSignalStrength3.getTimingAdvance()) != null) {
                pCellInfo.putGsmTimingAdvance(cellSignalStrength3.getTimingAdvance());
                return;
            }
            return;
        }
        if (cellInfo instanceof CellInfoLte) {
            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
            CellIdentityLte cellIdentity4 = cellInfoLte.getCellIdentity();
            int i2 = Build.VERSION.SDK_INT;
            pCellInfo.setChannelNumber(cellIdentity4.getEarfcn());
            CellSignalStrengthLte cellSignalStrength4 = cellInfoLte.getCellSignalStrength();
            pCellInfo.setTAC(cellIdentity4.getTac());
            pCellInfo.setMCC(cellIdentity4.getMcc());
            pCellInfo.setMNC(cellIdentity4.getMnc());
            pCellInfo.setType("Lte");
            pCellInfo.setCellId(cellIdentity4.getCi());
            pCellInfo.setLTEPci(cellIdentity4.getPci());
            if (i2 >= 30) {
                bands = cellIdentity4.getBands();
                pCellInfo.bands = bands;
            }
            if (Vt2.m7775b(cellSignalStrength4.getRsrp()) != null) {
                pCellInfo.putLteRsrp(cellSignalStrength4.getRsrp());
            } else if (Vt2.m7774a(cellSignalStrength4.getAsuLevel()) != null) {
                pCellInfo.putLteRsrp(Vt2.m7774a(cellSignalStrength4.getAsuLevel()).intValue());
            }
            if (Vt2.m7776d(cellSignalStrength4.getRsrq()) != null) {
                pCellInfo.putLteRsrq(cellSignalStrength4.getRsrq());
            }
            if (Vt2.m7778f(cellSignalStrength4.getRssnr() / 10) != null) {
                pCellInfo.putLteRssnr(cellSignalStrength4.getRssnr() / 10);
            }
            if (Vt2.m7779g(cellSignalStrength4.getCqi()) != null) {
                pCellInfo.putLteCqi(cellSignalStrength4.getCqi());
            }
            if (i2 >= 29) {
                rssi = cellSignalStrength4.getRssi();
                if (Vt2.m7777e(rssi) != null) {
                    rssi2 = cellSignalStrength4.getRssi();
                    pCellInfo.putLteRssi(rssi2);
                }
            }
            if (Vt2.m7780h(cellSignalStrength4.getLevel()) != null) {
                pCellInfo.putLteLevel(cellSignalStrength4.getLevel());
            }
            if (Vt2.m7781j(cellSignalStrength4.getTimingAdvance()) != null) {
                pCellInfo.putLteTimingAdvance(cellSignalStrength4.getTimingAdvance());
                return;
            }
            return;
        }
        if (cellInfo instanceof CellInfoWcdma) {
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            CellIdentityWcdma cellIdentity5 = cellInfoWcdma.getCellIdentity();
            pCellInfo.setChannelNumber(cellIdentity5.getUarfcn());
            CellSignalStrengthWcdma cellSignalStrength5 = cellInfoWcdma.getCellSignalStrength();
            pCellInfo.setLAC(cellIdentity5.getLac());
            pCellInfo.setMCC(cellIdentity5.getMcc());
            pCellInfo.setMNC(cellIdentity5.getMnc());
            pCellInfo.setType("Wcdma");
            pCellInfo.setCellId(cellIdentity5.getCid());
            pCellInfo.setWcdmaPsc(cellIdentity5.getPsc());
            if (Ku2.m4207b(cellSignalStrength5.getDbm()) != null) {
                pCellInfo.putWcdmaRscp(cellSignalStrength5.getDbm());
                return;
            } else {
                if (Ku2.m4206a(cellSignalStrength5.getAsuLevel()) != null) {
                    pCellInfo.putWcdmaRscp(Ku2.m4206a(cellSignalStrength5.getAsuLevel()).intValue());
                    return;
                }
                return;
            }
        }
        if (cellInfo instanceof CellInfoCdma) {
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            CellIdentityCdma cellIdentity6 = cellInfoCdma.getCellIdentity();
            pCellInfo.setType("Cdma");
            CellSignalStrengthCdma cellSignalStrength6 = cellInfoCdma.getCellSignalStrength();
            pCellInfo.setCellId(cellIdentity6.getBasestationId());
            pCellInfo.setCdmaNetworkId(cellIdentity6.getNetworkId());
            pCellInfo.setCdmaSystemId(cellIdentity6.getSystemId());
            if (AbstractC13627vt2.m35234a(cellSignalStrength6.getCdmaDbm()) != null) {
                pCellInfo.putCdmaDbm(cellSignalStrength6.getCdmaDbm());
            } else if (AbstractC13627vt2.m35234a(cellSignalStrength6.getEvdoDbm()) != null) {
                pCellInfo.putCdmaDbm(cellSignalStrength6.getEvdoDbm());
            } else if (AbstractC13627vt2.m35234a(cellSignalStrength6.getDbm()) != null) {
                pCellInfo.putCdmaDbm(cellSignalStrength6.getEvdoDbm());
            }
            if (AbstractC13627vt2.m35236c(cellSignalStrength6.getCdmaEcio()) != null) {
                pCellInfo.putCdmaEcio(cellSignalStrength6.getCdmaEcio());
            } else if (AbstractC13627vt2.m35236c(cellSignalStrength6.getEvdoEcio()) != null) {
                pCellInfo.putCdmaEcio(cellSignalStrength6.getEvdoEcio());
            }
            if (AbstractC13627vt2.m35237d(cellSignalStrength6.getEvdoSnr()) != null) {
                pCellInfo.putEvdoSnr(cellSignalStrength6.getEvdoSnr());
            }
            if (AbstractC13627vt2.m35235b(cellSignalStrength6.getLevel()) != null) {
                pCellInfo.putCdmaLevel(cellSignalStrength6.getLevel());
                return;
            }
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 29 || !AbstractC9429Oj1.m5346v(cellInfo)) {
            if (i3 < 29 || !OX0.m5250r(cellInfo)) {
                return;
            }
            cellIdentity = OX0.m5244l(cellInfo).getCellIdentity();
            uarfcn = cellIdentity.getUarfcn();
            pCellInfo.setChannelNumber(uarfcn);
            lac = cellIdentity.getLac();
            pCellInfo.setLAC(lac);
            mccString = cellIdentity.getMccString();
            pCellInfo.setMCCStr(mccString);
            mncString = cellIdentity.getMncString();
            pCellInfo.setMNCStr(mncString);
            pCellInfo.setType("Tdscdma");
            cellSignalStrength = OX0.m5244l(cellInfo).getCellSignalStrength();
            cid = cellIdentity.getCid();
            pCellInfo.setCellId(cid);
            cpid = cellIdentity.getCpid();
            pCellInfo.setTdscdmaCpid(cpid);
            rscp = cellSignalStrength.getRscp();
            if (Gu2.m2812a(rscp) != null) {
                rscp2 = cellSignalStrength.getRscp();
                pCellInfo.putTdscdmaRsrp(rscp2);
            } else {
                dbm = cellSignalStrength.getDbm();
                if (Gu2.m2812a(dbm) != null) {
                    dbm2 = cellSignalStrength.getDbm();
                    pCellInfo.putTdscdmaRsrp(dbm2);
                }
            }
            level = cellSignalStrength.getLevel();
            if (Gu2.m2813b(level) != null) {
                level2 = cellSignalStrength.getLevel();
                pCellInfo.putTdscdmaLevel(level2);
                return;
            }
            return;
        }
        cellIdentity2 = AbstractC9429Oj1.m5333i(cellInfo).getCellIdentity();
        if (AbstractC9429Oj1.m5348x(cellIdentity2)) {
            nrarfcn = AbstractC9429Oj1.m5332h(cellIdentity2).getNrarfcn();
            pCellInfo.setChannelNumber(nrarfcn);
            tac = AbstractC9429Oj1.m5332h(cellIdentity2).getTac();
            pCellInfo.setTAC(tac);
            mccString2 = AbstractC9429Oj1.m5332h(cellIdentity2).getMccString();
            pCellInfo.setMCCStr(mccString2);
            mncString2 = AbstractC9429Oj1.m5332h(cellIdentity2).getMncString();
            pCellInfo.setMNCStr(mncString2);
            pCellInfo.setType("Nr");
            cellSignalStrength2 = AbstractC9429Oj1.m5333i(cellInfo).getCellSignalStrength();
            CellSignalStrengthNr m5245m = OX0.m5245m(cellSignalStrength2);
            nci = AbstractC9429Oj1.m5332h(cellIdentity2).getNci();
            pCellInfo.setCellId(nci);
            pci = AbstractC9429Oj1.m5332h(cellIdentity2).getPci();
            pCellInfo.setNrPci(pci);
            ssSinr = m5245m.getSsSinr();
            if (AbstractC10693du2.m28940g(ssSinr) != null) {
                ssSinr2 = m5245m.getSsSinr();
                pCellInfo.putNrSsSinr(ssSinr2);
            }
            ssRsrq = m5245m.getSsRsrq();
            if (AbstractC10693du2.m28939f(ssRsrq) != null) {
                ssRsrq2 = m5245m.getSsRsrq();
                pCellInfo.putNrSsRsrq(ssRsrq2);
            }
            ssRsrp = m5245m.getSsRsrp();
            if (AbstractC10693du2.m28938e(ssRsrp) != null) {
                ssRsrp2 = m5245m.getSsRsrp();
                pCellInfo.putNrSsRsrp(ssRsrp2);
            } else {
                dbm3 = m5245m.getDbm();
                if (AbstractC10693du2.m28938e(dbm3) != null) {
                    dbm4 = m5245m.getDbm();
                    pCellInfo.putNrSsRsrp(dbm4);
                }
            }
            csiSinr = m5245m.getCsiSinr();
            if (AbstractC10693du2.m28937d(csiSinr) != null) {
                csiSinr2 = m5245m.getCsiSinr();
                pCellInfo.putNrCsiSinr(csiSinr2);
            }
            csiRsrq = m5245m.getCsiRsrq();
            if (AbstractC10693du2.m28936c(csiRsrq) != null) {
                csiRsrq2 = m5245m.getCsiRsrq();
                pCellInfo.putNrCsiRsrq(csiRsrq2);
            }
            csiRsrp = m5245m.getCsiRsrp();
            if (AbstractC10693du2.m28938e(csiRsrp) != null) {
                csiRsrp2 = m5245m.getCsiRsrp();
                pCellInfo.putNrCsiRsrp(csiRsrp2);
            }
            level3 = m5245m.getLevel();
            if (((level3 < 0 || level3 > 4) ? null : Integer.valueOf(level3)) != null) {
                level4 = m5245m.getLevel();
                pCellInfo.putNrLevel(level4);
            }
        }
    }

    public static List<CellInfo> getCellListSupportBGAndroid10(Context context, TelephonyManager telephonyManager) {
        Executor mainExecutor;
        long j;
        long timestampMillis;
        boolean[] zArr = {false};
        List<CellInfo>[] listArr = {null};
        try {
            listArr[0] = telephonyManager.getAllCellInfo();
        } catch (Exception unused) {
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 29) {
                return listArr[0];
            }
            List<CellInfo> list = listArr[0];
            if (list != null && list.size() >= 1) {
                if (i >= 30) {
                    long currentTimeMillis = System.currentTimeMillis();
                    timestampMillis = listArr[0].get(0).getTimestampMillis();
                    j = currentTimeMillis - timestampMillis;
                } else {
                    TimeUnit.MILLISECONDS.convert(SystemClock.elapsedRealtimeNanos() - listArr[0].get(0).getTimeStamp(), TimeUnit.NANOSECONDS);
                    j = 0;
                }
                if (j < C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                    return listArr[0];
                }
            }
            mainExecutor = context.getMainExecutor();
            telephonyManager.requestCellInfoUpdate(mainExecutor, new C9483Pj1(listArr, zArr));
            long currentTimeMillis2 = System.currentTimeMillis() + 500;
            while (System.currentTimeMillis() < currentTimeMillis2 && !zArr[0]) {
                try {
                    Thread.sleep(5L);
                } catch (Exception unused2) {
                }
            }
            return listArr[0];
        } catch (Exception unused3) {
            return listArr[0];
        }
    }

    public static PCellInfo getDummyObject() {
        PCellInfo pCellInfo = new PCellInfo();
        pCellInfo.vis = 2;
        pCellInfo.connected = 2;
        pCellInfo.cellId = 111L;
        pCellInfo.channelNumber = 222;
        pCellInfo.type = "Lte";
        pCellInfo.MCC = 12;
        pCellInfo.MNC = 12;
        pCellInfo.LAC = 12;
        pCellInfo.primaryServingConn = 22;
        pCellInfo.secondaryServingConn = 22;
        pCellInfo.TAC = 22;
        pCellInfo.MCCStr = "11";
        pCellInfo.MNCStr = "22";
        pCellInfo.NrPci = 123;
        pCellInfo.wcdmaRnc = 12L;
        pCellInfo.wcdmaCellId = 12L;
        pCellInfo.lteENBId = 12L;
        pCellInfo.lteSectorId = 12L;
        pCellInfo.nrENBId = 12L;
        pCellInfo.nrCellId = 12L;
        pCellInfo.GSMBsic = 12;
        pCellInfo.LTEPci = 12;
        pCellInfo.CdmaNetworkId = 12;
        pCellInfo.CdmaSystemId = 12;
        pCellInfo.WcdmaPsc = 12;
        pCellInfo.TdscdmaCpid = 12;
        pCellInfo.gsmRssi.add(1, 2);
        pCellInfo.gsmRssi.add(2, 3);
        pCellInfo.tdscdmaRsrp.add(1, 2);
        pCellInfo.tdscdmaRsrp.add(2, 3);
        pCellInfo.tdscdmaLevel.add(1, 2);
        pCellInfo.tdscdmaLevel.add(2, 3);
        pCellInfo.gsmBer.add(1, 2);
        pCellInfo.gsmBer.add(2, 3);
        pCellInfo.gsmLevel.add(1, 2);
        pCellInfo.gsmLevel.add(2, 3);
        pCellInfo.gsmTimingAdvance.add(1, 2);
        pCellInfo.gsmTimingAdvance.add(2, 3);
        pCellInfo.cdmaDbm.add(1, 2);
        pCellInfo.cdmaDbm.add(2, 3);
        pCellInfo.cdmaEcio.add(1, 2);
        pCellInfo.cdmaEcio.add(2, 3);
        pCellInfo.evdoSnr.add(1, 2);
        pCellInfo.evdoSnr.add(2, 3);
        pCellInfo.cdmaLevel.add(1, 2);
        pCellInfo.cdmaLevel.add(2, 3);
        pCellInfo.lteRsrp.add(1, 2);
        pCellInfo.lteRsrp.add(2, 3);
        pCellInfo.lteRsrq.add(1, 2);
        pCellInfo.lteRsrq.add(2, 3);
        pCellInfo.lteRssnr.add(1, 2);
        pCellInfo.lteRssnr.add(2, 3);
        pCellInfo.lteCqi.add(1, 2);
        pCellInfo.lteCqi.add(2, 3);
        pCellInfo.lteRssi.add(1, 2);
        pCellInfo.lteRssi.add(2, 3);
        pCellInfo.lteLevel.add(1, 2);
        pCellInfo.lteLevel.add(2, 3);
        pCellInfo.lteTimingAdvance.add(1, 2);
        pCellInfo.lteTimingAdvance.add(2, 3);
        pCellInfo.wcdmaRscp.add(1, 2);
        pCellInfo.wcdmaRscp.add(2, 3);
        pCellInfo.nrSsRsrq.add(1, 2);
        pCellInfo.nrSsRsrq.add(2, 3);
        pCellInfo.nrCsiSinr.add(1, 2);
        pCellInfo.nrCsiSinr.add(2, 3);
        pCellInfo.nrCsiRsrq.add(1, 2);
        pCellInfo.nrCsiRsrq.add(2, 3);
        pCellInfo.nrLevel.add(1, 2);
        pCellInfo.nrLevel.add(2, 3);
        pCellInfo.nrCsiRsrp.add(1, 2);
        pCellInfo.nrCsiRsrp.add(2, 3);
        pCellInfo.nrSsRsrp.add(1, 2);
        pCellInfo.nrSsRsrp.add(2, 3);
        pCellInfo.nrSsSinr.add(1, 2);
        pCellInfo.nrSsSinr.add(2, 3);
        return pCellInfo;
    }

    public static List<PCellInfo> getNeighborCellInfoList(List<CellInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList(list);
            if (arrayList2.isEmpty()) {
                return null;
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                CellInfo cellInfo = (CellInfo) it.next();
                if (!cellInfo.isRegistered()) {
                    PCellInfo pCellInfo = new PCellInfo(2147483647L, null, Integer.MAX_VALUE);
                    fillPCellInfo(cellInfo, pCellInfo);
                    arrayList.add(pCellInfo);
                }
            }
            return arrayList;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return arrayList;
        }
    }

    public static PCellInfo getServingCellInfo(List<CellInfo> list) {
        PCellInfo pCellInfo = new PCellInfo(2147483647L, null, Integer.MAX_VALUE);
        if (list == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList(list);
            if (arrayList.isEmpty()) {
                return null;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CellInfo cellInfo = (CellInfo) it.next();
                if (cellInfo.isRegistered()) {
                    fillPCellInfo(cellInfo, pCellInfo);
                    break;
                }
            }
            if (pCellInfo.getChannelNumber() == Integer.MAX_VALUE) {
                if (pCellInfo.getCellId() == 2147483647L) {
                    return null;
                }
            }
            return pCellInfo;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return null;
        }
    }

    public Integer getCdmaDbm() {
        List<Integer> list = this.cdmaDbm;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.cdmaDbm);
    }

    public List<Integer> getCdmaDbmList() {
        return this.cdmaDbm;
    }

    public Integer getCdmaEcio() {
        List<Integer> list = this.cdmaEcio;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.cdmaEcio);
    }

    public List<Integer> getCdmaEcioList() {
        return this.cdmaEcio;
    }

    public Integer getCdmaLevel() {
        List<Integer> list = this.cdmaLevel;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.cdmaLevel);
    }

    public List<Integer> getCdmaLevelList() {
        return this.cdmaLevel;
    }

    public long getCellId() {
        return this.cellId;
    }

    public int getChannelNumber() {
        return this.channelNumber;
    }

    public int getConnected() {
        return this.connected;
    }

    public Integer getEvdoSnr() {
        List<Integer> list = this.evdoSnr;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.evdoSnr);
    }

    public List<Integer> getEvdoSnrList() {
        return this.evdoSnr;
    }

    public Integer getGsmBer() {
        List<Integer> list = this.gsmBer;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.gsmBer);
    }

    public List<Integer> getGsmBerList() {
        return this.gsmBer;
    }

    public Integer getGsmLevel() {
        List<Integer> list = this.gsmLevel;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.gsmLevel);
    }

    public List<Integer> getGsmLevelList() {
        return this.gsmLevel;
    }

    public Integer getGsmRssi() {
        List<Integer> list = this.gsmRssi;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.gsmRssi);
    }

    public List<Integer> getGsmRssiList() {
        return this.gsmRssi;
    }

    public Integer getGsmTimingAdvance() {
        List<Integer> list = this.gsmTimingAdvance;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.gsmTimingAdvance);
    }

    public List<Integer> getGsmTimingAdvanceList() {
        return this.gsmTimingAdvance;
    }

    public String getHash() {
        return Sw2.m6861z(this.cellId + "-" + this.channelNumber + "-" + this.type + "-" + this.TdscdmaCpid + "-" + this.NrPci + "-" + this.GSMBsic + "-" + this.LTEPci + "-" + this.WcdmaPsc);
    }

    public JSONObject getJsonObject() {
        return getJsonObject(false);
    }

    public int getLAC() {
        return this.LAC;
    }

    public Integer getLteCqi() {
        List<Integer> list = this.lteCqi;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.lteCqi);
    }

    public List<Integer> getLteCqiList() {
        return this.lteCqi;
    }

    public Integer getLteLevel() {
        List<Integer> list = this.lteLevel;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.lteLevel);
    }

    public List<Integer> getLteLevelList() {
        return this.lteLevel;
    }

    public Integer getLteRsrp() {
        List<Integer> list = this.lteRsrp;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.lteRsrp);
    }

    public List<Integer> getLteRsrpList() {
        return this.lteRsrp;
    }

    public Integer getLteRsrq() {
        List<Integer> list = this.lteRsrq;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.lteRsrq);
    }

    public List<Integer> getLteRsrqList() {
        return this.lteRsrq;
    }

    public Integer getLteRssi() {
        List<Integer> list = this.lteRssi;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.lteRssi);
    }

    public List<Integer> getLteRssiList() {
        return this.lteRssi;
    }

    public Integer getLteRssnr() {
        List<Integer> list = this.lteRssnr;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.lteRssnr);
    }

    public List<Integer> getLteRssnrList() {
        return this.lteRssnr;
    }

    public Integer getLteTimingAdvance() {
        List<Integer> list = this.lteTimingAdvance;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.lteTimingAdvance);
    }

    public List<Integer> getLteTimingAdvanceList() {
        return this.lteTimingAdvance;
    }

    public int getMCC() {
        return this.MCC;
    }

    public String getMCCStr() {
        return this.MCCStr;
    }

    public int getMNC() {
        return this.MNC;
    }

    public String getMNCStr() {
        return this.MNCStr;
    }

    public Integer getNrCsiRsrp() {
        List<Integer> list = this.nrCsiRsrp;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.nrCsiRsrp);
    }

    public List<Integer> getNrCsiRsrpList() {
        return this.nrCsiRsrp;
    }

    public Integer getNrCsiRsrq() {
        List<Integer> list = this.nrCsiRsrq;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.nrCsiRsrq);
    }

    public List<Integer> getNrCsiRsrqList() {
        return this.nrCsiRsrq;
    }

    public Integer getNrCsiSinr() {
        List<Integer> list = this.nrCsiSinr;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.nrCsiSinr);
    }

    public List<Integer> getNrCsiSinrList() {
        return this.nrCsiSinr;
    }

    public Integer getNrLevel() {
        List<Integer> list = this.nrLevel;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.nrLevel);
    }

    public List<Integer> getNrLevelList() {
        return this.nrLevel;
    }

    public Integer getNrSsRsrp() {
        List<Integer> list = this.nrSsRsrp;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.nrSsRsrp);
    }

    public List<Integer> getNrSsRsrpList() {
        return this.nrSsRsrp;
    }

    public Integer getNrSsRsrq() {
        List<Integer> list = this.nrSsRsrq;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.nrSsRsrq);
    }

    public List<Integer> getNrSsRsrqList() {
        return this.nrSsRsrq;
    }

    public Integer getNrSsSinr() {
        List<Integer> list = this.nrSsSinr;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.nrSsSinr);
    }

    public List<Integer> getNrSsSinrList() {
        return this.nrSsSinr;
    }

    public Integer getPCI() {
        int i = this.LTEPci;
        return i != Integer.MAX_VALUE ? Integer.valueOf(i) : Integer.valueOf(this.NrPci);
    }

    public int getTAC() {
        return this.TAC;
    }

    public Integer getTdscdmaLevel() {
        List<Integer> list = this.tdscdmaLevel;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.tdscdmaLevel);
    }

    public List<Integer> getTdscdmaLevelList() {
        return this.tdscdmaLevel;
    }

    public Integer getTdscdmaRsrp() {
        List<Integer> list = this.tdscdmaRsrp;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.tdscdmaRsrp);
    }

    public List<Integer> getTdscdmaRsrpList() {
        return this.tdscdmaRsrp;
    }

    public String getType() {
        return this.type;
    }

    public Integer getWcdmaRscp() {
        List<Integer> list = this.wcdmaRscp;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC8323vk.m35197h(1, this.wcdmaRscp);
    }

    public List<Integer> getWcdmaRscpList() {
        return this.wcdmaRscp;
    }

    public void incrementConnected() {
        this.connected++;
    }

    public void incrementPrimaryServingConn() {
        this.primaryServingConn++;
    }

    public void incrementSecondaryServingConn() {
        this.secondaryServingConn++;
    }

    public void incrementVis() {
        this.vis++;
    }

    public boolean isEqual(PCellInfo pCellInfo) {
        return getHash().contentEquals(pCellInfo.getHash());
    }

    public boolean isValid() {
        if (this.cellId != 2147483647L) {
            return true;
        }
        if (this.type.contentEquals("Gsm") && (this.GSMBsic != Integer.MAX_VALUE || this.CdmaNetworkId != Integer.MAX_VALUE || this.CdmaSystemId != Integer.MAX_VALUE)) {
            return true;
        }
        if (this.type.contentEquals("Wcdma") && this.WcdmaPsc != Integer.MAX_VALUE) {
            return true;
        }
        if (!this.type.contentEquals("Tdscdma") || this.TdscdmaCpid == Integer.MAX_VALUE) {
            return this.type.contentEquals("Lte") && this.LTEPci != Integer.MAX_VALUE;
        }
        return true;
    }

    public void putCdmaDbm(int i) {
        this.cdmaDbm.add(Integer.valueOf(i));
    }

    public void putCdmaEcio(int i) {
        this.cdmaEcio.add(Integer.valueOf(i));
    }

    public void putCdmaLevel(int i) {
        this.cdmaLevel.add(Integer.valueOf(i));
    }

    public void putEvdoSnr(int i) {
        this.evdoSnr.add(Integer.valueOf(i));
    }

    public void putGsmBer(int i) {
        this.gsmBer.add(Integer.valueOf(i));
    }

    public void putGsmLevel(int i) {
        this.gsmLevel.add(Integer.valueOf(i));
    }

    public void putGsmRssi(int i) {
        this.gsmRssi.add(Integer.valueOf(i));
    }

    public void putGsmTimingAdvance(int i) {
        this.gsmTimingAdvance.add(Integer.valueOf(i));
    }

    public void putLteCqi(int i) {
        this.lteCqi.add(Integer.valueOf(i));
    }

    public void putLteLevel(int i) {
        this.lteLevel.add(Integer.valueOf(i));
    }

    public void putLteRsrp(int i) {
        this.lteRsrp.add(Integer.valueOf(i));
    }

    public void putLteRsrq(int i) {
        this.lteRsrq.add(Integer.valueOf(i));
    }

    public void putLteRssi(int i) {
        this.lteRssi.add(Integer.valueOf(i));
    }

    public void putLteRssnr(int i) {
        this.lteRssnr.add(Integer.valueOf(i));
    }

    public void putLteTimingAdvance(int i) {
        this.lteTimingAdvance.add(Integer.valueOf(i));
    }

    public void putNrCsiRsrp(int i) {
        this.nrCsiRsrp.add(Integer.valueOf(i));
    }

    public void putNrCsiRsrq(int i) {
        this.nrCsiRsrq.add(Integer.valueOf(i));
    }

    public void putNrCsiSinr(int i) {
        this.nrCsiSinr.add(Integer.valueOf(i));
    }

    public void putNrLevel(int i) {
        this.nrLevel.add(Integer.valueOf(i));
    }

    public void putNrSsRsrp(int i) {
        this.nrSsRsrp.add(Integer.valueOf(i));
    }

    public void putNrSsRsrq(int i) {
        this.nrSsRsrq.add(Integer.valueOf(i));
    }

    public void putNrSsSinr(int i) {
        this.nrSsSinr.add(Integer.valueOf(i));
    }

    public void putTdscdmaLevel(int i) {
        this.tdscdmaLevel.add(Integer.valueOf(i));
    }

    public void putTdscdmaRsrp(int i) {
        this.tdscdmaRsrp.add(Integer.valueOf(i));
    }

    public void putWcdmaRscp(int i) {
        this.wcdmaRscp.add(Integer.valueOf(i));
    }

    public void setCdmaNetworkId(int i) {
        this.CdmaNetworkId = i;
    }

    public void setCdmaSystemId(int i) {
        this.CdmaSystemId = i;
    }

    public void setCellId(long j) {
        this.cellId = j;
    }

    public void setChannelNumber(int i) {
        this.channelNumber = i;
    }

    public void setGSMBsic(int i) {
        this.GSMBsic = i;
    }

    public void setLAC(int i) {
        this.LAC = i;
    }

    public void setLTEPci(int i) {
        this.LTEPci = i;
    }

    public void setMCC(int i) {
        this.MCC = i;
    }

    public void setMCCStr(String str) {
        this.MCCStr = str;
    }

    public void setMNC(int i) {
        this.MNC = i;
    }

    public void setMNCStr(String str) {
        this.MNCStr = str;
    }

    public void setNrPci(int i) {
        this.NrPci = i;
    }

    public void setTAC(int i) {
        this.TAC = i;
    }

    public void setTdscdmaCpid(int i) {
        this.TdscdmaCpid = i;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWcdmaPsc(int i) {
        this.WcdmaPsc = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PCellInfo{vis=");
        sb.append(this.vis);
        sb.append(", cellId=");
        sb.append(this.cellId);
        sb.append(", channelNumber=");
        sb.append(this.channelNumber);
        sb.append(", type='");
        sb.append(this.type);
        sb.append("', GsmRssi=");
        sb.append(this.gsmRssi);
        sb.append(", MCC=");
        sb.append(this.MCC);
        sb.append(", MNC=");
        sb.append(this.MNC);
        sb.append(", LAC=");
        sb.append(this.LAC);
        sb.append(", TAC=");
        return AbstractC8323vk.m35204o(sb, this.TAC, '}');
    }

    public PCellInfo(long j, String str, int i) {
        this.cellId = j;
        this.type = str;
        this.vis = 0;
        this.connected = 0;
        this.primaryServingConn = 0;
        this.secondaryServingConn = 0;
        this.TdscdmaCpid = Integer.MAX_VALUE;
        this.WcdmaPsc = Integer.MAX_VALUE;
        this.CdmaSystemId = Integer.MAX_VALUE;
        this.CdmaNetworkId = Integer.MAX_VALUE;
        this.LTEPci = Integer.MAX_VALUE;
        this.GSMBsic = Integer.MAX_VALUE;
        this.TAC = Integer.MAX_VALUE;
        this.LAC = Integer.MAX_VALUE;
        this.MNC = Integer.MAX_VALUE;
        this.MCC = Integer.MAX_VALUE;
        this.NrPci = Integer.MAX_VALUE;
        this.MNCStr = null;
        this.MCCStr = null;
        this.channelNumber = i;
        this.gsmRssi = new ArrayList();
        this.nrCellId = 2147483647L;
        this.nrENBId = 2147483647L;
        this.lteSectorId = 2147483647L;
        this.lteENBId = 2147483647L;
        this.wcdmaCellId = 2147483647L;
        this.wcdmaRnc = 2147483647L;
        if (str != null && str.contains("Wcdma")) {
            this.wcdmaRnc = j == 2147483647L ? Integer.MAX_VALUE : (int) ((j >> 16) & 65535);
            this.wcdmaCellId = j != 2147483647L ? (int) (j & 65535) : Integer.MAX_VALUE;
        } else if (str != null && str.contains("Lte")) {
            this.lteENBId = j == 2147483647L ? 2147483647L : j >> 8;
            this.lteSectorId = j != 2147483647L ? j & 255 : 2147483647L;
        } else if (str != null && str.contains("Nr")) {
            this.nrENBId = j == 2147483647L ? 2147483647L : j >> 14;
            this.nrCellId = j != 2147483647L ? j & 16383 : 2147483647L;
        }
        this.nrCsiRsrp = new ArrayList();
        this.nrSsRsrp = new ArrayList();
        this.tdscdmaRsrp = new ArrayList();
        this.tdscdmaLevel = new ArrayList();
        this.gsmBer = new ArrayList();
        this.gsmLevel = new ArrayList();
        this.gsmTimingAdvance = new ArrayList();
        this.cdmaDbm = new ArrayList();
        this.cdmaEcio = new ArrayList();
        this.evdoSnr = new ArrayList();
        this.cdmaLevel = new ArrayList();
        this.lteRsrp = new ArrayList();
        this.lteRsrq = new ArrayList();
        this.lteRssnr = new ArrayList();
        this.lteCqi = new ArrayList();
        this.lteRssi = new ArrayList();
        this.lteLevel = new ArrayList();
        this.lteTimingAdvance = new ArrayList();
        this.wcdmaRscp = new ArrayList();
        this.nrSsSinr = new ArrayList();
        this.nrSsRsrq = new ArrayList();
        this.nrCsiSinr = new ArrayList();
        this.nrCsiRsrq = new ArrayList();
        this.nrLevel = new ArrayList();
    }

    public JSONObject getJsonObject(boolean z) {
        JSONObject jSONObject;
        String str = this.type;
        if (str == null || !str.contains("Wcdma")) {
            String str2 = this.type;
            if (str2 == null || !str2.contains("Lte")) {
                String str3 = this.type;
                if (str3 != null && str3.contains("Nr")) {
                    long j = this.cellId;
                    this.nrENBId = j == 2147483647L ? 2147483647L : j >> 14;
                    this.nrCellId = j == 2147483647L ? 2147483647L : j & 16383;
                }
            } else {
                long j2 = this.cellId;
                this.lteENBId = j2 == 2147483647L ? 2147483647L : j2 >> 8;
                this.lteSectorId = j2 == 2147483647L ? 2147483647L : j2 & 255;
            }
        } else {
            long j3 = this.cellId;
            this.wcdmaRnc = j3 == 2147483647L ? Integer.MAX_VALUE : (int) ((j3 >> 16) & 65535);
            this.wcdmaCellId = j3 == 2147483647L ? Integer.MAX_VALUE : (int) (j3 & 65535);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject m6845j = Sw2.m6845j(convertListToSparseIntArray(this.gsmRssi));
        JSONObject m6845j2 = Sw2.m6845j(convertListToSparseIntArray(this.nrCsiRsrp));
        JSONObject m6845j3 = Sw2.m6845j(convertListToSparseIntArray(this.nrSsRsrp));
        JSONObject m6845j4 = Sw2.m6845j(convertListToSparseIntArray(this.tdscdmaRsrp));
        JSONObject m6845j5 = Sw2.m6845j(convertListToSparseIntArray(this.tdscdmaLevel));
        JSONObject m6845j6 = Sw2.m6845j(convertListToSparseIntArray(this.gsmBer));
        JSONObject m6845j7 = Sw2.m6845j(convertListToSparseIntArray(this.gsmLevel));
        JSONObject m6845j8 = Sw2.m6845j(convertListToSparseIntArray(this.gsmTimingAdvance));
        JSONObject m6845j9 = Sw2.m6845j(convertListToSparseIntArray(this.cdmaDbm));
        JSONObject m6845j10 = Sw2.m6845j(convertListToSparseIntArray(this.cdmaEcio));
        JSONObject m6845j11 = Sw2.m6845j(convertListToSparseIntArray(this.evdoSnr));
        JSONObject m6845j12 = Sw2.m6845j(convertListToSparseIntArray(this.cdmaLevel));
        JSONObject m6845j13 = Sw2.m6845j(convertListToSparseIntArray(this.lteRsrp));
        JSONObject m6845j14 = Sw2.m6845j(convertListToSparseIntArray(this.lteRsrq));
        JSONObject m6845j15 = Sw2.m6845j(convertListToSparseIntArray(this.lteRssnr));
        JSONObject m6845j16 = Sw2.m6845j(convertListToSparseIntArray(this.lteCqi));
        JSONObject m6845j17 = Sw2.m6845j(convertListToSparseIntArray(this.lteRssi));
        JSONObject m6845j18 = Sw2.m6845j(convertListToSparseIntArray(this.lteLevel));
        JSONObject m6845j19 = Sw2.m6845j(convertListToSparseIntArray(this.lteTimingAdvance));
        JSONObject m6845j20 = Sw2.m6845j(convertListToSparseIntArray(this.wcdmaRscp));
        JSONObject m6845j21 = Sw2.m6845j(convertListToSparseIntArray(this.nrSsSinr));
        JSONObject m6845j22 = Sw2.m6845j(convertListToSparseIntArray(this.nrSsRsrq));
        JSONObject m6845j23 = Sw2.m6845j(convertListToSparseIntArray(this.nrCsiSinr));
        JSONObject m6845j24 = Sw2.m6845j(convertListToSparseIntArray(this.nrCsiRsrq));
        JSONObject m6845j25 = Sw2.m6845j(convertListToSparseIntArray(this.nrLevel));
        try {
            long j4 = this.cellId;
            if (j4 == 2147483647L || j4 == -1) {
                jSONObject = m6845j14;
            } else {
                jSONObject = m6845j14;
                jSONObject2.put("cellId", j4);
            }
            if (!z) {
                jSONObject2.put("vis", this.vis);
            }
            jSONObject2.put("type", this.type);
            long j5 = this.wcdmaCellId;
            if (j5 != 2147483647L) {
                jSONObject2.put("WcdmaCellId", j5);
            }
            long j6 = this.wcdmaRnc;
            if (j6 != 2147483647L) {
                jSONObject2.put("WcdmaRnc", j6);
            }
            long j7 = this.lteSectorId;
            if (j7 != 2147483647L) {
                jSONObject2.put("LteSectorId", j7);
            }
            long j8 = this.lteENBId;
            if (j8 != 2147483647L) {
                jSONObject2.put("LteENBId", j8);
            }
            long j9 = this.nrENBId;
            if (j9 != 2147483647L) {
                jSONObject2.put("NrENBId", j9);
            }
            long j10 = this.nrCellId;
            if (j10 != 2147483647L) {
                jSONObject2.put("NrCellId", j10);
            }
            int i = this.connected;
            if (i != 0) {
                jSONObject2.put(AndroidDynamicDeviceInfoDataSource.USB_EXTRA_CONNECTED, i);
            }
            int i2 = this.GSMBsic;
            if (i2 != Integer.MAX_VALUE) {
                jSONObject2.put("GsmBsic", i2);
            }
            int i3 = this.LTEPci;
            if (i3 != Integer.MAX_VALUE) {
                jSONObject2.put("LtePci", i3);
            }
            int i4 = this.CdmaNetworkId;
            if (i4 != Integer.MAX_VALUE) {
                jSONObject2.put("CdmaNetworkId", i4);
            }
            int i5 = this.CdmaSystemId;
            if (i5 != Integer.MAX_VALUE) {
                jSONObject2.put("CdmaSystemId", i5);
            }
            int i6 = this.WcdmaPsc;
            if (i6 != Integer.MAX_VALUE) {
                jSONObject2.put("WcdmaPsc", i6);
            }
            int i7 = this.TdscdmaCpid;
            if (i7 != Integer.MAX_VALUE) {
                jSONObject2.put("TdscdmaCpid", i7);
            }
            int i8 = this.channelNumber;
            if (i8 != Integer.MAX_VALUE) {
                jSONObject2.put("chNum", i8);
            }
            int i9 = this.MCC;
            if (i9 != Integer.MAX_VALUE) {
                jSONObject2.put("MCC", i9);
            }
            int i10 = this.MNC;
            if (i10 != Integer.MAX_VALUE) {
                jSONObject2.put("MNC", i10);
            }
            int i11 = this.LAC;
            if (i11 != Integer.MAX_VALUE) {
                jSONObject2.put("LAC", i11);
            }
            int i12 = this.TAC;
            if (i12 != Integer.MAX_VALUE) {
                jSONObject2.put("TAC", i12);
            }
            String str4 = this.MCCStr;
            if (str4 != null) {
                jSONObject2.put("MCCStr", str4);
            }
            String str5 = this.MNCStr;
            if (str5 != null) {
                jSONObject2.put("MNCStr", str5);
            }
            int i13 = this.NrPci;
            if (i13 != Integer.MAX_VALUE) {
                jSONObject2.put("NrPci", i13);
            }
            int i14 = this.primaryServingConn;
            if (i14 != 0) {
                jSONObject2.put("primaryServingConn", i14);
            }
            int i15 = this.secondaryServingConn;
            if (i15 != 0) {
                jSONObject2.put("secondaryServingConn", i15);
            }
            if (m6845j.length() > 0) {
                if (z) {
                    jSONObject2.put("GsmRssi", this.gsmRssi.get(r0.size() - 1));
                } else {
                    jSONObject2.put("GsmRssi", m6845j);
                }
            }
            if (m6845j4.length() > 0) {
                if (z) {
                    jSONObject2.put("TdscdmaRsrp", this.tdscdmaRsrp.get(r4.size() - 1));
                } else {
                    jSONObject2.put("TdscdmaRsrp", m6845j4);
                }
            }
            if (m6845j5.length() > 0) {
                if (z) {
                    jSONObject2.put("TdscdmaLevel", this.tdscdmaLevel.get(r4.size() - 1));
                } else {
                    jSONObject2.put("TdscdmaLevel", m6845j5);
                }
            }
            if (m6845j6.length() > 0) {
                if (z) {
                    jSONObject2.put("GsmBer", this.gsmBer.get(r4.size() - 1));
                } else {
                    jSONObject2.put("GsmBer", m6845j6);
                }
            }
            if (m6845j7.length() > 0) {
                if (z) {
                    jSONObject2.put("GsmLevel", this.gsmLevel.get(r4.size() - 1));
                } else {
                    jSONObject2.put("GsmLevel", m6845j7);
                }
            }
            if (m6845j8.length() > 0) {
                if (z) {
                    jSONObject2.put("GsmTimingAdvance", this.gsmTimingAdvance.get(r4.size() - 1));
                } else {
                    jSONObject2.put("GsmTimingAdvance", m6845j8);
                }
            }
            if (m6845j9.length() > 0) {
                if (z) {
                    jSONObject2.put("CdmaDbm", this.cdmaDbm.get(r4.size() - 1));
                } else {
                    jSONObject2.put("CdmaDbm", m6845j9);
                }
            }
            if (m6845j10.length() > 0) {
                if (z) {
                    jSONObject2.put("CdmaEcio", this.cdmaEcio.get(r4.size() - 1));
                } else {
                    jSONObject2.put("CdmaEcio", m6845j10);
                }
            }
            if (m6845j11.length() > 0) {
                if (z) {
                    jSONObject2.put("EvdoSnr", this.evdoSnr.get(r4.size() - 1));
                } else {
                    jSONObject2.put("EvdoSnr", m6845j11);
                }
            }
            if (m6845j12.length() > 0) {
                if (z) {
                    jSONObject2.put("CdmaLevel", this.cdmaLevel.get(r2.size() - 1));
                } else {
                    jSONObject2.put("CdmaLevel", m6845j12);
                }
            }
            if (m6845j13.length() > 0) {
                if (z) {
                    jSONObject2.put("LteRsrp", this.lteRsrp.get(r2.size() - 1));
                } else {
                    jSONObject2.put("LteRsrp", m6845j13);
                }
            }
            if (jSONObject.length() > 0) {
                if (z) {
                    jSONObject2.put("LteRsrq", this.lteRsrq.get(r2.size() - 1));
                } else {
                    jSONObject2.put("LteRsrq", jSONObject);
                }
            }
            if (m6845j15.length() > 0) {
                if (z) {
                    jSONObject2.put("LteRssnr", this.lteRssnr.get(r2.size() - 1));
                } else {
                    jSONObject2.put("LteRssnr", m6845j15);
                }
            }
            if (m6845j16.length() > 0) {
                if (z) {
                    jSONObject2.put("LteCqi", this.lteCqi.get(r2.size() - 1));
                } else {
                    jSONObject2.put("LteCqi", m6845j16);
                }
            }
            if (m6845j17.length() > 0) {
                if (z) {
                    jSONObject2.put("LteRssi", this.lteRssi.get(r2.size() - 1));
                } else {
                    jSONObject2.put("LteRssi", m6845j17);
                }
            }
            if (m6845j18.length() > 0) {
                if (z) {
                    jSONObject2.put("LteLevel", this.lteLevel.get(r2.size() - 1));
                } else {
                    jSONObject2.put("LteLevel", m6845j18);
                }
            }
            if (m6845j19.length() > 0) {
                if (z) {
                    jSONObject2.put("LteTimingAdvance", this.lteTimingAdvance.get(r2.size() - 1));
                } else {
                    jSONObject2.put("LteTimingAdvance", m6845j19);
                }
            }
            if (m6845j20.length() > 0) {
                if (z) {
                    jSONObject2.put("WcdmaRscp", this.wcdmaRscp.get(r2.size() - 1));
                } else {
                    jSONObject2.put("WcdmaRscp", m6845j20);
                }
            }
            if (m6845j21.length() > 0) {
                if (z) {
                    jSONObject2.put("NrSsSinr", this.nrSsSinr.get(r2.size() - 1));
                } else {
                    jSONObject2.put("NrSsSinr", m6845j21);
                }
            }
            if (m6845j22.length() > 0) {
                if (z) {
                    jSONObject2.put("NrSsRsrq", this.nrSsRsrq.get(r2.size() - 1));
                } else {
                    jSONObject2.put("NrSsRsrq", m6845j22);
                }
            }
            if (m6845j23.length() > 0) {
                if (z) {
                    jSONObject2.put("NrCsiSinr", this.nrCsiSinr.get(r2.size() - 1));
                } else {
                    jSONObject2.put("NrCsiSinr", m6845j23);
                }
            }
            if (m6845j24.length() > 0) {
                if (z) {
                    jSONObject2.put("NrCsiRsrq", this.nrCsiRsrq.get(r2.size() - 1));
                } else {
                    jSONObject2.put("NrCsiRsrq", m6845j24);
                }
            }
            if (m6845j25.length() > 0) {
                if (z) {
                    jSONObject2.put("NrLevel", this.nrLevel.get(r2.size() - 1));
                } else {
                    jSONObject2.put("NrLevel", m6845j25);
                }
            }
            if (m6845j2.length() > 0) {
                if (z) {
                    jSONObject2.put("NrCsiRsrp", this.nrCsiRsrp.get(r2.size() - 1));
                } else {
                    jSONObject2.put("NrCsiRsrp", m6845j2);
                }
            }
            if (m6845j3.length() > 0) {
                if (z) {
                    jSONObject2.put("NrSsRsrp", this.nrSsRsrp.get(r2.size() - 1));
                    return jSONObject2;
                }
                jSONObject2.put("NrSsRsrp", m6845j3);
            }
            return jSONObject2;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return jSONObject2;
        }
    }
}

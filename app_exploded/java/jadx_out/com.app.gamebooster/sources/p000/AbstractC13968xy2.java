package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.CellIdentity;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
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
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.ironsource.C3597R5;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Models.DebugCounters;
import com.speedchecker.android.sdk.Models.SignalStrengthValues;
import com.speedchecker.android.sdk.Models.UPnPDevice;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.PacketLossTwamp;
import com.unity3d.services.UnityAdsConstants;
import java.io.DataOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: xy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13968xy2 {

    /* renamed from: a */
    public static float f60851a;

    /* renamed from: a */
    public static String m35952a(Context context, TelephonyManager telephonyManager) {
        int i;
        Integer m6827L;
        if (telephonyManager == null) {
            return null;
        }
        try {
            i = telephonyManager.getNetworkType();
        } catch (Exception unused) {
            i = 0;
        }
        if (i == 0 && (m6827L = Sw2.m6827L(context, telephonyManager)) != null) {
            i = m6827L.intValue();
        }
        if (i == 100 || i == 101) {
            return "NR";
        }
        switch (i) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "CDMA - EvDo rev. 0";
            case 6:
                return "CDMA - EvDo rev. A";
            case 7:
                return "CDMA - 1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "iDEN";
            case 12:
                return "CDMA - EvDo rev. B";
            case 13:
                return "LTE";
            case 14:
                return "CDMA - eHRPD";
            case 15:
                return "HSPA+";
            case 16:
                return "GSM";
            case 17:
                return "TD_SCDMA";
            case 18:
                return "IWLAN";
            case 19:
                return "LTE_CA";
            case 20:
                return "NR";
            default:
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    return GD0.m2526h(i, "UNKNOWN_", "_");
                }
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                return AbstractC8432xM.m35717c(i, "UNKNOWN_", "_", (activeNetworkInfo == null || activeNetworkInfo.getType() != 0) ? (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) ? "" : "WIFI" : String.valueOf(activeNetworkInfo.getSubtype()));
        }
    }

    /* renamed from: b */
    public static String m35953b(Context context, C13639vx2 c13639vx2, C11254hL1 c11254hL1) {
        Double d;
        SignalStrengthValues signalStrengthValues;
        HashMap hashMap;
        Oz2.m5474b().m5478d(context, Lz2.f9070b, null);
        Rx2.f13547e = false;
        Rx2.f13548f = c13639vx2.f59417c;
        C10381bz2.m10882t().getClass();
        boolean m6818C = Sw2.m6818C(context, C10381bz2.m10876A(context));
        if (!c13639vx2.f59417c && m6818C && !Sw2.m6824I(context)) {
            EDebug.m27038l("SDK::Conf skip cmd:roaming");
            return null;
        }
        EDebug.m27038l("ProbeCommandsManager::RunCommand()::======= CMD =======");
        EDebug.m27038l("null | " + c13639vx2.f59415a);
        if (Build.VERSION.SDK_INT >= 28) {
            new Thread(new RunnableC12529p80(context, false, new C10868ey2(0), 24)).start();
        }
        try {
            Sw2.m6852q(context, true);
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            SignalStrengthValues signalStrengthValues2 = new SignalStrengthValues();
            ArrayList arrayList = new ArrayList();
            Thread thread = new Thread(new Fx2(context, arrayList, hashMap2, signalStrengthValues2, hashMap3));
            Rx2.f13545c = thread;
            thread.start();
            f60851a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            Rx2.f13543a = "";
            EDebug.m27038l("ProbeCommandsManager:RunCommand():: getMobileRxBytes = " + TrafficStats.getMobileRxBytes() + " | getMobileTxBytes = " + TrafficStats.getMobileTxBytes() + " | startUsedBytes = " + (TrafficStats.getMobileRxBytes() + TrafficStats.getMobileTxBytes()));
            long currentTimeMillis = System.currentTimeMillis();
            String[] split = c13639vx2.f59415a.split(Pattern.quote("<CMD>"));
            int i = 1;
            String str = "";
            while (i < split.length) {
                String[] strArr = split;
                EDebug.m27039l("ProbeCommandsManager:RunCommand: %s", split[i]);
                ArrayList arrayList2 = arrayList;
                HashMap hashMap4 = hashMap2;
                if (AbstractC10684dr2.m28923a(context).f60827h) {
                    signalStrengthValues = signalStrengthValues2;
                    if (!strArr[i].startsWith("PING|") && !strArr[i].startsWith("DN2IP|") && !strArr[i].startsWith("IP2DN|") && !strArr[i].startsWith("TRACERT|")) {
                        EDebug.m27038l("ProbeCommandsManager:RunCommand: LowBandwidthTests only!");
                        hashMap = hashMap3;
                        i++;
                        signalStrengthValues2 = signalStrengthValues;
                        split = strArr;
                        arrayList = arrayList2;
                        hashMap2 = hashMap4;
                        hashMap3 = hashMap;
                    }
                } else {
                    signalStrengthValues = signalStrengthValues2;
                }
                if (i > 1) {
                    str = str + "<CMD>";
                }
                hashMap = hashMap3;
                if (strArr[i].startsWith("PUBLICIP|")) {
                    str = str + Rx2.m6530g(strArr[i]);
                } else if (strArr[i].startsWith("NETWORKINFO|")) {
                    str = str + Rx2.m6542s(context);
                } else if (strArr[i].startsWith("DHCPINFO|")) {
                    str = str + Rx2.m6546w(context);
                } else if (strArr[i].startsWith("WIFIINFO|")) {
                    str = str + Rx2.m6549z(context);
                } else if (strArr[i].startsWith("WIFISCAN|")) {
                    str = str + Rx2.m6511C(context);
                } else if (strArr[i].startsWith("PING|")) {
                    str = str + Rx2.m6544u(strArr[i]);
                } else if (strArr[i].startsWith("TCPPING|")) {
                    str = str + Rx2.m6548y(strArr[i]);
                } else if (strArr[i].startsWith("TRACERT|")) {
                    str = str + Rx2.m6531h(strArr[i], currentTimeMillis);
                } else if (strArr[i].startsWith("IP2DN|")) {
                    str = str + Rx2.m6510B(strArr[i]);
                } else if (strArr[i].startsWith("DN2IP|")) {
                    str = str + Rx2.m6512D(strArr[i]);
                } else if (strArr[i].startsWith("SCREENSIZE|")) {
                    str = str + Rx2.m6524a();
                } else if (strArr[i].startsWith("TCPCONNECT|")) {
                    str = str + Rx2.m6514F(strArr[i]);
                } else if (strArr[i].startsWith("HTTPGET|")) {
                    str = str + Rx2.m6517I(strArr[i]);
                } else if (strArr[i].startsWith("HTTPGETFULL|")) {
                    str = str + Rx2.m6520L(strArr[i]);
                } else if (strArr[i].startsWith("HTTPGETGGC|")) {
                    str = str + Rx2.m6522N(strArr[i]);
                } else if (strArr[i].startsWith("HTTPPOSTFULL|")) {
                    str = str + Rx2.m6523O(strArr[i]);
                } else if (strArr[i].startsWith("PAGELOADWPTCEF|")) {
                    str = str + Rx2.m6526c(context, strArr[i]);
                } else if (strArr[i].startsWith("NETFLIXTEST|")) {
                    str = str + Dr2.m1663a(strArr[i]);
                } else if (strArr[i].startsWith("DEVICEINFO|")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(Build.MANUFACTURER + C5626m.f40461ad + Build.MODEL);
                    str = sb.toString();
                } else if (strArr[i].startsWith("TELEPHONYMANAGER|")) {
                    str = str + Rx2.m6519K(context);
                } else if (strArr[i].startsWith("ROUTERSPEEDTEST|")) {
                    str = str + Rx2.m6509A(context, strArr[i]);
                } else if (strArr[i].startsWith("ROUTERINFO|")) {
                    str = str + Rx2.m6543t(context, strArr[i]);
                } else if (strArr[i].startsWith("TWAMP|")) {
                    str = str + PacketLossTwamp.runTest(strArr[i]);
                } else if (strArr[i].startsWith("VIDEOTEST|")) {
                    str = str + Nz2.m5088c(context, strArr[i]);
                } else if (strArr[i].startsWith("VIDEOTESTADAPTIVE|")) {
                    str = str + Nz2.m5086a(context, strArr[i]);
                } else if (strArr[i].startsWith("AKAMAI|")) {
                    str = str + Rx2.m6547x(context, strArr[i]);
                } else if (strArr[i].startsWith("SPEEDTESTCLIENT|")) {
                    str = str + Rx2.m6527d(context, strArr[i], c13639vx2);
                } else {
                    if (strArr[i].startsWith("VOIP|")) {
                        str = str + Rx2.m6532i(strArr[i], c11254hL1);
                    } else if (strArr[i].startsWith("VOIPTEST|")) {
                        str = str + Ou2.m5430a(strArr[i]);
                    } else if (strArr[i].startsWith("TELEGRAMTEST|")) {
                        str = str + Cz2.m1430a(context, strArr[i]);
                    }
                    i++;
                    signalStrengthValues2 = signalStrengthValues;
                    split = strArr;
                    arrayList = arrayList2;
                    hashMap2 = hashMap4;
                    hashMap3 = hashMap;
                }
                i++;
                signalStrengthValues2 = signalStrengthValues;
                split = strArr;
                arrayList = arrayList2;
                hashMap2 = hashMap4;
                hashMap3 = hashMap;
            }
            ArrayList arrayList3 = arrayList;
            HashMap hashMap5 = hashMap2;
            SignalStrengthValues signalStrengthValues3 = signalStrengthValues2;
            HashMap hashMap6 = hashMap3;
            Thread thread2 = Rx2.f13545c;
            if (thread2 != null) {
                thread2.interrupt();
            }
            try {
                C10381bz2.m10882t().getClass();
                ((TelephonyManager) context.getSystemService("phone")).listen(Rx2.f13546d, 0);
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            Sw2.m6852q(context, false);
            if (str.isEmpty()) {
                return "";
            }
            if (Sw2.m6824I(context) && !c13639vx2.f59415a.contains("ROUTERSPEEDTEST") && !c13639vx2.f59415a.contains("ROUTERINFO") && !c13639vx2.f59415a.contains("CONFIG")) {
                str = str + m35962k(context);
            }
            String str2 = str;
            EDebug.m27039l("ProbeCommandsManager:RESULT: %s", str2);
            if (c13639vx2.f59416b.contains("logc")) {
                m35955d(context, c13639vx2.f59415a, str2, hashMap6, hashMap5, signalStrengthValues3, arrayList3);
            }
            float mobileRxBytes = (((TrafficStats.getMobileRxBytes() + TrafficStats.getMobileTxBytes()) - r13) / 1024.0f) / 1024.0f;
            f60851a = mobileRxBytes;
            if (mobileRxBytes <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (d = c13639vx2.f59418d) != null) {
                f60851a = d.floatValue();
            }
            EDebug.m27038l("ProbeCommandsManager:RunCommand():: UsedMb = " + f60851a);
            return str2;
        } catch (Exception e2) {
            Sw2.m6852q(context, false);
            EDebug.m27041l(e2, "ProbeCommandsManager:RunCommand");
            return "|ERROR=RunCommandCrash: " + e2.getMessage();
        }
    }

    /* renamed from: c */
    public static HashMap m35954c(Context context) {
        CellIdentityTdscdma cellIdentity;
        int cid;
        int cpid;
        int lac;
        int uarfcn;
        String mccString;
        String mncString;
        CellSignalStrengthTdscdma cellSignalStrength;
        int rscp;
        int dbm;
        int dbm2;
        int level;
        int level2;
        int rscp2;
        CellIdentity cellIdentity2;
        long nci;
        int nrarfcn;
        int pci;
        int tac;
        String mccString2;
        String mncString2;
        CellSignalStrength cellSignalStrength2;
        int csiRsrp;
        int csiRsrq;
        int csiSinr;
        int ssRsrp;
        int dbm3;
        int asuLevel;
        int asuLevel2;
        int dbm4;
        int ssRsrq;
        int ssSinr;
        int ssSinr2;
        int ssRsrq2;
        int ssRsrp2;
        int csiSinr2;
        int csiRsrq2;
        int csiRsrp2;
        String mccString3;
        String mncString3;
        int rssi;
        int rssi2;
        int bandwidth;
        String mccString4;
        String mncString4;
        int bitErrorRate;
        int bitErrorRate2;
        String mccString5;
        String mncString5;
        HashMap hashMap = new HashMap();
        try {
            C10381bz2.m10882t().getClass();
            List<CellInfo> allCellInfo = C10381bz2.m10886x(context).getAllCellInfo();
            if (allCellInfo != null && !allCellInfo.isEmpty()) {
                Iterator<CellInfo> it = allCellInfo.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CellInfo next = it.next();
                    if (next.isRegistered()) {
                        if (next instanceof CellInfoGsm) {
                            CellIdentityGsm cellIdentity3 = ((CellInfoGsm) next).getCellIdentity();
                            hashMap.put("GSMCID", cellIdentity3.getCid() + "");
                            int i = Build.VERSION.SDK_INT;
                            hashMap.put("GSMBsic", cellIdentity3.getBsic() + "");
                            hashMap.put("GSMArfcn", cellIdentity3.getArfcn() + "");
                            hashMap.put("GSMLAC", cellIdentity3.getLac() + "");
                            if (i >= 28) {
                                StringBuilder sb = new StringBuilder();
                                mccString5 = cellIdentity3.getMccString();
                                sb.append(mccString5);
                                sb.append("");
                                hashMap.put("GSMMccStr", sb.toString());
                                StringBuilder sb2 = new StringBuilder();
                                mncString5 = cellIdentity3.getMncString();
                                sb2.append(mncString5);
                                sb2.append("");
                                hashMap.put("GSMMncStr", sb2.toString());
                            }
                            CellSignalStrengthGsm cellSignalStrength3 = ((CellInfoGsm) next).getCellSignalStrength();
                            if (i >= 29) {
                                bitErrorRate = cellSignalStrength3.getBitErrorRate();
                                if (Nt2.m5055b(bitErrorRate) != null) {
                                    StringBuilder sb3 = new StringBuilder();
                                    bitErrorRate2 = cellSignalStrength3.getBitErrorRate();
                                    sb3.append(bitErrorRate2);
                                    sb3.append("");
                                    hashMap.put("GSMBitErrorRate", sb3.toString());
                                }
                            }
                            if (Nt2.m5056c(cellSignalStrength3.getDbm()) != null) {
                                hashMap.put("GSMDbm", cellSignalStrength3.getDbm() + "");
                            } else if (Nt2.m5054a(cellSignalStrength3.getAsuLevel()) != null) {
                                hashMap.put("GSMDbm", Nt2.m5054a(cellSignalStrength3.getAsuLevel()) + "");
                            }
                            if (Nt2.m5057d(cellSignalStrength3.getLevel()) != null) {
                                hashMap.put("GSMLevel", cellSignalStrength3.getLevel() + "");
                            }
                            if (Nt2.m5058e(cellSignalStrength3.getTimingAdvance()) != null) {
                                hashMap.put("GSMTimingAdvance", cellSignalStrength3.getTimingAdvance() + "");
                                return hashMap;
                            }
                        } else if (next instanceof CellInfoCdma) {
                            CellIdentityCdma cellIdentity4 = ((CellInfoCdma) next).getCellIdentity();
                            hashMap.put("CDMABasestationID", cellIdentity4.getBasestationId() + "");
                            hashMap.put("CDMABaseLatitude", cellIdentity4.getLatitude() + "");
                            hashMap.put("CDMABaseLongitude", cellIdentity4.getLongitude() + "");
                            hashMap.put("CDMANetworkID", cellIdentity4.getNetworkId() + "");
                            hashMap.put("CDMASystemID", cellIdentity4.getSystemId() + "");
                            CellSignalStrengthCdma cellSignalStrength4 = ((CellInfoCdma) next).getCellSignalStrength();
                            if (AbstractC13627vt2.m35234a(cellSignalStrength4.getCdmaDbm()) != null) {
                                hashMap.put("CDMACdmaDbm", cellSignalStrength4.getCdmaDbm() + "");
                            } else if (AbstractC13627vt2.m35234a(cellSignalStrength4.getEvdoDbm()) != null) {
                                hashMap.put("CDMACdmaDbm", cellSignalStrength4.getEvdoDbm() + "");
                            } else if (AbstractC13627vt2.m35234a(cellSignalStrength4.getDbm()) != null) {
                                hashMap.put("CDMACdmaDbm", cellSignalStrength4.getDbm() + "");
                            }
                            if (AbstractC13627vt2.m35236c(cellSignalStrength4.getCdmaEcio()) != null) {
                                hashMap.put("CDMACdmaEcio", cellSignalStrength4.getCdmaEcio() + "");
                            } else if (AbstractC13627vt2.m35236c(cellSignalStrength4.getEvdoEcio()) != null) {
                                hashMap.put("CDMACdmaEcio", cellSignalStrength4.getEvdoEcio() + "");
                            }
                            if (AbstractC13627vt2.m35237d(cellSignalStrength4.getEvdoSnr()) != null) {
                                hashMap.put("CDMAEvdoSnr", cellSignalStrength4.getEvdoSnr() + "");
                            }
                            if (AbstractC13627vt2.m35235b(cellSignalStrength4.getCdmaLevel()) != null) {
                                hashMap.put("CDMALevel", cellSignalStrength4.getCdmaLevel() + "");
                                return hashMap;
                            }
                            if (AbstractC13627vt2.m35235b(cellSignalStrength4.getEvdoLevel()) != null) {
                                hashMap.put("CDMALevel", cellSignalStrength4.getEvdoLevel() + "");
                                return hashMap;
                            }
                            if (AbstractC13627vt2.m35235b(cellSignalStrength4.getLevel()) != null) {
                                hashMap.put("CDMALevel", cellSignalStrength4.getLevel() + "");
                                return hashMap;
                            }
                        } else if (next instanceof CellInfoLte) {
                            CellIdentityLte cellIdentity5 = ((CellInfoLte) next).getCellIdentity();
                            int i2 = Build.VERSION.SDK_INT;
                            if (i2 >= 28) {
                                StringBuilder sb4 = new StringBuilder();
                                bandwidth = cellIdentity5.getBandwidth();
                                sb4.append(bandwidth);
                                sb4.append("");
                                hashMap.put("LTEBandwidth", sb4.toString());
                                StringBuilder sb5 = new StringBuilder();
                                mccString4 = cellIdentity5.getMccString();
                                sb5.append(mccString4);
                                sb5.append("");
                                hashMap.put("LTEMccString", sb5.toString());
                                StringBuilder sb6 = new StringBuilder();
                                mncString4 = cellIdentity5.getMncString();
                                sb6.append(mncString4);
                                sb6.append("");
                                hashMap.put("LTEMncString", sb6.toString());
                            }
                            hashMap.put("LTECid", cellIdentity5.getCi() + "");
                            hashMap.put("LTEPCI", cellIdentity5.getPci() + "");
                            hashMap.put("LTETAC", cellIdentity5.getTac() + "");
                            hashMap.put("LTEEarfcn", cellIdentity5.getEarfcn() + "");
                            CellSignalStrengthLte cellSignalStrength5 = ((CellInfoLte) next).getCellSignalStrength();
                            if (Vt2.m7775b(cellSignalStrength5.getRsrp()) != null) {
                                hashMap.put("LTERsrp", cellSignalStrength5.getRsrp() + "");
                            } else if (Vt2.m7775b(cellSignalStrength5.getDbm()) != null) {
                                hashMap.put("LTERsrp", cellSignalStrength5.getDbm() + "");
                            } else if (Vt2.m7774a(cellSignalStrength5.getAsuLevel()) != null) {
                                hashMap.put("LTERsrp", Vt2.m7774a(cellSignalStrength5.getAsuLevel()) + "");
                            }
                            if (Vt2.m7781j(cellSignalStrength5.getTimingAdvance()) != null) {
                                hashMap.put("LTETimingAdvance", cellSignalStrength5.getTimingAdvance() + "");
                            }
                            if (Vt2.m7780h(cellSignalStrength5.getLevel()) != null) {
                                hashMap.put("LTELevel", cellSignalStrength5.getLevel() + "");
                            }
                            if (Vt2.m7779g(cellSignalStrength5.getCqi()) != null) {
                                hashMap.put("LTECqi", cellSignalStrength5.getCqi() + "");
                            }
                            if (Vt2.m7776d(cellSignalStrength5.getRsrq()) != null) {
                                hashMap.put("LTERsrq", cellSignalStrength5.getRsrq() + "");
                            }
                            if (Vt2.m7778f(cellSignalStrength5.getRssnr() / 10) != null) {
                                hashMap.put("LTERssnr", (cellSignalStrength5.getRssnr() / 10) + "");
                            }
                            if (i2 >= 29) {
                                rssi = cellSignalStrength5.getRssi();
                                if (Vt2.m7777e(rssi) != null) {
                                    StringBuilder sb7 = new StringBuilder();
                                    rssi2 = cellSignalStrength5.getRssi();
                                    sb7.append(rssi2);
                                    sb7.append("");
                                    hashMap.put("LTERssi", sb7.toString());
                                    return hashMap;
                                }
                            }
                        } else {
                            int i3 = Build.VERSION.SDK_INT;
                            if (next instanceof CellInfoWcdma) {
                                CellIdentityWcdma cellIdentity6 = ((CellInfoWcdma) next).getCellIdentity();
                                hashMap.put("WCDMACID", cellIdentity6.getCid() + "");
                                hashMap.put("WCDMALAC", cellIdentity6.getLac() + "");
                                hashMap.put("WCDMAPSC", cellIdentity6.getPsc() + "");
                                if (i3 >= 28) {
                                    StringBuilder sb8 = new StringBuilder();
                                    mccString3 = cellIdentity6.getMccString();
                                    sb8.append(mccString3);
                                    sb8.append("");
                                    hashMap.put("WCDMAMccString", sb8.toString());
                                    StringBuilder sb9 = new StringBuilder();
                                    mncString3 = cellIdentity6.getMncString();
                                    sb9.append(mncString3);
                                    sb9.append("");
                                    hashMap.put("WCDMAMncString", sb9.toString());
                                }
                                hashMap.put("WCDMAUARFCN", cellIdentity6.getUarfcn() + "");
                                CellSignalStrengthWcdma cellSignalStrength6 = ((CellInfoWcdma) next).getCellSignalStrength();
                                if (Ku2.m4207b(cellSignalStrength6.getDbm()) != null) {
                                    hashMap.put("WCDMARscp", cellSignalStrength6.getDbm() + "");
                                } else if (Ku2.m4206a(cellSignalStrength6.getAsuLevel()) != null) {
                                    hashMap.put("WCDMARscp", Ku2.m4206a(cellSignalStrength6.getAsuLevel()) + "");
                                }
                                if (Ku2.m4208c(cellSignalStrength6.getLevel()) != null) {
                                    hashMap.put("WCDMALevel", cellSignalStrength6.getLevel() + "");
                                    return hashMap;
                                }
                            } else if (i3 >= 29 && AbstractC9429Oj1.m5346v(next)) {
                                cellIdentity2 = AbstractC9429Oj1.m5333i(next).getCellIdentity();
                                CellIdentityNr m5332h = AbstractC9429Oj1.m5332h(cellIdentity2);
                                StringBuilder sb10 = new StringBuilder();
                                nci = m5332h.getNci();
                                sb10.append(nci);
                                sb10.append("");
                                hashMap.put("NrNci", sb10.toString());
                                StringBuilder sb11 = new StringBuilder();
                                nrarfcn = m5332h.getNrarfcn();
                                sb11.append(nrarfcn);
                                sb11.append("");
                                hashMap.put("NrArfcn", sb11.toString());
                                StringBuilder sb12 = new StringBuilder();
                                pci = m5332h.getPci();
                                sb12.append(pci);
                                sb12.append("");
                                hashMap.put("NrPci", sb12.toString());
                                StringBuilder sb13 = new StringBuilder();
                                tac = m5332h.getTac();
                                sb13.append(tac);
                                sb13.append("");
                                hashMap.put("NrTac", sb13.toString());
                                StringBuilder sb14 = new StringBuilder();
                                mccString2 = m5332h.getMccString();
                                sb14.append(mccString2);
                                sb14.append("");
                                hashMap.put("NrMccString", sb14.toString());
                                StringBuilder sb15 = new StringBuilder();
                                mncString2 = m5332h.getMncString();
                                sb15.append(mncString2);
                                sb15.append("");
                                hashMap.put("NrMncString", sb15.toString());
                                cellSignalStrength2 = AbstractC9429Oj1.m5333i(next).getCellSignalStrength();
                                CellSignalStrengthNr m5245m = OX0.m5245m(cellSignalStrength2);
                                csiRsrp = m5245m.getCsiRsrp();
                                if (AbstractC10693du2.m28935b(csiRsrp) != null) {
                                    StringBuilder sb16 = new StringBuilder();
                                    csiRsrp2 = m5245m.getCsiRsrp();
                                    sb16.append(csiRsrp2);
                                    sb16.append("");
                                    hashMap.put("NrCsiRsrp", sb16.toString());
                                }
                                csiRsrq = m5245m.getCsiRsrq();
                                if (AbstractC10693du2.m28936c(csiRsrq) != null) {
                                    StringBuilder sb17 = new StringBuilder();
                                    csiRsrq2 = m5245m.getCsiRsrq();
                                    sb17.append(csiRsrq2);
                                    sb17.append("");
                                    hashMap.put("NrCsiRsrq", sb17.toString());
                                }
                                csiSinr = m5245m.getCsiSinr();
                                if (AbstractC10693du2.m28937d(csiSinr) != null) {
                                    StringBuilder sb18 = new StringBuilder();
                                    csiSinr2 = m5245m.getCsiSinr();
                                    sb18.append(csiSinr2);
                                    sb18.append("");
                                    hashMap.put("NrCsiSinr", sb18.toString());
                                }
                                ssRsrp = m5245m.getSsRsrp();
                                if (AbstractC10693du2.m28938e(ssRsrp) != null) {
                                    StringBuilder sb19 = new StringBuilder();
                                    ssRsrp2 = m5245m.getSsRsrp();
                                    sb19.append(ssRsrp2);
                                    sb19.append("");
                                    hashMap.put("NrSsRsrp", sb19.toString());
                                } else {
                                    dbm3 = m5245m.getDbm();
                                    if (AbstractC10693du2.m28938e(dbm3) != null) {
                                        StringBuilder sb20 = new StringBuilder();
                                        dbm4 = m5245m.getDbm();
                                        sb20.append(dbm4);
                                        sb20.append("");
                                        hashMap.put("NrSsRsrp", sb20.toString());
                                    } else {
                                        asuLevel = m5245m.getAsuLevel();
                                        if (AbstractC10693du2.m28934a(asuLevel) != null) {
                                            StringBuilder sb21 = new StringBuilder();
                                            asuLevel2 = m5245m.getAsuLevel();
                                            sb21.append(AbstractC10693du2.m28934a(asuLevel2));
                                            sb21.append("");
                                            hashMap.put("NrSsRsrp", sb21.toString());
                                        }
                                    }
                                }
                                ssRsrq = m5245m.getSsRsrq();
                                if (AbstractC10693du2.m28939f(ssRsrq) != null) {
                                    StringBuilder sb22 = new StringBuilder();
                                    ssRsrq2 = m5245m.getSsRsrq();
                                    sb22.append(ssRsrq2);
                                    sb22.append("");
                                    hashMap.put("NrSsRsrq", sb22.toString());
                                }
                                ssSinr = m5245m.getSsSinr();
                                if (AbstractC10693du2.m28940g(ssSinr) != null) {
                                    StringBuilder sb23 = new StringBuilder();
                                    ssSinr2 = m5245m.getSsSinr();
                                    sb23.append(ssSinr2);
                                    sb23.append("");
                                    hashMap.put("NrSsSinr", sb23.toString());
                                    return hashMap;
                                }
                            } else if (i3 >= 29 && OX0.m5250r(next)) {
                                cellIdentity = OX0.m5244l(next).getCellIdentity();
                                StringBuilder sb24 = new StringBuilder();
                                cid = cellIdentity.getCid();
                                sb24.append(cid);
                                sb24.append("");
                                hashMap.put("TdscdmaCid", sb24.toString());
                                StringBuilder sb25 = new StringBuilder();
                                cpid = cellIdentity.getCpid();
                                sb25.append(cpid);
                                sb25.append("");
                                hashMap.put("TdscdmaCpid", sb25.toString());
                                StringBuilder sb26 = new StringBuilder();
                                lac = cellIdentity.getLac();
                                sb26.append(lac);
                                sb26.append("");
                                hashMap.put("TdscdmaLac", sb26.toString());
                                StringBuilder sb27 = new StringBuilder();
                                uarfcn = cellIdentity.getUarfcn();
                                sb27.append(uarfcn);
                                sb27.append("");
                                hashMap.put("TdscdmaUarfcn", sb27.toString());
                                StringBuilder sb28 = new StringBuilder();
                                mccString = cellIdentity.getMccString();
                                sb28.append(mccString);
                                sb28.append("");
                                hashMap.put("TdscdmaMccString", sb28.toString());
                                StringBuilder sb29 = new StringBuilder();
                                mncString = cellIdentity.getMncString();
                                sb29.append(mncString);
                                sb29.append("");
                                hashMap.put("TdscdmaMncString", sb29.toString());
                                cellSignalStrength = OX0.m5244l(next).getCellSignalStrength();
                                rscp = cellSignalStrength.getRscp();
                                if (Gu2.m2812a(rscp) != null) {
                                    StringBuilder sb30 = new StringBuilder();
                                    rscp2 = cellSignalStrength.getRscp();
                                    sb30.append(rscp2);
                                    sb30.append("");
                                    hashMap.put("TdscdmaRscp", sb30.toString());
                                } else {
                                    dbm = cellSignalStrength.getDbm();
                                    if (Gu2.m2812a(dbm) != null) {
                                        StringBuilder sb31 = new StringBuilder();
                                        dbm2 = cellSignalStrength.getDbm();
                                        sb31.append(dbm2);
                                        sb31.append("");
                                        hashMap.put("TdscdmaRscp", sb31.toString());
                                    }
                                }
                                level = cellSignalStrength.getLevel();
                                if (Gu2.m2813b(level) != null) {
                                    StringBuilder sb32 = new StringBuilder();
                                    level2 = cellSignalStrength.getLevel();
                                    sb32.append(level2);
                                    sb32.append("");
                                    hashMap.put("TdscdmaLevel", sb32.toString());
                                }
                            }
                        }
                    }
                }
                return hashMap;
            }
            return null;
        } catch (Throwable th) {
            EDebug.m27041l(th, "GetCellIdentity() -> " + th.getMessage());
            return hashMap;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(48:0|1|2|3|(1:5)|6|(1:10)|11|(1:13)|14|15|(4:17|18|19|(1:23))(1:182)|24|(4:26|(2:29|27)|30|31)|32|(1:34)(1:174)|(1:38)|(1:42)|43|44|45|(1:47)|49|(1:51)|52|(1:54)(1:172)|55|56|(1:60)|61|(1:65)|(3:66|67|68)|(3:69|70|(1:74))|76|(1:78)|79|(1:83)|84|85|(3:89|(8:91|92|93|(1:95)|97|98|(1:103)|104)|111)|113|114|(1:116)|118|(1:120)|121|(2:128|(2:130|131)(2:132|(2:134|135)(7:136|137|138|(2:139|(2:141|(2:144|145)(1:143))(2:157|158))|146|147|(3:149|150|152)(1:156))))(2:125|126)|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(50:0|1|2|3|(1:5)|6|(1:10)|11|(1:13)|14|15|(4:17|18|19|(1:23))(1:182)|24|(4:26|(2:29|27)|30|31)|32|(1:34)(1:174)|(1:38)|(1:42)|43|44|45|(1:47)|49|(1:51)|52|(1:54)(1:172)|55|56|(1:60)|61|(1:65)|66|67|68|(3:69|70|(1:74))|76|(1:78)|79|(1:83)|84|85|(3:89|(8:91|92|93|(1:95)|97|98|(1:103)|104)|111)|113|114|(1:116)|118|(1:120)|121|(2:128|(2:130|131)(2:132|(2:134|135)(7:136|137|138|(2:139|(2:141|(2:144|145)(1:143))(2:157|158))|146|147|(3:149|150|152)(1:156))))(2:125|126)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03d2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03d3, code lost:
    
        com.speedchecker.android.sdk.Public.EDebug.m27040l(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0394, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x039c, code lost:
    
        com.speedchecker.android.sdk.Public.EDebug.m27040l(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03cc A[Catch: Exception -> 0x03d2, TRY_LEAVE, TryCatch #10 {Exception -> 0x03d2, blocks: (B:114:0x039f, B:116:0x03cc), top: B:113:0x039f, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0278 A[Catch: Exception -> 0x0104, TryCatch #8 {Exception -> 0x0104, blocks: (B:19:0x00ca, B:21:0x00d2, B:24:0x00dd, B:26:0x00e8, B:27:0x00f1, B:29:0x00f7, B:31:0x0107, B:32:0x010c, B:34:0x0117, B:36:0x018d, B:38:0x0193, B:40:0x019a, B:42:0x01a0, B:43:0x01a5, B:49:0x01cc, B:51:0x01d6, B:52:0x01d9, B:56:0x01ec, B:58:0x01f6, B:60:0x01fc, B:61:0x0201, B:63:0x020b, B:65:0x0211, B:76:0x023a, B:78:0x0278, B:79:0x027b, B:81:0x02f5, B:83:0x02fb, B:163:0x03d3, B:166:0x039c, B:168:0x0237, B:172:0x01e3, B:85:0x0300, B:87:0x0306, B:89:0x030c, B:91:0x032e, B:108:0x0390, B:110:0x035c, B:111:0x0396, B:93:0x0344, B:95:0x034a, B:98:0x035f, B:101:0x036f, B:103:0x0373, B:104:0x0386, B:114:0x039f, B:116:0x03cc), top: B:18:0x00ca, inners: #6, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x032e A[Catch: Exception -> 0x0394, TRY_LEAVE, TryCatch #6 {Exception -> 0x0394, blocks: (B:85:0x0300, B:87:0x0306, B:89:0x030c, B:91:0x032e, B:108:0x0390, B:110:0x035c, B:111:0x0396, B:93:0x0344, B:95:0x034a, B:98:0x035f, B:101:0x036f, B:103:0x0373, B:104:0x0386), top: B:84:0x0300, outer: #8, inners: #1, #5 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m35955d(android.content.Context r18, java.lang.String r19, java.lang.String r20, java.util.HashMap r21, java.util.HashMap r22, com.speedchecker.android.sdk.Models.SignalStrengthValues r23, java.util.ArrayList r24) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13968xy2.m35955d(android.content.Context, java.lang.String, java.lang.String, java.util.HashMap, java.util.HashMap, com.speedchecker.android.sdk.Models.SignalStrengthValues, java.util.ArrayList):void");
    }

    /* renamed from: e */
    public static boolean m35956e(Context context, String str) {
        EDebug.m27038l("ProbeCommandsManager:SendBackupToLogc - START");
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                String str2 = AbstractC10684dr2.m28923a(context).f60835p;
                String m35551c = AbstractC13802wx2.m35551c(context);
                if (m35551c != null) {
                    str2 = m35551c;
                }
                if (str2.contains("probeapilogger.speedcheckerapi.com") && !AbstractC10684dr2.m28923a(context).f60830k) {
                    EDebug.m27038l("ProbeCommandsManager::sendBackupToLogC - permission denied");
                    return false;
                }
                EDebug.m27038l("ProbeCommandsManager:SendBackupToLogc: URL -> " + str2 + "/logc");
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str2.concat("/logc")).openConnection();
                try {
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setRequestProperty("Content-Type", C3597R5.f29669M);
                    httpURLConnection2.setChunkedStreamingMode(0);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.setConnectTimeout(60000);
                    httpURLConnection2.setReadTimeout(60000);
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                    dataOutputStream.writeBytes(str.replace("\\\\u", "\\u"));
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    int responseCode = httpURLConnection2.getResponseCode();
                    EDebug.m27038l("ProbeCommandsManager:SendBackupToLogc:Response:" + responseCode);
                    if (responseCode == 200) {
                        Oz2.m5474b().m5478d(context, Lz2.f9080l, null);
                        Oz2.m5474b().m5477c(context, DebugCounters.Counter.SENT_LOG_C);
                    }
                    boolean z = responseCode == 200;
                    httpURLConnection2.disconnect();
                    return z;
                } catch (Exception e) {
                    e = e;
                    httpURLConnection = httpURLConnection2;
                    EDebug.m27040l(e);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* renamed from: f */
    public static String[] m35957f(String str) {
        String[] strArr = {str, null};
        try {
            if (!str.contains("|PNT=[PNT_START]") && !str.contains("[PNT_END]")) {
                return strArr;
            }
            String substring = str.substring(str.indexOf("|PNT=[PNT_START]"), str.indexOf("[PNT_END]") + 9);
            strArr[0] = str.replace(substring, "");
            strArr[1] = substring.replace("|PNT=[PNT_START]", "").replace("[PNT_END]", "");
            return strArr;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return strArr;
        }
    }

    /* renamed from: g */
    public static String m35958g(Context context) {
        try {
            SignalStrength[] signalStrengthArr = {null};
            new Thread(new RunnableC11357hy2(0, context, signalStrengthArr)).start();
            for (int i = 0; i < 10; i++) {
                EDebug.m27038l("GetSignalStrengthString:waiting -> " + i);
                Sw2.m6848m(1000L);
                if (signalStrengthArr[0] != null) {
                    break;
                }
            }
            SignalStrength signalStrength = signalStrengthArr[0];
            if (signalStrength != null) {
                String signalStrength2 = signalStrength.toString();
                if (!signalStrength2.isEmpty()) {
                    return signalStrength2.replace("SignalStrength: ", "");
                }
            }
            return null;
        } catch (Throwable th) {
            EDebug.m27041l(th, "GetSignalStrengthString() -> " + th.getMessage());
            return null;
        }
    }

    /* renamed from: h */
    public static String m35959h(Context context) {
        WifiInfo m6826K;
        if (!Sw2.m6824I(context) || (m6826K = Sw2.m6826K(context)) == null) {
            return null;
        }
        return m6826K.getRssi() + "";
    }

    /* renamed from: i */
    public static String m35960i(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            return applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
        } catch (Throwable th) {
            EDebug.m27040l(th);
            return "-";
        }
    }

    /* renamed from: j */
    public static String m35961j(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            return applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).packageName;
        } catch (Throwable th) {
            EDebug.m27040l(th);
            return "-";
        }
    }

    /* renamed from: k */
    public static String m35962k(Context context) {
        String str = "";
        try {
            C12371oA2 c12371oA2 = new C12371oA2(context);
            c12371oA2.start();
            Thread.sleep(4000L);
            UPnPDevice m32951a = c12371oA2.m32951a(context);
            if (m32951a != null) {
                str = "|RouterFriendlyName=" + m32951a.getFriendlyName() + "|RouterModelName=" + m32951a.getModelName() + "|RouterModelNumber=" + m32951a.getModelNumber() + "|RouterManufacturer=" + m32951a.getManufacturer();
            }
            return Sw2.m6842g(str);
        } catch (Exception e) {
            EDebug.m27040l(e);
            return "";
        }
    }
}

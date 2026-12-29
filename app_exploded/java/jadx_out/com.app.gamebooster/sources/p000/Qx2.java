package p000;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.speedchecker.android.sdk.Models.Passive.PCellInfo;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Qx2 implements Pw2 {

    /* renamed from: a */
    public final /* synthetic */ int f12810a;

    /* renamed from: b */
    public Location f12811b;

    /* renamed from: c */
    public Object f12812c;

    /* renamed from: d */
    public HandlerThread f12813d;

    /* renamed from: e */
    public volatile long f12814e;

    /* renamed from: f */
    public HashMap f12815f;

    public /* synthetic */ Qx2() {
        this.f12810a = 0;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5775a(JSONObject jSONObject) {
        int i;
        switch (this.f12810a) {
            case 0:
                EDebug.m27038l("DominatingNetworksModule::getJsonResult()");
                if (mo5776a()) {
                    System.currentTimeMillis();
                    try {
                        for (Integer num : this.f12815f.keySet()) {
                            Ix2 ix2 = (Ix2) this.f12815f.get(num);
                            if (ix2 != null) {
                                if (!jSONObject.has(PState.SUB_PREFIX_STR + num)) {
                                    jSONObject.put(PState.SUB_PREFIX_STR + num, new JSONObject());
                                }
                                JSONObject jSONObject2 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num);
                                int i2 = ix2.f6742a;
                                if (i2 != 0) {
                                    jSONObject2.put("access_netw_gsm_idle", i2);
                                }
                                int i3 = ix2.f6743b;
                                if (i3 != 0) {
                                    jSONObject2.put("access_netw_gsm_voice", i3);
                                }
                                int i4 = ix2.f6744c;
                                if (i4 != 0) {
                                    jSONObject2.put("access_netw_gsm_data", i4);
                                }
                                int i5 = ix2.f6746e;
                                if (i5 != 0) {
                                    jSONObject2.put("access_netw_3g_idle", i5);
                                }
                                int i6 = ix2.f6747f;
                                if (i6 != 0) {
                                    jSONObject2.put("access_netw_3g_voice", i6);
                                }
                                int i7 = ix2.f6748g;
                                if (i7 != 0) {
                                    jSONObject2.put("access_netw_3g_data", i7);
                                }
                                int i8 = ix2.f6762u;
                                if (i8 != 0) {
                                    jSONObject2.put("access_netw_lte_idle", i8);
                                }
                                int i9 = ix2.f6763v;
                                if (i9 != 0) {
                                    jSONObject2.put("access_netw_lte_voice", i9);
                                }
                                int i10 = ix2.f6764w;
                                if (i10 != 0) {
                                    jSONObject2.put("access_netw_lte_data", i10);
                                }
                                int i11 = ix2.f6766y;
                                if (i11 != 0) {
                                    jSONObject2.put("access_netw_wifi_idle", i11);
                                }
                                int i12 = ix2.f6767z;
                                if (i12 != 0) {
                                    jSONObject2.put("access_netw_wifi_data", i12);
                                }
                                int i13 = ix2.f6750i;
                                if (i13 != 0) {
                                    jSONObject2.put("access_netw_5g_idle", i13);
                                }
                                int i14 = ix2.f6751j;
                                if (i14 != 0) {
                                    jSONObject2.put("access_netw_5g_voice", i14);
                                }
                                int i15 = ix2.f6752k;
                                if (i15 != 0) {
                                    jSONObject2.put("access_netw_5g_data", i15);
                                }
                                int i16 = ix2.f6765x;
                                if (i16 != 0) {
                                    jSONObject2.put("access_netw_lte_voice_and_data", i16);
                                }
                                int i17 = ix2.f6761t;
                                if (i17 != 0) {
                                    jSONObject2.put("access_netw_hspap_voice_and_data", i17);
                                }
                                int i18 = ix2.f6757p;
                                if (i18 != 0) {
                                    jSONObject2.put("access_netw_hspa_voice_and_data", i18);
                                }
                                int i19 = ix2.f6753l;
                                if (i19 != 0) {
                                    jSONObject2.put("access_netw_5g_voice_and_data", i19);
                                }
                                int i20 = ix2.f6749h;
                                if (i20 != 0) {
                                    jSONObject2.put("access_netw_3g_voice_and_data", i20);
                                }
                                int i21 = ix2.f6745d;
                                if (i21 != 0) {
                                    jSONObject2.put("access_netw_gsm_voice_and_data", i21);
                                }
                            }
                        }
                    } catch (Exception e) {
                        EDebug.m27040l(e);
                    }
                    this.f12814e = -1L;
                    break;
                } else {
                    EDebug.m27038l("DominatingNetworksModule::getJsonResult: INVALID result");
                    break;
                }
            case 1:
                if (mo5776a()) {
                    System.currentTimeMillis();
                    try {
                        for (Integer num2 : this.f12815f.keySet()) {
                            C13808wz2 c13808wz2 = (C13808wz2) this.f12815f.get(num2);
                            if (c13808wz2 != null) {
                                if (!jSONObject.has(PState.SUB_PREFIX_STR + num2)) {
                                    jSONObject.put(PState.SUB_PREFIX_STR + num2, new JSONObject());
                                }
                                JSONObject jSONObject3 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num2);
                                JSONObject jSONObject4 = new JSONObject();
                                JSONObject jSONObject5 = new JSONObject();
                                JSONObject jSONObject6 = new JSONObject();
                                Iterator it = c13808wz2.f60061b.iterator();
                                int i22 = 0;
                                while (it.hasNext()) {
                                    PCellInfo pCellInfo = (PCellInfo) it.next();
                                    if (pCellInfo.getConnected() > 0) {
                                        i = i22 + 1;
                                        jSONObject5.put(String.valueOf(i22), pCellInfo.getJsonObject());
                                    } else {
                                        i = i22 + 1;
                                        jSONObject6.put(String.valueOf(i22), pCellInfo.getJsonObject());
                                    }
                                    i22 = i;
                                }
                                if (jSONObject5.length() > 0) {
                                    jSONObject4.put("Servers", jSONObject5);
                                }
                                if (jSONObject6.length() > 0) {
                                    jSONObject4.put("Neighbours", jSONObject6);
                                }
                                if (jSONObject4.length() > 0) {
                                    jSONObject3.put("CellList", jSONObject4);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        EDebug.m27040l(e2);
                    }
                    this.f12814e = -1L;
                    break;
                } else {
                    EDebug.m27038l("NeighborVisibilityModule::getJsonResult: INVALID result");
                    break;
                }
            default:
                if (mo5776a()) {
                    System.currentTimeMillis();
                    try {
                        for (Integer num3 : this.f12815f.keySet()) {
                            Kz2 kz2 = (Kz2) this.f12815f.get(num3);
                            if (kz2 != null) {
                                if (!jSONObject.has(PState.SUB_PREFIX_STR + num3)) {
                                    jSONObject.put(PState.SUB_PREFIX_STR + num3, new JSONObject());
                                }
                                JSONObject jSONObject7 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num3);
                                int i23 = kz2.f8357a;
                                if (i23 != 0) {
                                    jSONObject7.put("DL_MIP_Excel", i23);
                                }
                                int i24 = kz2.f8358b;
                                if (i24 != 0) {
                                    jSONObject7.put("DL_MIP_Good", i24);
                                }
                                int i25 = kz2.f8359c;
                                if (i25 != 0) {
                                    jSONObject7.put("DL_MIP_Mod", i25);
                                }
                                int i26 = kz2.f8360d;
                                if (i26 != 0) {
                                    jSONObject7.put("DL_MIP_Poor", i26);
                                }
                                int i27 = kz2.f8361e;
                                if (i27 != 0) {
                                    jSONObject7.put("UL_MIP_Excel", i27);
                                }
                                int i28 = kz2.f8362f;
                                if (i28 != 0) {
                                    jSONObject7.put("UL_MIP_Good", i28);
                                }
                                int i29 = kz2.f8363g;
                                if (i29 != 0) {
                                    jSONObject7.put("UL_MIP_Mod", i29);
                                }
                                int i30 = kz2.f8364h;
                                if (i30 != 0) {
                                    jSONObject7.put("UL_MIP_Poor", i30);
                                }
                                int i31 = kz2.f8365i;
                                if (i31 != 0) {
                                    jSONObject7.put("PS_Connected", i31);
                                }
                                int i32 = kz2.f8366j;
                                if (i32 != 0) {
                                    jSONObject7.put("PS_Connecting", i32);
                                }
                                int i33 = kz2.f8367k;
                                if (i33 != 0) {
                                    jSONObject7.put("PS_Disconnected", i33);
                                }
                                int i34 = kz2.f8368l;
                                if (i34 != 0) {
                                    jSONObject7.put("PS_Suspended", i34);
                                }
                                int i35 = kz2.f8369m;
                                if (i35 != 0) {
                                    jSONObject7.put("PS_Unknown", i35);
                                }
                            }
                        }
                    } catch (Exception e3) {
                        EDebug.m27040l(e3);
                    }
                    this.f12814e = -1L;
                    break;
                } else {
                    EDebug.m27038l("PacketTrafficAndQualityModule::getJsonResult: INVALID result");
                    break;
                }
        }
    }

    @Override // p000.Pw2
    /* renamed from: b */
    public final String mo5777b() {
        switch (this.f12810a) {
            case 0:
                return "DominatingNetworks";
            case 1:
                return "NeighborVisibility";
            default:
                return "PacketTrafficAndQuality";
        }
    }

    @Override // p000.Pw2
    /* renamed from: c */
    public final void mo5778c() {
        switch (this.f12810a) {
            case 0:
                HandlerThread handlerThread = this.f12813d;
                if (handlerThread != null) {
                    handlerThread.quit();
                    break;
                }
                break;
            case 1:
                HandlerThread handlerThread2 = this.f12813d;
                if (handlerThread2 != null) {
                    handlerThread2.quit();
                    break;
                }
                break;
            default:
                HandlerThread handlerThread3 = this.f12813d;
                if (handlerThread3 != null) {
                    handlerThread3.quit();
                    break;
                }
                break;
        }
    }

    @Override // p000.Pw2
    /* renamed from: d */
    public final void mo5779d() {
        switch (this.f12810a) {
            case 0:
                this.f12814e = -1L;
                this.f12815f.clear();
                break;
            case 1:
                this.f12814e = -1L;
                this.f12815f.clear();
                break;
            default:
                this.f12814e = -1L;
                this.f12815f.clear();
                break;
        }
    }

    public Qx2(Context context, int i) {
        this.f12810a = i;
        switch (i) {
            case 2:
                this.f12811b = null;
                this.f12814e = -1L;
                this.f12815f = new HashMap();
                context.getApplicationContext();
                mo5779d();
                break;
            default:
                this.f12811b = null;
                this.f12814e = -1L;
                this.f12815f = new HashMap();
                this.f12812c = context.getApplicationContext();
                new C9696Ti0();
                mo5779d();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x040d A[Catch: all -> 0x0590, TryCatch #0 {all -> 0x0590, blocks: (B:2:0x0000, B:4:0x000b, B:7:0x0013, B:8:0x0019, B:10:0x001f, B:12:0x0030, B:15:0x003a, B:18:0x0045, B:21:0x0047, B:23:0x0053, B:25:0x0097, B:27:0x00b8, B:29:0x00c2, B:30:0x00cc, B:32:0x00d6, B:33:0x00e0, B:35:0x00ea, B:36:0x049b, B:38:0x04a4, B:40:0x04ab, B:42:0x04b1, B:44:0x04b5, B:46:0x04bb, B:48:0x04bf, B:50:0x04c5, B:52:0x04c9, B:54:0x04cf, B:56:0x04d3, B:58:0x04d9, B:60:0x04dd, B:62:0x04e3, B:64:0x04e7, B:66:0x052c, B:69:0x0536, B:73:0x04ed, B:75:0x04f5, B:77:0x04fd, B:78:0x0511, B:80:0x0517, B:83:0x0523, B:86:0x0527, B:87:0x009e, B:89:0x00a8, B:90:0x00f6, B:92:0x00fa, B:94:0x013e, B:95:0x015d, B:97:0x0167, B:98:0x0171, B:100:0x017d, B:101:0x0189, B:103:0x0193, B:105:0x019f, B:107:0x01a9, B:108:0x01b3, B:110:0x01bd, B:111:0x01c7, B:113:0x01d1, B:114:0x0149, B:116:0x0153, B:117:0x01dd, B:119:0x01e1, B:121:0x0225, B:122:0x0231, B:124:0x023b, B:125:0x0247, B:127:0x024b, B:129:0x0281, B:130:0x02b5, B:132:0x02bf, B:133:0x02de, B:135:0x02e8, B:136:0x02f2, B:138:0x02fc, B:139:0x02ca, B:141:0x02d4, B:142:0x028c, B:144:0x0296, B:145:0x02a1, B:147:0x02ab, B:149:0x030a, B:151:0x0310, B:153:0x031e, B:155:0x0378, B:156:0x0382, B:158:0x038c, B:159:0x0396, B:161:0x03a0, B:162:0x03bf, B:164:0x03c9, B:165:0x03d3, B:167:0x03dd, B:168:0x03e7, B:170:0x03f1, B:171:0x03fb, B:176:0x0405, B:178:0x040d, B:180:0x03ab, B:182:0x03b5, B:184:0x041b, B:186:0x0421, B:188:0x0468, B:189:0x0487, B:191:0x0491, B:192:0x0473, B:194:0x047d, B:196:0x0556, B:198:0x0560, B:202:0x058a), top: B:1:0x0000 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m6121b(p000.Qx2 r10, p000.C13808wz2 r11, com.speedchecker.android.sdk.Models.Passive.PState r12) {
        /*
            Method dump skipped, instructions count: 1429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Qx2.m6121b(Qx2, wz2, com.speedchecker.android.sdk.Models.Passive.PState):void");
    }

    /* renamed from: c */
    public static void m6122c(C14133yz2 c14133yz2, PCellInfo pCellInfo) {
        pCellInfo.incrementVis();
        int i = c14133yz2.f61558f;
        if (i != Integer.MAX_VALUE) {
            pCellInfo.setLAC(i);
        }
        int i2 = c14133yz2.f61556d;
        if (i2 != Integer.MAX_VALUE) {
            pCellInfo.setMCC(i2);
        }
        int i3 = c14133yz2.f61557e;
        if (i3 != Integer.MAX_VALUE) {
            pCellInfo.setMNC(i3);
        }
        int i4 = c14133yz2.f61559g;
        if (i4 != Integer.MAX_VALUE) {
            pCellInfo.setTAC(i4);
        }
        Integer num = c14133yz2.f61543I;
        if (num != null) {
            pCellInfo.setNrPci(num.intValue());
        }
        String str = c14133yz2.f61562j;
        if (str != null) {
            pCellInfo.setMCCStr(str);
        }
        String str2 = c14133yz2.f61563k;
        if (str2 != null) {
            pCellInfo.setMNCStr(str2);
        }
        if (c14133yz2.f61544J) {
            pCellInfo.incrementPrimaryServingConn();
        }
        if (c14133yz2.f61545K) {
            pCellInfo.incrementSecondaryServingConn();
        }
        if (c14133yz2.f61546L) {
            pCellInfo.incrementConnected();
        }
        int i5 = c14133yz2.f61553a;
        if (i5 != Integer.MAX_VALUE) {
            pCellInfo.putGsmRssi(i5);
        }
        Integer num2 = c14133yz2.f61560h;
        if (num2 != null) {
            pCellInfo.putNrSsRsrp(num2.intValue());
        }
        Integer num3 = c14133yz2.f61561i;
        if (num3 != null) {
            pCellInfo.putNrCsiRsrp(num3.intValue());
        }
        Integer num4 = c14133yz2.f61565m;
        if (num4 != null) {
            pCellInfo.putTdscdmaRsrp(num4.intValue());
        }
        Integer num5 = c14133yz2.f61566n;
        if (num5 != null) {
            pCellInfo.putTdscdmaLevel(num5.intValue());
        }
        Integer num6 = c14133yz2.f61567o;
        if (num6 != null) {
            pCellInfo.putGsmBer(num6.intValue());
        }
        Integer num7 = c14133yz2.f61568p;
        if (num7 != null) {
            pCellInfo.putGsmLevel(num7.intValue());
        }
        Integer num8 = c14133yz2.f61569q;
        if (num8 != null) {
            pCellInfo.putGsmTimingAdvance(num8.intValue());
        }
        Integer num9 = c14133yz2.f61570r;
        if (num9 != null) {
            pCellInfo.putCdmaDbm(num9.intValue());
        }
        Integer num10 = c14133yz2.f61571s;
        if (num10 != null) {
            pCellInfo.putCdmaEcio(num10.intValue());
        }
        Integer num11 = c14133yz2.f61572t;
        if (num11 != null) {
            pCellInfo.putEvdoSnr(num11.intValue());
        }
        Integer num12 = c14133yz2.f61573u;
        if (num12 != null) {
            pCellInfo.putCdmaLevel(num12.intValue());
        }
        Integer num13 = c14133yz2.f61574v;
        if (num13 != null) {
            pCellInfo.putLteRsrp(num13.intValue());
        }
        Integer num14 = c14133yz2.f61575w;
        if (num14 != null) {
            pCellInfo.putLteRsrq(num14.intValue());
        }
        Integer num15 = c14133yz2.f61576x;
        if (num15 != null) {
            pCellInfo.putLteRssnr(num15.intValue());
        }
        Integer num16 = c14133yz2.f61577y;
        if (num16 != null) {
            pCellInfo.putLteCqi(num16.intValue());
        }
        Integer num17 = c14133yz2.f61578z;
        if (num17 != null) {
            pCellInfo.putLteRssi(num17.intValue());
        }
        Integer num18 = c14133yz2.f61535A;
        if (num18 != null) {
            pCellInfo.putLteLevel(num18.intValue());
        }
        Integer num19 = c14133yz2.f61536B;
        if (num19 != null) {
            pCellInfo.putLteTimingAdvance(num19.intValue());
        }
        Integer num20 = c14133yz2.f61537C;
        if (num20 != null) {
            pCellInfo.putWcdmaRscp(num20.intValue());
        }
        Integer num21 = c14133yz2.f61538D;
        if (num21 != null) {
            pCellInfo.putNrSsSinr(num21.intValue());
        }
        Integer num22 = c14133yz2.f61539E;
        if (num22 != null) {
            pCellInfo.putNrSsRsrq(num22.intValue());
        }
        Integer num23 = c14133yz2.f61540F;
        if (num23 != null) {
            pCellInfo.putNrCsiSinr(num23.intValue());
        }
        Integer num24 = c14133yz2.f61541G;
        if (num24 != null) {
            pCellInfo.putNrCsiRsrq(num24.intValue());
        }
        Integer num25 = c14133yz2.f61542H;
        if (num25 != null) {
            pCellInfo.putNrLevel(num25.intValue());
        }
        Integer num26 = c14133yz2.f61547M;
        if (num26 != null) {
            pCellInfo.setGSMBsic(num26.intValue());
        }
        Integer num27 = c14133yz2.f61548N;
        if (num27 != null) {
            pCellInfo.setLTEPci(num27.intValue());
        }
        Integer num28 = c14133yz2.f61549O;
        if (num28 != null) {
            pCellInfo.setCdmaNetworkId(num28.intValue());
        }
        Integer num29 = c14133yz2.f61550P;
        if (num29 != null) {
            pCellInfo.setCdmaSystemId(num29.intValue());
        }
        Integer num30 = c14133yz2.f61551Q;
        if (num30 != null) {
            pCellInfo.setWcdmaPsc(num30.intValue());
        }
        Integer num31 = c14133yz2.f61552R;
        if (num31 != null) {
            pCellInfo.setTdscdmaCpid(num31.intValue());
        }
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final boolean mo5776a() {
        switch (this.f12810a) {
            case 0:
                HashMap hashMap = this.f12815f;
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else {
                        InterfaceC10545cz2 interfaceC10545cz2 = (InterfaceC10545cz2) hashMap.get((Integer) it.next());
                        if (interfaceC10545cz2 != null && interfaceC10545cz2.mo3713a()) {
                            if (this.f12811b != null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                HashMap hashMap2 = this.f12815f;
                Iterator it2 = hashMap2.keySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else {
                        InterfaceC10545cz2 interfaceC10545cz22 = (InterfaceC10545cz2) hashMap2.get((Integer) it2.next());
                        if (interfaceC10545cz22 != null && interfaceC10545cz22.mo3713a()) {
                            if (this.f12811b != null) {
                            }
                        }
                    }
                }
                break;
            default:
                HashMap hashMap3 = this.f12815f;
                Iterator it3 = hashMap3.keySet().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    } else {
                        InterfaceC10545cz2 interfaceC10545cz23 = (InterfaceC10545cz2) hashMap3.get((Integer) it3.next());
                        if (interfaceC10545cz23 != null && interfaceC10545cz23.mo3713a()) {
                            if (this.f12811b != null) {
                            }
                        }
                    }
                }
                break;
        }
        return false;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5774a(Location location, PState... pStateArr) {
        switch (this.f12810a) {
            case 0:
                if (pStateArr == null) {
                    EDebug.m27038l("@ DominatingNetworksModule::start(): pState == null");
                    break;
                } else {
                    HandlerThread handlerThread = this.f12813d;
                    if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread2 = new HandlerThread("DominatingNetworks");
                        this.f12813d = handlerThread2;
                        handlerThread2.start();
                    }
                    if (location != null) {
                        this.f12811b = new Location(location);
                    }
                    new Handler(this.f12813d.getLooper()).post(new RunnableC12529p80(28, this, pStateArr));
                    break;
                }
            case 1:
                if (pStateArr == null) {
                    EDebug.m27038l("@ NeighborVisibilityModule::start(): pState == null");
                    break;
                } else {
                    HandlerThread handlerThread3 = this.f12813d;
                    if (handlerThread3 == null || handlerThread3.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread4 = new HandlerThread("NeighborVisibility");
                        this.f12813d = handlerThread4;
                        handlerThread4.start();
                    }
                    if (location != null) {
                        this.f12811b = new Location(location);
                    }
                    new Handler(this.f12813d.getLooper()).post(new RunnableC11357hy2(this, false, pStateArr, 5));
                    break;
                }
            default:
                if (pStateArr == null) {
                    EDebug.m27038l("@ PacketTrafficAndQualityModule::start(): pState == null");
                    break;
                } else {
                    HandlerThread handlerThread5 = this.f12813d;
                    if (handlerThread5 == null || handlerThread5.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread6 = new HandlerThread("PacketTrafficAndQuality");
                        this.f12813d = handlerThread6;
                        handlerThread6.start();
                    }
                    if (location != null) {
                        this.f12811b = new Location(location);
                    }
                    new Handler(this.f12813d.getLooper()).post(new RunnableC11357hy2(this, false, pStateArr, 6));
                    break;
                }
        }
    }
}

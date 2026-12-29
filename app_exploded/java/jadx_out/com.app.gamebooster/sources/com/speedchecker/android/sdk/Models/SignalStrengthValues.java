package com.speedchecker.android.sdk.Models;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SignalStrengthValues {
    public HashMap<Integer, Integer> lNR_SS_SINR = new HashMap<>();
    public HashMap<Integer, Integer> lNR_SS_RSRQ = new HashMap<>();
    public HashMap<Integer, Integer> lNR_SS_RSRP = new HashMap<>();
    public HashMap<Integer, Integer> lNR_CSI_SINR = new HashMap<>();
    public HashMap<Integer, Integer> lNR_CSI_RSRQ = new HashMap<>();
    public HashMap<Integer, Integer> lNR_CSI_RSRP = new HashMap<>();
    public HashMap<Integer, Integer> lNR_LEVEL = new HashMap<>();
    public HashMap<Integer, Integer> lLTE_RSRP = new HashMap<>();
    public HashMap<Integer, Integer> lLTE_RSRQ = new HashMap<>();
    public HashMap<Integer, Integer> lLTE_RSSNR = new HashMap<>();
    public HashMap<Integer, Integer> lLTE_CQI = new HashMap<>();
    public HashMap<Integer, Integer> lLTE_RSSI = new HashMap<>();
    public HashMap<Integer, Integer> lLTE_LEVEL = new HashMap<>();
    public HashMap<Integer, Integer> lLTE_TIMING_ADVANCE = new HashMap<>();
    public HashMap<Integer, Integer> lWCDMA_RSCP = new HashMap<>();
    public HashMap<Integer, Integer> lWCDMA_ECNO = new HashMap<>();
    public HashMap<Integer, Integer> lTDSCDMA_RSRP = new HashMap<>();
    public HashMap<Integer, Integer> lTDSCDMA_LEVEL = new HashMap<>();
    public HashMap<Integer, Integer> lGSM_RSSI = new HashMap<>();
    public HashMap<Integer, Integer> lGSM_BER = new HashMap<>();
    public HashMap<Integer, Integer> lGSM_LEVEL = new HashMap<>();
    public HashMap<Integer, Integer> lGSM_TIMING_ADVANCE = new HashMap<>();

    private void increaseIntegerValue(HashMap<Integer, Integer> hashMap, Integer num) {
        if (hashMap.containsKey(num)) {
            hashMap.put(num, Integer.valueOf(hashMap.get(num).intValue() + 1));
        } else {
            hashMap.put(num, 1);
        }
    }

    private String parseParameter(String str, String str2) {
        try {
            String substring = str.substring(str.indexOf(str2));
            try {
                return substring.substring(substring.indexOf("=") + 1, substring.indexOf(" ")).replace(",", "");
            } catch (Exception unused) {
                return substring;
            }
        } catch (Exception unused2) {
            return "";
        }
    }

    private void putJsonValue(JSONObject jSONObject, String str, HashMap<Integer, Integer> hashMap) {
        JSONObject jSONObject2 = new JSONObject();
        for (Integer num : hashMap.keySet()) {
            jSONObject2.put(String.valueOf(num), hashMap.get(num));
        }
        if (hashMap.keySet().isEmpty()) {
            return;
        }
        jSONObject.put(str, jSONObject2);
    }

    public JSONObject getJsonValue() {
        JSONObject jSONObject = new JSONObject();
        putJsonValue(jSONObject, "NR_SS_SINR", this.lNR_SS_SINR);
        putJsonValue(jSONObject, "NR_SS_RSRQ", this.lNR_SS_RSRQ);
        putJsonValue(jSONObject, "NR_SS_RSRP", this.lNR_SS_RSRP);
        putJsonValue(jSONObject, "NR_CSI_SINR", this.lNR_CSI_SINR);
        putJsonValue(jSONObject, "NR_CSI_RSRQ", this.lNR_CSI_RSRQ);
        putJsonValue(jSONObject, "NR_CSI_RSRP", this.lNR_CSI_RSRP);
        putJsonValue(jSONObject, "NR_LEVEL", this.lNR_LEVEL);
        putJsonValue(jSONObject, "LTE_RSRP", this.lLTE_RSRP);
        putJsonValue(jSONObject, "LTE_RSRQ", this.lLTE_RSRQ);
        putJsonValue(jSONObject, "LTE_RSSNR", this.lLTE_RSSNR);
        putJsonValue(jSONObject, "LTE_CQI", this.lLTE_CQI);
        putJsonValue(jSONObject, "LTE_RSSI", this.lLTE_RSSI);
        putJsonValue(jSONObject, "LTE_LEVEL", this.lLTE_LEVEL);
        putJsonValue(jSONObject, "LTE_TIMING_ADVANCE", this.lLTE_TIMING_ADVANCE);
        putJsonValue(jSONObject, "WCDMA_RSCP", this.lWCDMA_RSCP);
        putJsonValue(jSONObject, "WCDMA_ECNO", this.lWCDMA_ECNO);
        putJsonValue(jSONObject, "TDSCDMA_RSRP", this.lTDSCDMA_RSRP);
        putJsonValue(jSONObject, "TDSCDMA_LEVEL", this.lTDSCDMA_LEVEL);
        putJsonValue(jSONObject, "GSM_RSSI", this.lGSM_RSSI);
        putJsonValue(jSONObject, "GSM_BER", this.lGSM_BER);
        putJsonValue(jSONObject, "GSM_LEVEL", this.lGSM_LEVEL);
        putJsonValue(jSONObject, "GSM_TIMING_ADVANCE", this.lGSM_TIMING_ADVANCE);
        return jSONObject;
    }

    public Integer getOverallSignalStrength() {
        if (!this.lLTE_RSRP.keySet().isEmpty()) {
            Iterator<Integer> it = this.lLTE_RSRP.keySet().iterator();
            if (it.hasNext()) {
                return it.next();
            }
        }
        if (!this.lNR_SS_RSRP.keySet().isEmpty()) {
            Iterator<Integer> it2 = this.lNR_SS_RSRP.keySet().iterator();
            if (it2.hasNext()) {
                return it2.next();
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0109 A[Catch: Exception -> 0x0025, TryCatch #1 {Exception -> 0x0025, blocks: (B:3:0x0007, B:5:0x0017, B:6:0x0028, B:8:0x002f, B:9:0x003c, B:11:0x0042, B:119:0x0051, B:121:0x005f, B:122:0x006c, B:124:0x0076, B:125:0x0083, B:127:0x008d, B:128:0x00b2, B:130:0x00bc, B:131:0x00c9, B:133:0x00d3, B:134:0x00e0, B:136:0x00ea, B:137:0x00f7, B:142:0x0101, B:144:0x0109, B:148:0x009b, B:150:0x00a5, B:15:0x0119, B:85:0x011f, B:87:0x012b, B:88:0x015e, B:90:0x0168, B:91:0x0175, B:93:0x0181, B:94:0x0190, B:96:0x019a, B:97:0x01a7, B:99:0x01b1, B:100:0x01be, B:102:0x01c8, B:103:0x01d5, B:105:0x01df, B:108:0x0139, B:111:0x0144, B:113:0x014e, B:116:0x0159, B:19:0x01ef, B:69:0x01f5, B:71:0x01fd, B:72:0x020a, B:74:0x0214, B:77:0x0222, B:79:0x022c, B:82:0x0237, B:23:0x023f, B:56:0x0247, B:58:0x0255, B:59:0x027a, B:61:0x0284, B:64:0x0263, B:66:0x026d, B:27:0x0294, B:32:0x029a, B:34:0x02a6, B:35:0x02ce, B:37:0x02d8, B:38:0x02e5, B:40:0x02ef, B:41:0x02fc, B:43:0x0306, B:47:0x02b4, B:49:0x02be, B:52:0x02c9, B:155:0x0316, B:158:0x0322, B:160:0x032c, B:179:0x03ab, B:162:0x0331, B:164:0x034b, B:165:0x0353, B:167:0x0369, B:168:0x036e, B:170:0x0386, B:171:0x038f, B:173:0x03a5), top: B:2:0x0007, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void insertSignalStrengthValue(android.telephony.SignalStrength r11) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.speedchecker.android.sdk.Models.SignalStrengthValues.insertSignalStrengthValue(android.telephony.SignalStrength):void");
    }
}

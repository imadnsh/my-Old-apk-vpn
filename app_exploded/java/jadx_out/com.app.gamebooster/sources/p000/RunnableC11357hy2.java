package p000;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import com.google.android.gms.internal.playcore_hsdp.zzc;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Services.PassiveMeasurementsService;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: hy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC11357hy2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46731a;

    /* renamed from: b */
    public final /* synthetic */ Object f46732b;

    /* renamed from: c */
    public final /* synthetic */ Object f46733c;

    public /* synthetic */ RunnableC11357hy2(int i, Object obj, Object obj2) {
        this.f46731a = i;
        this.f46732b = obj;
        this.f46733c = obj2;
    }

    /* renamed from: a */
    private final void m30142a() {
        double d;
        double d2;
        ArrayList arrayList;
        ArrayList arrayList2;
        try {
            if (((C12045mA2) this.f46733c).f52185r == -1) {
                ((C12045mA2) this.f46733c).f52185r = System.currentTimeMillis();
            }
            ((C12045mA2) this.f46733c).f52181n = Tz2.m7207b();
            Tz2 tz2 = ((C12045mA2) this.f46733c).f52181n;
            synchronized (tz2) {
                tz2.f15119j = true;
            }
            Tz2 tz22 = ((C12045mA2) this.f46733c).f52181n;
            synchronized (tz22) {
                tz22.f15122m = true;
            }
            if (PassiveMeasurementsService.f41289z) {
                EDebug.m27038l("! ThroughputModule::IS_ACTIVE_WIFI_SPEED_TEST == true. SKIP DATA ");
                return;
            }
            PState pState = ((PState[]) this.f46732b)[0];
            C10381bz2.m10882t().getClass();
            Integer m10877B = C10381bz2.m10877B();
            PState[] pStateArr = (PState[]) this.f46732b;
            int length = pStateArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                PState pState2 = pStateArr[i];
                if (pState2.subscriptionId == m10877B.intValue()) {
                    pState = pState2;
                    break;
                }
                i++;
            }
            if (pState == null) {
                EDebug.m27038l("! ThroughputModule::pState == NULL");
                return;
            }
            ((C12045mA2) this.f46733c).f52184q = pState.subscriptionId;
            String str = pState.tActiveConnection;
            if (!PassiveMeasurementsService.f41288y) {
                str = str + "_NOACTIVE";
            }
            try {
                C12045mA2 c12045mA2 = (C12045mA2) this.f46733c;
                if (c12045mA2.f52182o == null) {
                    c12045mA2.f52182o = Dz2.m1692h(c12045mA2.f52168a).m1696B();
                }
                Config config = ((C12045mA2) this.f46733c).f52182o;
                if (config != null && config.getSettings() != null && ((C12045mA2) this.f46733c).f52182o.getSettings().getPassiveMeasurement() != null) {
                    C12045mA2 c12045mA22 = (C12045mA2) this.f46733c;
                    c12045mA22.f52183p = c12045mA22.f52182o.getSettings().getPassiveMeasurement().getSendThroughputDetailResults(((C12045mA2) this.f46733c).f52168a) == 1;
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            Tz2 tz23 = ((C12045mA2) this.f46733c).f52181n;
            synchronized (tz23) {
                d = tz23.f15115f;
            }
            int i2 = (int) d;
            if (i2 >= 0) {
                if (((C12045mA2) this.f46733c).f52171d.containsKey(str)) {
                    C12045mA2 c12045mA23 = (C12045mA2) this.f46733c;
                    c12045mA23.f52169b = (HashMap) c12045mA23.f52171d.get(str);
                } else {
                    ((C12045mA2) this.f46733c).f52169b = new HashMap();
                    C12045mA2 c12045mA24 = (C12045mA2) this.f46733c;
                    c12045mA24.f52171d.put(str, c12045mA24.f52169b);
                }
                if (((C12045mA2) this.f46733c).f52169b.containsKey(Integer.valueOf(i2))) {
                    ((C12045mA2) this.f46733c).f52169b.put(Integer.valueOf(i2), Integer.valueOf(((Integer) ((C12045mA2) this.f46733c).f52169b.get(Integer.valueOf(i2))).intValue() + 1));
                } else {
                    ((C12045mA2) this.f46733c).f52169b.put(Integer.valueOf(i2), 1);
                }
            }
            Tz2 tz24 = ((C12045mA2) this.f46733c).f52181n;
            synchronized (tz24) {
                d2 = tz24.f15116g;
            }
            int i3 = (int) d2;
            if (i3 >= 0) {
                if (((C12045mA2) this.f46733c).f52172e.containsKey(str)) {
                    C12045mA2 c12045mA25 = (C12045mA2) this.f46733c;
                    c12045mA25.f52170c = (HashMap) c12045mA25.f52172e.get(str);
                } else {
                    ((C12045mA2) this.f46733c).f52170c = new HashMap();
                    C12045mA2 c12045mA26 = (C12045mA2) this.f46733c;
                    c12045mA26.f52172e.put(str, c12045mA26.f52170c);
                }
                if (((C12045mA2) this.f46733c).f52170c.containsKey(Integer.valueOf(i3))) {
                    ((C12045mA2) this.f46733c).f52170c.put(Integer.valueOf(i3), Integer.valueOf(((Integer) ((C12045mA2) this.f46733c).f52170c.get(Integer.valueOf(i3))).intValue() + 1));
                } else {
                    ((C12045mA2) this.f46733c).f52170c.put(Integer.valueOf(i3), 1);
                }
            }
            C12045mA2 c12045mA27 = (C12045mA2) this.f46733c;
            if (c12045mA27.f52183p) {
                Iterator it = c12045mA27.f52181n.m7210e().iterator();
                while (it.hasNext()) {
                    int intValue = ((Double) it.next()).intValue();
                    if (intValue >= 0) {
                        if (((C12045mA2) this.f46733c).f52175h.containsKey(str)) {
                            C12045mA2 c12045mA28 = (C12045mA2) this.f46733c;
                            c12045mA28.f52173f = (HashMap) c12045mA28.f52175h.get(str);
                        } else {
                            ((C12045mA2) this.f46733c).f52173f = new HashMap();
                            C12045mA2 c12045mA29 = (C12045mA2) this.f46733c;
                            c12045mA29.f52175h.put(str, c12045mA29.f52173f);
                        }
                        if (((C12045mA2) this.f46733c).f52173f.containsKey(Integer.valueOf(intValue))) {
                            ((C12045mA2) this.f46733c).f52173f.put(Integer.valueOf(intValue), Integer.valueOf(((Integer) ((C12045mA2) this.f46733c).f52173f.get(Integer.valueOf(intValue))).intValue() + 1));
                        } else {
                            ((C12045mA2) this.f46733c).f52173f.put(Integer.valueOf(intValue), 1);
                        }
                    }
                }
                Iterator it2 = ((C12045mA2) this.f46733c).f52181n.m7211f().iterator();
                while (it2.hasNext()) {
                    int intValue2 = ((Double) it2.next()).intValue();
                    if (intValue2 >= 0) {
                        if (((C12045mA2) this.f46733c).f52176i.containsKey(str)) {
                            C12045mA2 c12045mA210 = (C12045mA2) this.f46733c;
                            c12045mA210.f52174g = (HashMap) c12045mA210.f52176i.get(str);
                        } else {
                            ((C12045mA2) this.f46733c).f52174g = new HashMap();
                            C12045mA2 c12045mA211 = (C12045mA2) this.f46733c;
                            c12045mA211.f52176i.put(str, c12045mA211.f52174g);
                        }
                        if (((C12045mA2) this.f46733c).f52174g.containsKey(Integer.valueOf(intValue2))) {
                            ((C12045mA2) this.f46733c).f52174g.put(Integer.valueOf(intValue2), Integer.valueOf(((Integer) ((C12045mA2) this.f46733c).f52174g.get(Integer.valueOf(intValue2))).intValue() + 1));
                        } else {
                            ((C12045mA2) this.f46733c).f52174g.put(Integer.valueOf(intValue2), 1);
                        }
                    }
                }
            } else {
                c12045mA27.f52181n.m7210e();
                ((C12045mA2) this.f46733c).f52181n.m7211f();
            }
            Tz2 tz25 = ((C12045mA2) this.f46733c).f52181n;
            synchronized (tz25) {
                arrayList = new ArrayList(tz25.f15120k);
                tz25.f15120k.clear();
            }
            Tz2 tz26 = ((C12045mA2) this.f46733c).f52181n;
            synchronized (tz26) {
                arrayList2 = new ArrayList(tz26.f15121l);
                tz26.f15121l.clear();
            }
            if (!((C12045mA2) this.f46733c).f52177j.containsKey(str) || ((C12045mA2) this.f46733c).f52177j.get(str) == null) {
                ((C12045mA2) this.f46733c).f52177j.put(str, new ArrayList());
            }
            ((List) ((C12045mA2) this.f46733c).f52177j.get(str)).addAll(arrayList);
            if (!((C12045mA2) this.f46733c).f52178k.containsKey(str) || ((C12045mA2) this.f46733c).f52178k.get(str) == null) {
                ((C12045mA2) this.f46733c).f52178k.put(str, new ArrayList());
            }
            ((List) ((C12045mA2) this.f46733c).f52178k.get(str)).addAll(arrayList2);
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0354 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03ae A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0410 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0426 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0483 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x048f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0495 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04a8 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0504 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0002, B:5:0x000e, B:6:0x001c, B:8:0x0025, B:10:0x0039, B:12:0x005f, B:14:0x007f, B:16:0x00a5, B:19:0x00c6, B:21:0x00cc, B:23:0x00d8, B:24:0x00ed, B:26:0x00f1, B:28:0x00f7, B:29:0x0101, B:31:0x0107, B:32:0x0111, B:34:0x0117, B:35:0x0121, B:37:0x0127, B:38:0x0131, B:40:0x0137, B:41:0x015e, B:43:0x0164, B:46:0x016d, B:51:0x0186, B:53:0x018a, B:59:0x01e5, B:61:0x01ec, B:65:0x0204, B:68:0x020c, B:70:0x0210, B:71:0x0216, B:73:0x021f, B:75:0x0223, B:77:0x0229, B:79:0x0231, B:80:0x0237, B:82:0x023e, B:86:0x0249, B:89:0x0251, B:91:0x0255, B:92:0x025b, B:94:0x0263, B:96:0x0267, B:98:0x026d, B:100:0x0275, B:101:0x027b, B:103:0x0282, B:107:0x029a, B:110:0x02a2, B:112:0x02a6, B:114:0x02b3, B:116:0x02bc, B:118:0x02c0, B:120:0x02c6, B:122:0x02ce, B:124:0x02d6, B:126:0x02da, B:128:0x02e0, B:129:0x02e6, B:131:0x02f6, B:133:0x02fc, B:136:0x0305, B:138:0x030b, B:141:0x0314, B:143:0x031a, B:147:0x033b, B:148:0x0326, B:149:0x032d, B:150:0x0334, B:153:0x0348, B:155:0x034c, B:157:0x0354, B:159:0x0362, B:161:0x0368, B:164:0x0371, B:166:0x0377, B:169:0x0380, B:171:0x0386, B:175:0x03a8, B:176:0x0393, B:177:0x039a, B:178:0x03a1, B:180:0x03ae, B:182:0x03bb, B:183:0x03c5, B:185:0x03d2, B:186:0x03dc, B:188:0x03e7, B:194:0x03fe, B:197:0x0405, B:199:0x0410, B:201:0x0416, B:203:0x041e, B:205:0x0426, B:207:0x042b, B:210:0x0431, B:212:0x0435, B:214:0x043b, B:217:0x044b, B:219:0x044f, B:221:0x0455, B:224:0x0465, B:226:0x0469, B:228:0x046f, B:230:0x0477, B:231:0x045d, B:232:0x0443, B:235:0x0483, B:236:0x048b, B:239:0x0491, B:241:0x0495, B:243:0x0499, B:244:0x04a0, B:246:0x04a8, B:248:0x04ac, B:250:0x04b4, B:252:0x04c2, B:254:0x04ca, B:256:0x04d9, B:257:0x04e5, B:258:0x04df, B:259:0x04eb, B:262:0x0506, B:265:0x0504, B:266:0x04f4, B:270:0x040c, B:273:0x0341, B:275:0x02b6, B:276:0x0288, B:278:0x028f, B:281:0x025f, B:283:0x021b, B:284:0x01f2, B:286:0x01f9, B:289:0x019d, B:291:0x01ad, B:292:0x01ba, B:294:0x01c8, B:295:0x01d0, B:297:0x01dd, B:301:0x0142, B:303:0x015c, B:305:0x008b, B:306:0x004b), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x048a  */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m30143b() {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC11357hy2.m30143b():void");
    }

    /* renamed from: c */
    private final void m30144c() {
        GB2 gb2 = (GB2) this.f46732b;
        Runnable runnable = (Runnable) this.f46733c;
        if (gb2.f4834k != null || gb2.f4829f) {
            if (!gb2.f4829f) {
                runnable.run();
                return;
            }
            if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                Log.i("ServiceConnMgrImpl", "Waiting to bind to the service.");
            }
            ArrayList arrayList = gb2.f4827d;
            synchronized (arrayList) {
                arrayList.add(runnable);
            }
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Initiate binding to the service.");
        }
        ArrayList arrayList2 = gb2.f4827d;
        synchronized (arrayList2) {
            arrayList2.add(runnable);
        }
        N21 n21 = new N21(gb2, 1);
        gb2.f4833j = n21;
        gb2.f4829f = true;
        if (gb2.f4825b.bindService(gb2.f4830g, n21, 65)) {
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Failed to bind to the service.");
        }
        gb2.f4829f = false;
        ArrayList arrayList3 = gb2.f4827d;
        synchronized (arrayList3) {
            arrayList3.clear();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        double d;
        double d2;
        IInterface iInterface;
        switch (this.f46731a) {
            case 0:
                try {
                    Looper.prepare();
                    C10381bz2 m10882t = C10381bz2.m10882t();
                    Context context = (Context) this.f46732b;
                    m10882t.getClass();
                    TelephonyManager m10886x = C10381bz2.m10886x(context);
                    m10886x.listen(new C13147sw2(this, m10886x, 1), 256);
                    Looper.loop();
                    return;
                } catch (Exception e) {
                    EDebug.m27038l("@ GetSignalStrengthString::tempThread() -> " + e.getMessage());
                    return;
                }
            case 1:
                Ur2.m7439h(((C13479uy2) this.f46733c).f58767g, (Location) this.f46732b);
                return;
            case 2:
                try {
                    if (((Rw2) this.f46733c).f13537c == -1) {
                        ((Rw2) this.f46733c).f13537c = System.currentTimeMillis();
                    }
                    for (PState pState : (PState[]) this.f46732b) {
                        if (!((Rw2) this.f46733c).f13539e.containsKey(Integer.valueOf(pState.subscriptionId)) || ((Rw2) this.f46733c).f13539e.get(Integer.valueOf(pState.subscriptionId)) == null) {
                            HashMap hashMap = ((Rw2) this.f46733c).f13539e;
                            Integer valueOf = Integer.valueOf(pState.subscriptionId);
                            My2 my2 = new My2();
                            my2.f9805z = Integer.MAX_VALUE;
                            my2.f9778A = -1;
                            my2.f9779B = -1;
                            hashMap.put(valueOf, my2);
                        }
                        Rw2.m6504c((Rw2) this.f46733c, (My2) ((Rw2) this.f46733c).f13539e.get(Integer.valueOf(pState.subscriptionId)), pState);
                    }
                    return;
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                    return;
                }
            case 3:
                WebView webView = ((C10708dz2) this.f46733c).f43738m;
                StringBuilder sb = new StringBuilder("javascript:");
                String str = (String) this.f46732b;
                sb.append(str);
                webView.loadUrl(sb.toString());
                EDebug.m27039l("ProbeWebView:: executeScript %s", str);
                return;
            case 4:
                Ur2.m7439h(((C11686jz2) this.f46733c).f50520c, (Location) this.f46732b);
                return;
            case 5:
                try {
                    if (((Qx2) this.f46733c).f12814e == -1) {
                        ((Qx2) this.f46733c).f12814e = System.currentTimeMillis();
                    }
                    for (PState pState2 : (PState[]) this.f46732b) {
                        if (!((Qx2) this.f46733c).f12815f.containsKey(Integer.valueOf(pState2.subscriptionId)) || ((Qx2) this.f46733c).f12815f.get(Integer.valueOf(pState2.subscriptionId)) == null) {
                            HashMap hashMap2 = ((Qx2) this.f46733c).f12815f;
                            Integer valueOf2 = Integer.valueOf(pState2.subscriptionId);
                            C13808wz2 c13808wz2 = new C13808wz2();
                            c13808wz2.f60060a = new JSONObject();
                            c13808wz2.f60061b = new ArrayList();
                            hashMap2.put(valueOf2, c13808wz2);
                        }
                        Qx2 qx2 = (Qx2) this.f46733c;
                        Qx2.m6121b(qx2, (C13808wz2) qx2.f12815f.get(Integer.valueOf(pState2.subscriptionId)), pState2);
                    }
                    return;
                } catch (Exception e3) {
                    EDebug.m27040l(e3);
                    return;
                }
            case 6:
                try {
                    ((Qx2) this.f46733c).f12812c = Tz2.m7207b();
                    if (((Qx2) this.f46733c).f12814e == -1) {
                        ((Qx2) this.f46733c).f12814e = System.currentTimeMillis();
                    }
                    for (PState pState3 : (PState[]) this.f46732b) {
                        if (!((Qx2) this.f46733c).f12815f.containsKey(Integer.valueOf(pState3.subscriptionId)) || ((Qx2) this.f46733c).f12815f.get(Integer.valueOf(pState3.subscriptionId)) == null) {
                            ((Qx2) this.f46733c).f12815f.put(Integer.valueOf(pState3.subscriptionId), new Kz2());
                        }
                        Kz2 kz2 = (Kz2) ((Qx2) this.f46733c).f12815f.get(Integer.valueOf(pState3.subscriptionId));
                        int i = pState3.tDataState;
                        if (i == 2) {
                            kz2.f8365i++;
                        }
                        if (i == 1) {
                            kz2.f8366j++;
                        }
                        if (i == 0) {
                            kz2.f8367k++;
                        }
                        if (i == 3) {
                            kz2.f8368l++;
                        }
                        if (i == -1) {
                            kz2.f8369m++;
                        }
                        if (i == 2) {
                            Tz2 tz2 = (Tz2) ((Qx2) this.f46733c).f12812c;
                            synchronized (tz2) {
                                d = tz2.f15115f;
                            }
                            if (d >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                if (d >= 5.0d) {
                                    kz2.f8357a++;
                                } else if (d >= 3.0d) {
                                    kz2.f8358b++;
                                } else if (d >= 1.0d) {
                                    kz2.f8359c++;
                                } else {
                                    kz2.f8360d++;
                                }
                            }
                            Tz2 tz22 = (Tz2) ((Qx2) this.f46733c).f12812c;
                            synchronized (tz22) {
                                d2 = tz22.f15116g;
                            }
                            if (d2 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                if (d2 >= 5.0d) {
                                    kz2.f8361e++;
                                } else if (d2 >= 3.0d) {
                                    kz2.f8362f++;
                                } else if (d2 >= 1.0d) {
                                    kz2.f8363g++;
                                } else {
                                    kz2.f8364h++;
                                }
                            }
                        }
                    }
                    return;
                } catch (Exception e4) {
                    EDebug.m27040l(e4);
                    return;
                }
            case 7:
                try {
                    if (((Vz2) this.f46733c).f16605b == -1) {
                        ((Vz2) this.f46733c).f16605b = System.currentTimeMillis();
                    }
                    for (PState pState4 : (PState[]) this.f46732b) {
                        if (!((Vz2) this.f46733c).f16604a.containsKey(Integer.valueOf(pState4.subscriptionId)) || ((Vz2) this.f46733c).f16604a.get(Integer.valueOf(pState4.subscriptionId)) == null) {
                            ((Vz2) this.f46733c).f16604a.put(Integer.valueOf(pState4.subscriptionId), new Sz2());
                        }
                        Sz2 sz2 = (Sz2) ((Vz2) this.f46733c).f16604a.get(Integer.valueOf(pState4.subscriptionId));
                        int i2 = pState4.tCallState;
                        if (i2 == Integer.MAX_VALUE) {
                            i2 = pState4.lCallState;
                        }
                        int i3 = pState4.tDataState;
                        if (i3 == Integer.MAX_VALUE) {
                            i3 = pState4.lDataConnection;
                        }
                        C10381bz2.m10882t().getClass();
                        if (C10381bz2.m10887y().intValue() != pState4.subscriptionId && i2 == 2) {
                            i2 = 0;
                        }
                        if (i2 != Integer.MAX_VALUE && i3 != Integer.MAX_VALUE) {
                            boolean z = i2 != 0;
                            boolean z2 = i3 == 2;
                            if (!z && !z2) {
                                sz2.f14295a++;
                            }
                            if (z && !z2) {
                                sz2.f14296b++;
                            }
                            if (!z && z2) {
                                sz2.f14297c++;
                            }
                            if (z && z2) {
                                sz2.f14298d++;
                            }
                        }
                    }
                    return;
                } catch (Exception e5) {
                    EDebug.m27040l(e5);
                    return;
                }
            case 8:
                try {
                    if (((Rw2) this.f46733c).f13537c == -1) {
                        ((Rw2) this.f46733c).f13537c = System.currentTimeMillis();
                    }
                    for (PState pState5 : (PState[]) this.f46732b) {
                        if (!((Rw2) this.f46733c).f13539e.containsKey(Integer.valueOf(pState5.subscriptionId)) || ((Rw2) this.f46733c).f13539e.get(Integer.valueOf(pState5.subscriptionId)) == null) {
                            HashMap hashMap3 = ((Rw2) this.f46733c).f13539e;
                            Integer valueOf3 = Integer.valueOf(pState5.subscriptionId);
                            Zz2 zz2 = new Zz2();
                            zz2.f19744a = new SparseIntArray();
                            hashMap3.put(valueOf3, zz2);
                        }
                        Zz2 zz22 = (Zz2) ((Rw2) this.f46733c).f13539e.get(Integer.valueOf(pState5.subscriptionId));
                        List<CellInfo> list = pState5.tCellInfoList;
                        if (list != null && !list.isEmpty()) {
                            Rw2.m6505d(list, zz22.f19744a);
                        }
                        EDebug.m27038l("@ PoorDominanceModule:: cellInfoList.isEmpty()");
                    }
                    return;
                } catch (Exception e6) {
                    EDebug.m27040l(e6);
                    return;
                }
            case 9:
                m30142a();
                return;
            case 10:
                m30143b();
                return;
            case 11:
                C12555pI1 c12555pI1 = (C12555pI1) this.f46732b;
                View view = (View) this.f46733c;
                Log.i("HsdpLoadingPanel", "hideLoading");
                try {
                    if (view.getParent() != null) {
                        ((WindowManager) c12555pI1.f54707c).removeView(view);
                    }
                } catch (RuntimeException e7) {
                    AbstractC6925S.m30752i("HsdpLoadingPanel", "Error removing view from WindowManager", e7);
                }
                c12555pI1.f54708d = null;
                return;
            case 12:
                m30144c();
                return;
            case 13:
                N21 n21 = (N21) this.f46732b;
                GB2 gb2 = (GB2) n21.f9841b;
                gb2.f4834k = (IInterface) gb2.f4831h.zza((IBinder) this.f46733c);
                Log.i("ServiceConnMgrImpl", "notifyOnConnected");
                Iterator it = gb2.f4828e.iterator();
                while (it.hasNext()) {
                    ((C13029sB2) it.next()).getClass();
                    Log.i("HsdpClientImpl", "HSDP bound service connected");
                }
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "linkToDeath");
                }
                try {
                    iInterface = gb2.f4834k;
                } catch (RemoteException e8) {
                    AbstractC6925S.m30752i("ServiceConnMgrImpl", "linkToDeath failed", e8);
                }
                if (iInterface == null) {
                    throw null;
                }
                iInterface.asBinder().linkToDeath(gb2.f4832i, 0);
                GB2 gb22 = (GB2) n21.f9841b;
                gb22.f4829f = false;
                synchronized (gb22.f4827d) {
                    try {
                        Iterator it2 = gb22.f4827d.iterator();
                        while (it2.hasNext()) {
                            ((Runnable) it2.next()).run();
                        }
                        gb22.f4827d.clear();
                    } finally {
                    }
                }
                return;
            default:
                C13029sB2 c13029sB2 = (C13029sB2) this.f46732b;
                Bundle bundle = (Bundle) this.f46733c;
                c13029sB2.getClass();
                try {
                    InterfaceC10094aC2 interfaceC10094aC2 = (InterfaceC10094aC2) c13029sB2.f56793b.f4834k;
                    if (interfaceC10094aC2 == null) {
                        return;
                    }
                    BinderC12048mB2 binderC12048mB2 = c13029sB2.f56795d;
                    UB2 ub2 = (UB2) interfaceC10094aC2;
                    Parcel zza = ub2.zza();
                    zzc.zzc(zza, bundle);
                    zzc.zzd(zza, binderC12048mB2);
                    ub2.zzb(4, zza);
                    return;
                } catch (DeadObjectException e9) {
                    AbstractC6925S.m30752i("HsdpClientImpl", "hsdpService is dead", e9);
                    return;
                } catch (RemoteException e10) {
                    AbstractC6925S.m30752i("HsdpClientImpl", "Failed to call hsdpService.endSession", e10);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC11357hy2(Object obj, boolean z, Object obj2, int i) {
        this.f46731a = i;
        this.f46733c = obj;
        this.f46732b = obj2;
    }
}

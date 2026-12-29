package com.safedk.android.analytics.brandsafety;

import android.os.SystemClock;
import android.text.TextUtils;
import com.safedk.android.utils.C5662d;
import com.safedk.android.utils.InterfaceC5664f;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5626m implements InterfaceC5664f {

    /* renamed from: A */
    public static final String f40431A = "fgr";

    /* renamed from: B */
    public static final String f40432B = "vst";

    /* renamed from: C */
    public static final String f40433C = "adr";

    /* renamed from: D */
    public static final String f40434D = "fsc";

    /* renamed from: E */
    public static final String f40435E = "fsr";

    /* renamed from: F */
    public static final String f40436F = "web";

    /* renamed from: G */
    public static final String f40437G = "vhc";

    /* renamed from: H */
    public static final String f40438H = "mrl";

    /* renamed from: I */
    public static final String f40439I = "url";

    /* renamed from: J */
    public static final String f40440J = "cuo";

    /* renamed from: K */
    public static final String f40441K = "typ";

    /* renamed from: L */
    public static final String f40442L = "vad";

    /* renamed from: M */
    public static final String f40443M = "mth";

    /* renamed from: N */
    public static final String f40444N = "ntw";

    /* renamed from: O */
    public static final String f40445O = "api";

    /* renamed from: P */
    public static final String f40446P = "org";

    /* renamed from: Q */
    public static final String f40447Q = "dec";

    /* renamed from: R */
    public static final String f40448R = "cnt";

    /* renamed from: S */
    public static final String f40449S = "ads";

    /* renamed from: T */
    public static final String f40450T = "cls";

    /* renamed from: U */
    public static final String f40451U = "tchrcnt";

    /* renamed from: V */
    public static final String f40452V = "tchintrvl";

    /* renamed from: W */
    public static final String f40453W = "lvl";

    /* renamed from: X */
    public static final String f40454X = "can";

    /* renamed from: Y */
    public static final String f40455Y = "fin";

    /* renamed from: Z */
    public static final String f40456Z = "med";

    /* renamed from: a */
    public static final String f40457a = "pre";

    /* renamed from: aa */
    public static final String f40458aa = "low";

    /* renamed from: ab */
    public static final String f40459ab = "crt";

    /* renamed from: ac */
    public static final String f40460ac = "||";

    /* renamed from: ad */
    public static final String f40461ad = "|";

    /* renamed from: ae */
    public static final String f40462ae = "=";

    /* renamed from: af */
    public static final String f40463af = "[...]";

    /* renamed from: ag */
    private static final String f40464ag = "ImpressionLog";

    /* renamed from: ah */
    private static final int f40465ah = 60;

    /* renamed from: b */
    public static final String f40466b = "pr2";

    /* renamed from: c */
    public static final String f40467c = "prd";

    /* renamed from: d */
    public static final String f40468d = "mwl";

    /* renamed from: e */
    public static final String f40469e = "mdl";

    /* renamed from: f */
    public static final String f40470f = "mwd";

    /* renamed from: g */
    public static final String f40471g = "mdd";

    /* renamed from: h */
    public static final String f40472h = "mck";

    /* renamed from: i */
    public static final String f40473i = "mdh";

    /* renamed from: j */
    public static final String f40474j = "mfd";

    /* renamed from: k */
    public static final String f40475k = "mrv";

    /* renamed from: l */
    public static final String f40476l = "add";

    /* renamed from: m */
    public static final String f40477m = "cim";

    /* renamed from: n */
    public static final String f40478n = "clk";

    /* renamed from: o */
    public static final String f40479o = "vib";

    /* renamed from: p */
    public static final String f40480p = "vie";

    /* renamed from: q */
    public static final String f40481q = "ppl";

    /* renamed from: r */
    public static final String f40482r = "lad";

    /* renamed from: s */
    public static final String f40483s = "lar";

    /* renamed from: t */
    public static final String f40484t = "img";

    /* renamed from: u */
    public static final String f40485u = "jsm";

    /* renamed from: v */
    public static final String f40486v = "wnr";

    /* renamed from: w */
    public static final String f40487w = "int";

    /* renamed from: x */
    public static final String f40488x = "rid";

    /* renamed from: y */
    public static final String f40489y = "exp";

    /* renamed from: z */
    public static final String f40490z = "bgr";

    /* renamed from: ai */
    private long f40491ai = Long.MAX_VALUE;

    /* renamed from: aj */
    private long f40492aj = Long.MAX_VALUE;

    /* renamed from: ak */
    private final Map<Long, List<String>> f40493ak = new TreeMap();

    /* renamed from: com.safedk.android.analytics.brandsafety.m$a */
    public static class a {

        /* renamed from: a */
        public String f40494a;

        /* renamed from: b */
        public String f40495b;

        public a(String str, String str2) {
            this.f40494a = str;
            this.f40495b = str2;
        }
    }

    public C5626m() {
    }

    public C5626m(C5626m c5626m) {
        m26531a(c5626m);
    }

    /* renamed from: a */
    public synchronized void m26531a(C5626m c5626m) {
        if (c5626m != null) {
            this.f40491ai = Math.min(this.f40491ai, c5626m.f40491ai);
            this.f40492aj = Math.min(this.f40492aj, c5626m.f40492aj);
            synchronized (c5626m) {
                for (Map.Entry<Long, List<String>> entry : c5626m.f40493ak.entrySet()) {
                    List<String> list = this.f40493ak.get(entry.getKey());
                    if (list == null) {
                        list = new ArrayList<>();
                        this.f40493ak.put(entry.getKey(), list);
                    }
                    list.addAll(entry.getValue());
                }
            }
        }
    }

    /* renamed from: c */
    private StringBuilder m26529c(String str, a[] aVarArr) {
        StringBuilder sb = new StringBuilder(str);
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                String str2 = aVar.f40495b;
                if (aVar.f40494a.equals("url")) {
                    str2 = m26527a(aVar.f40495b, 60);
                }
                sb.append(f40461ad);
                sb.append(aVar.f40494a);
                sb.append("=");
                sb.append(str2);
            }
        }
        return sb;
    }

    /* renamed from: a */
    public synchronized void m26532a(Long l, Long l2, String str, a... aVarArr) {
        this.f40491ai = Math.min(this.f40491ai, l.longValue());
        this.f40492aj = Math.min(this.f40492aj, l2.longValue());
        try {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder m26529c = m26529c(str, aVarArr);
                List<String> list = this.f40493ak.get(l2);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f40493ak.put(l2, list);
                } else if (list.contains(m26529c.toString())) {
                    return;
                }
                list.add(m26529c.toString());
                Logger.m26788d(f40464ag, "add event: ", m26529c, " at: ", l, ", count: ", Integer.valueOf(list.size()));
            }
        } catch (NullPointerException e) {
            Logger.m26788d(f40464ag, "add event failed: type=", str, ", logEvents=", this.f40493ak, ", timeElapsed=", l2);
        }
    }

    /* renamed from: a */
    public void m26533a(String str, a... aVarArr) {
        m26532a(Long.valueOf(System.currentTimeMillis()), Long.valueOf(SystemClock.elapsedRealtime()), str, aVarArr);
    }

    /* renamed from: b */
    public synchronized void m26535b(Long l, Long l2, String str, a... aVarArr) {
        this.f40491ai = Math.min(this.f40491ai, l.longValue());
        this.f40492aj = Math.min(this.f40492aj, l2.longValue());
        if (!TextUtils.isEmpty(str)) {
            StringBuilder m26529c = m26529c(str, aVarArr);
            int i = 0;
            for (List<String> list : this.f40493ak.values()) {
                Iterator<String> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String next = it.next();
                        if (next.contains(m26529c.toString())) {
                            i = m26528b(next);
                            list.remove(next);
                            break;
                        }
                    }
                }
            }
            m26529c.append(f40461ad);
            m26529c.append(f40448R);
            m26529c.append("=");
            m26529c.append(i + 1);
            List<String> list2 = this.f40493ak.get(l2);
            if (list2 == null) {
                list2 = new ArrayList<>();
                this.f40493ak.put(l2, list2);
            }
            list2.add(m26529c.toString());
            Logger.m26788d(f40464ag, "add cumulative event: ", m26529c, " at: ", l, ", count: ", Integer.valueOf(list2.size()));
        }
    }

    /* renamed from: b */
    public void m26536b(String str, a... aVarArr) {
        m26535b(Long.valueOf(System.currentTimeMillis()), Long.valueOf(SystemClock.elapsedRealtime()), str, aVarArr);
    }

    /* renamed from: b */
    private int m26528b(String str) {
        try {
            String[] split = str.split("cnt=");
            if (split.length > 1) {
                return Integer.parseInt(split[1]);
            }
        } catch (Exception e) {
            Logger.m26788d(f40464ag, "get cumulative event counter, failed to parse event count from: ", str);
        }
        return 0;
    }

    /* renamed from: a */
    private String m26527a(String str, int i) {
        if (str != null && str.length() > i) {
            return str.substring(0, ((i * 2) / 3) - 3) + f40463af + str.substring((str.length() - (i / 3)) + 2);
        }
        return str;
    }

    /* renamed from: a */
    public synchronized boolean m26534a(String str) {
        Iterator<List<String>> it = this.f40493ak.values().iterator();
        while (it.hasNext()) {
            Iterator<String> it2 = it.next().iterator();
            while (it2.hasNext()) {
                if (it2.next().contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public int m26530a() {
        return this.f40493ak.size();
    }

    public synchronized String toString() {
        StringBuilder sb;
        boolean z = true;
        sb = new StringBuilder();
        for (Map.Entry<Long, List<String>> entry : this.f40493ak.entrySet()) {
            for (String str : entry.getValue()) {
                if (z) {
                    sb.append(this.f40491ai);
                    z = false;
                } else {
                    sb.append(f40460ac);
                    sb.append(entry.getKey().longValue() - this.f40492aj);
                }
                sb.append(f40461ad);
                sb.append(str);
            }
        }
        return sb.toString();
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("referenceTimeMillis", this.f40491ai);
        jSONObject.put("referenceTimeElapsed", this.f40492aj);
        if (!this.f40493ak.isEmpty()) {
            jSONObject.put("logEvents", C5662d.m26838a(this.f40493ak));
        }
        return jSONObject;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            this.f40491ai = jSONObject.optLong("referenceTimeMillis", 0L);
            this.f40492aj = jSONObject.optLong("referenceTimeElapsed", 0L);
            JSONObject optJSONObject = jSONObject.optJSONObject("logEvents");
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.f40493ak.put(Long.valueOf(Long.parseLong(next)), C5662d.m26839b(optJSONObject.getJSONArray(next)));
                }
            }
        }
    }
}

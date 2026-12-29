package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭔ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4740 {

    /* renamed from: ヮ */
    public static final String f34056;

    /* renamed from: ヶ */
    public static final String f34057;

    /* renamed from: 丫 */
    public static final String f34058;

    /* renamed from: 乁 */
    public static final String f34059;

    /* renamed from: 爫 */
    public static final String f34060;

    /* renamed from: ﬤ */
    public static final String f34061;

    /* renamed from: טּ */
    public static final String f34062;

    /* renamed from: סּ */
    public static final String f34063;

    /* renamed from: ףּ */
    public static final String f34064;

    /* renamed from: ﮐ */
    public final C4693 f34070;

    /* renamed from: ﱟ */
    public JSONObject f34071;

    /* renamed from: ﱡ */
    public final C4656 f34072;

    /* renamed from: ﺙ */
    public C4382 f34073;

    /* renamed from: ﻏ */
    public C4149 f34074 = null;

    /* renamed from: ﻐ */
    public C4293 f34075;

    /* renamed from: ﻛ */
    public final AbstractC4076 f34076;

    /* renamed from: ｋ */
    public final C4156 f34077;

    /* renamed from: ﾇ */
    public final C4431 f34078;

    /* renamed from: ﾒ */
    public final C4361 f34079;

    /* renamed from: ﮌ */
    public static final String f34069 = StringFog.decrypt("U4h0eoAIzCRNhGphkQPoMg==\n", "Ae0ZFfRtjUA=\n");

    /* renamed from: ﮉ */
    public static final String f34068 = StringFog.decrypt("epF3msb6gf4=\n", "G/ID87CT9Yc=\n");

    /* renamed from: ﭸ */
    public static final String f34067 = StringFog.decrypt("3rXDuQ==\n", "qNymzkwvFKs=\n");

    /* renamed from: ﭴ */
    public static final String f34066 = StringFog.decrypt("EvX+g2eZ\n", "ZZyQ5wju70M=\n");

    /* renamed from: ﭖ */
    public static final String f34065 = StringFog.decrypt("CWTxfrTqfRUkbuNyofpqAA0=\n", "aAeFF8KDCWw=\n");

    static {
        StringFog.decrypt("xONxcutNihja729p+kauDrg=\n", "loYcHZ8oy3w=\n");
        f34064 = StringFog.decrypt("php0hy3KXrOaFH+JINho7w==\n", "9XUb6kGrHME=\n");
        StringFog.decrypt("ZJIVBVu2/mZklS0FXqvvcUCDTw==\n", "JfFhbC3fih8=\n");
        StringFog.decrypt("gn5ugiStOY+nY26bALtb\n", "1BcL9WXJdeY=\n");
        StringFog.decrypt("r3QOepj25aO0dBNqku/BtdY=\n", "+B1gHveBpMc=\n");
        StringFog.decrypt("FTqXhMv/HJAYMIWI3u8LhTF3\n", "VFnj7b2WaOk=\n");
        StringFog.decrypt("gIxpN3QN00qThw==\n", "6eIAQx1svyM=\n");
        StringFog.decrypt("1A6IY38wc5/MD6g=\n", "tWrMCgxAH/4=\n");
        StringFog.decrypt("2tZgOVuGoZzC10AVUIK/nA==\n", "u7IkUCj2zf0=\n");
        StringFog.decrypt("XuFvn3ALRZlb\n", "P4Us8xloLvw=\n");
        StringFog.decrypt("UZpOcBXYI+xUuH9zEfE7\n", "MP4NHHy7SIk=\n");
        StringFog.decrypt("rZVXTV6nthw=\n", "zPEUITHU03g=\n");
        StringFog.decrypt("NhBpkKYkzyojEWmD\n", "QHkM5+dQu0s=\n");
        StringFog.decrypt("WywKc4HMYElJCgRZjNB7YVosBkQ=\n", "LEloMOm+DyQ=\n");
        StringFog.decrypt("NVFZYxmatqAzSl4=\n", "ViQqF3b389Y=\n");
        StringFog.decrypt("h5rgH+4ejnucoM4t/y6Acpqb1AH6\n", "6PShb55N6xU=\n");
        StringFog.decrypt("fMRr2WwEvktm2ETMeAK0eXzYT85uOa5Rdw==\n", "E6oqqRxW2z8=\n");
        StringFog.decrypt("3yKYenaQR9vENZprZ5hF19Q=\n", "sEzZGQL5MbI=\n");
        StringFog.decrypt("k62sES/RcdmIur4GOspz1Zg=\n", "/MPtclu4B7A=\n");
        StringFog.decrypt("rMU1lw7Y7Wy30iaRCcT2YKc=\n", "w6t09HqxmwU=\n");
        StringFog.decrypt("fMzAoPsdmUxn29Gi+geKQQ==\n", "E6KBw4907yU=\n");
        StringFog.decrypt("Bdtrqo5y2RYezHm9lWvfGg4=\n", "arUqyfobr38=\n");
        StringFog.decrypt("6T+AaxCBPHbyKJJpEo0DcfUloGYHjRlr5yWk\n", "hlHBCGToSh8=\n");
        StringFog.decrypt("u+fFvVNxhUSg8MC7VGyBQq3s4A==\n", "1ImE3icY8y0=\n");
        f34063 = StringFog.decrypt("/HwOsEJdxG4=\n", "lRJk1SEpjh0=\n");
        f34062 = StringFog.decrypt("H6YQxjKde/YWoQ==\n", "ddVEqXvzEZM=\n");
        f34061 = StringFog.decrypt("zxnl5vlbqhE=\n", "pWq1lJw9w2k=\n");
        f34060 = StringFog.decrypt("Lc7jYc9TcZsSzg==\n", "WL2GJLcnA/o=\n");
        f34059 = StringFog.decrypt("GnyCmCScTwk=\n", "ewzy3kv/Ono=\n");
        StringFog.decrypt("49webx9dI+vuxR1dFVAz6ow=\n", "oqxuKXA+Vpg=\n");
        StringFog.decrypt("2CeQK6yxw+rYOqI=\n", "t0nWRM/EsKY=\n");
        StringFog.decrypt("w+bNR4GfSQbJ+/9HkI9e\n", "rIiLKOLqOlQ=\n");
        f34058 = StringFog.decrypt("zbvPLTZW6IjYpsAvL1o=\n", "rN+OTkI/nuE=\n");
        f34057 = StringFog.decrypt("kDJyk9I+7FiQJVe01iTK\n", "8VYk+rdJrzQ=\n");
        f34056 = StringFog.decrypt("32R5QOUQCuLaQ31aww==\n", "qQ0cN6Z8a5E=\n");
    }

    public C4740(C4656 c4656, C4156 c4156, AbstractC4076 abstractC4076, C4361 c4361, C4431 c4431) {
        this.f34079 = c4361;
        C4431 c44312 = new C4431(new HashMap(), c4431, null, null, true);
        c44312.f32832 = this;
        this.f34078 = c44312;
        Iterator it = c4361.m20750().iterator();
        while (it.hasNext()) {
            c44312.f32837.put((String) it.next(), null);
        }
        c4431.m20776(c4361.f32626.f32498, this);
        this.f34077 = c4156;
        this.f34076 = abstractC4076;
        this.f34075 = new C4293(this);
        this.f34072 = c4656;
        this.f34070 = new C4693();
    }

    /* renamed from: ｋ */
    public final void m21006() {
        JSONObject jSONObject;
        ArrayList arrayList;
        Iterator it = this.f34079.m20752().iterator();
        while (it.hasNext()) {
            C4307 c4307 = (C4307) it.next();
            C4623 c4623 = (C4623) AbstractC4622.m20895();
            if (c4623.f33567 == null) {
                synchronized (c4623) {
                    jSONObject = c4623.f32993;
                }
                JSONArray optJSONArray = jSONObject.optJSONArray(c4623.f33604);
                if (optJSONArray != null) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        ISAdQualityAdType fromInt = ISAdQualityAdType.fromInt(optJSONArray.optInt(i));
                        if (fromInt != null) {
                            arrayList.add(fromInt);
                        }
                    }
                } else {
                    arrayList = null;
                }
                c4623.f33567 = arrayList;
            }
            ArrayList arrayList2 = c4623.f33567;
            ISAdQualityAdType iSAdQualityAdType = c4307.f32470;
            boolean z = true;
            if (arrayList2 != null && iSAdQualityAdType != ISAdQualityAdType.UNKNOWN) {
                z = true ^ arrayList2.contains(iSAdQualityAdType);
            }
            if (z) {
                m21012(c4307);
            }
        }
        String decrypt = StringFog.decrypt("W6W6dH0R5S5FqaRvbBrBOCepuXJ9HcUmYLqy\n", "CcDXGwl0pEo=\n");
        ArrayList arrayList3 = new ArrayList();
        AbstractC3865n.m20533(new C4234(this, decrypt, arrayList3));
        AbstractC3865n.m20532(new C4218(this, decrypt, arrayList3));
        try {
            AbstractC3865n.m20534(new C4169(new C4179(this, decrypt, arrayList3)));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾇ */
    public final String m21007() {
        StringBuilder sb = new StringBuilder();
        MA2.m4668q(this.f34072.f33685.f32709, "2g==\n", sb, "9WokTh+p7VQ=\n");
        sb.append(this.f34079.f32626.f32498);
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: ﾒ */
    public final void m21012(C4307 c4307) {
        char c;
        String str = c4307.f32471;
        switch (str.hashCode()) {
            case -1825565413:
                if (str.equals(f34065)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1655966961:
                if (str.equals(f34068)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -787751952:
                if (str.equals(f34066)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3619493:
                if (str.equals(f34067)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1144592183:
                if (str.equals(f34059)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        C4161 c4161 = null;
        if (c == 0) {
            JSONObject m21011 = m21011(c4307.f32469);
            if (m21011 != null) {
                String str2 = c4307.f32466;
                if (!TextUtils.isEmpty(str2)) {
                    C4671 m20749 = str2 != null ? this.f34079.m20749(str2) : null;
                    if (m20749 != null) {
                        c4161 = new C4161(this, m20749, str2);
                    } else {
                        AbstractC4455.m20810(m21007(), AbstractC4697.m20998("YiycZiJO3PUsJg==\n", "QkLzEgIos4A=\n", AbstractC4229.m20707("KBl1jgsGzVIAGmiIDRaEWQtcZ4kWQg==\n", "ZXwB5mRi7TY=\n", new StringBuilder(), str2)), null, null);
                    }
                }
                C4161 c41612 = c4161;
                C4067 c4067 = new C4067(this, false);
                C4067 c40672 = new C4067(this, true);
                C4693 c4693 = this.f34070;
                C3946 c3946 = new C3946(this, c40672, c4067);
                C4457 c4457 = new C4457(this);
                c4693.getClass();
                AbstractC3865n.m20532(new C4726(c4693, m21011, c41612, c3946, c4457));
            }
            m21013(f34068, c4307);
            return;
        }
        if (c == 1) {
            JSONObject m210112 = m21011(c4307.f32469);
            if (m210112 != null) {
                String str3 = c4307.f32467;
                C4013 c4013 = new C4013(this, true);
                C4013 c40132 = new C4013(this, false);
                if (TextUtils.isEmpty(str3)) {
                    C4693 c46932 = this.f34070;
                    C4883 c4883 = new C4883(this, c4013, c40132);
                    c46932.getClass();
                    AbstractC3865n.m20532(new C4700(c46932, m210112, null, c4883));
                } else {
                    C4671 m207492 = str3 != null ? this.f34079.m20749(str3) : null;
                    if (m207492 != null) {
                        C4160 c4160 = new C4160(this, m207492);
                        C4693 c46933 = this.f34070;
                        C4883 c48832 = new C4883(this, c4013, c40132);
                        c46933.getClass();
                        AbstractC3865n.m20532(new C4700(c46933, m210112, c4160, c48832));
                    } else {
                        AbstractC4455.m20810(m21007(), AbstractC4697.m20998("8jb5jpKeQCO8PA==\n", "0liW+rL4L1Y=\n", AbstractC4229.m20707("/zP+0MPPMUnXMOPWxd94Qtx27Nfeiw==\n", "slaKuKyrES0=\n", new StringBuilder(), str3)), null, null);
                    }
                }
            }
            m21013(f34067, c4307);
            return;
        }
        if (c == 2) {
            JSONObject m210113 = m21011(c4307.f32469);
            if (m210113 != null) {
                C3982 c3982 = new C3982(this, false);
                C3982 c39822 = new C3982(this, true);
                C4693 c46934 = this.f34070;
                C3916 c3916 = new C3916(this, c39822, c3982);
                c46934.getClass();
                AbstractC3865n.m20532(new C4713(c46934, m210113, c3916));
            }
            m21013(f34066, c4307);
            return;
        }
        if (c != 3) {
            if (c != 4) {
                return;
            }
            this.f34073 = new C4382(new C4349(this, m21009(c4307.f32468)));
        } else if (this.f34074 == null) {
            this.f34074 = new C4149(this, m21009(c4307.f32468));
            AbstractC4768 m21015 = AbstractC4768.m21015();
            C4149 c4149 = this.f34074;
            synchronized (m21015) {
                m21015.f34179.add(c4149);
            }
        }
    }

    /* renamed from: ﾒ */
    public final void m21013(String str, C4307 c4307) {
        char c;
        JSONObject m21011 = m21011(c4307.f32469);
        if (m21011 == null || !m21011.has(StringFog.decrypt("roKF7ITDI7S/joTmg+kSuaqI\n", "2u3wj+yHRsA=\n"))) {
            return;
        }
        String str2 = null;
        EnumC3886u m20572 = EnumC3886u.m20572(m21011.optString(StringFog.decrypt("WsQ4aG6gxOVLyDliaYr16F7O\n", "LqtNCwbkoZE=\n"), null));
        int hashCode = str.hashCode();
        if (hashCode == -1655966961) {
            if (str.equals(f34068)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != -787751952) {
            if (hashCode == 3619493 && str.equals(f34067)) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals(f34066)) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            str2 = m21011.optString(f34058, null);
        } else if (c == 1) {
            str2 = m21011.optString(f34057, null);
        } else if (c == 2) {
            str2 = m21011.optString(f34056, null);
        }
        if (m20572 != null) {
            C3889v m20573 = C3889v.m20573();
            synchronized (m20573) {
                m20573.f30921.post(new C3883t(m20573, str2, m20572));
            }
        }
    }

    /* renamed from: ﾒ */
    public static boolean m21005(C4740 c4740, Activity activity, ArrayList arrayList) {
        c4740.getClass();
        return arrayList.isEmpty() || arrayList.contains(activity.getClass().getName());
    }

    /* renamed from: ﾒ */
    public static JSONObject m21003(C4740 c4740, Activity activity) {
        c4740.getClass();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(AbstractC4760.f34164, c4740.f34072.f33685.f32710);
            jsonObjectInit.put(AbstractC4760.f34118, c4740.f34072.f33685.f32708);
            jsonObjectInit.put(AbstractC4760.f34117, c4740.f34072.f33682.mo20467());
            jsonObjectInit.put(StringFog.decrypt("U1zdj88FRw==\n", "Mj+pwa5oIvk=\n"), activity.getClass().getName());
            return jsonObjectInit;
        } catch (JSONException unused) {
            AbstractC4050.m20618(f34069, StringFog.decrypt("NmSnigb6+7AWd6GMGr24oxBi9Y8HtfbiHHS/gBeu\n", "cxbV5XTamMI=\n"));
            return jsonObjectInit;
        }
    }

    /* renamed from: ﾒ */
    public static void m21004(C4740 c4740, String str, boolean z, boolean z2, List list) {
        boolean z3;
        c4740.getClass();
        try {
            C4762 m20751 = c4740.f34079.m20751(str);
            if (m20751 != null) {
                String str2 = m20751.f34166;
                C4671 m20749 = c4740.f34079.m20749(str2);
                if (m20749 != null) {
                    if (z == m20751.f34168 && z2 == m20751.f34167) {
                        C4869 m21078 = C4869.m21078();
                        synchronized (m21078) {
                            z3 = m21078.f34410;
                        }
                        if (z3) {
                            String m21007 = c4740.m21007();
                            int i = AbstractC4455.f32868;
                            String str3 = StringFog.decrypt("a/AiTg==\n", "OKJubkAABDM=\n") + m21007;
                            AbstractC4050.m20628(str3, str3, str, false);
                        }
                        C4431 c4431 = c4740.f34078;
                        m20749.m20968(c4431, c4431.f32835, c4740, list);
                        return;
                    }
                    return;
                }
                new C3901z(c4740, null, str2, StringFog.decrypt("iPpUPg4TW5Kj7Eo4ElQTlrvtSCVc\n", "zYgmUXwzM/M=\n") + str).m20744(c4740.m21007());
            }
        } catch (Throwable th) {
            AbstractC4455.m20810(c4740.m21007(), MA2.m4662k("ajkCa+k/4nZBLxxt9XiqclkuHnC7\n", "L0twBJsfihc=\n", str), th, null);
        }
    }

    /* renamed from: ﾒ */
    public final String m21008(String str) {
        Class cls;
        AbstractC4076 abstractC4076 = this.f34076;
        String substring = str.substring(0, str.length() - StringFog.decrypt("ez0Jqnxd\n", "VV5lyw8uiuM=\n").length());
        abstractC4076.getClass();
        try {
            if (Prode.class.getName().equals("com.ironsource.adqualitysdk.sdk.i.Prode")) {
                cls = abstractC4076.m20648(substring, false);
            } else {
                cls = abstractC4076.mo20461(substring);
            }
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            return cls.getName();
        }
        return null;
    }

    /* renamed from: ﾒ */
    public final JSONObject m21010() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(AbstractC4760.f34164, this.f34072.f33685.f32710);
            jsonObjectInit.put(AbstractC4760.f34117, this.f34072.f33682.mo20467());
            jsonObjectInit.put(AbstractC4760.f34118, this.f34072.f33685.f32708);
            return jsonObjectInit;
        } catch (JSONException e) {
            AbstractC4050.m20618(f34069, StringFog.decrypt("NKO9ySNJzDUUsLvPPw6PIge0odJxA9woH+vv\n", "cdHPplFpr0c=\n") + e.getLocalizedMessage());
            return jsonObjectInit;
        }
    }

    /* renamed from: ﾒ */
    public final JSONObject m21011(JSONObject jSONObject) {
        C3811S0 c3811s0;
        String str = f34061;
        String optString = jSONObject.optString(str);
        jSONObject.remove(str);
        String str2 = f34063;
        if (jSONObject.optBoolean(str2)) {
            C4656 c4656 = this.f34072;
            synchronized (c4656) {
                c3811s0 = c4656.f33679;
            }
            if (c3811s0 != null) {
                if (!TextUtils.isEmpty(c3811s0.f30652)) {
                    jSONObject.remove(str2);
                    try {
                        jSONObject.put(f34062, optString + c3811s0.f30652);
                    } catch (JSONException unused) {
                    }
                }
                if (c3811s0.f30651) {
                    try {
                        jSONObject.put(f34060, true);
                    } catch (JSONException unused2) {
                    }
                }
            }
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt instanceof String) {
                String str3 = (String) opt;
                if (str3.endsWith(StringFog.decrypt("VfjAXhU3\n", "e5usP2ZESL0=\n"))) {
                    String m21008 = m21008(str3);
                    if (m21008 != null) {
                        try {
                            jSONObject.put(next, m21008);
                        } catch (JSONException unused3) {
                        }
                    } else {
                        String m21007 = m21007();
                        String m20998 = AbstractC4697.m20998("xZ//e2z1IgeLlbAibPIvHZeF+WErsyEbloX1YSnhbQGAheV/\n", "5fGQD0yTTXI=\n", AbstractC4229.m20707("mVDfEEli\n", "2jy+YzpCVxE=\n", new StringBuilder(), str3));
                        int i = AbstractC4455.f32868;
                        String m20645 = AbstractC4070.m20645("a/AiTg==\n", "OKJubkAABDM=\n", new StringBuilder(), m21007);
                        AbstractC4050.m20628(m20645, m20645, m20998, false);
                        return null;
                    }
                } else {
                    continue;
                }
            } else if (opt instanceof JSONArray) {
                jSONObject.put(next, new JSONArray((Collection) m21009(AbstractC4666.m20961((JSONArray) opt))));
            }
        }
        return jSONObject;
    }

    /* renamed from: ﾒ */
    public final ArrayList m21009(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.endsWith(StringFog.decrypt("VfjAXhU3\n", "e5usP2ZESL0=\n"))) {
                String m21008 = m21008(str);
                if (m21008 != null) {
                    arrayList.add(m21008);
                }
            } else {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: ﾒ */
    public final void m21014(String str, JSONObject jSONObject) {
        C4064 c4064;
        if (str.equals(StringFog.decrypt("lfJQrYEbDgaV72qt\n", "9JYPyehofmo=\n"))) {
            C4662 c4662 = this.f34072.f33684;
            c4662.getClass();
            int optInt = jSONObject.optInt(AbstractC4760.f34161);
            C4064 c40642 = c4662.f33710;
            if (c40642 != null) {
                c40642.adDisplayed(jSONObject.optString(AbstractC4760.f34164), ISAdQualityAdType.fromInt(optInt));
            }
        } else if (str.equals(StringFog.decrypt("SsS0fef6v7lP\n", "K6DrHouVzNw=\n")) && (c4064 = this.f34072.f33684.f33710) != null) {
            c4064.adClosed(jSONObject.optString(AbstractC4760.f34164), ISAdQualityAdType.fromInt(jSONObject.optInt(AbstractC4760.f34161)));
        }
        JSONObject m21010 = m21010();
        AbstractC4666.m20965(m21010, jSONObject, false);
        JSONObject m20963 = AbstractC4666.m20963(m21010, false);
        if (str.equals(AbstractC4760.f34124)) {
            C4662 c46622 = this.f34072.f33684;
            c46622.f33709.post(new C4738(c46622, C4662.f33702, m20963));
            return;
        }
        if (str.equals(AbstractC4760.f34123)) {
            C4662 c46623 = this.f34072.f33684;
            c46623.f33709.post(new C4738(c46623, C4662.f33701, m20963));
            return;
        }
        if (str.equals(AbstractC4760.f34125)) {
            C4662 c46624 = this.f34072.f33684;
            c46624.f33709.post(new C4738(c46624, C4662.f33703, m20963));
            return;
        }
        if (str.equals(AbstractC4760.f34126)) {
            C4662 c46625 = this.f34072.f33684;
            c46625.f33709.post(new C4738(c46625, C4662.f33704, m20963));
            return;
        }
        if (str.equals(AbstractC4760.f34122)) {
            C4662 c46626 = this.f34072.f33684;
            c46626.f33709.post(new C4738(c46626, C4662.f33700, m20963));
        } else if (str.equals(AbstractC4760.f34120)) {
            C4662 c46627 = this.f34072.f33684;
            c46627.f33709.post(new C4738(c46627, C4662.f33698, m20963));
        } else if (str.equals(AbstractC4760.f34121)) {
            C4662 c46628 = this.f34072.f33684;
            c46628.f33709.post(new C4738(c46628, C4662.f33699, m20963));
        } else {
            C4662 c46629 = this.f34072.f33684;
            c46629.f33709.post(new C4738(c46629, str, jSONObject));
        }
    }
}

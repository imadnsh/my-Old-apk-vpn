package com.ironsource;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.adjust.sdk.Constants;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.GD0;

/* renamed from: com.ironsource.nf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5203nf {

    /* renamed from: A */
    private static final String f36751A = "mcc";

    /* renamed from: B */
    private static final String f36752B = "mnc";

    /* renamed from: C */
    private static final String f36753C = "icc";

    /* renamed from: D */
    private static final String f36754D = "mCar";

    /* renamed from: E */
    private static final String f36755E = "tz";

    /* renamed from: F */
    private static final String f36756F = "tzOff";

    /* renamed from: G */
    private static final String f36757G = "rvManual";

    /* renamed from: H */
    private static final String f36758H = "ts";

    /* renamed from: I */
    private static final String f36759I = "android";

    /* renamed from: J */
    private static final String f36760J = "impression";

    /* renamed from: K */
    private static final String f36761K = "placementId";

    /* renamed from: L */
    private static final String f36762L = "=";

    /* renamed from: M */
    private static final String f36763M = "&";

    /* renamed from: N */
    static String f36764N = "";

    /* renamed from: O */
    static String f36765O = "";

    /* renamed from: a */
    private static String f36766a = "https://i-sdk.mediation.unity3d.com/sdk/v";

    /* renamed from: b */
    private static final String f36767b = "?request=";

    /* renamed from: c */
    private static final String f36768c = "platform";

    /* renamed from: d */
    private static final String f36769d = "applicationKey";

    /* renamed from: e */
    private static final String f36770e = "applicationUserId";

    /* renamed from: f */
    private static final String f36771f = "sdkVersion";

    /* renamed from: g */
    private static final String f36772g = "pluginType";

    /* renamed from: h */
    private static final String f36773h = "pluginVersion";

    /* renamed from: i */
    private static final String f36774i = "plugin_fw_v";

    /* renamed from: j */
    private static final String f36775j = "advId";

    /* renamed from: k */
    private static final String f36776k = "auid";

    /* renamed from: l */
    private static final String f36777l = "isDemandOnly";

    /* renamed from: m */
    private static final String f36778m = "serr";

    /* renamed from: n */
    private static final String f36779n = "appVer";

    /* renamed from: o */
    private static final String f36780o = "osVer";

    /* renamed from: p */
    private static final String f36781p = "devModel";

    /* renamed from: q */
    private static final String f36782q = "devMake";

    /* renamed from: r */
    private static final String f36783r = "connType";

    /* renamed from: s */
    private static final String f36784s = "rawConnType";

    /* renamed from: t */
    private static final String f36785t = "mt";

    /* renamed from: u */
    private static final String f36786u = "fs";

    /* renamed from: v */
    private static final String f36787v = "coppa";

    /* renamed from: w */
    private static final String f36788w = "dff";

    /* renamed from: x */
    private static final String f36789x = "browserUserAgent";

    /* renamed from: y */
    private static final String f36790y = "deviceLang";

    /* renamed from: z */
    private static final String f36791z = "bundleId";

    /* renamed from: a */
    public static String m23158a() {
        return f36764N;
    }

    /* renamed from: b */
    public static String m23163b() {
        return f36765O;
    }

    /* renamed from: c */
    public static void m23165c(String str) {
        f36765O = str;
    }

    /* renamed from: a */
    public static String m23159a(Context context, String str, String str2, String str3, String str4, boolean z, List<Pair<String, String>> list, boolean z2) throws UnsupportedEncodingException {
        String str5;
        List<String> list2;
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("platform", "android"));
        arrayList.add(new Pair("applicationKey", str));
        if (!TextUtils.isEmpty(str2)) {
            AbstractC13186t92.m34602t(arrayList, "applicationUserId", str2);
        }
        LevelPlay.m27288a();
        arrayList.add(new Pair("sdkVersion", "9.8.0"));
        if (z) {
            AbstractC13186t92.m34602t(arrayList, f36757G, "1");
        }
        if (!IronSourceUtils.m23071g()) {
            AbstractC13186t92.m34602t(arrayList, f36778m, "0");
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginType())) {
            arrayList.add(new Pair(f36772g, ConfigFile.getConfigFile().getPluginType()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginVersion())) {
            arrayList.add(new Pair(f36773h, ConfigFile.getConfigFile().getPluginVersion()));
        }
        if (!TextUtils.isEmpty(ConfigFile.getConfigFile().getPluginFrameworkVersion())) {
            arrayList.add(new Pair(f36774i, ConfigFile.getConfigFile().getPluginFrameworkVersion()));
        }
        if (!TextUtils.isEmpty(str3)) {
            AbstractC13186t92.m34602t(arrayList, f36775j, str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            AbstractC13186t92.m34602t(arrayList, "mt", str4);
        }
        String m19832b = C3647U1.m19832b(context, context.getPackageName());
        if (!TextUtils.isEmpty(m19832b)) {
            AbstractC13186t92.m34602t(arrayList, f36779n, m19832b);
        }
        arrayList.add(new Pair(f36780o, AbstractC8323vk.m35198i(Build.VERSION.SDK_INT, "")));
        AbstractC13186t92.m34602t(arrayList, f36782q, Build.MANUFACTURER);
        arrayList.add(new Pair(f36781p, Build.MODEL));
        arrayList.add(new Pair("fs", AbstractC8323vk.m35198i(IronSourceUtils.m23053c(context) ? 1 : 0, "")));
        ConcurrentHashMap<String, List<String>> m18357c = C3387Fa.m18352b().m18357c();
        if (m18357c.containsKey(C5173a.f36465b)) {
            arrayList.add(new Pair(f36787v, m18357c.get(C5173a.f36465b).get(0)));
        }
        if (m18357c.containsKey(C5173a.f36469f)) {
            String str6 = m18357c.get(C5173a.f36469f).get(0);
            if (!TextUtils.isEmpty(str6) && str6.equalsIgnoreCase(C5173a.f36474k)) {
                AbstractC13186t92.m34602t(arrayList, "ts", "1");
            }
        }
        if (m18357c.containsKey(C5173a.f36467d)) {
            String str7 = m18357c.get(C5173a.f36467d).get(0);
            if (!TextUtils.isEmpty(str7) && str7.equalsIgnoreCase("true")) {
                AbstractC13186t92.m34602t(arrayList, f36788w, "1");
            }
        }
        if (m18357c.containsKey(C5173a.f36468e) && (list2 = m18357c.get(C5173a.f36468e)) != null) {
            arrayList.add(new Pair(C5173a.f36468e, list2.get(0)));
        }
        String m23025a = IronSourceUtils.m23025a(context);
        if (!TextUtils.isEmpty(m23025a)) {
            AbstractC13186t92.m34602t(arrayList, f36783r, m23025a);
        }
        String m22087d = C5066j4.m22087d(context);
        if (!TextUtils.isEmpty(m22087d)) {
            AbstractC13186t92.m34602t(arrayList, f36784s, m22087d);
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        String mo19165s = mo20255a.mo19165s();
        if (mo19165s.length() != 0) {
            AbstractC13186t92.m34602t(arrayList, f36789x, mo19165s);
        }
        try {
            str5 = mo20255a.mo19136d(context) + "-" + mo20255a.mo19112B(context);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            str5 = null;
        }
        if (str5 != null && str5.length() != 0) {
            AbstractC13186t92.m34602t(arrayList, f36790y, str5);
        }
        arrayList.add(new Pair("bundleId", context.getPackageName()));
        arrayList.add(new Pair("mcc", "" + C5047i4.m21993b(context)));
        arrayList.add(new Pair("mnc", "" + C5047i4.m21994c(context)));
        String mo19118H = mo20255a.mo19118H(context);
        if (!TextUtils.isEmpty(mo19118H)) {
            AbstractC13186t92.m34602t(arrayList, "icc", mo19118H);
        }
        String mo19170v = mo20255a.mo19170v(context);
        if (!TextUtils.isEmpty(mo19170v)) {
            AbstractC13186t92.m34602t(arrayList, f36754D, mo19170v);
        }
        String mo19135d = mo20255a.mo19135d();
        if (!TextUtils.isEmpty(mo19135d)) {
            AbstractC13186t92.m34602t(arrayList, "tz", mo19135d);
        }
        arrayList.add(new Pair(f36756F, "" + mo20255a.mo19153m()));
        String mo19138e = mo20255a.mo19138e(context);
        if (!TextUtils.isEmpty(mo19138e)) {
            AbstractC13186t92.m34602t(arrayList, "auid", mo19138e);
        }
        if (z2) {
            AbstractC13186t92.m34602t(arrayList, "isDemandOnly", "1");
        }
        AbstractC13186t92.m34602t(arrayList, C4933c7.f34703j0, String.valueOf(C5100l0.m22221a()));
        String m23162a = m23162a(arrayList);
        f36764N = m23162a;
        String encode = URLEncoder.encode(C4936ca.m21309e(C3292A5.m17585b().m17587c(), m23162a), Constants.ENCODING);
        StringBuilder sb = new StringBuilder();
        LevelPlay.m27288a();
        return AbstractC0804Lz.m4595l(m23160a("9.8.0"), encode, sb);
    }

    /* renamed from: b */
    private static void m23164b(String str) {
        f36766a = str;
    }

    /* renamed from: a */
    public static String m23161a(String str, boolean z, int i) throws UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("impression", Boolean.toString(z)));
        arrayList.add(new Pair("placementId", Integer.toString(i)));
        return AbstractC8323vk.m35212w(str, "&", m23162a(arrayList));
    }

    /* renamed from: a */
    private static String m23162a(List<Pair<String, String>> list) throws UnsupportedEncodingException {
        String str = "";
        for (Pair<String, String> pair : list) {
            if (str.length() > 0) {
                str = str.concat("&");
            }
            StringBuilder m35205p = AbstractC8323vk.m35205p(str);
            m35205p.append((String) pair.first);
            m35205p.append("=");
            m35205p.append(URLEncoder.encode((String) pair.second, Constants.ENCODING));
            str = m35205p.toString();
        }
        return str;
    }

    /* renamed from: a */
    private static String m23160a(String str) {
        return GD0.m2530l(f36766a, str, new StringBuilder(), f36767b);
    }
}

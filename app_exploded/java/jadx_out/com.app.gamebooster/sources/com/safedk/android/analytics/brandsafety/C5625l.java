package com.safedk.android.analytics.brandsafety;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

/* renamed from: com.safedk.android.analytics.brandsafety.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5625l {

    /* renamed from: b */
    public static final String f40402b = "text:";

    /* renamed from: z */
    private static final String f40403z = "ImpressionInfo";

    /* renamed from: A */
    private CreativeInfo f40404A;

    /* renamed from: B */
    private String f40405B;

    /* renamed from: C */
    private List<String> f40406C;

    /* renamed from: a */
    String f40407a;

    /* renamed from: c */
    C5624k f40408c;

    /* renamed from: d */
    String f40409d;

    /* renamed from: e */
    RedirectData f40410e;

    /* renamed from: f */
    int f40411f;

    /* renamed from: g */
    public HashSet<String> f40412g;

    /* renamed from: h */
    final C5626m f40413h;

    /* renamed from: i */
    public String f40414i;

    /* renamed from: j */
    public BrandSafetyUtils.AdType f40415j;

    /* renamed from: k */
    boolean f40416k;

    /* renamed from: l */
    public boolean f40417l;

    /* renamed from: m */
    public Boolean f40418m;

    /* renamed from: n */
    public SimpleConcurrentHashSet<String> f40419n;

    /* renamed from: o */
    public SimpleConcurrentHashSet<String> f40420o;

    /* renamed from: p */
    public SimpleConcurrentHashSet<String> f40421p;

    /* renamed from: q */
    public SimpleConcurrentHashSet<String> f40422q;

    /* renamed from: r */
    public SimpleConcurrentHashSet<String> f40423r;

    /* renamed from: s */
    public boolean f40424s;

    /* renamed from: t */
    public boolean f40425t;

    /* renamed from: u */
    public boolean f40426u;

    /* renamed from: v */
    public boolean f40427v;

    /* renamed from: w */
    public int f40428w;

    /* renamed from: x */
    public Boolean f40429x;

    /* renamed from: y */
    boolean f40430y;

    /* renamed from: a */
    public boolean m26511a() {
        return this.f40430y;
    }

    /* renamed from: a */
    public void m26510a(boolean z) {
        this.f40430y = z;
        Logger.m26788d(f40403z, "setIsClicked invoked, clicked : ", Boolean.valueOf(this.f40430y));
    }

    /* renamed from: b */
    public String m26512b() {
        return this.f40405B;
    }

    /* renamed from: c */
    public boolean m26516c() {
        return this.f40404A != null && this.f40404A.m26414v();
    }

    /* renamed from: d */
    public boolean m26517d() {
        return this.f40404A != null && this.f40404A.m26417w();
    }

    /* renamed from: a */
    public void m26508a(String str) {
        this.f40405B = str;
        if (str != null && !this.f40406C.contains(str)) {
            this.f40406C.add(str);
        }
    }

    /* renamed from: e */
    public List<String> m26518e() {
        return this.f40406C;
    }

    public C5625l(String str, String str2) {
        this(str, null, null, null);
        this.f40405B = str2;
    }

    public C5625l(String str, C5624k c5624k, String str2, BrandSafetyUtils.AdType adType) {
        this.f40409d = null;
        this.f40411f = 0;
        this.f40412g = new HashSet<>();
        this.f40413h = new C5626m();
        this.f40414i = null;
        this.f40415j = null;
        this.f40416k = false;
        this.f40417l = false;
        this.f40418m = false;
        this.f40419n = new SimpleConcurrentHashSet<>();
        this.f40420o = new SimpleConcurrentHashSet<>();
        this.f40421p = new SimpleConcurrentHashSet<>();
        this.f40422q = new SimpleConcurrentHashSet<>();
        this.f40423r = new SimpleConcurrentHashSet<>();
        this.f40424s = false;
        this.f40425t = false;
        this.f40426u = false;
        this.f40427v = false;
        this.f40428w = 0;
        this.f40429x = null;
        this.f40430y = false;
        this.f40406C = new ArrayList();
        this.f40407a = str == null ? UUID.randomUUID().toString() : str;
        this.f40408c = c5624k;
        this.f40404A = null;
        this.f40414i = str2;
        this.f40415j = adType;
    }

    public C5625l(RedirectData redirectData) {
        this(null, null, null, null);
        this.f40410e = redirectData;
    }

    /* renamed from: f */
    public boolean m26519f() {
        return this.f40410e != null && this.f40410e.f39053i;
    }

    /* renamed from: g */
    public boolean m26520g() {
        return this.f40410e != null && this.f40410e.f39054j;
    }

    /* renamed from: h */
    public boolean m26521h() {
        return this.f40410e != null && this.f40410e.f39055k;
    }

    /* renamed from: a */
    public void m26506a(RedirectData redirectData) {
        this.f40410e = redirectData;
        this.f40411f++;
        if ((redirectData.f39054j || redirectData.f39055k) && this.f40404A != null) {
            m26526m();
        }
    }

    /* renamed from: i */
    public void m26522i() {
        if (this.f40404A == null) {
            return;
        }
        boolean m25904a = CreativeInfoManager.m25904a(this.f40404A.m26318Q(), AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
        if (this.f40404A.m26359an() && this.f40408c != null && !m25904a) {
            Logger.m26788d(f40403z, "removing image taken for multi-ad ", this.f40408c.f40396b);
            BrandSafetyUtils.m25414d(this.f40408c.f40396b);
            this.f40408c = null;
        }
    }

    /* renamed from: a */
    public void m26507a(CreativeInfo creativeInfo) {
        if (this.f40404A == null && creativeInfo != null) {
            m26509a(C5626m.f40477m, new C5626m.a[0]);
        }
        this.f40404A = creativeInfo;
        if (creativeInfo != null) {
            creativeInfo.m26404q().addAll(this.f40412g);
            this.f40412g = new HashSet<>();
            m26522i();
            if (creativeInfo.m26362aq() && this.f40408c != null) {
                Logger.m26788d(f40403z, "set creative info, removing image taken for website endcard: ", this.f40408c.f40396b);
                BrandSafetyUtils.m25414d(this.f40408c.f40396b);
                this.f40408c = null;
            }
        }
    }

    /* renamed from: j */
    public CreativeInfo m26523j() {
        return this.f40404A;
    }

    /* renamed from: k */
    public String m26524k() {
        return this.f40407a;
    }

    /* renamed from: l */
    public void m26525l() {
        this.f40408c = null;
    }

    /* renamed from: a */
    public void m26509a(String str, C5626m.a... aVarArr) {
        this.f40413h.m26533a(str, aVarArr);
    }

    /* renamed from: b */
    public void m26514b(String str, C5626m.a... aVarArr) {
        this.f40413h.m26536b(str, aVarArr);
    }

    /* renamed from: m */
    public void m26526m() {
        Logger.m26787d(f40403z, Logger.FeatureTag.NW_RESOURCES, "start collecting expand resources...");
        this.f40427v = true;
    }

    /* renamed from: b */
    public void m26513b(String str) {
        String str2;
        if (!str.startsWith("text:")) {
            str2 = m26505d(str);
        } else {
            str2 = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            if (this.f40404A != null && this.f40404A.m26372c(str2)) {
                Logger.m26787d(f40403z, Logger.FeatureTag.NW_RESOURCES, "add resource url: avoid adding a recommendation resource: ", str2);
                this.f40404A.m26374d();
                return;
            }
            if (this.f40404A != null && this.f40404A.m26376d(str2)) {
                Logger.m26787d(f40403z, Logger.FeatureTag.NW_RESOURCES, "add resource url: Url is in the WebView urls exclusion list, will not be added : ", str2);
                return;
            }
            if (this.f40427v) {
                if (!str.startsWith("text:")) {
                    synchronized (this.f40422q) {
                        this.f40422q.m26810a((SimpleConcurrentHashSet<String>) str2);
                    }
                    Logger.m26787d(f40403z, Logger.FeatureTag.NW_RESOURCES, "Resource was added successfully to impression expanded list, resource: ", str2);
                    return;
                }
                return;
            }
            synchronized (this.f40420o) {
                this.f40420o.m26810a((SimpleConcurrentHashSet<String>) str2);
            }
        }
    }

    /* renamed from: c */
    public void m26515c(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f40412g.add(str);
        }
    }

    /* renamed from: d */
    public static String m26505d(String str) {
        return TextUtils.isEmpty(str) ? str : C5669k.m26926g(C5672n.m27027z(str));
    }

    public String toString() {
        return "Impression: id=" + this.f40407a + ", image is: " + this.f40408c + ", CI is: " + this.f40404A;
    }
}

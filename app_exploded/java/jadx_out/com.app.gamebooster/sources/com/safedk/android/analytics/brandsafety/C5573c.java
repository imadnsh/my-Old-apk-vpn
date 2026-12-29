package com.safedk.android.analytics.brandsafety;

import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.safedk.android.analytics.brandsafety.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5573c {

    /* renamed from: S */
    protected static final String f39122S = "network_name";

    /* renamed from: a */
    public static final String f39123a = "AdInfo";

    /* renamed from: b */
    public static final String f39124b = "image_hash";

    /* renamed from: c */
    public static final String f39125c = "sdk_package";

    /* renamed from: d */
    public static final String f39126d = "sdk_uid";

    /* renamed from: e */
    public static final String f39127e = "type";

    /* renamed from: f */
    public static final String f39128f = "ad_format_type";

    /* renamed from: g */
    public static final String f39129g = "response_code";

    /* renamed from: h */
    public static final String f39130h = "image_url";

    /* renamed from: i */
    public static final String f39131i = "image_id";

    /* renamed from: j */
    public static final String f39132j = "image_orientation";

    /* renamed from: k */
    public static final String f39133k = "text";

    /* renamed from: l */
    public static final String f39134l = "safedk_version";

    /* renamed from: A */
    public Bundle f39135A;

    /* renamed from: B */
    String f39136B;

    /* renamed from: C */
    String f39137C;

    /* renamed from: D */
    String f39138D;

    /* renamed from: E */
    boolean f39139E;

    /* renamed from: F */
    boolean f39140F;

    /* renamed from: G */
    boolean f39141G;

    /* renamed from: H */
    boolean f39142H;

    /* renamed from: I */
    public boolean f39143I;

    /* renamed from: J */
    AdNetworkDiscovery.WebViewResourceMatchingMethod f39144J;

    /* renamed from: K */
    String f39145K;

    /* renamed from: L */
    String f39146L;

    /* renamed from: M */
    String f39147M;

    /* renamed from: N */
    boolean f39148N;

    /* renamed from: O */
    boolean f39149O;

    /* renamed from: P */
    String f39150P;

    /* renamed from: Q */
    String f39151Q;

    /* renamed from: R */
    final C5626m f39152R;

    /* renamed from: T */
    protected boolean f39153T;

    /* renamed from: U */
    public boolean f39154U;

    /* renamed from: V */
    protected boolean f39155V;

    /* renamed from: W */
    private final List<C5625l> f39156W;

    /* renamed from: X */
    private int f39157X;

    /* renamed from: m */
    protected List<String> f39158m;

    /* renamed from: n */
    protected List<String> f39159n;

    /* renamed from: o */
    long f39160o;

    /* renamed from: p */
    public BrandSafetyUtils.AdType f39161p;

    /* renamed from: q */
    protected String f39162q;

    /* renamed from: r */
    long f39163r;

    /* renamed from: s */
    String f39164s;

    /* renamed from: t */
    String f39165t;

    /* renamed from: u */
    BrandSafetyUtils.ScreenShotOrientation f39166u;

    /* renamed from: v */
    String f39167v;

    /* renamed from: w */
    boolean f39168w;

    /* renamed from: x */
    String f39169x;

    /* renamed from: y */
    int f39170y;

    /* renamed from: z */
    int f39171z;

    public C5573c(String[] strArr, int i, Bundle bundle, String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, BrandSafetyUtils.AdType adType) {
        this(str, str2, str3, screenShotOrientation, null, adType);
        if (strArr != null) {
            this.f39137C = strArr[0];
            this.f39136B = strArr[1];
        }
        this.f39135A = bundle;
        this.f39171z = i;
    }

    public C5573c(int i, Bundle bundle, String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, BrandSafetyUtils.AdType adType) {
        this(str, str2, str3, screenShotOrientation, null, adType);
        this.f39135A = bundle;
        this.f39171z = i;
    }

    public C5573c(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, BrandSafetyUtils.AdType adType) {
        this.f39158m = null;
        this.f39159n = null;
        this.f39160o = 0L;
        this.f39166u = BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED;
        this.f39168w = false;
        this.f39169x = null;
        this.f39170y = 0;
        this.f39136B = null;
        this.f39137C = null;
        this.f39156W = new ArrayList();
        this.f39138D = null;
        this.f39139E = false;
        this.f39140F = false;
        this.f39141G = false;
        this.f39142H = false;
        this.f39143I = false;
        this.f39144J = AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT;
        this.f39146L = null;
        this.f39147M = null;
        this.f39148N = false;
        this.f39149O = false;
        this.f39150P = null;
        this.f39151Q = null;
        this.f39152R = new C5626m();
        this.f39154U = false;
        this.f39157X = 0;
        this.f39155V = false;
        Object[] objArr = new Object[8];
        objArr[0] = "AdInfo ctor started, hashValue = ";
        objArr[1] = str;
        objArr[2] = ", fileName = ";
        objArr[3] = str4;
        objArr[4] = ", maxSdk = ";
        objArr[5] = str2;
        objArr[6] = ", adType = ";
        objArr[7] = adType != null ? adType.name() : "";
        Logger.m26788d(f39123a, objArr);
        this.f39167v = str2;
        this.f39163r = System.currentTimeMillis();
        this.f39161p = adType;
        C5624k c5624k = new C5624k(str, str4, screenShotOrientation);
        synchronized (this.f39156W) {
            this.f39156W.add(new C5625l(str3, c5624k, str2, adType));
        }
        if (str2 != null) {
            this.f39144J = CreativeInfoManager.m25905b(str2);
        }
    }

    public C5573c(String str, long j, BrandSafetyUtils.AdType adType) {
        this.f39158m = null;
        this.f39159n = null;
        this.f39160o = 0L;
        this.f39166u = BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED;
        this.f39168w = false;
        this.f39169x = null;
        this.f39170y = 0;
        this.f39136B = null;
        this.f39137C = null;
        this.f39156W = new ArrayList();
        this.f39138D = null;
        this.f39139E = false;
        this.f39140F = false;
        this.f39141G = false;
        this.f39142H = false;
        this.f39143I = false;
        this.f39144J = AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT;
        this.f39146L = null;
        this.f39147M = null;
        this.f39148N = false;
        this.f39149O = false;
        this.f39150P = null;
        this.f39151Q = null;
        this.f39152R = new C5626m();
        this.f39154U = false;
        this.f39157X = 0;
        this.f39155V = false;
        Object[] objArr = new Object[6];
        objArr[0] = "AdInfo ctor started, maxSdk = ";
        objArr[1] = str;
        objArr[2] = ", timestamp = ";
        objArr[3] = Long.valueOf(this.f39163r);
        objArr[4] = ", adType = ";
        objArr[5] = adType != null ? adType.name() : "";
        Logger.m26788d(f39123a, objArr);
        this.f39167v = str;
        this.f39163r = j;
        this.f39161p = adType;
    }

    /* renamed from: a */
    public long m25720a() {
        return this.f39163r;
    }

    /* renamed from: b */
    public String m25730b() {
        return this.f39165t;
    }

    /* renamed from: a */
    public void m25725a(String str) {
        this.f39165t = str;
    }

    /* renamed from: c */
    public String m25735c() {
        return this.f39167v;
    }

    /* renamed from: b */
    public void m25731b(String str) {
        this.f39167v = str;
    }

    /* renamed from: d */
    public boolean m25740d() {
        return this.f39168w;
    }

    /* renamed from: a */
    public void m25728a(boolean z) {
        this.f39168w = z;
    }

    /* renamed from: e */
    public String m25741e() {
        return this.f39169x;
    }

    /* renamed from: c */
    protected boolean mo25737c(String str) {
        C5625l m25747i = m25747i();
        if (this.f39169x == null && m25747i != null) {
            if (m25747i.m26523j() == null || (TextUtils.isEmpty(m25747i.m26523j().m26314M()) && !m25747i.m26523j().m26359an())) {
                this.f39169x = str;
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    public boolean m25744f() {
        return this.f39138D != null;
    }

    /* renamed from: b */
    public void m25734b(boolean z) {
        this.f39149O = z;
    }

    /* renamed from: a */
    public void m25721a(CreativeInfo creativeInfo) {
        if (creativeInfo != null) {
            if (CreativeInfoManager.m25904a(this.f39167v, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false)) {
                if (this.f39138D != null && !creativeInfo.m26359an()) {
                    creativeInfo.m26360ao();
                    String m26386h = creativeInfo.m26386h();
                    if (m26386h != null) {
                        creativeInfo.m26378e(m26386h + CreativeInfo.f40153aI);
                    }
                }
            } else if (creativeInfo.m26359an()) {
                if (this.f39138D == null) {
                    this.f39138D = UUID.randomUUID().toString();
                    Logger.m26788d(f39123a, "set CI, generate multi ad UUID: ", this.f39138D);
                } else {
                    C5625l m25747i = m25747i();
                    if (m25747i != null && m25747i.m26523j() != null) {
                        C5625l c5625l = new C5625l(UUID.randomUUID().toString(), m25747i.m26512b());
                        c5625l.f40413h.m26531a(m25747i.f40413h);
                        c5625l.f40420o.m26811a(m25747i.f40420o.keySet());
                        c5625l.f40422q.m26811a(m25747i.f40422q.keySet());
                        c5625l.f40419n.m26811a(m25747i.f40419n.keySet());
                        c5625l.f40421p.m26811a(m25747i.f40421p.keySet());
                        c5625l.f40423r.m26811a(m25747i.f40423r.keySet());
                        synchronized (this.f39156W) {
                            this.f39156W.add(c5625l);
                        }
                        Logger.m26788d(f39123a, "set CI, create new impression for multi ad, impression list: ", this.f39156W);
                    }
                }
            }
            C5625l m25747i2 = m25747i();
            Logger.m26788d(f39123a, "set CI, impression: ", m25747i2);
            if (m25747i2 != null) {
                if (!creativeInfo.m26359an() && m25747i2.m26523j() != null && m25747i2.m26523j().m26313L() != null && !m25747i2.m26523j().m26313L().equals(creativeInfo.m26313L())) {
                    Logger.m26788d(f39123a, "set CI, failed to set CI due to unmatched IDs: old: ", creativeInfo.m26313L(), ", new: ", m25747i2.m26523j().m26313L());
                    return;
                }
                if (m25747i2.m26520g() || m25747i2.m26521h()) {
                    m25747i2.m26526m();
                }
                m25747i2.m26507a(creativeInfo);
            }
            Logger.m26788d(f39123a, "set CI, number of CIs: ", Integer.valueOf(m25749k().size()), ", impression IDs: ", m25712H(), ", multi ad UUID: ", this.f39138D);
        }
    }

    /* renamed from: g */
    public List<C5625l> m25745g() {
        return this.f39156W;
    }

    /* renamed from: h */
    public List<C5625l> m25746h() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f39156W) {
            for (C5625l c5625l : this.f39156W) {
                if (c5625l.m26523j() != null && this.f39158m != null && this.f39158m.contains(c5625l.m26523j().m26356ak())) {
                    arrayList.add(c5625l);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public C5625l m25747i() {
        if (this.f39158m != null && this.f39138D == null) {
            synchronized (this.f39156W) {
                for (C5625l c5625l : this.f39156W) {
                    if (c5625l.m26523j() != null && this.f39158m.contains(c5625l.m26523j().m26356ak())) {
                        return c5625l;
                    }
                }
            }
        }
        if (!this.f39156W.isEmpty()) {
            return this.f39156W.get(this.f39156W.size() - 1);
        }
        Logger.m26788d(f39123a, "Failed to get active impression, view hierarchy: ", this.f39158m, ", impression IDs: ", m25712H());
        return null;
    }

    /* renamed from: j */
    public CreativeInfo m25748j() {
        C5625l m25747i = m25747i();
        if (m25747i != null) {
            return m25747i.m26523j();
        }
        return null;
    }

    /* renamed from: k */
    public List<CreativeInfo> m25749k() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f39156W) {
            for (C5625l c5625l : this.f39156W) {
                if (c5625l.m26523j() != null) {
                    arrayList.add(c5625l.m26523j());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public List<CreativeInfo> m25750l() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f39156W) {
            for (C5625l c5625l : this.f39156W) {
                boolean z = false;
                AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(m25735c());
                if (m25939j != null && m25939j.mo25805b() == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                    z = true;
                }
                if (c5625l.m26523j() != null && this.f39158m != null && (z || this.f39158m.contains(c5625l.m26523j().m26356ak()))) {
                    arrayList.add(c5625l.m26523j());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public C5624k m25751m() {
        C5625l m25747i = m25747i();
        if (m25747i != null) {
            return m25747i.f40408c;
        }
        return null;
    }

    /* renamed from: n */
    public String m25752n() {
        C5625l m25747i = m25747i();
        if (m25747i != null) {
            return m25747i.f40407a;
        }
        return "";
    }

    /* renamed from: H */
    private List<String> m25712H() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f39156W) {
            Iterator<C5625l> it = this.f39156W.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f40407a);
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public String m25753o() {
        return this.f39136B;
    }

    /* renamed from: p */
    public String m25754p() {
        return this.f39137C;
    }

    /* renamed from: a */
    public void m25729a(String[] strArr) {
        this.f39137C = strArr[0];
        this.f39136B = strArr[1];
    }

    /* renamed from: q */
    public int m25755q() {
        return this.f39171z;
    }

    /* renamed from: r */
    public Bundle m25756r() {
        return this.f39135A;
    }

    /* renamed from: s */
    public int m25757s() {
        return this.f39170y;
    }

    /* renamed from: c */
    public void m25736c(boolean z) {
        this.f39139E = z;
    }

    /* renamed from: d */
    public void m25739d(boolean z) {
        this.f39140F = z;
    }

    /* renamed from: e */
    public void m25742e(boolean z) {
        this.f39141G = z;
    }

    /* renamed from: t */
    public String m25758t() {
        return this.f39162q;
    }

    /* renamed from: u */
    public void m25759u() {
        C5625l m25747i = m25747i();
        if (m25747i != null && m25747i.m26523j() != null) {
            List<String> m26327Z = m25747i.m26523j().m26327Z();
            if (m26327Z != null && !m26327Z.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = m26327Z.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                this.f39162q = sb.toString();
                return;
            }
            return;
        }
        Logger.m26788d(f39123a, "Cannot extract text as Creative info object is null");
    }

    /* renamed from: v */
    public long m25760v() {
        return this.f39160o;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" maxAdSdk: ");
        sb.append(this.f39167v != null ? this.f39167v : "");
        sb.append(" impression IDs: ");
        sb.append(m25712H());
        sb.append(" clickUrl: ");
        sb.append(this.f39169x != null ? this.f39169x : "");
        sb.append(" viewAddress: ");
        sb.append(this.f39145K != null ? this.f39145K : "");
        return sb.toString();
    }

    /* renamed from: w */
    public String m25761w() {
        return this.f39146L;
    }

    /* renamed from: x */
    public List<String> m25762x() {
        return this.f39158m;
    }

    /* renamed from: a */
    public void m25727a(List<String> list) {
        this.f39158m = list;
    }

    /* renamed from: b */
    public void m25733b(List<WeakReference<WebView>> list) {
        StringBuilder sb = new StringBuilder("setViewsAddresses added [");
        this.f39159n = new ArrayList();
        synchronized (list) {
            for (WeakReference<WebView> weakReference : list) {
                if (weakReference != null && weakReference.get() != null) {
                    String m25366a = BrandSafetyUtils.m25366a((Object) weakReference.get());
                    this.f39159n.add(m25366a);
                    sb.append(m25366a + " ");
                }
            }
            sb.append(C5126m4.j.f36039e);
            Logger.m26788d(f39123a, sb.toString());
        }
    }

    /* renamed from: y */
    public String m25763y() {
        if (this.f39135A != null && this.f39135A.containsKey(BrandSafetyEvent.f40643k) && !TextUtils.isEmpty(this.f39135A.getString(BrandSafetyEvent.f40643k))) {
            return this.f39135A.getString(BrandSafetyEvent.f40643k);
        }
        return null;
    }

    /* renamed from: z */
    public String m25764z() {
        if (this.f39135A != null && this.f39135A.containsKey("creative_id") && !TextUtils.isEmpty(this.f39135A.getString("creative_id"))) {
            return this.f39135A.getString("creative_id");
        }
        return null;
    }

    /* renamed from: A */
    public String m25713A() {
        if (this.f39135A != null && this.f39135A.containsKey("network_name") && !TextUtils.isEmpty(this.f39135A.getString("network_name"))) {
            return this.f39135A.getString("network_name");
        }
        return null;
    }

    /* renamed from: B */
    public String m25714B() {
        return this.f39151Q;
    }

    /* renamed from: d */
    public void m25738d(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f39151Q == null) {
                this.f39151Q = str;
                return;
            }
            if (!this.f39151Q.contains(str)) {
                this.f39151Q += C5626m.f40460ac + str;
            }
        }
    }

    /* renamed from: a */
    public void m25726a(String str, C5626m.a... aVarArr) {
        this.f39152R.m26533a(str, aVarArr);
    }

    /* renamed from: a */
    public void m25724a(Long l, Long l2, String str, C5626m.a... aVarArr) {
        this.f39152R.m26532a(l, l2, str, aVarArr);
    }

    /* renamed from: b */
    public void m25732b(String str, C5626m.a... aVarArr) {
        this.f39152R.m26536b(str, aVarArr);
    }

    /* renamed from: a */
    public void m25723a(C5626m c5626m) {
        this.f39152R.m26531a(c5626m);
    }

    /* renamed from: f */
    public void mo25743f(boolean z) {
        this.f39156W.clear();
        this.f39158m = null;
        this.f39160o = 0L;
        this.f39162q = null;
        this.f39163r = System.currentTimeMillis();
        this.f39164s = null;
        this.f39165t = null;
        this.f39166u = BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED;
        this.f39167v = null;
        this.f39168w = false;
        this.f39169x = null;
        this.f39170y = 0;
        this.f39136B = null;
        this.f39137C = null;
        this.f39138D = null;
        this.f39139E = false;
        this.f39140F = false;
        this.f39141G = false;
        m25747i().f40416k = false;
        this.f39143I = false;
        this.f39144J = AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT;
        this.f39148N = false;
        this.f39149O = false;
        if (z) {
            this.f39150P = null;
        }
        this.f39151Q = null;
    }

    /* renamed from: C */
    public void mo25715C() {
        this.f39146L = null;
        this.f39145K = null;
        if (m25747i() != null && m25747i().m26512b() != null) {
            m25747i().m26508a((String) null);
        }
        this.f39135A = null;
        this.f39171z = 0;
        this.f39136B = null;
        this.f39137C = null;
    }

    /* renamed from: D */
    public void m25716D() {
        mo25743f(true);
        mo25715C();
    }

    /* renamed from: a */
    public void mo25722a(C5617d c5617d, Bundle bundle, int i) {
        this.f39146L = c5617d.f40312c;
        this.f39145K = c5617d.f40316g;
        if (m25747i() != null) {
            m25747i().m26508a(c5617d.f40316g);
        }
        this.f39135A = bundle;
        this.f39171z = i;
    }

    /* renamed from: E */
    int m25717E() {
        return this.f39157X;
    }

    /* renamed from: F */
    void m25718F() {
        this.f39157X++;
    }

    /* renamed from: G */
    void m25719G() {
        this.f39157X = 0;
    }
}

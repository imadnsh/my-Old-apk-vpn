package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import android.util.Pair;
import com.adjust.sdk.Constants;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5615h extends C5612e {

    /* renamed from: q */
    private static final String f40107q = "VastAdParser";

    /* renamed from: r */
    private static final CharSequence f40108r = "acao/yes";

    /* renamed from: p */
    public static final LinkedHashSetWithItemLimit<C5616i> f40106p = new LinkedHashSetWithItemLimit<>(50);

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.h$a */
    public static class a {

        /* renamed from: a */
        private boolean f40109a;

        /* renamed from: b */
        private String f40110b;

        /* renamed from: c */
        private String f40111c;

        /* renamed from: d */
        private String f40112d;

        /* renamed from: e */
        private String f40113e;

        /* renamed from: f */
        private String f40114f;

        /* renamed from: g */
        private String f40115g;

        /* renamed from: h */
        private String f40116h;

        /* renamed from: i */
        private List<Pair<String, String>> f40117i;

        /* renamed from: j */
        private List<String> f40118j;

        /* renamed from: k */
        private List<String> f40119k;

        /* renamed from: l */
        private List<String> f40120l;

        /* renamed from: m */
        private List<String> f40121m;

        /* renamed from: n */
        private List<String> f40122n;

        /* renamed from: o */
        private List<String> f40123o;

        /* renamed from: p */
        private List<String> f40124p;

        /* renamed from: q */
        private List<String> f40125q;

        /* renamed from: r */
        private List<String> f40126r;

        /* renamed from: s */
        private List<String> f40127s;

        /* renamed from: t */
        private String f40128t;

        a(String str, String str2, String str3, String str4, ArrayList<String> arrayList, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, boolean z, String str5, List<String> list9, String str6, List<Pair<String, String>> list10, String str7) {
            this.f40109a = false;
            this.f40119k = new ArrayList();
            this.f40120l = new ArrayList();
            this.f40121m = new ArrayList();
            this.f40122n = new ArrayList();
            this.f40123o = new ArrayList();
            this.f40112d = str;
            this.f40113e = str2;
            this.f40110b = str3;
            this.f40111c = str4;
            this.f40119k = arrayList;
            this.f40120l = list;
            this.f40121m = list2;
            this.f40122n = list3;
            this.f40123o = list4;
            this.f40124p = list5;
            this.f40125q = list6;
            this.f40126r = list7;
            this.f40127s = list8;
            this.f40109a = z;
            this.f40115g = z ? str5 : null;
            this.f40118j = list9;
            this.f40116h = str6;
            this.f40117i = list10;
            this.f40128t = str7;
            Logger.m26794v(C5615h.f40107q, "Vast ad created: vastAdId=", str, " adSystem=", str2);
            Logger.m26794v(C5615h.f40107q, "clickUrl=", str3);
            Logger.m26794v(C5615h.f40107q, "videoUrl=", str4);
            Object[] objArr = new Object[2];
            objArr[0] = "prefetchResourceUrls=";
            objArr[1] = arrayList != null ? arrayList.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr);
            Object[] objArr2 = new Object[2];
            objArr2[0] = "staticResourceUrls=";
            objArr2[1] = list != null ? list.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr2);
            Object[] objArr3 = new Object[2];
            objArr3[0] = "scriptResourceUrls=";
            objArr3[1] = list2 != null ? list2.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr3);
            Object[] objArr4 = new Object[2];
            objArr4[0] = "htmlResourceUrls=";
            objArr4[1] = list3 != null ? list3.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr4);
            Object[] objArr5 = new Object[2];
            objArr5[0] = "videoCompletedUrls=";
            objArr5[1] = list5 != null ? list5.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr5);
            Object[] objArr6 = new Object[2];
            objArr6[0] = "videoTrackingEventUrls=";
            objArr6[1] = list6 != null ? list6.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr6);
            Object[] objArr7 = new Object[2];
            objArr7[0] = "clickTrackingUrls=";
            objArr7[1] = list7 != null ? list7.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr7);
            Object[] objArr8 = new Object[2];
            objArr8[0] = "companionClickTrackingUrls=";
            objArr8[1] = list8 != null ? list8.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr8);
            Logger.m26794v(C5615h.f40107q, "containsMediaFileWithJsAppAttribute=", Boolean.valueOf(z));
            Logger.m26794v(C5615h.f40107q, "adParameters=", str5);
            Object[] objArr9 = new Object[2];
            objArr9[0] = "impressionUrls=";
            objArr9[1] = list9 != null ? list9.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr9);
            Object[] objArr10 = new Object[2];
            objArr10[0] = "mediaUrlList=";
            objArr10[1] = list10 != null ? list10.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr10);
            Logger.m26794v(C5615h.f40107q, "vastDocVersion=", str7);
        }

        a(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String str4) {
            this.f40109a = false;
            this.f40119k = new ArrayList();
            this.f40120l = new ArrayList();
            this.f40121m = new ArrayList();
            this.f40122n = new ArrayList();
            this.f40123o = new ArrayList();
            this.f40112d = str;
            this.f40113e = str2;
            this.f40114f = str3;
            this.f40118j = list;
            this.f40124p = list2;
            this.f40125q = list3;
            this.f40126r = list4;
            this.f40127s = list5;
            this.f40128t = str4;
            Logger.m26794v(C5615h.f40107q, "Vast ad created: vastAdId=", str, " adSystem=", str2);
            Logger.m26794v(C5615h.f40107q, "vastAdUri=", str3);
            Object[] objArr = new Object[2];
            objArr[0] = "videoCompletedUrls=";
            objArr[1] = list2 != null ? list2.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr);
            Object[] objArr2 = new Object[2];
            objArr2[0] = "videoTrackingEventUrls=";
            objArr2[1] = list3 != null ? list3.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr2);
            Object[] objArr3 = new Object[2];
            objArr3[0] = "clickTrackingUrls=";
            objArr3[1] = list4 != null ? list4.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr3);
            Object[] objArr4 = new Object[2];
            objArr4[0] = "companionClickTrackingUrls=";
            objArr4[1] = list5 != null ? list5.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr4);
            Object[] objArr5 = new Object[2];
            objArr5[0] = "impressionUrls=";
            objArr5[1] = list != null ? list.toString() : "null";
            Logger.m26794v(C5615h.f40107q, objArr5);
            Logger.m26794v(C5615h.f40107q, "vastDocVersion=", str4);
        }

        /* renamed from: a */
        public String m26258a() {
            return this.f40110b;
        }

        /* renamed from: b */
        public String m26261b() {
            return this.f40111c;
        }

        /* renamed from: c */
        public String m26264c() {
            return this.f40112d;
        }

        /* renamed from: a */
        public void m26259a(String str) {
            this.f40112d = str;
        }

        /* renamed from: d */
        public String m26267d() {
            return this.f40113e;
        }

        /* renamed from: b */
        public void m26262b(String str) {
            this.f40113e = str;
        }

        /* renamed from: e */
        public String m26270e() {
            return this.f40114f;
        }

        /* renamed from: c */
        public void m26265c(String str) {
            this.f40114f = str;
        }

        /* renamed from: f */
        public String m26272f() {
            return this.f40115g;
        }

        /* renamed from: g */
        public String m26273g() {
            return this.f40116h;
        }

        /* renamed from: h */
        public List<String> m26274h() {
            ArrayList arrayList = new ArrayList();
            if (this.f40117i != null) {
                Iterator<Pair<String, String>> it = this.f40117i.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().second);
                }
            }
            return arrayList;
        }

        /* renamed from: i */
        public List<String> m26275i() {
            return this.f40118j;
        }

        /* renamed from: a */
        public void m26260a(List<String> list) {
            this.f40118j = list;
        }

        /* renamed from: j */
        public List<String> m26276j() {
            return this.f40119k;
        }

        /* renamed from: k */
        public List<String> m26277k() {
            return this.f40120l;
        }

        /* renamed from: l */
        public List<String> m26278l() {
            return this.f40121m;
        }

        /* renamed from: m */
        public List<String> m26279m() {
            return this.f40122n;
        }

        /* renamed from: n */
        public List<String> m26280n() {
            return this.f40123o;
        }

        /* renamed from: o */
        public List<String> m26281o() {
            return this.f40124p;
        }

        /* renamed from: b */
        public void m26263b(List<String> list) {
            this.f40124p = list;
        }

        /* renamed from: p */
        public List<String> m26282p() {
            return this.f40125q;
        }

        /* renamed from: c */
        public void m26266c(List<String> list) {
            this.f40125q = list;
        }

        /* renamed from: q */
        public List<String> m26283q() {
            return this.f40126r;
        }

        /* renamed from: d */
        public void m26269d(List<String> list) {
            this.f40126r = list;
        }

        /* renamed from: r */
        public List<String> m26284r() {
            return this.f40127s;
        }

        /* renamed from: e */
        public void m26271e(List<String> list) {
            this.f40127s = list;
        }

        /* renamed from: s */
        public boolean m26285s() {
            return this.f40109a && !m26257u();
        }

        /* renamed from: t */
        public String m26286t() {
            return this.f40128t;
        }

        /* renamed from: d */
        public void m26268d(String str) {
            this.f40128t = str;
        }

        /* renamed from: u */
        private boolean m26257u() {
            for (Pair<String, String> pair : this.f40117i) {
                String str = (String) pair.first;
                String str2 = (String) pair.second;
                if (str.startsWith("video")) {
                    Logger.m26788d(C5615h.f40107q, "video file exists: ", str2);
                    return true;
                }
            }
            Logger.printFullVerboseLog(C5615h.f40107q, "video file doesn't exist: ", this.f40117i);
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("vastAdId=");
            sb.append(this.f40112d == null ? "null" : this.f40112d);
            sb.append(", adSystem=");
            sb.append(this.f40113e == null ? "null" : this.f40113e);
            sb.append(", clickUrl=");
            sb.append(this.f40110b == null ? "null" : this.f40110b);
            sb.append(", videoUrl=");
            sb.append(this.f40111c == null ? "null" : this.f40111c);
            sb.append(", vastAdUri=");
            sb.append(this.f40114f == null ? "null" : this.f40114f);
            sb.append(", mediaUrlList=");
            sb.append(this.f40117i == null ? "null" : this.f40117i.toString());
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static ArrayList<a> m26249a(String str, boolean z, String str2, boolean z2) {
        ArrayList<a> arrayList = new ArrayList<>();
        List<String> m26965a = C5672n.m26965a(C5665g.m26874a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Ad(?:(?: +|%20)id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)[\\s\\S]*?(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Ad(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34), str);
        if (m26965a.isEmpty()) {
            Logger.m26788d(f40107q, "No ad blocks detected, exiting");
            return arrayList;
        }
        String m26254c = m26254c(str);
        Iterator<String> it = m26965a.iterator();
        while (it.hasNext()) {
            a m26244a = m26244a(it.next(), z, str2);
            if (m26244a != null) {
                arrayList.add(m26244a);
                if (TextUtils.isEmpty(m26244a.m26286t()) && z2) {
                    m26244a.m26268d(m26254c);
                    Logger.m26788d(f40107q, "parse multiple - updating vast doc version to= ", m26254c);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private static String m26254c(String str) {
        return C5672n.m27005e(C5665g.m26873a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)VAST[^>]*version(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([0-9.]+)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)"), str);
    }

    /* renamed from: a */
    private static String m26247a(String str, String str2) throws UnsupportedEncodingException {
        if (!CreativeInfoManager.m25904a(str2, AdNetworkConfiguration.SHOULD_DECODE_AD_TAG_TWICE, false)) {
            return str;
        }
        if (str.contains("%25")) {
            String decode = URLDecoder.decode(str, Constants.ENCODING);
            Logger.m26788d(f40107q, "Decoding URL - url was decoded once");
            if (decode.contains("%25")) {
                String decode2 = URLDecoder.decode(decode, Constants.ENCODING);
                Logger.m26788d(f40107q, "Decoding URL - url was decoded twice");
                return decode2;
            }
            return decode;
        }
        return str;
    }

    /* renamed from: a */
    public static a m26244a(String str, boolean z, String str2) {
        String str3;
        String str4;
        String str5;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String m26254c = m26254c(str);
            Logger.m26788d(f40107q, "Vast document version: ", m26254c);
            if (m26209a(C5665g.m26874a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)((.*?)(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34), str, -1, z).isEmpty()) {
                Logger.m26788d(f40107q, "No ad blocks detected, exiting");
                return null;
            }
            List<String> a2 = m26209a(C5665g.m26874a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(Creative|Ad)(?:(?: +|%20)id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34), str, 2, z);
            if (a2.isEmpty()) {
                str3 = null;
            } else {
                String a3 = m26207a(a2.get(0), false);
                Logger.m26788d(f40107q, "Ad ID detected: ", a3);
                str3 = a3;
            }
            List<String> a4 = m26209a(C5665g.m26874a(m26206a("VASTAdTagURI"), 2), str, 1, z);
            if (!a4.isEmpty()) {
                str4 = m26248a(CreativeInfoManager.m25932e(str2), m26247a(C5669k.m26926g(m26207a(a4.get(0), z)), str2));
                Logger.printFullVerboseLog(f40107q, "Vast ad uri added to followed urls : ", str4);
                m26250a(new C5613f(str4));
            } else {
                str4 = null;
            }
            List<String> a5 = m26209a(C5665g.m26874a(m26206a("AdSystem"), 2), str, 1, z);
            if (!a5.isEmpty()) {
                str5 = m26207a(a5.get(0), false);
                Logger.m26788d(f40107q, "Ad system detected : ", str5);
            } else {
                str5 = null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = m26209a(C5665g.m26874a(m26206a("Impression"), 2), str, 1, z).iterator();
            while (it.hasNext()) {
                String replace = C5669k.m26926g(m26207a(it.next(), z)).replace("\\/", "/");
                arrayList.add(replace);
                Logger.m26788d(f40107q, "impression url identified : ", replace);
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            List<String> a6 = m26208a(C5665g.m26874a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Tracking(?:[\\s]|%20)event(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)([\\s\\S]*?)(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Tracking(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 2), str, 1, 2, z);
            for (int i = 0; i < a6.size(); i += 2) {
                a6.get(i);
                arrayList2.add(C5669k.m26926g(m26207a(a6.get(i + 1), z)));
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator<String> it2 = m26209a(C5665g.m26874a(m26206a("ClickTracking"), 2), str, 1, z).iterator();
            while (it2.hasNext()) {
                arrayList4.add(C5669k.m26926g(m26207a(it2.next(), z)));
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<String> it3 = m26209a(C5665g.m26874a(m26206a("CompanionClickTracking"), 2), str, 1, z).iterator();
            while (it3.hasNext()) {
                arrayList5.add(C5669k.m26926g(m26207a(it3.next(), z)));
            }
            if (str4 != null) {
                return m26243a(str4, str3, str5, arrayList, arrayList3, arrayList2, arrayList4, arrayList5, m26254c);
            }
            return m26245a(str, z, str, str3, str5, arrayList, arrayList3, arrayList2, arrayList4, arrayList5, m26254c);
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            Logger.m26790e(f40107q, "failed to parse vast data", th);
            return null;
        }
    }

    /* renamed from: a */
    private static a m26243a(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String str4) {
        if (str != null) {
            Logger.m26788d(f40107q, "vast ad uri detected: ", str);
            return new a(str2, str3, str, list, list2, list3, list4, list5, str4);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03ff  */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.safedk.android.analytics.brandsafety.creatives.C5615h.a m26245a(java.lang.String r35, boolean r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.util.List<java.lang.String> r40, java.util.List<java.lang.String> r41, java.util.List<java.lang.String> r42, java.util.List<java.lang.String> r43, java.util.List<java.lang.String> r44, java.lang.String r45) {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.C5615h.m26245a(java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.lang.String):com.safedk.android.analytics.brandsafety.creatives.h$a");
    }

    /* renamed from: a */
    private static void m26251a(String str, boolean z, List<String> list, Pattern pattern) {
        Iterator<String> it = m26209a(pattern, str, 1, z).iterator();
        while (it.hasNext()) {
            String m27027z = C5672n.m27027z(it.next());
            List<String> a2 = m26209a(m26210a(), m27027z, 1, z);
            if (!a2.isEmpty()) {
                m27027z = a2.get(0);
            }
            try {
                new URL(m27027z);
                list.add(m27027z);
            } catch (MalformedURLException e) {
                Logger.m26788d(f40107q, "resources inner text is malformed. cannot add this url to the resources list");
            }
        }
    }

    /* renamed from: b */
    public static boolean m26253b(String str) {
        return C5665g.m26874a("VAST.*/VAST", 34).matcher(str).find();
    }

    /* renamed from: a */
    public static void m26252a(String str, String[] strArr, String str2) {
        List<String> a2 = m26209a(C5665g.m26874a(m26206a("VASTAdTagURI"), 2), str, 1, true);
        if (!a2.isEmpty()) {
            String m26926g = C5669k.m26926g(m26207a(a2.get(0), true));
            Logger.printFullVerboseLog(f40107q, "Vast ad uri added to followed urls : ", m26926g);
            m26250a(new C5613f(m26248a(strArr, m26926g)));
        }
    }

    /* renamed from: a */
    private static String m26248a(String[] strArr, String str) {
        if (strArr != null && strArr.length > 0) {
            String m26908a = C5669k.m26908a(str, strArr);
            Logger.m26788d(f40107q, "Vast ad uri, query params removed : ", strArr);
            return m26908a;
        }
        return str;
    }

    /* renamed from: a */
    protected static void m26250a(C5616i c5616i) {
        f40106p.add(c5616i);
    }

    /* renamed from: a */
    protected static String m26246a(Pair<String, String> pair) {
        String[] split = ((String) pair.first).split("/");
        if (split.length > 1 && "video".equals(split[0])) {
            return split[1];
        }
        return null;
    }

    /* renamed from: j */
    public static Pattern m26255j() {
        return C5665g.m26874a(m26206a("VAST"), 2);
    }

    /* renamed from: k */
    public static Pattern m26256k() {
        return C5665g.m26874a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Creative[^s]?(?:id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([0-9]+)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))?.*?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)[\\s\\S]*?(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Creative(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 2);
    }
}

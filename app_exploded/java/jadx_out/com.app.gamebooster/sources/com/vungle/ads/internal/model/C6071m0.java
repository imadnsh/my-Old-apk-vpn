package com.vungle.ads.internal.model;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.ironsource.C5087k6;
import com.ironsource.C5126m4;
import com.vungle.ads.AdConfig;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Pair;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC11723kC0;
import p000.AbstractC13186t92;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8471xz;
import p000.C10428cG1;
import p000.C10908fC0;
import p000.C11411iI1;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8356wF;
import p000.C8726Bj0;
import p000.C9009Gp1;
import p000.IF1;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7592lC;
import p000.QB0;
import p000.QT0;
import p000.XD0;

/* renamed from: com.vungle.ads.internal.model.m0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6071m0 {
    public static final C6085p Companion = new C6085p();

    /* renamed from: a */
    public final List f42083a;

    /* renamed from: b */
    public final C6059j3 f42084b;

    /* renamed from: c */
    public Long f42085c;

    /* renamed from: d */
    public ConcurrentHashMap f42086d;

    /* renamed from: e */
    public Map f42087e;

    /* renamed from: f */
    public boolean f42088f;

    /* renamed from: g */
    public AdConfig f42089g;

    /* renamed from: h */
    public C6362u f42090h;

    /* renamed from: i */
    public String f42091i;

    public /* synthetic */ C6071m0(int i, List list, C6059j3 c6059j3, Long l, ConcurrentHashMap concurrentHashMap, Map map, boolean z, String str) {
        if ((i & 1) == 0) {
            this.f42083a = null;
        } else {
            this.f42083a = list;
        }
        if ((i & 2) == 0) {
            this.f42084b = null;
        } else {
            this.f42084b = c6059j3;
        }
        if ((i & 4) == 0) {
            this.f42085c = null;
        } else {
            this.f42085c = l;
        }
        if ((i & 8) == 0) {
            this.f42086d = new ConcurrentHashMap();
        } else {
            this.f42086d = concurrentHashMap;
        }
        if ((i & 16) == 0) {
            this.f42087e = new HashMap();
        } else {
            this.f42087e = map;
        }
        if ((i & 32) == 0) {
            this.f42088f = false;
        } else {
            this.f42088f = z;
        }
        this.f42089g = null;
        this.f42090h = null;
        if ((i & 64) == 0) {
            this.f42091i = null;
        } else {
            this.f42091i = str;
        }
    }

    /* renamed from: a */
    public static final void m27934a(C6071m0 c6071m0, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6071m0, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6071m0.f42083a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, new C1372Uh(C6110u.f42189a, 0), c6071m0.f42083a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6071m0.f42084b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C6137z1.f42244a, c6071m0.f42084b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6071m0.f42085c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, QT0.f12489a, c6071m0.f42085c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || !AbstractC10379bz0.m10859k(c6071m0.f42086d, new ConcurrentHashMap())) {
            XD0 mo3768b = IF1.f6249a.mo3768b(ConcurrentHashMap.class);
            C13488v12 c13488v12 = C13488v12.f58779a;
            interfaceC7592lC.mo3512k(c9009Gp1, 3, new C8356wF(mo3768b, new InterfaceC14014yF0[]{c13488v12, c13488v12}), c6071m0.f42086d);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || !AbstractC10379bz0.m10859k(c6071m0.f42087e, new HashMap())) {
            C13488v12 c13488v122 = C13488v12.f58779a;
            interfaceC7592lC.mo3512k(c9009Gp1, 4, new C8726Bj0(c13488v122, c13488v122, 1), c6071m0.f42087e);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6071m0.f42088f) {
            interfaceC7592lC.mo3511j(c9009Gp1, 5, c6071m0.f42088f);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6071m0.f42091i == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 6, C13488v12.f58779a, c6071m0.f42091i);
    }

    /* renamed from: A */
    public final String m27935A() {
        C6120w m27956i = m27956i();
        if (m27956i != null) {
            return m27956i.f42214a;
        }
        return null;
    }

    /* renamed from: B */
    public final void m27936B() {
        this.f42085c = Long.valueOf(System.currentTimeMillis());
    }

    /* renamed from: C */
    public final void m27937C() {
        this.f42088f = true;
    }

    /* renamed from: D */
    public final String m27938D() {
        C6050i m27958k = m27958k();
        if (m27958k != null) {
            return m27958k.f42031t;
        }
        return null;
    }

    /* renamed from: E */
    public final boolean m27939E() {
        C6050i m27958k = m27958k();
        return (m27958k != null ? AbstractC10379bz0.m10859k(m27958k.m27914m(), Boolean.TRUE) : false) && !m27972y();
    }

    /* renamed from: b */
    public final boolean m27949b() {
        Boolean bool;
        C6050i m27958k = m27958k();
        if (m27958k == null || (bool = m27958k.f42019h) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: c */
    public final C6050i m27950c() {
        return m27958k();
    }

    /* renamed from: d */
    public final int m27951d() {
        C6034f c6034f;
        Integer num;
        C6050i m27958k = m27958k();
        if (m27958k == null || (c6034f = m27958k.f42037z) == null || (num = c6034f.f41981a) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: e */
    public final String m27952e() {
        C6050i m27958k = m27958k();
        if (m27958k != null) {
            return m27958k.f42034w;
        }
        return null;
    }

    /* renamed from: f */
    public final C6059j3 m27953f() {
        return this.f42084b;
    }

    /* renamed from: g */
    public final C10908fC0 m27954g() {
        LinkedHashMap m27965r = m27965r();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : m27965r.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            AbstractC10379bz0.m10865q(str, "key");
            AbstractC11723kC0 m5934b = QB0.m5934b(str2);
            AbstractC10379bz0.m10865q(m5934b, "element");
        }
        return new C10908fC0(linkedHashMap);
    }

    /* renamed from: h */
    public final String m27955h() {
        C6050i m27958k = m27958k();
        if (m27958k != null) {
            return m27958k.f42012a;
        }
        return null;
    }

    /* renamed from: i */
    public final C6120w m27956i() {
        List list = this.f42083a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (C6120w) list.get(0);
    }

    /* renamed from: j */
    public final AdConfig m27957j() {
        return this.f42089g;
    }

    /* renamed from: k */
    public final C6050i m27958k() {
        C6120w m27956i = m27956i();
        if (m27956i != null) {
            return m27956i.f42215b;
        }
        return null;
    }

    /* renamed from: l */
    public final String m27959l() {
        C6050i m27958k = m27958k();
        if (m27958k != null) {
            return m27958k.f42014c;
        }
        return null;
    }

    /* renamed from: m */
    public final C6065l m27960m() {
        C6120w m27956i = m27956i();
        if (m27956i != null) {
            return m27956i.f42216c;
        }
        return null;
    }

    /* renamed from: n */
    public final String m27961n() {
        String str;
        C6050i m27958k = m27958k();
        return (m27958k == null || (str = m27958k.f42033v) == null) ? "unknown" : str;
    }

    /* renamed from: o */
    public final String m27962o() {
        C6135z c6135z;
        Map map;
        C6050i m27958k = m27958k();
        if (m27958k == null || (c6135z = m27958k.f42032u) == null || (map = c6135z.f42240a) == null) {
            return null;
        }
        return (String) map.get("OBSERVED_EXPERIMENTS");
    }

    /* renamed from: p */
    public final String m27963p() {
        return this.f42091i;
    }

    /* renamed from: q */
    public final C6362u m27964q() {
        return this.f42090h;
    }

    /* renamed from: r */
    public final LinkedHashMap m27965r() {
        C6135z c6135z;
        Map map;
        C6135z c6135z2;
        Map map2;
        C6050i m27958k = m27958k();
        if ((m27958k != null ? m27958k.f42032u : null) == null) {
            throw new IllegalArgumentException("Advertisement does not have MRAID Arguments!");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6050i m27958k2 = m27958k();
        if (m27958k2 != null && (c6135z2 = m27958k2.f42032u) != null && (map2 = c6135z2.f42240a) != null) {
            linkedHashMap.putAll(map2);
        }
        C6050i m27958k3 = m27958k();
        if (m27958k3 != null && (c6135z = m27958k3.f42032u) != null && (map = c6135z.f42241b) != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = ((C6080o) entry.getValue()).f42106a;
                if (str != null) {
                    linkedHashMap.put(entry.getKey(), str);
                }
            }
        }
        if (!this.f42086d.isEmpty()) {
            linkedHashMap.putAll(this.f42086d);
        }
        if (!this.f42087e.isEmpty()) {
            linkedHashMap.putAll(this.f42087e);
        }
        return linkedHashMap;
    }

    /* renamed from: s */
    public final String m27966s() {
        C6050i m27958k = m27958k();
        if (m27958k != null) {
            return m27958k.f42020i;
        }
        return null;
    }

    /* renamed from: t */
    public final String m27967t() {
        C6050i m27958k = m27958k();
        if (m27958k != null) {
            return m27958k.f42026o;
        }
        return null;
    }

    /* renamed from: u */
    public final C6056j0 m27968u() {
        C6050i m27958k = m27958k();
        if (m27958k != null) {
            return m27958k.f42008A;
        }
        return null;
    }

    /* renamed from: v */
    public final boolean m27969v() {
        C6050i m27958k = m27958k();
        if (m27958k == null) {
            return false;
        }
        Long l = this.f42085c;
        if (m27958k.f42016e != null && l != null) {
            if ((System.currentTimeMillis() - l.longValue()) / 1000 > (m27958k.f42016e != null ? Long.valueOf(r0.intValue()) : null).longValue()) {
                return true;
            }
        } else if (m27958k.f42015d != null) {
            if (System.currentTimeMillis() / 1000 > (m27958k.f42015d != null ? Long.valueOf(r0.intValue()) : null).longValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: w */
    public final boolean m27970w() {
        C6135z m27912k;
        Map m28068b;
        String str;
        C6050i m27958k = m27958k();
        return (m27958k == null || (m27912k = m27958k.m27912k()) == null || (m28068b = m27912k.m28068b()) == null || (str = (String) m28068b.get("AD_PODDING")) == null || !str.equalsIgnoreCase("true")) ? false : true;
    }

    /* renamed from: x */
    public final boolean m27971x() {
        Boolean bool;
        C6050i m27958k = m27958k();
        if (m27958k == null || (bool = m27958k.f42018g) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: y */
    public final boolean m27972y() {
        return AbstractC10379bz0.m10859k(m27938D(), "native");
    }

    /* renamed from: z */
    public final boolean m27973z() {
        C6023d0 c6023d0;
        C6041g0 c6041g0;
        Boolean bool;
        C6050i m27958k = m27958k();
        if (m27958k == null || (c6023d0 = m27958k.f42030s) == null || (c6041g0 = c6023d0.f41971a) == null || (bool = c6041g0.f41993a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public final List m27948b(String str, String str2, String str3) {
        Map m27913l;
        Map m27913l2;
        AbstractC10379bz0.m10865q(str, "event");
        C6050i m27958k = m27958k();
        if (m27958k != null && (m27913l2 = m27958k.m27913l()) != null && !m27913l2.containsKey(str)) {
            new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, AbstractC3234d.m17210a("Arbitrary tpat key: ", str)).setLogEntry$vungle_ads_release(this.f42090h).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        C6050i m27958k2 = m27958k();
        List list = (m27958k2 == null || (m27913l = m27958k2.m27913l()) == null) ? null : (List) m27913l.get(str);
        if (list != null && !list.isEmpty()) {
            switch (str.hashCode()) {
                case -2125915830:
                    if (str.equals("checkpoint.0")) {
                        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(m27932a(m27932a(m27932a((String) it.next(), "{{{remote_play}}}", String.valueOf(!this.f42088f)), "{{{carrier}}}", str2), "{{{vol}}}", str3));
                        }
                        return arrayList;
                    }
                    return list;
                case -747709511:
                    if (str.equals("video.length")) {
                        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(m27932a((String) it2.next(), "{{{vlen}}}", str2));
                        }
                        return arrayList2;
                    }
                    return list;
                case -132489083:
                    if (str.equals("ad.loadDuration")) {
                        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(m27932a((String) it3.next(), "{{{time_dl}}}", str2));
                        }
                        return arrayList3;
                    }
                    return list;
                case 1516630125:
                    if (str.equals("ad.close")) {
                        ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(m27932a(m27932a((String) it4.next(), "{{{dur}}}", str2), "{{{vol}}}", str3));
                        }
                        return arrayList4;
                    }
                    return list;
                case 1940309120:
                    if (str.equals("deeplink.click")) {
                        ArrayList arrayList5 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(m27932a((String) it5.next(), "{{{is_success}}}", str2));
                        }
                        return arrayList5;
                    }
                    return list;
                default:
                    return list;
            }
        }
        new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, AbstractC3234d.m17210a("Empty tpat key: ", str)).setLogEntry$vungle_ads_release(this.f42090h).logErrorNoReturnValue$vungle_ads_release();
        return null;
    }

    /* renamed from: a */
    public final int m27940a() {
        C6034f c6034f;
        Integer num;
        C6050i m27958k = m27958k();
        if (m27958k == null || (c6034f = m27958k.f42037z) == null || (num = c6034f.f41982b) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: a */
    public final void m27943a(AdConfig adConfig) {
        this.f42089g = adConfig;
    }

    /* renamed from: a */
    public final void m27944a(C6362u c6362u) {
        this.f42090h = c6362u;
    }

    /* renamed from: a */
    public final boolean m27947a(String str) {
        C6135z m27912k;
        Map m28067a;
        AbstractC10379bz0.m10865q(str, "failingUrl");
        if (!m27972y()) {
            C6050i m27958k = m27958k();
            if (AbstractC10379bz0.m10859k(m27958k != null ? m27958k.m27915n() : null, str)) {
                return true;
            }
        }
        C6050i m27958k2 = m27958k();
        if (m27958k2 == null || (m27912k = m27958k2.m27912k()) == null || (m28067a = m27912k.m28067a()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : m28067a.entrySet()) {
            if (AbstractC10379bz0.m10859k(((C6080o) entry.getValue()).m27981b(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    /* renamed from: a */
    public final ArrayList m27942a(File file) {
        C6135z m27912k;
        Map m28067a;
        C6050i m27958k;
        String m27915n;
        String m34972o;
        File parentFile;
        AbstractC10379bz0.m10865q(file, "dir");
        ArrayList arrayList = new ArrayList();
        Pair pair = null;
        if (!m27972y() && (m27958k = m27958k()) != null && (m27915n = m27958k.m27915n()) != null) {
            String str = AbstractC6357p.m28547a(m27915n) ? m27915n : null;
            if (str != null) {
                try {
                    String path = new URI(str).getPath();
                    AbstractC10379bz0.m10864p(path, "URI(url).path");
                    List m35613Y0 = AbstractC13814x12.m35613Y0(AbstractC13814x12.m35629o1(path, IOUtils.DIR_SEPARATOR_UNIX), new char[]{IOUtils.DIR_SEPARATOR_UNIX});
                    m34972o = m35613Y0.size() >= 2 ? AbstractC8207tz.m34802X0(AbstractC8207tz.m34821q1(2, m35613Y0), "_", null, null, null, 62) : "index.html";
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o instanceof C11411iI1) {
                    m34972o = null;
                }
                String str2 = (String) m34972o;
                if (str2 != null && (parentFile = file.getParentFile()) != null) {
                    pair = new Pair(str, new File(parentFile, str2));
                }
            }
        }
        if (pair != null) {
            String str3 = (String) pair.f51157a;
            File file2 = (File) pair.f51158b;
            this.f42091i = file2.getAbsolutePath();
            if (!file2.exists()) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("AdPayload", "No cacheable index file found, creating new one: " + file2);
                String absolutePath = file2.getAbsolutePath();
                AbstractC10379bz0.m10864p(absolutePath, "indexFile.absolutePath");
                arrayList.add(new C6010b("vmURL", str3, absolutePath, true));
            }
        }
        C6050i m27958k2 = m27958k();
        if (m27958k2 != null && (m27912k = m27958k2.m27912k()) != null && (m28067a = m27912k.m28067a()) != null) {
            for (Map.Entry entry : m28067a.entrySet()) {
                String str4 = (String) entry.getKey();
                C6080o c6080o = (C6080o) entry.getValue();
                String m27981b = c6080o.m27981b();
                if (m27981b != null && AbstractC6357p.m28547a(m27981b)) {
                    String absolutePath2 = new File(file, AbstractC6357p.m28541a(m27981b, c6080o.m27980a())).getAbsolutePath();
                    AbstractC10379bz0.m10864p(absolutePath2, C5087k6.c.f35394c);
                    arrayList.add(new C6010b(str4, m27981b, absolutePath2, m27972y() || !m27949b()));
                }
            }
        }
        if (arrayList.size() > 1) {
            AbstractC8471xz.m35964w0(arrayList, new C6066l0());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static /* synthetic */ List m27933a(C6071m0 c6071m0, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return c6071m0.m27948b(str, str2, null);
    }

    /* renamed from: a */
    public final void m27946a(String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(str2, "body");
        AbstractC10379bz0.m10865q(str3, "keepWatching");
        AbstractC10379bz0.m10865q(str4, AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
        if (str.length() > 0) {
            this.f42087e.put("INCENTIVIZED_TITLE_TEXT", str);
        }
        if (str2.length() > 0) {
            this.f42087e.put("INCENTIVIZED_BODY_TEXT", str2);
        }
        if (str3.length() > 0) {
            this.f42087e.put("INCENTIVIZED_CONTINUE_TEXT", str3);
        }
        if (str4.length() > 0) {
            this.f42087e.put("INCENTIVIZED_CLOSE_TEXT", str4);
        }
    }

    /* renamed from: a */
    public final int m27941a(Boolean bool) {
        Integer m27909h;
        int intValue;
        Integer m27910i;
        if (AbstractC10379bz0.m10859k(bool, Boolean.TRUE)) {
            C6050i m27958k = m27958k();
            if (m27958k == null || (m27910i = m27958k.m27910i()) == null) {
                return 0;
            }
            intValue = m27910i.intValue();
        } else {
            C6050i m27958k2 = m27958k();
            if (m27958k2 == null || (m27909h = m27958k2.m27909h()) == null) {
                return 0;
            }
            intValue = m27909h.intValue();
        }
        return intValue * 1000;
    }

    /* renamed from: a */
    public static String m27932a(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "";
        }
        String quote = Pattern.quote(str2);
        AbstractC10379bz0.m10864p(quote, "quote(oldValue)");
        return new C10428cG1(quote).m11019e(str, new C6061k0(str3));
    }

    /* renamed from: a */
    public final synchronized void m27945a(File file, String str) {
        AbstractC10379bz0.m10865q(str, "adIdentifier");
        AbstractC10379bz0.m10865q(file, "localFile");
        if (file.exists()) {
            ConcurrentHashMap concurrentHashMap = this.f42086d;
            StringBuilder m17298a = AbstractC3251l.m17298a("file://");
            m17298a.append(file.getAbsolutePath());
            concurrentHashMap.put(str, m17298a.toString());
        }
    }
}

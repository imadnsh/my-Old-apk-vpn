package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2784n;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xml.sax.SAXException;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.c4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2547c4 {

    /* renamed from: a */
    private final C2782l f23402a;

    /* renamed from: b */
    private final C2803p f23403b;

    /* renamed from: c */
    private final C2769a f23404c;

    /* renamed from: d */
    private final String f23405d;

    /* renamed from: e */
    private String f23406e;

    /* renamed from: f */
    private byte[] f23407f;

    /* renamed from: g */
    private List f23408g;

    /* renamed from: h */
    private List f23409h;

    /* renamed from: i */
    private List f23410i;

    /* renamed from: j */
    private List f23411j;

    /* renamed from: k */
    private final Object f23412k = new Object();

    /* renamed from: l */
    private volatile boolean f23413l;

    /* renamed from: com.applovin.impl.c4$a */
    public interface a {
        /* renamed from: a */
        void mo11988a(int i);
    }

    /* renamed from: com.applovin.impl.c4$b */
    public static class b {

        /* renamed from: a */
        final String f23414a;

        /* renamed from: b */
        final String f23415b;

        /* renamed from: c */
        final String f23416c;

        /* renamed from: d */
        final boolean f23417d;

        public b(String str, String str2, String str3, boolean z) {
            this.f23414a = str;
            this.f23415b = str2;
            this.f23416c = str3;
            this.f23417d = z;
        }
    }

    /* renamed from: com.applovin.impl.c4$c */
    public static class c {

        /* renamed from: a */
        final C2547c4 f23418a;

        /* renamed from: b */
        final b f23419b;

        /* renamed from: c */
        final a f23420c;

        /* renamed from: d */
        volatile boolean f23421d = false;

        public c(C2547c4 c2547c4, b bVar, a aVar) {
            this.f23418a = c2547c4;
            this.f23419b = bVar;
            this.f23420c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m11989a() {
            this.f23421d = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m11991b() {
            if (this.f23421d || this.f23418a.f23413l) {
                return;
            }
            C2782l c2782l = this.f23418a.f23402a;
            C2769a c2769a = this.f23418a.f23404c;
            C2784n m14624I = c2782l.m14624I();
            File m14836a = m14624I.m14836a(AbstractC2817t7.m15152a(Uri.parse(this.f23419b.f23414a), c2769a.getCachePrefix(), c2782l), C2782l.m14609p());
            if (m14836a == null) {
                this.f23418a.m11970a("create_cached_file_for_segment");
                if (this.f23419b.f23417d) {
                    this.f23418a.f23413l = true;
                    this.f23420c.mo11988a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
                    return;
                }
                return;
            }
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) c2769a);
            int m14835a = m14624I.m14835a(this.f23419b.f23414a, c2769a);
            b bVar = this.f23419b;
            if (m14624I.m14845a(m14836a, bVar.f23414a, bVar.f23415b, c2769a.m14338V(), m14835a, this.f23419b.f23416c, m12719a)) {
                return;
            }
            C2803p unused = this.f23418a.f23403b;
            if (C2803p.m15039a()) {
                C2803p c2803p = this.f23418a.f23403b;
                StringBuilder sb = new StringBuilder("Failed to cache ");
                sb.append(this.f23419b.f23417d ? "required" : "optional");
                sb.append(" segment: ");
                sb.append(this.f23419b.f23414a);
                sb.append(" range: ");
                sb.append(this.f23419b.f23415b);
                c2803p.m15053b("MpdManager", sb.toString());
            }
            if (this.f23419b.f23417d) {
                this.f23418a.f23413l = true;
                this.f23420c.mo11988a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
            }
        }
    }

    public C2547c4(C2769a c2769a, String str, C2782l c2782l) {
        this.f23404c = c2769a;
        this.f23405d = str;
        this.f23402a = c2782l;
        this.f23403b = c2782l.m14635Q();
    }

    /* renamed from: e */
    public String m11986e() {
        return this.f23406e;
    }

    /* renamed from: f */
    public boolean m11987f() {
        String m15152a = AbstractC2817t7.m15152a(Uri.parse(this.f23405d), this.f23404c.getCachePrefix(), this.f23402a);
        this.f23406e = AbstractC8323vk.m35202m("sdk://", m15152a);
        C2784n m14624I = this.f23402a.m14624I();
        File m14836a = m14624I.m14836a(m15152a, C2782l.m14609p());
        if (m14836a == null) {
            return false;
        }
        String m14855f = m14624I.m14855f(m14836a);
        if (TextUtils.isEmpty(m14855f)) {
            return false;
        }
        this.f23407f = m14855f.replace(AbstractC5606d.f39678u, "sdk://").getBytes(StandardCharsets.UTF_8);
        return true;
    }

    /* renamed from: b */
    public void m11982b() {
        if (C2803p.m15039a()) {
            this.f23403b.m15050a("MpdManager", "Caching required MPD segments...");
        }
        m11973a(this.f23408g, this.f23409h);
        if (C2803p.m15039a()) {
            this.f23403b.m15050a("MpdManager", "Finished caching required MPD segments");
        }
    }

    /* renamed from: c */
    public void m11984c(String str, a aVar) {
        a aVar2 = aVar;
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34601s(new StringBuilder("Parsing MPD manifest: "), this.f23405d, this.f23403b, "MpdManager");
        }
        String m11967a = m11967a(str, aVar);
        if (m11967a == null) {
            return;
        }
        try {
            C2818t8 m15246b = C2828u8.m15369a(m11967a, this.f23402a).m15246b("Period");
            if (m15246b == null) {
                m11977b("missing_period", aVar2);
                return;
            }
            List<C2818t8> m15244a = m15246b.m15244a("AdaptationSet");
            if (CollectionUtils.isEmpty(m15244a)) {
                m11977b("missing_adaptation_set", aVar2);
                return;
            }
            int m14250m1 = this.f23404c.m14250m1();
            for (C2818t8 c2818t8 : m15244a) {
                C2818t8 m15246b2 = c2818t8.m15246b("Representation");
                if (m15246b2 == null) {
                    m11977b("missing_representation", aVar2);
                    return;
                }
                C2818t8 m15248c = m15246b2.m15248c("SegmentList");
                if (m15248c == null) {
                    m11977b("missing_segment_list", aVar2);
                    return;
                }
                List m11968a = m11968a(m15248c);
                if (CollectionUtils.isEmpty(m11968a)) {
                    m11977b("empty_segment_list", aVar2);
                    return;
                }
                C2818t8 m15248c2 = m15246b2.m15248c("BaseURL");
                String m15250d = m15248c2 != null ? m15248c2.m15250d() : null;
                if (TextUtils.isEmpty(m15250d)) {
                    m11977b("missing_base_url", aVar2);
                    return;
                }
                int size = ((m11968a.size() * m14250m1) + 99) / 100;
                String str2 = (String) c2818t8.m15245a().get("contentType");
                String str3 = (String) m15246b2.m15245a().get("mimeType");
                boolean z = "video".equals(str2) || (str3 != null && str3.startsWith("video"));
                if (C2803p.m15039a()) {
                    C2803p c2803p = this.f23403b;
                    StringBuilder sb = new StringBuilder("Creating ");
                    sb.append(m11968a.size());
                    sb.append(" ");
                    AbstractC8323vk.m35208s(size, z ? "video" : "audio", " segment download operations (", " required, ", sb);
                    sb.append(m11968a.size() - size);
                    sb.append(" optional), baseUrl = ");
                    sb.append(m15250d);
                    c2803p.m15050a("MpdManager", sb.toString());
                }
                String str4 = m15250d;
                boolean z2 = z;
                m11971a(str4, m11968a.subList(0, size), z2, true, str, aVar2);
                aVar2 = aVar;
                m11971a(str4, m11968a.subList(size, m11968a.size()), z2, false, str, aVar2);
            }
        } catch (SAXException e) {
            this.f23402a.m14617E().m14049a("MpdManager", "parseManifest", e);
            aVar2.mo11988a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
        }
    }

    /* renamed from: d */
    public byte[] m11985d() {
        return this.f23407f;
    }

    /* renamed from: a */
    public void m11980a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.f23412k) {
            try {
                arrayList = !CollectionUtils.isEmpty(this.f23410i) ? new ArrayList(this.f23410i) : null;
                arrayList2 = CollectionUtils.isEmpty(this.f23411j) ? null : new ArrayList(this.f23411j);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (C2803p.m15039a()) {
            this.f23403b.m15050a("MpdManager", "Caching optional MPD segments...");
        }
        m11973a(arrayList, arrayList2);
        if (C2803p.m15039a()) {
            this.f23403b.m15050a("MpdManager", "Finished caching optional MPD segments");
        }
    }

    /* renamed from: b */
    private void m11977b(String str, a aVar) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", this.f23405d);
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str, hashMap);
        hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) this.f23404c));
        this.f23402a.m14683g().m12568d(C2595h2.f24278W, hashMap);
        aVar.mo11988a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
    }

    /* renamed from: a */
    public byte[] m11981a(String str, String str2) {
        Context m14609p = C2782l.m14609p();
        C2784n m14624I = this.f23402a.m14624I();
        String m15152a = AbstractC2817t7.m15152a(Uri.parse(str), this.f23404c.getCachePrefix(), this.f23402a);
        File m14836a = m14624I.m14836a(m15152a, m14609p);
        if (m14836a == null) {
            if (C2803p.m15039a()) {
                this.f23403b.m15053b("MpdManager", "Failed to get cached file for segment: " + str);
            }
            return null;
        }
        if (C2803p.m15039a()) {
            this.f23403b.m15050a("MpdManager", AbstractC9327Mm1.m4812s("Serving segment: ", str, " range: ", str2));
        }
        if (m14624I.m14845a(m14836a, str, str2, this.f23404c.m14338V(), m14624I.m14835a(str, this.f23404c), (String) null, AbstractC2615j2.m12719a((AppLovinAdImpl) this.f23404c))) {
            return m14624I.m14853d(m14624I.m14842a(m15152a, str2), m14609p);
        }
        return null;
    }

    /* renamed from: a */
    private String m11967a(String str, a aVar) {
        C2784n m14624I = this.f23402a.m14624I();
        byte[] m14847a = m14624I.m14847a(this.f23405d, this.f23404c.m14338V(), str, AbstractC2615j2.m12719a((AppLovinAdImpl) this.f23404c));
        if (m14847a == null) {
            if (C2803p.m15039a()) {
                this.f23403b.m15053b("MpdManager", "Failed to download MPD: " + this.f23405d);
            }
            aVar.mo11988a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
            return null;
        }
        if (C2803p.m15039a()) {
            this.f23403b.m15050a("MpdManager", "Successfully downloaded MPD");
        }
        Charset charset = StandardCharsets.UTF_8;
        String str2 = new String(m14847a, charset);
        if (TextUtils.isEmpty(str2)) {
            if (C2803p.m15039a()) {
                this.f23403b.m15053b("MpdManager", "Failed to read MPD data: " + this.f23405d);
            }
            aVar.mo11988a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES);
            return null;
        }
        this.f23407f = str2.replace(AbstractC5606d.f39678u, "sdk://").getBytes(charset);
        String m15152a = AbstractC2817t7.m15152a(Uri.parse(this.f23405d), this.f23404c.getCachePrefix(), this.f23402a);
        String m35202m = AbstractC8323vk.m35202m("sdk://", m15152a);
        C2769a c2769a = this.f23404c;
        c2769a.m14240d(StringUtils.replace(c2769a.m14245h1(), this.f23405d, m35202m));
        this.f23406e = m35202m;
        if (((Boolean) this.f23402a.m14652a(C2548c5.f23648c1)).booleanValue()) {
            File m14836a = m14624I.m14836a(m15152a, C2782l.m14609p());
            if (m14836a != null) {
                m14624I.m14846a((InputStream) new ByteArrayInputStream(m14847a), m14836a, true);
                return str2;
            }
            if (C2803p.m15039a()) {
                this.f23403b.m15053b("MpdManager", "Failed to create cached file for MPD: " + this.f23405d);
            }
        }
        return str2;
    }

    /* renamed from: c */
    public void m11983c() {
        if (C2803p.m15039a()) {
            this.f23403b.m15050a("MpdManager", "Cancelling MPD segment caching...");
        }
        this.f23413l = true;
        synchronized (this.f23412k) {
            m11972a(this.f23410i);
            m11972a(this.f23411j);
        }
    }

    /* renamed from: a */
    private List m11968a(C2818t8 c2818t8) {
        ArrayList arrayList = new ArrayList();
        C2818t8 m15248c = c2818t8.m15248c("Initialization");
        if (m15248c != null) {
            String str = (String) m15248c.m15245a().get("range");
            if (StringUtils.isValidString(str)) {
                arrayList.add(str);
            }
        }
        Iterator it = c2818t8.m15244a("SegmentURL").iterator();
        while (it.hasNext()) {
            String str2 = (String) ((C2818t8) it.next()).m15245a().get("mediaRange");
            if (StringUtils.isValidString(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m11971a(String str, List list, boolean z, boolean z2, String str2, a aVar) {
        if (TextUtils.isEmpty(str) || CollectionUtils.isEmpty(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new c(this, new b(str, (String) it.next(), str2, z2), aVar));
        }
        if (z) {
            if (z2) {
                this.f23408g = arrayList;
                return;
            }
            synchronized (this.f23412k) {
                this.f23410i = arrayList;
            }
            return;
        }
        if (z2) {
            this.f23409h = arrayList;
            return;
        }
        synchronized (this.f23412k) {
            this.f23411j = arrayList;
        }
    }

    /* renamed from: a */
    private void m11973a(List list, List list2) {
        int size = list != null ? list.size() : 0;
        int size2 = list2 != null ? list2.size() : 0;
        int max = Math.max(size, size2);
        for (int i = 0; i < max && !this.f23413l; i++) {
            if (i < size) {
                ((c) list.get(i)).m11991b();
            }
            if (i < size2) {
                ((c) list2.get(i)).m11991b();
            }
        }
    }

    /* renamed from: a */
    private void m11972a(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m11989a();
        }
        list.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11970a(String str) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", this.f23405d);
        hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) this.f23404c));
        this.f23402a.m14617E().m12564a(C2595h2.f24283Y0, str, hashMap);
    }
}

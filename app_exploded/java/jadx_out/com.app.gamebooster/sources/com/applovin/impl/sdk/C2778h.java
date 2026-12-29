package com.applovin.impl.sdk;

import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2644m1;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5192n4;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p000.AbstractC8432xM;

/* renamed from: com.applovin.impl.sdk.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2778h {

    /* renamed from: a */
    private final Map f25650a = new HashMap();

    /* renamed from: b */
    private final Object f25651b = new Object();

    /* renamed from: c */
    private final Map f25652c = new HashMap();

    /* renamed from: d */
    private final Object f25653d = new Object();

    /* renamed from: com.applovin.impl.sdk.h$b */
    public static class b {

        /* renamed from: a */
        private long f25654a;

        /* renamed from: b */
        private final JSONObject f25655b;

        /* renamed from: c */
        private final ArrayDeque f25656c;

        /* renamed from: b */
        public String m14516b() {
            return JsonUtils.getString(this.f25655b, "bcode", "");
        }

        /* renamed from: c */
        public c m14517c() {
            return (c) this.f25656c.getLast();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AdInfo{states='");
            sb.append(this.f25656c.toString());
            sb.append("', adUnitId='");
            sb.append(m14512a("ad_unit_id"));
            sb.append("', format='");
            sb.append(m14512a("ad_format"));
            sb.append("', adapterName='");
            sb.append(m14512a(BrandSafetyEvent.f40617ad));
            sb.append("', adapterClass='");
            sb.append(m14512a("adapter_class"));
            sb.append("', adapterVersion='");
            sb.append(m14512a("adapter_version"));
            sb.append("', bCode='");
            sb.append(m14516b());
            sb.append("', creativeId='");
            sb.append(m14512a("creative_id"));
            sb.append("', updated=");
            return AbstractC8432xM.m35721g(sb, this.f25654a, '}');
        }

        private b(AbstractC2546c3 abstractC2546c3, c cVar) {
            JSONObject jSONObject = new JSONObject();
            this.f25655b = jSONObject;
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f25656c = arrayDeque;
            m14514a(cVar);
            JsonUtils.putString(jSONObject, "ad_unit_id", abstractC2546c3.getAdUnitId());
            JsonUtils.putString(jSONObject, "ad_format", abstractC2546c3.getFormat().getLabel());
            JsonUtils.putString(jSONObject, BrandSafetyEvent.f40617ad, abstractC2546c3.m13572c());
            JsonUtils.putString(jSONObject, "adapter_class", abstractC2546c3.m13568b());
            JsonUtils.putString(jSONObject, "adapter_version", abstractC2546c3.m11916A());
            JsonUtils.putString(jSONObject, "bcode", abstractC2546c3.m11918C());
            JsonUtils.putString(jSONObject, "creative_id", abstractC2546c3.getCreativeId());
            JsonUtils.putString(jSONObject, "operation", arrayDeque.toString());
        }

        /* renamed from: a */
        public JSONObject m14515a() {
            return this.f25655b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14514a(c cVar) {
            this.f25654a = System.currentTimeMillis();
            this.f25656c.add(cVar);
            JsonUtils.putString(this.f25655b, "operation", cVar.toString());
        }

        /* renamed from: a */
        private String m14512a(String str) {
            return JsonUtils.getString(this.f25655b, str, "");
        }
    }

    /* renamed from: com.applovin.impl.sdk.h$c */
    public enum c {
        LOADING("loading"),
        LOAD("load"),
        SHOW("show"),
        HIDE("hide"),
        CLICK(C5192n4.f36676d),
        DESTROY("destroy"),
        SHOW_ERROR("show_error");


        /* renamed from: a */
        private final String f25665a;

        c(String str) {
            this.f25665a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f25665a;
        }
    }

    /* renamed from: com.applovin.impl.sdk.h$d */
    public interface d {
        /* renamed from: a */
        void mo14430a(b bVar);
    }

    public C2778h() {
        m14508a();
    }

    /* renamed from: b */
    private Set m14507b(c cVar) {
        HashSet hashSet;
        synchronized (this.f25651b) {
            hashSet = new HashSet(m14505a(cVar));
        }
        return hashSet;
    }

    /* renamed from: a */
    public void m14509a(AbstractC2546c3 abstractC2546c3, c cVar) {
        synchronized (this.f25653d) {
            try {
                String m11918C = abstractC2546c3.m11918C();
                b bVar = (b) this.f25652c.get(m11918C);
                if (bVar == null) {
                    if (cVar == c.DESTROY) {
                        return;
                    }
                    bVar = new b(abstractC2546c3, cVar);
                    this.f25652c.put(m11918C, bVar);
                } else if (bVar.m14517c() == cVar) {
                    return;
                } else {
                    bVar.m14514a(cVar);
                }
                if (cVar == c.DESTROY) {
                    this.f25652c.remove(m11918C);
                }
                m14506a(bVar, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14508a() {
        synchronized (this.f25651b) {
            try {
                for (c cVar : c.values()) {
                    this.f25650a.put(cVar, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14511a(d dVar, Set set) {
        synchronized (this.f25651b) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    m14505a((c) it.next()).add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14510a(d dVar) {
        synchronized (this.f25651b) {
            try {
                Iterator it = this.f25650a.keySet().iterator();
                while (it.hasNext()) {
                    m14505a((c) it.next()).remove(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private Set m14505a(c cVar) {
        synchronized (this.f25651b) {
            try {
                Set set = (Set) this.f25650a.get(cVar);
                if (AbstractC2644m1.m12973a(set)) {
                    return set;
                }
                return new HashSet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m14506a(b bVar, c cVar) {
        Iterator it = m14507b(cVar).iterator();
        while (it.hasNext()) {
            ((d) it.next()).mo14430a(bVar);
        }
    }
}

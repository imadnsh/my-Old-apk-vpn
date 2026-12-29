package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.C2703o3;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.mediation.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2682g {

    /* renamed from: b */
    private final C2782l f25051b;

    /* renamed from: c */
    private final C2803p f25052c;

    /* renamed from: a */
    private final Map f25050a = Collections.synchronizedMap(new HashMap(16));

    /* renamed from: d */
    private final Object f25053d = new Object();

    /* renamed from: e */
    private final Map f25054e = new HashMap();

    /* renamed from: f */
    private final Set f25055f = new HashSet();

    /* renamed from: g */
    private final Object f25056g = new Object();

    /* renamed from: h */
    private final Set f25057h = new HashSet();

    /* renamed from: com.applovin.impl.mediation.g$a */
    public static class a {

        /* renamed from: a */
        private final String f25058a;

        /* renamed from: b */
        private final String f25059b;

        /* renamed from: c */
        private final MaxAdFormat f25060c;

        /* renamed from: d */
        private final JSONObject f25061d;

        public a(String str, String str2, AbstractC2546c3 abstractC2546c3, C2782l c2782l) {
            this.f25058a = str;
            this.f25059b = str2;
            JSONObject jSONObject = new JSONObject();
            this.f25061d = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(jSONObject, "operation", str2);
            if (abstractC2546c3 == null) {
                this.f25060c = null;
            } else {
                this.f25060c = abstractC2546c3.getFormat();
                JsonUtils.putString(jSONObject, "format", abstractC2546c3.getFormat().getLabel());
            }
        }

        /* renamed from: a */
        public JSONObject m13377a() {
            return this.f25061d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f25058a.equals(aVar.f25058a) || !this.f25059b.equals(aVar.f25059b)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.f25060c;
            MaxAdFormat maxAdFormat2 = aVar.f25060c;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public int hashCode() {
            int m34585c = AbstractC13186t92.m34585c(this.f25058a.hashCode() * 31, 31, this.f25059b);
            MaxAdFormat maxAdFormat = this.f25060c;
            return m34585c + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.f25058a + "', operationTag='" + this.f25059b + "', format=" + this.f25060c + '}';
        }
    }

    public C2682g(C2782l c2782l) {
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f25051b = c2782l;
        this.f25052c = c2782l.m14635Q();
    }

    /* renamed from: a */
    public Collection m13373a() {
        ArrayList arrayList;
        synchronized (this.f25056g) {
            try {
                arrayList = new ArrayList(this.f25057h.size());
                Iterator it = this.f25057h.iterator();
                while (it.hasNext()) {
                    arrayList.add(((a) it.next()).m13377a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Collection m13375b() {
        Set unmodifiableSet;
        synchronized (this.f25053d) {
            unmodifiableSet = Collections.unmodifiableSet(this.f25055f);
        }
        return unmodifiableSet;
    }

    /* renamed from: c */
    public Collection m13376c() {
        Set unmodifiableSet;
        synchronized (this.f25053d) {
            try {
                HashSet hashSet = new HashSet(this.f25054e.size());
                Iterator it = this.f25054e.values().iterator();
                while (it.hasNext()) {
                    hashSet.add(((Class) it.next()).getName());
                }
                unmodifiableSet = Collections.unmodifiableSet(hashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
        return unmodifiableSet;
    }

    /* renamed from: a */
    public C2683h m13371a(C2703o3 c2703o3) {
        return m13372a(c2703o3, false);
    }

    /* renamed from: a */
    public C2683h m13372a(C2703o3 c2703o3, boolean z) {
        Class m13370a;
        C2683h c2683h;
        if (c2703o3 != null) {
            String m13572c = c2703o3.m13572c();
            String m13568b = c2703o3.m13568b();
            if (TextUtils.isEmpty(m13572c)) {
                if (C2803p.m15039a()) {
                    this.f25052c.m15053b("MediationAdapterManager", "No adapter name provided for " + m13568b + ", not loading the adapter ");
                }
                return null;
            }
            if (TextUtils.isEmpty(m13568b)) {
                if (C2803p.m15039a()) {
                    this.f25052c.m15053b("MediationAdapterManager", "Unable to find default className for '" + m13572c + "'");
                }
                return null;
            }
            if (z && (c2683h = (C2683h) this.f25050a.get(m13568b)) != null) {
                return c2683h;
            }
            synchronized (this.f25053d) {
                try {
                    if (!this.f25055f.contains(m13568b)) {
                        if (this.f25054e.containsKey(m13568b)) {
                            m13370a = (Class) this.f25054e.get(m13568b);
                        } else {
                            m13370a = m13370a(m13568b);
                            if (m13370a == null) {
                                if (C2803p.m15039a()) {
                                    this.f25052c.m15057k("MediationAdapterManager", "Adapter " + m13572c + " could not be loaded, class " + m13568b + " not found");
                                }
                                this.f25055f.add(m13568b);
                                return null;
                            }
                        }
                        C2683h m13369a = m13369a(c2703o3, m13370a, z);
                        if (m13369a != null) {
                            if (C2803p.m15039a()) {
                                this.f25052c.m15050a("MediationAdapterManager", "Loaded " + m13572c);
                            }
                            this.f25054e.put(m13568b, m13370a);
                            if (z) {
                                this.f25050a.put(c2703o3.m13568b(), m13369a);
                            }
                            return m13369a;
                        }
                        if (C2803p.m15039a()) {
                            this.f25052c.m15053b("MediationAdapterManager", "Failed to load " + m13572c);
                        }
                        this.f25055f.add(m13568b);
                        return null;
                    }
                    if (C2803p.m15039a()) {
                        this.f25052c.m15050a("MediationAdapterManager", "Not attempting to load " + m13572c + " due to prior errors");
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException("No adapter spec specified");
    }

    /* renamed from: a */
    public void m13374a(String str, String str2, AbstractC2546c3 abstractC2546c3) {
        synchronized (this.f25056g) {
            try {
                this.f25051b.m14635Q();
                if (C2803p.m15039a()) {
                    this.f25051b.m14635Q().m15053b("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
                }
                this.f25057h.add(new a(str, str2, abstractC2546c3, this.f25051b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private C2683h m13369a(C2703o3 c2703o3, Class cls, boolean z) {
        try {
            return new C2683h(c2703o3, (MediationAdapterBase) cls.getConstructor(AppLovinSdk.class).newInstance(this.f25051b.m14611A0()), z, this.f25051b);
        } catch (Throwable th) {
            C2803p.m15043c("MediationAdapterManager", "Failed to load adapter: " + c2703o3, th);
            return null;
        }
    }

    /* renamed from: a */
    private Class m13370a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return cls.asSubclass(MaxAdapter.class);
            }
            C2803p.m15046h("MediationAdapterManager", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}

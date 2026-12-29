package com.applovin.impl;

import com.applovin.impl.C2842w3;
import com.applovin.impl.C2851x3;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import io.sentry.util.C7391g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.C10868ey2;

/* renamed from: com.applovin.impl.y3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2860y3 {

    /* renamed from: d */
    private static final HashMap f26376d = new HashMap();

    /* renamed from: e */
    private static final Object f26377e = new Object();

    /* renamed from: f */
    private static final HashMap f26378f = new HashMap();

    /* renamed from: g */
    private static final Object f26379g = new Object();

    /* renamed from: h */
    private static final HashMap f26380h = new LinkedHashMap();

    /* renamed from: i */
    private static final Object f26381i = new Object();

    /* renamed from: a */
    private final C2782l f26382a;

    /* renamed from: b */
    private final JSONObject f26383b = m15783a(AbstractC2833v3.f26154E8);

    /* renamed from: c */
    private final JSONObject f26384c = m15783a(AbstractC2833v3.f26152D8);

    public C2860y3(C2782l c2782l) {
        this.f26382a = c2782l;
        m15785a((String) C2578f5.m12269a(C2568e5.f23997K, (Object) null, C2782l.m14609p()), C2851x3.a.AD_UNIT_ID);
        m15785a((String) C2578f5.m12269a(C2568e5.f23998L, (Object) null, C2782l.m14609p()), C2851x3.a.AD_FORMAT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ Long m15777a(Long l, Long l2) {
        return l;
    }

    /* renamed from: a */
    private JSONObject m15783a(C2548c5 c2548c5) {
        return JsonUtils.jsonObjectFromJsonString((String) this.f26382a.m14652a(c2548c5), new JSONObject());
    }

    /* renamed from: b */
    private Map m15789b(C2842w3 c2842w3, C2851x3 c2851x3, C2842w3.b bVar) {
        if (!m15786a(c2842w3, c2851x3, bVar) || !m15791b(c2842w3, c2851x3)) {
            return null;
        }
        String m15657b = c2851x3.m15657b();
        HashMap m15780a = m15780a(c2851x3.m15656a());
        Object m15788b = m15788b(c2851x3.m15656a());
        HashMap hashMap = new HashMap();
        synchronized (m15788b) {
            try {
                if (c2851x3 instanceof C2823u3) {
                    m15784a((C2823u3) c2851x3, m15780a);
                }
                HashMap hashMap2 = (HashMap) m15780a.get(m15657b);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    m15780a.put(m15657b, hashMap2);
                }
                Iterator it = c2842w3.m15498b().iterator();
                while (it.hasNext()) {
                    String m15500b = ((C2842w3.a) it.next()).m15500b();
                    HashMap hashMap3 = (HashMap) hashMap2.get(m15500b);
                    if (hashMap3 == null) {
                        hashMap3 = new HashMap();
                        hashMap2.put(m15500b, hashMap3);
                    }
                    Object mo15501a = bVar.mo15501a(hashMap3.get(c2842w3));
                    hashMap3.put(c2842w3, mo15501a);
                    hashMap.put(m15500b, mo15501a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2842w3.m15496a(C2842w3.a.INSTALL)) {
            m15790b(c2851x3);
        }
        return hashMap;
    }

    /* renamed from: c */
    private C2568e5 m15792c(C2851x3.a aVar) {
        if (aVar == C2851x3.a.AD_UNIT_ID) {
            return C2568e5.f23997K;
        }
        if (aVar == C2851x3.a.AD_FORMAT) {
            return C2568e5.f23998L;
        }
        return null;
    }

    /* renamed from: a */
    public Map m15795a(C2842w3 c2842w3, C2851x3 c2851x3) {
        return m15789b(c2842w3, c2851x3, new C10868ey2(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ Long m15776a(Long l) {
        return Long.valueOf(l != null ? 1 + l.longValue() : 1L);
    }

    /* renamed from: a */
    public void m15796a(C2842w3 c2842w3, C2851x3 c2851x3, Long l) {
        m15789b(c2842w3, c2851x3, new C7391g(l, 11));
    }

    /* renamed from: a */
    public Map m15794a(C2842w3 c2842w3, C2851x3.a aVar) {
        return m15782a(c2842w3, aVar, C2842w3.a.SESSION);
    }

    /* renamed from: a */
    private Map m15782a(C2842w3 c2842w3, C2851x3.a aVar, C2842w3.a aVar2) {
        HashMap m15780a = m15780a(aVar);
        Object m15788b = m15788b(aVar);
        HashMap hashMap = new HashMap();
        synchronized (m15788b) {
            try {
                for (String str : m15780a.keySet()) {
                    HashMap hashMap2 = (HashMap) m15780a.get(str);
                    String m15500b = aVar2.m15500b();
                    if (hashMap2 != null && hashMap2.containsKey(m15500b)) {
                        HashMap hashMap3 = (HashMap) hashMap2.get(m15500b);
                        if (aVar == C2851x3.a.AD) {
                            hashMap.put(C2693n3.m13508a(str).m13511b(), hashMap3.get(c2842w3));
                        } else {
                            hashMap.put(str, hashMap3.get(c2842w3));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m15784a(C2823u3 c2823u3, Map map) {
        MaxAdFormat m13509a = c2823u3.m15282c().m13509a();
        Integer integer = JsonUtils.getInteger(this.f26384c, m13509a.getLabel(), null);
        if (integer == null) {
            return;
        }
        Iterator it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (C2693n3.m13508a((String) it.next()).m13509a().equals(m13509a)) {
                i++;
            }
        }
        if (i < integer.intValue()) {
            return;
        }
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext() && i >= integer.intValue()) {
            if (C2693n3.m13508a((String) ((Map.Entry) it2.next()).getKey()).m13509a().equals(m13509a)) {
                it2.remove();
                i--;
            }
        }
    }

    /* renamed from: b */
    private Object m15788b(C2851x3.a aVar) {
        if (aVar == C2851x3.a.AD_UNIT_ID) {
            return f26377e;
        }
        if (aVar == C2851x3.a.AD_FORMAT) {
            return f26379g;
        }
        return f26381i;
    }

    /* renamed from: b */
    private boolean m15791b(C2842w3 c2842w3, C2851x3 c2851x3) {
        Iterator<String> keys = this.f26383b.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (next.equals(c2851x3.m15656a().toString().toLowerCase()) && JsonUtils.valueExists(AbstractC13186t92.m34595m(next, this.f26383b), c2842w3.m15495a())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private HashMap m15780a(C2851x3.a aVar) {
        if (aVar == C2851x3.a.AD_UNIT_ID) {
            return f26376d;
        }
        if (aVar == C2851x3.a.AD_FORMAT) {
            return f26378f;
        }
        return f26380h;
    }

    /* renamed from: a */
    private boolean m15786a(C2842w3 c2842w3, C2851x3 c2851x3, C2842w3.b bVar) {
        if (c2842w3 == null) {
            this.f26382a.m14635Q();
            if (C2803p.m15039a()) {
                this.f26382a.m14635Q().m15053b("MediationStatsManager", "Failed to update stat, no stat provided");
            }
            return false;
        }
        if (c2851x3 == null) {
            this.f26382a.m14635Q();
            if (C2803p.m15039a()) {
                this.f26382a.m14635Q().m15053b("MediationStatsManager", "Failed to update stat, no dimension key provided");
            }
            return false;
        }
        if (bVar != null) {
            return true;
        }
        this.f26382a.m14635Q();
        if (C2803p.m15039a()) {
            this.f26382a.m14635Q().m15053b("MediationStatsManager", "Failed to update stat, no stat updater provided");
        }
        return false;
    }

    /* renamed from: b */
    private void m15790b(C2851x3 c2851x3) {
        C2568e5 m15792c = m15792c(c2851x3.m15656a());
        if (m15792c == null) {
            return;
        }
        C2578f5.m12275b(m15792c, m15779a((Map) m15781a(c2851x3)), C2782l.m14609p());
    }

    /* renamed from: a */
    private HashMap m15781a(C2851x3 c2851x3) {
        HashMap hashMap = new HashMap();
        HashMap m15780a = m15780a(c2851x3.m15656a());
        synchronized (m15788b(c2851x3.m15656a())) {
            try {
                for (Map.Entry entry : m15780a.entrySet()) {
                    String str = (String) entry.getKey();
                    HashMap hashMap2 = (HashMap) entry.getValue();
                    if (!CollectionUtils.isEmpty(hashMap2)) {
                        HashMap hashMap3 = (HashMap) hashMap2.get(C2842w3.a.INSTALL.m15500b());
                        if (!CollectionUtils.isEmpty(hashMap3)) {
                            hashMap.put(str, new HashMap(hashMap3));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private String m15779a(Map map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                C2842w3 c2842w3 = (C2842w3) entry2.getKey();
                Object value = entry2.getValue();
                if (value != null) {
                    JsonUtils.putObject(jSONObject2, c2842w3.toString(), value);
                }
            }
            JsonUtils.putJSONObject(jSONObject, (String) entry.getKey(), jSONObject2);
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    private void m15785a(String str, C2851x3.a aVar) {
        if (StringUtils.isValidString(str)) {
            HashMap m15780a = m15780a(aVar);
            Object m15788b = m15788b(aVar);
            Map<String, Object> stringObjectMap = JsonUtils.toStringObjectMap(str);
            synchronized (m15788b) {
                try {
                    for (Map.Entry<String, Object> entry : stringObjectMap.entrySet()) {
                        String key = entry.getKey();
                        HashMap hashMap = new HashMap();
                        for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                            C2842w3 m15493a = C2842w3.m15493a((String) entry2.getKey());
                            if (m15493a != null) {
                                hashMap.put(m15493a, m15778a(entry2.getValue()));
                            }
                        }
                        if (!CollectionUtils.isEmpty(hashMap)) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put(C2842w3.a.INSTALL.m15500b(), hashMap);
                            m15780a.put(key, hashMap2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    private Object m15778a(Object obj) {
        return obj instanceof Integer ? Long.valueOf(((Integer) obj).longValue()) : obj;
    }
}

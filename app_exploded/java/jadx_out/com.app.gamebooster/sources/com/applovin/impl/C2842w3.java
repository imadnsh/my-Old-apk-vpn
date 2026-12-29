package com.applovin.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.w3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2842w3 {

    /* renamed from: c */
    private static final Set f26252c = new HashSet();

    /* renamed from: d */
    private static final Map f26253d = new HashMap();

    /* renamed from: e */
    public static final C2842w3 f26254e;

    /* renamed from: f */
    public static final C2842w3 f26255f;

    /* renamed from: g */
    public static final C2842w3 f26256g;

    /* renamed from: a */
    private String f26257a;

    /* renamed from: b */
    private Set f26258b;

    /* renamed from: com.applovin.impl.w3$a */
    public enum a {
        SESSION("session"),
        INSTALL("install");


        /* renamed from: a */
        private final String f26262a;

        a(String str) {
            this.f26262a = str;
        }

        /* renamed from: b */
        public String m15500b() {
            return this.f26262a;
        }
    }

    /* renamed from: com.applovin.impl.w3$b */
    public interface b {
        /* renamed from: a */
        Object mo15501a(Object obj);
    }

    static {
        a aVar = a.SESSION;
        f26254e = m15494a("ars", aVar, a.INSTALL);
        f26255f = m15494a("ar", aVar);
        f26256g = m15494a("ttdasi_ms", aVar);
    }

    private C2842w3(String str, Set set) {
        this.f26257a = str;
        this.f26258b = set;
    }

    /* renamed from: a */
    public boolean m15497a(Object obj) {
        return obj instanceof C2842w3;
    }

    /* renamed from: b */
    public Set m15498b() {
        return this.f26258b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2842w3)) {
            return false;
        }
        C2842w3 c2842w3 = (C2842w3) obj;
        if (!c2842w3.m15497a(this)) {
            return false;
        }
        String m15495a = m15495a();
        String m15495a2 = c2842w3.m15495a();
        if (m15495a != null ? !m15495a.equals(m15495a2) : m15495a2 != null) {
            return false;
        }
        Set m15498b = m15498b();
        Set m15498b2 = c2842w3.m15498b();
        return m15498b != null ? m15498b.equals(m15498b2) : m15498b2 == null;
    }

    public int hashCode() {
        String m15495a = m15495a();
        int hashCode = m15495a == null ? 43 : m15495a.hashCode();
        Set m15498b = m15498b();
        return ((hashCode + 59) * 59) + (m15498b != null ? m15498b.hashCode() : 43);
    }

    public String toString() {
        return this.f26257a;
    }

    /* renamed from: a */
    public String m15495a() {
        return this.f26257a;
    }

    /* renamed from: a */
    private static C2842w3 m15494a(String str, a... aVarArr) {
        Set set = f26252c;
        if (!set.contains(str)) {
            C2842w3 c2842w3 = new C2842w3(str, new HashSet(Arrays.asList(aVarArr)));
            set.add(str);
            f26253d.put(str, c2842w3);
            return c2842w3;
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Key has already been used: ", str));
    }

    /* renamed from: a */
    public boolean m15496a(a aVar) {
        return this.f26258b.contains(aVar);
    }

    /* renamed from: a */
    public static C2842w3 m15493a(String str) {
        return (C2842w3) f26253d.get(str);
    }
}

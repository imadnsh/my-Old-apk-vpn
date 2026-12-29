package com.applovin.impl;

import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2865z {

    /* renamed from: a */
    private final Map f26401a;

    /* renamed from: b */
    private final List f26402b;

    public C2865z(Map map, List list) {
        this.f26401a = map;
        this.f26402b = list;
    }

    /* renamed from: a */
    public boolean m15822a(Object obj) {
        return obj instanceof C2865z;
    }

    /* renamed from: b */
    public List m15823b() {
        return this.f26402b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2865z)) {
            return false;
        }
        C2865z c2865z = (C2865z) obj;
        if (!c2865z.m15822a(this)) {
            return false;
        }
        Map m15821a = m15821a();
        Map m15821a2 = c2865z.m15821a();
        if (m15821a != null ? !m15821a.equals(m15821a2) : m15821a2 != null) {
            return false;
        }
        List m15823b = m15823b();
        List m15823b2 = c2865z.m15823b();
        return m15823b != null ? m15823b.equals(m15823b2) : m15823b2 == null;
    }

    public int hashCode() {
        Map m15821a = m15821a();
        int hashCode = m15821a == null ? 43 : m15821a.hashCode();
        List m15823b = m15823b();
        return ((hashCode + 59) * 59) + (m15823b != null ? m15823b.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + m15821a() + ", invalidEntries=" + m15823b() + ")";
    }

    /* renamed from: a */
    public Map m15821a() {
        return this.f26401a;
    }
}

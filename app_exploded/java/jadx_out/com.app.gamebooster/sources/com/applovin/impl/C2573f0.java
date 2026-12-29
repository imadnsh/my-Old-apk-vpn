package com.applovin.impl;

import java.util.Map;

/* renamed from: com.applovin.impl.f0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2573f0 {

    /* renamed from: a */
    private final String f24069a;

    /* renamed from: b */
    private final Map f24070b;

    /* renamed from: c */
    private final Map f24071c;

    /* renamed from: d */
    private final String f24072d;

    public C2573f0(String str, Map map, Map map2, String str2) {
        this.f24069a = str;
        this.f24070b = map;
        this.f24071c = map2;
        this.f24072d = str2;
    }

    /* renamed from: a */
    public boolean m12186a(Object obj) {
        return obj instanceof C2573f0;
    }

    /* renamed from: b */
    public String m12187b() {
        return this.f24069a;
    }

    /* renamed from: c */
    public Map m12188c() {
        return this.f24071c;
    }

    /* renamed from: d */
    public Map m12189d() {
        return this.f24070b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2573f0)) {
            return false;
        }
        C2573f0 c2573f0 = (C2573f0) obj;
        if (!c2573f0.m12186a(this)) {
            return false;
        }
        String m12187b = m12187b();
        String m12187b2 = c2573f0.m12187b();
        if (m12187b != null ? !m12187b.equals(m12187b2) : m12187b2 != null) {
            return false;
        }
        Map m12189d = m12189d();
        Map m12189d2 = c2573f0.m12189d();
        if (m12189d != null ? !m12189d.equals(m12189d2) : m12189d2 != null) {
            return false;
        }
        Map m12188c = m12188c();
        Map m12188c2 = c2573f0.m12188c();
        if (m12188c != null ? !m12188c.equals(m12188c2) : m12188c2 != null) {
            return false;
        }
        String m12185a = m12185a();
        String m12185a2 = c2573f0.m12185a();
        return m12185a != null ? m12185a.equals(m12185a2) : m12185a2 == null;
    }

    public int hashCode() {
        String m12187b = m12187b();
        int hashCode = m12187b == null ? 43 : m12187b.hashCode();
        Map m12189d = m12189d();
        int hashCode2 = ((hashCode + 59) * 59) + (m12189d == null ? 43 : m12189d.hashCode());
        Map m12188c = m12188c();
        int hashCode3 = (hashCode2 * 59) + (m12188c == null ? 43 : m12188c.hashCode());
        String m12185a = m12185a();
        return (hashCode3 * 59) + (m12185a != null ? m12185a.hashCode() : 43);
    }

    public String toString() {
        return "AxonEventModel(eventName=" + m12187b() + ", parameters=" + m12189d() + ", options=" + m12188c() + ", errorMessage=" + m12185a() + ")";
    }

    /* renamed from: a */
    public String m12185a() {
        return this.f24072d;
    }
}

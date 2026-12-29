package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;
import java.util.Map;

/* renamed from: com.applovin.impl.e3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2566e3 {

    /* renamed from: a */
    private final String f23979a;

    /* renamed from: b */
    private final MaxAdFormat f23980b;

    /* renamed from: c */
    private final Map f23981c;

    /* renamed from: d */
    private final Map f23982d;

    /* renamed from: e */
    private final Map f23983e;

    /* renamed from: f */
    private final C2592h f23984f;

    public C2566e3(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, C2592h c2592h) {
        this.f23979a = str;
        this.f23980b = maxAdFormat;
        this.f23981c = map;
        this.f23982d = map2;
        this.f23983e = map3;
        this.f23984f = c2592h;
    }

    /* renamed from: a */
    public boolean m12137a(Object obj) {
        return obj instanceof C2566e3;
    }

    /* renamed from: b */
    public String m12138b() {
        return this.f23979a;
    }

    /* renamed from: c */
    public Map m12139c() {
        return this.f23983e;
    }

    /* renamed from: d */
    public Map m12140d() {
        return this.f23982d;
    }

    /* renamed from: e */
    public Map m12141e() {
        return this.f23981c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2566e3)) {
            return false;
        }
        C2566e3 c2566e3 = (C2566e3) obj;
        if (!c2566e3.m12137a(this)) {
            return false;
        }
        String m12138b = m12138b();
        String m12138b2 = c2566e3.m12138b();
        if (m12138b != null ? !m12138b.equals(m12138b2) : m12138b2 != null) {
            return false;
        }
        MaxAdFormat m12136a = m12136a();
        MaxAdFormat m12136a2 = c2566e3.m12136a();
        if (m12136a != null ? !m12136a.equals(m12136a2) : m12136a2 != null) {
            return false;
        }
        Map m12141e = m12141e();
        Map m12141e2 = c2566e3.m12141e();
        if (m12141e != null ? !m12141e.equals(m12141e2) : m12141e2 != null) {
            return false;
        }
        Map m12140d = m12140d();
        Map m12140d2 = c2566e3.m12140d();
        if (m12140d != null ? !m12140d.equals(m12140d2) : m12140d2 != null) {
            return false;
        }
        Map m12139c = m12139c();
        Map m12139c2 = c2566e3.m12139c();
        if (m12139c != null ? !m12139c.equals(m12139c2) : m12139c2 != null) {
            return false;
        }
        C2592h m12142f = m12142f();
        C2592h m12142f2 = c2566e3.m12142f();
        return m12142f != null ? m12142f.equals(m12142f2) : m12142f2 == null;
    }

    /* renamed from: f */
    public C2592h m12142f() {
        return this.f23984f;
    }

    public int hashCode() {
        String m12138b = m12138b();
        int hashCode = m12138b == null ? 43 : m12138b.hashCode();
        MaxAdFormat m12136a = m12136a();
        int hashCode2 = ((hashCode + 59) * 59) + (m12136a == null ? 43 : m12136a.hashCode());
        Map m12141e = m12141e();
        int hashCode3 = (hashCode2 * 59) + (m12141e == null ? 43 : m12141e.hashCode());
        Map m12140d = m12140d();
        int hashCode4 = (hashCode3 * 59) + (m12140d == null ? 43 : m12140d.hashCode());
        Map m12139c = m12139c();
        int hashCode5 = (hashCode4 * 59) + (m12139c == null ? 43 : m12139c.hashCode());
        C2592h m12142f = m12142f();
        return (hashCode5 * 59) + (m12142f != null ? m12142f.hashCode() : 43);
    }

    public String toString() {
        return "MediatedAdRequestParameters(adUnitId=" + m12138b() + ", adFormat=" + m12136a() + ")";
    }

    /* renamed from: a */
    public MaxAdFormat m12136a() {
        return this.f23980b;
    }
}

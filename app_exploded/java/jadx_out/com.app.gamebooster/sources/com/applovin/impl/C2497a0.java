package com.applovin.impl;

/* renamed from: com.applovin.impl.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2497a0 {

    /* renamed from: a */
    private final String f23120a;

    /* renamed from: b */
    private final String f23121b;

    /* renamed from: c */
    private final String f23122c;

    /* renamed from: d */
    private final String f23123d;

    /* renamed from: e */
    private final String f23124e;

    /* renamed from: f */
    private final int f23125f;

    /* renamed from: g */
    private final boolean f23126g;

    public C2497a0(String str, int i) {
        this.f23124e = str;
        this.f23125f = i;
        String[] split = str.split(",");
        boolean z = split.length == 3 || split.length == 4;
        this.f23126g = z;
        if (z) {
            this.f23120a = m11464a(split[0]);
            this.f23121b = m11464a(split[1]);
            this.f23122c = m11464a(split[2]);
            this.f23123d = split.length == 4 ? m11464a(split[3]) : "";
            return;
        }
        this.f23120a = "";
        this.f23121b = "";
        this.f23122c = "";
        this.f23123d = "";
    }

    /* renamed from: a */
    public boolean m11467a(Object obj) {
        return obj instanceof C2497a0;
    }

    /* renamed from: b */
    public String m11468b() {
        return this.f23120a;
    }

    /* renamed from: c */
    public String m11469c() {
        return this.f23121b;
    }

    /* renamed from: d */
    public String m11470d() {
        return this.f23124e;
    }

    /* renamed from: e */
    public String m11471e() {
        return this.f23122c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2497a0)) {
            return false;
        }
        C2497a0 c2497a0 = (C2497a0) obj;
        if (!c2497a0.m11467a((Object) this)) {
            return false;
        }
        String m11468b = m11468b();
        String m11468b2 = c2497a0.m11468b();
        if (m11468b != null ? !m11468b.equals(m11468b2) : m11468b2 != null) {
            return false;
        }
        String m11469c = m11469c();
        String m11469c2 = c2497a0.m11469c();
        if (m11469c != null ? !m11469c.equals(m11469c2) : m11469c2 != null) {
            return false;
        }
        String m11471e = m11471e();
        String m11471e2 = c2497a0.m11471e();
        if (m11471e != null ? !m11471e.equals(m11471e2) : m11471e2 != null) {
            return false;
        }
        String m11465a = m11465a();
        String m11465a2 = c2497a0.m11465a();
        return m11465a != null ? m11465a.equals(m11465a2) : m11465a2 == null;
    }

    /* renamed from: f */
    public int m11472f() {
        return this.f23125f;
    }

    /* renamed from: g */
    public boolean m11473g() {
        return this.f23120a.equals("applovin.com");
    }

    /* renamed from: h */
    public boolean m11474h() {
        return this.f23126g;
    }

    public int hashCode() {
        String m11468b = m11468b();
        int hashCode = m11468b == null ? 43 : m11468b.hashCode();
        String m11469c = m11469c();
        int hashCode2 = ((hashCode + 59) * 59) + (m11469c == null ? 43 : m11469c.hashCode());
        String m11471e = m11471e();
        int hashCode3 = (hashCode2 * 59) + (m11471e == null ? 43 : m11471e.hashCode());
        String m11465a = m11465a();
        return (hashCode3 * 59) + (m11465a != null ? m11465a.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxtEntry(domainName=" + m11468b() + ", publisherId=" + m11469c() + ", relationship=" + m11471e() + ", certificateAuthorityId=" + m11465a() + ", rawValue=" + m11470d() + ", rowNumber=" + m11472f() + ", valid=" + m11474h() + ")";
    }

    /* renamed from: a */
    public String m11465a() {
        return this.f23123d;
    }

    /* renamed from: a */
    public boolean m11466a(C2497a0 c2497a0) {
        if (!c2497a0.m11468b().equals(this.f23120a) || !c2497a0.m11469c().equals(this.f23121b) || !c2497a0.m11471e().equals(this.f23122c)) {
            return false;
        }
        if (c2497a0.m11465a().equals("")) {
            return true;
        }
        return c2497a0.m11465a().equals(this.f23123d);
    }

    /* renamed from: a */
    private String m11464a(String str) {
        return str.replace((char) 173, ' ').trim();
    }

    public C2497a0(String str) {
        this(str, -1);
    }
}

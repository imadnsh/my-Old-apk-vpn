package com.applovin.impl;

import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.t2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2812t2 {

    /* renamed from: a */
    private String f25973a;

    /* renamed from: b */
    private String f25974b;

    /* renamed from: c */
    private int f25975c;

    /* renamed from: d */
    private int f25976d;

    /* renamed from: com.applovin.impl.t2$a */
    public static class a {

        /* renamed from: a */
        private String f25977a;

        /* renamed from: b */
        private String f25978b;

        /* renamed from: c */
        private int f25979c;

        /* renamed from: d */
        private int f25980d;

        /* renamed from: a */
        public C2812t2 m15103a() {
            return new C2812t2(this.f25977a, this.f25978b, this.f25979c, this.f25980d);
        }

        /* renamed from: b */
        public a m15104b(int i) {
            this.f25979c = i;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("LicenseVerificationObject.LicenseVerificationObjectBuilder(signedData=");
            sb.append(this.f25977a);
            sb.append(", signature=");
            sb.append(this.f25978b);
            sb.append(", responseCode=");
            sb.append(this.f25979c);
            sb.append(", nonce=");
            return AbstractC0804Lz.m4590g(this.f25980d, ")", sb);
        }

        /* renamed from: a */
        public a m15101a(int i) {
            this.f25980d = i;
            return this;
        }

        /* renamed from: b */
        public a m15105b(String str) {
            this.f25977a = str;
            return this;
        }

        /* renamed from: a */
        public a m15102a(String str) {
            this.f25978b = str;
            return this;
        }
    }

    public C2812t2(String str, String str2, int i, int i2) {
        this.f25973a = str;
        this.f25974b = str2;
        this.f25975c = i;
        this.f25976d = i2;
    }

    /* renamed from: a */
    public boolean m15096a(Object obj) {
        return obj instanceof C2812t2;
    }

    /* renamed from: b */
    public int m15097b() {
        return this.f25976d;
    }

    /* renamed from: c */
    public int m15098c() {
        return this.f25975c;
    }

    /* renamed from: d */
    public String m15099d() {
        return this.f25974b;
    }

    /* renamed from: e */
    public String m15100e() {
        return this.f25973a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2812t2)) {
            return false;
        }
        C2812t2 c2812t2 = (C2812t2) obj;
        if (!c2812t2.m15096a(this) || m15098c() != c2812t2.m15098c() || m15097b() != c2812t2.m15097b()) {
            return false;
        }
        String m15100e = m15100e();
        String m15100e2 = c2812t2.m15100e();
        if (m15100e != null ? !m15100e.equals(m15100e2) : m15100e2 != null) {
            return false;
        }
        String m15099d = m15099d();
        String m15099d2 = c2812t2.m15099d();
        return m15099d != null ? m15099d.equals(m15099d2) : m15099d2 == null;
    }

    public int hashCode() {
        int m15097b = m15097b() + ((m15098c() + 59) * 59);
        String m15100e = m15100e();
        int hashCode = (m15097b * 59) + (m15100e == null ? 43 : m15100e.hashCode());
        String m15099d = m15099d();
        return (hashCode * 59) + (m15099d != null ? m15099d.hashCode() : 43);
    }

    public String toString() {
        return "LicenseVerificationObject(signedData=" + m15100e() + ", signature=" + m15099d() + ", responseCode=" + m15098c() + ", nonce=" + m15097b() + ")";
    }

    /* renamed from: a */
    public static a m15095a() {
        return new a();
    }
}

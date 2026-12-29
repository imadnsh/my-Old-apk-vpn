package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;

/* renamed from: com.applovin.impl.n3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2693n3 {

    /* renamed from: a */
    private final String f25136a;

    /* renamed from: b */
    private final MaxAdFormat f25137b;

    public C2693n3(String str, MaxAdFormat maxAdFormat) {
        this.f25136a = str;
        this.f25137b = maxAdFormat;
    }

    /* renamed from: a */
    public boolean m13510a(Object obj) {
        return obj instanceof C2693n3;
    }

    /* renamed from: b */
    public String m13511b() {
        return this.f25136a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2693n3)) {
            return false;
        }
        C2693n3 c2693n3 = (C2693n3) obj;
        if (!c2693n3.m13510a(this)) {
            return false;
        }
        String m13511b = m13511b();
        String m13511b2 = c2693n3.m13511b();
        if (m13511b != null ? !m13511b.equals(m13511b2) : m13511b2 != null) {
            return false;
        }
        MaxAdFormat m13509a = m13509a();
        MaxAdFormat m13509a2 = c2693n3.m13509a();
        return m13509a != null ? m13509a.equals(m13509a2) : m13509a2 == null;
    }

    public int hashCode() {
        String m13511b = m13511b();
        int hashCode = m13511b == null ? 43 : m13511b.hashCode();
        MaxAdFormat m13509a = m13509a();
        return ((hashCode + 59) * 59) + (m13509a != null ? m13509a.hashCode() : 43);
    }

    public String toString() {
        return this.f25136a + "-" + this.f25137b.getLabel();
    }

    /* renamed from: a */
    public MaxAdFormat m13509a() {
        return this.f25137b;
    }

    /* renamed from: a */
    public static C2693n3 m13508a(String str) {
        String[] split = str.split("-");
        return new C2693n3(split[0], MaxAdFormat.formatFromString(split[1]));
    }
}

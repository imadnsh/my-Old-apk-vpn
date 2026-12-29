package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.C13157t00;

/* renamed from: com.ironsource.A2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3289A2 {

    /* renamed from: a */
    private final String f27964a;

    /* renamed from: b */
    private final boolean f27965b;

    /* renamed from: c */
    private boolean f27966c;

    /* renamed from: d */
    private String f27967d;

    /* renamed from: e */
    private Map<String, ? extends Object> f27968e;

    /* renamed from: f */
    private C5285s2 f27969f;

    /* renamed from: g */
    private Map<String, Object> f27970g;

    public C3289A2(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f27964a = str;
        this.f27965b = z;
        this.f27967d = "";
        this.f27968e = C13157t00.f57499a;
        this.f27970g = new HashMap();
    }

    /* renamed from: a */
    public final String m17569a() {
        return this.f27964a;
    }

    /* renamed from: b */
    public final boolean m17575b() {
        return this.f27965b;
    }

    /* renamed from: c */
    public final Map<String, Object> m17576c() {
        return this.f27970g;
    }

    /* renamed from: d */
    public final C5285s2 m17577d() {
        return this.f27969f;
    }

    /* renamed from: e */
    public final boolean m17578e() {
        return this.f27965b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3289A2)) {
            return false;
        }
        C3289A2 c3289a2 = (C3289A2) obj;
        return AbstractC10379bz0.m10859k(this.f27964a, c3289a2.f27964a) && this.f27965b == c3289a2.f27965b;
    }

    /* renamed from: f */
    public final Map<String, Object> m17579f() {
        return this.f27968e;
    }

    /* renamed from: g */
    public final String m17580g() {
        return this.f27964a;
    }

    /* renamed from: h */
    public final String m17581h() {
        return this.f27967d;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f27965b) + (this.f27964a.hashCode() * 31);
    }

    /* renamed from: i */
    public final boolean m17582i() {
        return this.f27966c;
    }

    public String toString() {
        return "AuctionRequestInstanceInfo(name=" + this.f27964a + ", bidder=" + this.f27965b + ")";
    }

    /* renamed from: a */
    public final C3289A2 m17568a(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "name");
        return new C3289A2(str, z);
    }

    /* renamed from: b */
    public final void m17574b(Map<String, ? extends Object> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.f27968e = map;
    }

    /* renamed from: a */
    public static /* synthetic */ C3289A2 m17567a(C3289A2 c3289a2, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3289a2.f27964a;
        }
        if ((i & 2) != 0) {
            z = c3289a2.f27965b;
        }
        return c3289a2.m17568a(str, z);
    }

    /* renamed from: a */
    public final void m17573a(boolean z) {
        this.f27966c = z;
    }

    /* renamed from: a */
    public final void m17571a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f27967d = str;
    }

    /* renamed from: a */
    public final void m17570a(C5285s2 c5285s2) {
        this.f27969f = c5285s2;
    }

    /* renamed from: a */
    public final void m17572a(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.f27970g = map;
    }
}

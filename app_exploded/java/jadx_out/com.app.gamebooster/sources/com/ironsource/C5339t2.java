package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.C13157t00;

/* renamed from: com.ironsource.t2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5339t2 {

    /* renamed from: a */
    private final String f37863a;

    /* renamed from: b */
    private final boolean f37864b;

    /* renamed from: c */
    private boolean f37865c;

    /* renamed from: d */
    private String f37866d;

    /* renamed from: e */
    private Map<String, ? extends Object> f37867e;

    /* renamed from: f */
    private C5285s2 f37868f;

    /* renamed from: g */
    private Map<String, Object> f37869g;

    public C5339t2(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f37863a = str;
        this.f37864b = z;
        this.f37866d = "";
        this.f37867e = C13157t00.f57499a;
        this.f37869g = new HashMap();
    }

    /* renamed from: a */
    public final String m24216a() {
        return this.f37863a;
    }

    /* renamed from: b */
    public final boolean m24222b() {
        return this.f37864b;
    }

    /* renamed from: c */
    public final Map<String, Object> m24223c() {
        return this.f37869g;
    }

    /* renamed from: d */
    public final C5285s2 m24224d() {
        return this.f37868f;
    }

    /* renamed from: e */
    public final boolean m24225e() {
        return this.f37864b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5339t2)) {
            return false;
        }
        C5339t2 c5339t2 = (C5339t2) obj;
        return AbstractC10379bz0.m10859k(this.f37863a, c5339t2.f37863a) && this.f37864b == c5339t2.f37864b;
    }

    /* renamed from: f */
    public final Map<String, Object> m24226f() {
        return this.f37867e;
    }

    /* renamed from: g */
    public final String m24227g() {
        return this.f37863a;
    }

    /* renamed from: h */
    public final String m24228h() {
        return this.f37866d;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f37864b) + (this.f37863a.hashCode() * 31);
    }

    /* renamed from: i */
    public final boolean m24229i() {
        return this.f37865c;
    }

    public String toString() {
        return "AuctionInstanceInfo(name=" + this.f37863a + ", bidder=" + this.f37864b + ")";
    }

    /* renamed from: a */
    public final C5339t2 m24215a(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "name");
        return new C5339t2(str, z);
    }

    /* renamed from: b */
    public final void m24221b(Map<String, ? extends Object> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.f37867e = map;
    }

    /* renamed from: a */
    public static /* synthetic */ C5339t2 m24214a(C5339t2 c5339t2, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5339t2.f37863a;
        }
        if ((i & 2) != 0) {
            z = c5339t2.f37864b;
        }
        return c5339t2.m24215a(str, z);
    }

    /* renamed from: a */
    public final void m24220a(boolean z) {
        this.f37865c = z;
    }

    /* renamed from: a */
    public final void m24218a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f37866d = str;
    }

    /* renamed from: a */
    public final void m24217a(C5285s2 c5285s2) {
        this.f37868f = c5285s2;
    }

    /* renamed from: a */
    public final void m24219a(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.f37869g = map;
    }
}

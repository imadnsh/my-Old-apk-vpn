package com.vungle.ads.internal.util;

import com.vungle.ads.internal.EnumC5949h;
import p000.AbstractC10379bz0;
import p000.GD0;

/* renamed from: com.vungle.ads.internal.util.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6362u {

    /* renamed from: a */
    public String f42777a;

    /* renamed from: b */
    public String f42778b;

    /* renamed from: c */
    public String f42779c;

    /* renamed from: d */
    public String f42780d;

    /* renamed from: e */
    public String f42781e;

    /* renamed from: f */
    public String f42782f;

    /* renamed from: g */
    public Boolean f42783g;

    /* renamed from: h */
    public EnumC5949h f42784h;

    /* renamed from: i */
    public Boolean f42785i;

    /* renamed from: j */
    public String f42786j;

    /* renamed from: k */
    public Long f42787k;

    /* renamed from: l */
    public String f42788l;

    /* renamed from: m */
    public String f42789m;

    /* renamed from: a */
    public final void m28560a(EnumC5949h enumC5949h) {
        this.f42784h = enumC5949h;
    }

    /* renamed from: b */
    public final void m28565b(String str) {
        this.f42780d = str;
    }

    /* renamed from: c */
    public final void m28567c(String str) {
        this.f42778b = str;
    }

    /* renamed from: d */
    public final void m28569d(String str) {
        this.f42779c = str;
    }

    /* renamed from: e */
    public final void m28571e(String str) {
        this.f42786j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C6362u.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.vungle.ads.internal.util.LogEntry");
        C6362u c6362u = (C6362u) obj;
        return AbstractC10379bz0.m10859k(this.f42777a, c6362u.f42777a) && AbstractC10379bz0.m10859k(this.f42778b, c6362u.f42778b) && AbstractC10379bz0.m10859k(this.f42779c, c6362u.f42779c) && AbstractC10379bz0.m10859k(this.f42780d, c6362u.f42780d) && AbstractC10379bz0.m10859k(this.f42781e, c6362u.f42781e) && AbstractC10379bz0.m10859k(this.f42782f, c6362u.f42782f) && AbstractC10379bz0.m10859k(this.f42783g, c6362u.f42783g) && this.f42784h == c6362u.f42784h && AbstractC10379bz0.m10859k(this.f42785i, c6362u.f42785i) && AbstractC10379bz0.m10859k(this.f42786j, c6362u.f42786j) && AbstractC10379bz0.m10859k(this.f42787k, c6362u.f42787k) && AbstractC10379bz0.m10859k(this.f42788l, c6362u.f42788l) && AbstractC10379bz0.m10859k(this.f42789m, c6362u.f42789m);
    }

    /* renamed from: f */
    public final void m28573f(String str) {
        this.f42781e = str;
    }

    /* renamed from: g */
    public final void m28575g(String str) {
        this.f42777a = str;
    }

    /* renamed from: h */
    public final String m28576h() {
        return this.f42779c;
    }

    public final int hashCode() {
        int m28558a = (m28558a(this.f42782f) + ((m28558a(this.f42781e) + ((m28558a(this.f42780d) + ((m28558a(this.f42779c) + ((m28558a(this.f42778b) + (m28558a(this.f42777a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Boolean bool = this.f42783g;
        int hashCode = (m28558a + (bool != null ? bool.hashCode() : 0)) * 31;
        EnumC5949h enumC5949h = this.f42784h;
        int hashCode2 = (hashCode + (enumC5949h != null ? enumC5949h.hashCode() : 0)) * 31;
        Boolean bool2 = this.f42785i;
        int m28558a2 = (m28558a(this.f42786j) + ((hashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31)) * 31;
        Long l = this.f42787k;
        return m28558a(this.f42789m) + ((m28558a(this.f42788l) + ((m28558a2 + (l != null ? l.hashCode() : 0)) * 31)) * 31);
    }

    /* renamed from: i */
    public final String m28578i() {
        return this.f42786j;
    }

    /* renamed from: j */
    public final String m28579j() {
        return this.f42781e;
    }

    /* renamed from: k */
    public final String m28580k() {
        return this.f42789m;
    }

    /* renamed from: l */
    public final String m28581l() {
        return this.f42777a;
    }

    /* renamed from: m */
    public final String m28582m() {
        return this.f42782f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogEntry(placementRefId=");
        sb.append(this.f42777a);
        sb.append(", creativeId=");
        sb.append(this.f42778b);
        sb.append(", eventId=");
        sb.append(this.f42779c);
        sb.append(", adSource=");
        sb.append(this.f42780d);
        sb.append(", mediationName=");
        sb.append(this.f42781e);
        sb.append(", vmVersion=");
        sb.append(this.f42782f);
        sb.append(", adoEnabled=");
        sb.append(this.f42783g);
        sb.append(", adState=");
        sb.append(this.f42784h);
        sb.append(" adPoddingEnabled=");
        sb.append(this.f42785i);
        sb.append(", experiments=");
        sb.append(this.f42786j);
        sb.append(", adLoadType=");
        sb.append(this.f42787k);
        sb.append(", adapterAdFormat=");
        sb.append(this.f42788l);
        sb.append(", mediationPartnerName=");
        return GD0.m2531m(sb, this.f42789m, ')');
    }

    /* renamed from: a */
    public final void m28561a(Boolean bool) {
        this.f42785i = bool;
    }

    /* renamed from: b */
    public final void m28564b(Boolean bool) {
        this.f42783g = bool;
    }

    /* renamed from: c */
    public final String m28566c() {
        return this.f42780d;
    }

    /* renamed from: d */
    public final EnumC5949h m28568d() {
        return this.f42784h;
    }

    /* renamed from: e */
    public final String m28570e() {
        return this.f42788l;
    }

    /* renamed from: f */
    public final Boolean m28572f() {
        return this.f42783g;
    }

    /* renamed from: g */
    public final String m28574g() {
        return this.f42778b;
    }

    /* renamed from: h */
    public final void m28577h(String str) {
        this.f42782f = str;
    }

    /* renamed from: a */
    public final Long m28559a() {
        return this.f42787k;
    }

    /* renamed from: b */
    public final Boolean m28563b() {
        return this.f42785i;
    }

    /* renamed from: a */
    public final void m28562a(Long l) {
        this.f42787k = l;
    }

    /* renamed from: a */
    public static int m28558a(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}

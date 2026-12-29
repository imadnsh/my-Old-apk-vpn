package com.vungle.ads.internal.network;

import com.vungle.ads.internal.util.C6362u;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.network.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6171p {

    /* renamed from: a */
    public final String f42309a;

    /* renamed from: b */
    public EnumC6160g f42310b;

    /* renamed from: c */
    public Map f42311c;

    /* renamed from: d */
    public String f42312d;

    /* renamed from: e */
    public Boolean f42313e;

    /* renamed from: f */
    public int f42314f;

    /* renamed from: g */
    public boolean f42315g;

    /* renamed from: h */
    public int f42316h;

    /* renamed from: i */
    public String f42317i;

    /* renamed from: j */
    public C6362u f42318j;

    public C6171p(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        this.f42309a = str;
        this.f42310b = EnumC6160g.GET;
        this.f42314f = 3;
        this.f42315g = true;
        this.f42316h = 5;
    }

    /* renamed from: a */
    public final C6171p m28137a(EnumC6160g enumC6160g) {
        AbstractC10379bz0.m10865q(enumC6160g, "method");
        this.f42310b = enumC6160g;
        return this;
    }

    /* renamed from: b */
    public final void m28144b() {
        this.f42310b = EnumC6160g.GET;
    }

    /* renamed from: c */
    public final void m28145c() {
        this.f42310b = EnumC6160g.POST;
    }

    /* renamed from: d */
    public final C6171p m28146d() {
        this.f42313e = Boolean.TRUE;
        return this;
    }

    /* renamed from: a */
    public final C6171p m28140a(Map map) {
        this.f42311c = map;
        return this;
    }

    /* renamed from: b */
    public final C6171p m28143b(String str) {
        this.f42317i = str;
        return this;
    }

    /* renamed from: a */
    public final C6171p m28139a(String str) {
        this.f42312d = str;
        return this;
    }

    /* renamed from: a */
    public final C6171p m28141a(boolean z) {
        this.f42315g = z;
        return this;
    }

    /* renamed from: a */
    public final C6171p m28138a(C6362u c6362u) {
        this.f42318j = c6362u;
        return this;
    }

    /* renamed from: a */
    public final C6172q m28142a() {
        return new C6172q(this.f42309a, this.f42310b, this.f42311c, this.f42312d, this.f42313e, this.f42314f, this.f42315g, this.f42316h, this.f42317i, this.f42318j);
    }
}

package com.ironsource;

import com.ironsource.C5449z0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.GD0;

/* renamed from: com.ironsource.B */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3304B {

    /* renamed from: a */
    private final AbstractC3377F0 f28025a;

    /* renamed from: b */
    private final NetworkSettings f28026b;

    /* renamed from: c */
    private final C3361E2 f28027c;

    /* renamed from: d */
    private final C5082k1 f28028d;

    /* renamed from: e */
    private C3415H2 f28029e;

    /* renamed from: f */
    private final int f28030f;

    /* renamed from: g */
    private final boolean f28031g;

    /* renamed from: h */
    private final C3430I f28032h;

    /* renamed from: i */
    private final IronSource.EnumC5137a f28033i;

    /* renamed from: j */
    private final JSONObject f28034j;

    /* renamed from: k */
    private final String f28035k;

    /* renamed from: l */
    private final int f28036l;

    /* renamed from: m */
    private final String f28037m;

    /* renamed from: n */
    private final C3415H2 f28038n;

    /* renamed from: o */
    private final String f28039o;

    /* renamed from: p */
    private final String f28040p;

    /* renamed from: q */
    private final int f28041q;

    /* renamed from: r */
    private final AdData f28042r;

    public C3304B(AbstractC3377F0 abstractC3377F0, NetworkSettings networkSettings, C3361E2 c3361e2, C5082k1 c5082k1, C3415H2 c3415h2, int i, boolean z) {
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        AbstractC10379bz0.m10865q(c3361e2, "auctionData");
        AbstractC10379bz0.m10865q(c5082k1, "adapterConfig");
        AbstractC10379bz0.m10865q(c3415h2, "auctionResponseItem");
        this.f28025a = abstractC3377F0;
        this.f28026b = networkSettings;
        this.f28027c = c3361e2;
        this.f28028d = c5082k1;
        this.f28029e = c3415h2;
        this.f28030f = i;
        this.f28031g = z;
        this.f28032h = new C3430I(C5449z0.a.f38316a);
        IronSource.EnumC5137a m21756a = abstractC3377F0.mo17624b().m21756a();
        this.f28033i = m21756a;
        this.f28034j = c3361e2.m18195h();
        this.f28035k = c3361e2.m18194g();
        this.f28036l = c3361e2.m18196i();
        this.f28037m = c3361e2.m18193f();
        this.f28038n = c3361e2.m18197j();
        String m22143f = c5082k1.m22143f();
        AbstractC10379bz0.m10864p(m22143f, "getProviderName(...)");
        this.f28039o = m22143f;
        this.f28040p = String.format("%s %s", Arrays.copyOf(new Object[]{m22143f, Integer.valueOf(hashCode())}, 2));
        this.f28041q = c5082k1.m22141d();
        String m18516k = this.f28029e.m18516k();
        Map<String, Object> m17840a = C3315Ba.m17840a(this.f28029e.m18506a());
        AbstractC10379bz0.m10864p(m17840a, "jsonObjectToMap(...)");
        m17840a.put("adUnit", m21756a);
        HashMap hashMap = new HashMap();
        Map<String, Object> m17840a2 = C3315Ba.m17840a(c5082k1.m22140c());
        AbstractC10379bz0.m10864p(m17840a2, "jsonObjectToMap(...)");
        hashMap.putAll(m17840a2);
        m17840a.put("userId", abstractC3377F0.m18270s());
        m17840a.put("adUnitId", abstractC3377F0.mo17624b().m21759c());
        m17840a.put("isMultipleAdUnits", Boolean.TRUE);
        this.f28042r = new AdData(m18516k, hashMap, m17840a);
    }

    /* renamed from: a */
    public final AbstractC3377F0 m17667a() {
        return this.f28025a;
    }

    /* renamed from: b */
    public final NetworkSettings m17670b() {
        return this.f28026b;
    }

    /* renamed from: c */
    public final C3361E2 m17671c() {
        return this.f28027c;
    }

    /* renamed from: d */
    public final C5082k1 m17672d() {
        return this.f28028d;
    }

    /* renamed from: e */
    public final C3415H2 m17673e() {
        return this.f28029e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3304B)) {
            return false;
        }
        C3304B c3304b = (C3304B) obj;
        return AbstractC10379bz0.m10859k(this.f28025a, c3304b.f28025a) && AbstractC10379bz0.m10859k(this.f28026b, c3304b.f28026b) && AbstractC10379bz0.m10859k(this.f28027c, c3304b.f28027c) && AbstractC10379bz0.m10859k(this.f28028d, c3304b.f28028d) && AbstractC10379bz0.m10859k(this.f28029e, c3304b.f28029e) && this.f28030f == c3304b.f28030f && this.f28031g == c3304b.f28031g;
    }

    /* renamed from: f */
    public final int m17674f() {
        return this.f28030f;
    }

    /* renamed from: g */
    public final boolean m17675g() {
        return this.f28031g;
    }

    /* renamed from: h */
    public final AdData m17676h() {
        return this.f28042r;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f28031g) + GD0.m2519a(this.f28030f, (this.f28029e.hashCode() + ((this.f28028d.hashCode() + ((this.f28027c.hashCode() + ((this.f28026b.hashCode() + (this.f28025a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    /* renamed from: i */
    public final IronSource.EnumC5137a m17677i() {
        return this.f28033i;
    }

    /* renamed from: j */
    public final AbstractC3377F0 m17678j() {
        return this.f28025a;
    }

    /* renamed from: k */
    public final C5082k1 m17679k() {
        return this.f28028d;
    }

    /* renamed from: l */
    public final C3361E2 m17680l() {
        return this.f28027c;
    }

    /* renamed from: m */
    public final String m17681m() {
        return this.f28037m;
    }

    /* renamed from: n */
    public final String m17682n() {
        return this.f28035k;
    }

    /* renamed from: o */
    public final C3415H2 m17683o() {
        return this.f28029e;
    }

    /* renamed from: p */
    public final int m17684p() {
        return this.f28036l;
    }

    /* renamed from: q */
    public final C3415H2 m17685q() {
        return this.f28038n;
    }

    /* renamed from: r */
    public final JSONObject m17686r() {
        return this.f28034j;
    }

    /* renamed from: s */
    public final String m17687s() {
        return this.f28039o;
    }

    /* renamed from: t */
    public final int m17688t() {
        return this.f28041q;
    }

    public String toString() {
        return "AdInstanceData(adUnitData=" + this.f28025a + ", providerSettings=" + this.f28026b + ", auctionData=" + this.f28027c + ", adapterConfig=" + this.f28028d + ", auctionResponseItem=" + this.f28029e + ", sessionDepth=" + this.f28030f + ", isPreloaded=" + this.f28031g + ")";
    }

    /* renamed from: u */
    public final C3430I m17689u() {
        return this.f28032h;
    }

    /* renamed from: v */
    public final NetworkSettings m17690v() {
        return this.f28026b;
    }

    /* renamed from: w */
    public final int m17691w() {
        return this.f28030f;
    }

    /* renamed from: x */
    public final String m17692x() {
        return this.f28040p;
    }

    /* renamed from: y */
    public final boolean m17693y() {
        return this.f28031g;
    }

    /* renamed from: a */
    public final C3304B m17666a(AbstractC3377F0 abstractC3377F0, NetworkSettings networkSettings, C3361E2 c3361e2, C5082k1 c5082k1, C3415H2 c3415h2, int i, boolean z) {
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        AbstractC10379bz0.m10865q(c3361e2, "auctionData");
        AbstractC10379bz0.m10865q(c5082k1, "adapterConfig");
        AbstractC10379bz0.m10865q(c3415h2, "auctionResponseItem");
        return new C3304B(abstractC3377F0, networkSettings, c3361e2, c5082k1, c3415h2, i, z);
    }

    /* renamed from: a */
    public static /* synthetic */ C3304B m17665a(C3304B c3304b, AbstractC3377F0 abstractC3377F0, NetworkSettings networkSettings, C3361E2 c3361e2, C5082k1 c5082k1, C3415H2 c3415h2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            abstractC3377F0 = c3304b.f28025a;
        }
        if ((i2 & 2) != 0) {
            networkSettings = c3304b.f28026b;
        }
        if ((i2 & 4) != 0) {
            c3361e2 = c3304b.f28027c;
        }
        if ((i2 & 8) != 0) {
            c5082k1 = c3304b.f28028d;
        }
        if ((i2 & 16) != 0) {
            c3415h2 = c3304b.f28029e;
        }
        if ((i2 & 32) != 0) {
            i = c3304b.f28030f;
        }
        if ((i2 & 64) != 0) {
            z = c3304b.f28031g;
        }
        int i3 = i;
        boolean z2 = z;
        C3415H2 c3415h22 = c3415h2;
        C3361E2 c3361e22 = c3361e2;
        return c3304b.m17666a(abstractC3377F0, networkSettings, c3361e22, c5082k1, c3415h22, i3, z2);
    }

    /* renamed from: a */
    public final void m17668a(C3415H2 c3415h2) {
        AbstractC10379bz0.m10865q(c3415h2, "<set-?>");
        this.f28029e = c3415h2;
    }

    /* renamed from: a */
    public final void m17669a(C5449z0.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "performance");
        this.f28032h.m18556b(aVar);
    }

    public /* synthetic */ C3304B(AbstractC3377F0 abstractC3377F0, NetworkSettings networkSettings, C3361E2 c3361e2, C5082k1 c5082k1, C3415H2 c3415h2, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC3377F0, networkSettings, c3361e2, c5082k1, c3415h2, i, (i2 & 64) != 0 ? false : z);
    }
}

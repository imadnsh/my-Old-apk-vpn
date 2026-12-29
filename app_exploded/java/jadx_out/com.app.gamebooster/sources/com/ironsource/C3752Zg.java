package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.Zg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3752Zg {

    /* renamed from: c */
    public static final a f30352c = new a(null);

    /* renamed from: a */
    private final Double f30353a;

    /* renamed from: b */
    private final Double f30354b;

    /* renamed from: com.ironsource.Zg$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final b m20383a() {
            return new b();
        }

        /* renamed from: b */
        public final C3752Zg m20384b() {
            return m20383a().m20386a();
        }

        private a() {
        }
    }

    /* renamed from: com.ironsource.Zg$b */
    public static final class b {

        /* renamed from: a */
        private Double f30355a;

        /* renamed from: b */
        private Double f30356b;

        /* renamed from: a */
        public final void m20387a(Double d) {
            this.f30356b = d;
        }

        /* renamed from: b */
        public final void m20390b(Double d) {
            this.f30355a = d;
        }

        /* renamed from: c */
        public final Double m20391c() {
            return this.f30355a;
        }

        /* renamed from: a */
        public final b m20385a(double d) {
            this.f30356b = Double.valueOf(d);
            return this;
        }

        /* renamed from: b */
        public final Double m20389b() {
            return this.f30356b;
        }

        /* renamed from: a */
        public final C3752Zg m20386a() {
            return new C3752Zg(this, null);
        }

        /* renamed from: b */
        public final b m20388b(double d) {
            this.f30355a = Double.valueOf(d);
            return this;
        }
    }

    public /* synthetic */ C3752Zg(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* renamed from: a */
    public static final b m20378a() {
        return f30352c.m20383a();
    }

    /* renamed from: b */
    public static final C3752Zg m20379b() {
        return f30352c.m20384b();
    }

    /* renamed from: c */
    public final Double m20380c() {
        return this.f30354b;
    }

    /* renamed from: d */
    public final Double m20381d() {
        return this.f30353a;
    }

    /* renamed from: e */
    public final String m20382e() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("ceiling", this.f30354b);
            jsonObjectInit.put("floor", this.f30353a);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.getMessage());
        }
        String jSONObject = jsonObjectInit.toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }

    public String toString() {
        return AbstractC8323vk.m35202m("WaterfallConfiguration", m20382e());
    }

    private C3752Zg(b bVar) {
        this.f30353a = bVar.m20391c();
        this.f30354b = bVar.m20389b();
    }
}

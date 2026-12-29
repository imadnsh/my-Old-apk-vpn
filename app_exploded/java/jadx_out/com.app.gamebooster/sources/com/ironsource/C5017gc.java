package com.ironsource;

import com.ironsource.sdk.controller.InterfaceC5312f;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.gc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5017gc {

    /* renamed from: d */
    public static final a f35113d = new a(null);

    /* renamed from: a */
    private final String f35114a;

    /* renamed from: b */
    private final String f35115b;

    /* renamed from: c */
    private final JSONObject f35116c;

    /* renamed from: com.ironsource.gc$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C5017gc m21837a(String str) throws JSONException {
            AbstractC10379bz0.m10865q(str, "jsonStr");
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
            String string = jsonObjectInit.getString("adId");
            String string2 = jsonObjectInit.getString(InterfaceC5312f.b.f37475g);
            JSONObject optJSONObject = jsonObjectInit.optJSONObject("params");
            AbstractC10379bz0.m10862n(string);
            AbstractC10379bz0.m10862n(string2);
            return new C5017gc(string, string2, optJSONObject);
        }

        private a() {
        }
    }

    public C5017gc(String str, String str2, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(str, "adId");
        AbstractC10379bz0.m10865q(str2, InterfaceC5312f.b.f37475g);
        this.f35114a = str;
        this.f35115b = str2;
        this.f35116c = jSONObject;
    }

    /* renamed from: a */
    public final String m21831a() {
        return this.f35114a;
    }

    /* renamed from: b */
    public final String m21832b() {
        return this.f35115b;
    }

    /* renamed from: c */
    public final JSONObject m21833c() {
        return this.f35116c;
    }

    /* renamed from: d */
    public final String m21834d() {
        return this.f35114a;
    }

    /* renamed from: e */
    public final String m21835e() {
        return this.f35115b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5017gc)) {
            return false;
        }
        C5017gc c5017gc = (C5017gc) obj;
        return AbstractC10379bz0.m10859k(this.f35114a, c5017gc.f35114a) && AbstractC10379bz0.m10859k(this.f35115b, c5017gc.f35115b) && AbstractC10379bz0.m10859k(this.f35116c, c5017gc.f35116c);
    }

    /* renamed from: f */
    public final JSONObject m21836f() {
        return this.f35116c;
    }

    public int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(this.f35114a.hashCode() * 31, 31, this.f35115b);
        JSONObject jSONObject = this.f35116c;
        return m34585c + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        String str = this.f35114a;
        String str2 = this.f35115b;
        JSONObject jSONObject = this.f35116c;
        StringBuilder m34593k = AbstractC13186t92.m34593k("MessageToNative(adId=", str, ", command=", str2, ", params=");
        m34593k.append(jSONObject);
        m34593k.append(")");
        return m34593k.toString();
    }

    /* renamed from: a */
    public final C5017gc m21830a(String str, String str2, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(str, "adId");
        AbstractC10379bz0.m10865q(str2, InterfaceC5312f.b.f37475g);
        return new C5017gc(str, str2, jSONObject);
    }

    /* renamed from: a */
    public static /* synthetic */ C5017gc m21828a(C5017gc c5017gc, String str, String str2, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5017gc.f35114a;
        }
        if ((i & 2) != 0) {
            str2 = c5017gc.f35115b;
        }
        if ((i & 4) != 0) {
            jSONObject = c5017gc.f35116c;
        }
        return c5017gc.m21830a(str, str2, jSONObject);
    }

    /* renamed from: a */
    public static final C5017gc m21829a(String str) throws JSONException {
        return f35113d.m21837a(str);
    }
}

package com.ironsource;

import com.ironsource.InterfaceC3363E4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.UUID;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.N5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3526N5 {

    /* renamed from: e */
    static final String f29004e = "euid";

    /* renamed from: f */
    static final String f29005f = "esat";

    /* renamed from: g */
    static final String f29006g = "esfr";

    /* renamed from: h */
    static final int f29007h = 1;

    /* renamed from: a */
    private int f29008a;

    /* renamed from: b */
    private long f29009b;

    /* renamed from: c */
    private int f29010c;

    /* renamed from: d */
    private final JSONObject f29011d;

    public C3526N5(EnumC3544O5 enumC3544O5, JSONObject jSONObject) {
        this(enumC3544O5.m19232c(), jSONObject);
    }

    /* renamed from: a */
    public String m19103a() {
        return this.f29011d.toString();
    }

    /* renamed from: b */
    public JSONObject m19107b() {
        return this.f29011d;
    }

    /* renamed from: c */
    public int m19108c() {
        return this.f29008a;
    }

    /* renamed from: d */
    public long m19109d() {
        return this.f29009b;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3526N5 c3526n5 = (C3526N5) obj;
        return this.f29008a == c3526n5.f29008a && this.f29009b == c3526n5.f29009b && this.f29010c == c3526n5.f29010c && C3513Ma.m19039a(this.f29011d, c3526n5.f29011d);
    }

    public int hashCode() {
        return ((this.f29011d.toString().hashCode() + AbstractC9327Mm1.m4799f(Integer.hashCode(this.f29008a) * 31, 31, this.f29009b)) * 31) + this.f29010c;
    }

    public String toString() {
        return ("{\"eventId\":" + m19108c() + ",\"timestamp\":" + m19109d() + "," + m19103a().substring(1) + "}").replace(",", IOUtils.LINE_SEPARATOR_UNIX);
    }

    public C3526N5(int i, JSONObject jSONObject) {
        this(i, new InterfaceC3363E4.a().mo18200a(), jSONObject);
    }

    /* renamed from: a */
    public void m19104a(int i) {
        this.f29008a = i;
    }

    public C3526N5(int i, long j, String str) throws JSONException {
        this(i, j, IronSourceNetworkBridge.jsonObjectInit(str));
    }

    /* renamed from: a */
    public void m19106a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            this.f29011d.put(str, obj);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public C3526N5(EnumC3544O5 enumC3544O5, long j, JSONObject jSONObject) {
        this(enumC3544O5.m19232c(), j, jSONObject);
    }

    public C3526N5(int i, long j, JSONObject jSONObject) {
        this.f29010c = 1;
        this.f29008a = i;
        this.f29009b = j;
        jSONObject = jSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : jSONObject;
        this.f29011d = jSONObject;
        if (!jSONObject.has(f29004e)) {
            m19106a(f29004e, UUID.randomUUID().toString());
        }
        if (!jSONObject.has(f29005f)) {
            m19106a(f29005f, Integer.valueOf(this.f29010c));
        } else {
            this.f29010c = jSONObject.optInt(f29005f, 1);
        }
    }

    /* renamed from: a */
    public void m19105a(String str) {
        m19106a(f29006g, str);
        int i = this.f29010c + 1;
        this.f29010c = i;
        m19106a(f29005f, Integer.valueOf(i));
    }
}

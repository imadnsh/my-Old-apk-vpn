package com.applovin.impl.sdk.network;

import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import p000.GD0;

/* renamed from: com.applovin.impl.sdk.network.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2800d {

    /* renamed from: a */
    private String f25898a;

    /* renamed from: b */
    private String f25899b;

    /* renamed from: c */
    private String f25900c;

    /* renamed from: d */
    private String f25901d;

    /* renamed from: e */
    private Map f25902e;

    /* renamed from: f */
    private Map f25903f;

    /* renamed from: g */
    private Map f25904g;

    /* renamed from: h */
    private AbstractC2870z4.a f25905h;

    /* renamed from: i */
    private boolean f25906i;

    /* renamed from: j */
    private boolean f25907j;

    /* renamed from: k */
    private boolean f25908k;

    /* renamed from: l */
    private boolean f25909l;

    /* renamed from: m */
    private String f25910m;

    /* renamed from: n */
    private int f25911n;

    /* renamed from: com.applovin.impl.sdk.network.d$b */
    public static class b {

        /* renamed from: a */
        private String f25912a;

        /* renamed from: b */
        private String f25913b;

        /* renamed from: c */
        private String f25914c;

        /* renamed from: d */
        private String f25915d;

        /* renamed from: e */
        private Map f25916e;

        /* renamed from: f */
        private Map f25917f;

        /* renamed from: g */
        private Map f25918g;

        /* renamed from: h */
        private AbstractC2870z4.a f25919h;

        /* renamed from: i */
        private boolean f25920i;

        /* renamed from: j */
        private boolean f25921j;

        /* renamed from: k */
        private boolean f25922k;

        /* renamed from: l */
        private boolean f25923l;

        /* renamed from: a */
        public b m14983a(String str) {
            this.f25915d = str;
            return this;
        }

        /* renamed from: b */
        public b m14987b(String str) {
            this.f25912a = str;
            return this;
        }

        /* renamed from: c */
        public b m14990c(String str) {
            this.f25913b = str;
            return this;
        }

        /* renamed from: d */
        public b m14993d(String str) {
            this.f25914c = str;
            return this;
        }

        /* renamed from: a */
        public b m14984a(Map map) {
            this.f25917f = map;
            return this;
        }

        /* renamed from: b */
        public b m14988b(Map map) {
            this.f25916e = map;
            return this;
        }

        /* renamed from: c */
        public b m14991c(Map map) {
            this.f25918g = map;
            return this;
        }

        /* renamed from: d */
        public b m14994d(boolean z) {
            this.f25922k = z;
            return this;
        }

        /* renamed from: a */
        public b m14982a(AbstractC2870z4.a aVar) {
            this.f25919h = aVar;
            return this;
        }

        /* renamed from: b */
        public b m14989b(boolean z) {
            this.f25923l = z;
            return this;
        }

        /* renamed from: c */
        public b m14992c(boolean z) {
            this.f25921j = z;
            return this;
        }

        /* renamed from: a */
        public b m14985a(boolean z) {
            this.f25920i = z;
            return this;
        }

        /* renamed from: a */
        public C2800d m14986a() {
            return new C2800d(this);
        }
    }

    /* renamed from: b */
    public static b m14953b() {
        return new b();
    }

    /* renamed from: a */
    public void m14954a() {
        Map map = CollectionUtils.map(this.f25902e);
        map.put("postback_ts", String.valueOf(System.currentTimeMillis()));
        this.f25902e = map;
    }

    /* renamed from: c */
    public int m14955c() {
        return this.f25911n;
    }

    /* renamed from: d */
    public String m14956d() {
        return this.f25901d;
    }

    /* renamed from: e */
    public String m14957e() {
        return this.f25910m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f25898a.equals(((C2800d) obj).f25898a);
    }

    /* renamed from: f */
    public AbstractC2870z4.a m14958f() {
        return this.f25905h;
    }

    /* renamed from: g */
    public Map m14959g() {
        return this.f25903f;
    }

    /* renamed from: h */
    public String m14960h() {
        return this.f25899b;
    }

    public int hashCode() {
        return this.f25898a.hashCode();
    }

    /* renamed from: i */
    public Map m14961i() {
        return this.f25902e;
    }

    /* renamed from: j */
    public Map m14962j() {
        return this.f25904g;
    }

    /* renamed from: k */
    public String m14963k() {
        return this.f25900c;
    }

    /* renamed from: l */
    public void m14964l() {
        this.f25911n++;
    }

    /* renamed from: m */
    public boolean m14965m() {
        return this.f25908k;
    }

    /* renamed from: n */
    public boolean m14966n() {
        return this.f25906i;
    }

    /* renamed from: o */
    public boolean m14967o() {
        return this.f25907j;
    }

    /* renamed from: p */
    public boolean m14968p() {
        return this.f25909l;
    }

    /* renamed from: q */
    public JSONObject m14969q() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uniqueId", this.f25898a);
        jSONObject.put("communicatorRequestId", this.f25910m);
        jSONObject.put("httpMethod", this.f25899b);
        jSONObject.put("targetUrl", this.f25900c);
        jSONObject.put("backupUrl", this.f25901d);
        jSONObject.put("encodingType", this.f25905h);
        jSONObject.put("isEncodingEnabled", this.f25906i);
        jSONObject.put("gzipBodyEncoding", this.f25907j);
        jSONObject.put("isAllowedPreInitEvent", this.f25908k);
        jSONObject.put("attemptNumber", this.f25911n);
        if (this.f25902e != null) {
            jSONObject.put("parameters", new JSONObject(this.f25902e));
        }
        if (this.f25903f != null) {
            jSONObject.put("httpHeaders", new JSONObject(this.f25903f));
        }
        if (this.f25904g != null) {
            jSONObject.put("requestBody", new JSONObject(this.f25904g));
        }
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PostbackRequest{uniqueId='");
        sb.append(this.f25898a);
        sb.append("', communicatorRequestId='");
        sb.append(this.f25910m);
        sb.append("', httpMethod='");
        sb.append(this.f25899b);
        sb.append("', targetUrl='");
        sb.append(this.f25900c);
        sb.append("', backupUrl='");
        sb.append(this.f25901d);
        sb.append("', attemptNumber=");
        sb.append(this.f25911n);
        sb.append(", isEncodingEnabled=");
        sb.append(this.f25906i);
        sb.append(", isGzipBodyEncoding=");
        sb.append(this.f25907j);
        sb.append(", isAllowedPreInitEvent=");
        sb.append(this.f25908k);
        sb.append(", shouldFireInWebView=");
        return GD0.m2532n(sb, this.f25909l, '}');
    }

    public C2800d(JSONObject jSONObject, C2782l c2782l) {
        String string = JsonUtils.getString(jSONObject, "uniqueId", UUID.randomUUID().toString());
        String string2 = JsonUtils.getString(jSONObject, "communicatorRequestId", "");
        String string3 = JsonUtils.getString(jSONObject, "httpMethod", "");
        String string4 = jSONObject.getString("targetUrl");
        String string5 = JsonUtils.getString(jSONObject, "backupUrl", "");
        int i = jSONObject.getInt("attemptNumber");
        Map synchronizedMap = JsonUtils.valueExists(jSONObject, "parameters") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("parameters"))) : new HashMap();
        Map synchronizedMap2 = JsonUtils.valueExists(jSONObject, "httpHeaders") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("httpHeaders"))) : new HashMap();
        Map synchronizedMap3 = JsonUtils.valueExists(jSONObject, "requestBody") ? Collections.synchronizedMap(JsonUtils.toStringObjectMap(jSONObject.getJSONObject("requestBody"))) : new HashMap();
        this.f25898a = string;
        this.f25899b = string3;
        this.f25910m = string2;
        this.f25900c = string4;
        this.f25901d = string5;
        this.f25902e = synchronizedMap;
        this.f25903f = synchronizedMap2;
        this.f25904g = synchronizedMap3;
        this.f25905h = AbstractC2870z4.a.m15871a(jSONObject.optInt("encodingType", AbstractC2870z4.a.DEFAULT.m15873b()));
        this.f25906i = jSONObject.optBoolean("isEncodingEnabled", false);
        this.f25907j = jSONObject.optBoolean("gzipBodyEncoding", false);
        this.f25908k = jSONObject.optBoolean("isAllowedPreInitEvent", false);
        this.f25909l = jSONObject.optBoolean("shouldFireInWebView", false);
        this.f25911n = i;
    }

    private C2800d(b bVar) {
        this.f25898a = UUID.randomUUID().toString();
        this.f25899b = bVar.f25913b;
        this.f25900c = bVar.f25914c;
        this.f25901d = bVar.f25915d;
        this.f25902e = bVar.f25916e;
        this.f25903f = bVar.f25917f;
        this.f25904g = bVar.f25918g;
        this.f25905h = bVar.f25919h;
        this.f25906i = bVar.f25920i;
        this.f25907j = bVar.f25921j;
        this.f25908k = bVar.f25922k;
        this.f25909l = bVar.f25923l;
        this.f25910m = bVar.f25912a;
        this.f25911n = 0;
    }
}

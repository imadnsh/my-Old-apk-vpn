package com.applovin.impl.sdk.network;

import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.sdk.C2782l;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p000.GD0;

/* renamed from: com.applovin.impl.sdk.network.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2797a {

    /* renamed from: a */
    private String f25848a;

    /* renamed from: b */
    private String f25849b;

    /* renamed from: c */
    private Map f25850c;

    /* renamed from: d */
    private Map f25851d;

    /* renamed from: e */
    private final JSONObject f25852e;

    /* renamed from: f */
    private String f25853f;

    /* renamed from: g */
    private final Object f25854g;

    /* renamed from: h */
    private final int f25855h;

    /* renamed from: i */
    private int f25856i;

    /* renamed from: j */
    private final int f25857j;

    /* renamed from: k */
    private final int f25858k;

    /* renamed from: l */
    private final boolean f25859l;

    /* renamed from: m */
    private final boolean f25860m;

    /* renamed from: n */
    private final boolean f25861n;

    /* renamed from: o */
    private final boolean f25862o;

    /* renamed from: p */
    private final AbstractC2870z4.a f25863p;

    /* renamed from: q */
    private final boolean f25864q;

    /* renamed from: r */
    private final boolean f25865r;

    /* renamed from: com.applovin.impl.sdk.network.a$a */
    public static class a {

        /* renamed from: a */
        String f25866a;

        /* renamed from: b */
        String f25867b;

        /* renamed from: c */
        String f25868c;

        /* renamed from: e */
        Map f25870e;

        /* renamed from: f */
        JSONObject f25871f;

        /* renamed from: g */
        Object f25872g;

        /* renamed from: i */
        int f25874i;

        /* renamed from: j */
        int f25875j;

        /* renamed from: k */
        boolean f25876k;

        /* renamed from: m */
        boolean f25878m;

        /* renamed from: n */
        boolean f25879n;

        /* renamed from: o */
        boolean f25880o;

        /* renamed from: p */
        boolean f25881p;

        /* renamed from: q */
        AbstractC2870z4.a f25882q;

        /* renamed from: h */
        int f25873h = 1;

        /* renamed from: l */
        boolean f25877l = true;

        /* renamed from: d */
        Map f25869d = new HashMap();

        public a(C2782l c2782l) {
            this.f25874i = ((Integer) c2782l.m14652a(C2548c5.f23641b3)).intValue();
            this.f25875j = ((Integer) c2782l.m14652a(C2548c5.f23633a3)).intValue();
            this.f25878m = ((Boolean) c2782l.m14652a(C2548c5.f23839x3)).booleanValue();
            this.f25879n = ((Boolean) c2782l.m14652a(C2548c5.f23814u5)).booleanValue();
            this.f25882q = AbstractC2870z4.a.m15871a(((Integer) c2782l.m14652a(C2548c5.f23823v5)).intValue());
            this.f25881p = ((Boolean) c2782l.m14652a(C2548c5.f23596V5)).booleanValue();
        }

        /* renamed from: a */
        public a mo14915a(Map map) {
            this.f25870e = map;
            return this;
        }

        /* renamed from: b */
        public a mo14920b(String str) {
            this.f25867b = str;
            return this;
        }

        /* renamed from: c */
        public a mo14924c(String str) {
            this.f25866a = str;
            return this;
        }

        /* renamed from: d */
        public a m14926d(boolean z) {
            this.f25877l = z;
            return this;
        }

        /* renamed from: e */
        public a m14927e(boolean z) {
            this.f25878m = z;
            return this;
        }

        /* renamed from: f */
        public a m14928f(boolean z) {
            this.f25880o = z;
            return this;
        }

        /* renamed from: a */
        public a mo14916a(JSONObject jSONObject) {
            this.f25871f = jSONObject;
            return this;
        }

        /* renamed from: b */
        public a mo14921b(Map map) {
            this.f25869d = map;
            return this;
        }

        /* renamed from: c */
        public a mo14923c(int i) {
            this.f25874i = i;
            return this;
        }

        /* renamed from: a */
        public a mo14914a(String str) {
            this.f25868c = str;
            return this;
        }

        /* renamed from: b */
        public a mo14919b(int i) {
            this.f25875j = i;
            return this;
        }

        /* renamed from: c */
        public a m14925c(boolean z) {
            this.f25876k = z;
            return this;
        }

        /* renamed from: a */
        public a mo14913a(Object obj) {
            this.f25872g = obj;
            return this;
        }

        /* renamed from: b */
        public a mo14922b(boolean z) {
            this.f25881p = z;
            return this;
        }

        /* renamed from: a */
        public a mo14911a(int i) {
            this.f25873h = i;
            return this;
        }

        /* renamed from: a */
        public a mo14917a(boolean z) {
            this.f25879n = z;
            return this;
        }

        /* renamed from: a */
        public a mo14912a(AbstractC2870z4.a aVar) {
            this.f25882q = aVar;
            return this;
        }

        /* renamed from: a */
        public C2797a mo14918a() {
            return new C2797a(this);
        }
    }

    public C2797a(a aVar) {
        this.f25848a = aVar.f25867b;
        this.f25849b = aVar.f25866a;
        this.f25850c = aVar.f25869d;
        this.f25851d = aVar.f25870e;
        this.f25852e = aVar.f25871f;
        this.f25853f = aVar.f25868c;
        this.f25854g = aVar.f25872g;
        int i = aVar.f25873h;
        this.f25855h = i;
        this.f25856i = i;
        this.f25857j = aVar.f25874i;
        this.f25858k = aVar.f25875j;
        this.f25859l = aVar.f25876k;
        this.f25860m = aVar.f25877l;
        this.f25861n = aVar.f25878m;
        this.f25862o = aVar.f25879n;
        this.f25863p = aVar.f25882q;
        this.f25864q = aVar.f25880o;
        this.f25865r = aVar.f25881p;
    }

    /* renamed from: a */
    public String m14889a() {
        return this.f25853f;
    }

    /* renamed from: b */
    public void m14893b(String str) {
        this.f25848a = str;
    }

    /* renamed from: c */
    public void m14895c(String str) {
        this.f25849b = str;
    }

    /* renamed from: d */
    public Object m14896d() {
        return this.f25854g;
    }

    /* renamed from: e */
    public AbstractC2870z4.a m14897e() {
        return this.f25863p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2797a)) {
            return false;
        }
        C2797a c2797a = (C2797a) obj;
        String str = this.f25848a;
        if (str == null ? c2797a.f25848a != null : !str.equals(c2797a.f25848a)) {
            return false;
        }
        Map map = this.f25850c;
        if (map == null ? c2797a.f25850c != null : !map.equals(c2797a.f25850c)) {
            return false;
        }
        Map map2 = this.f25851d;
        if (map2 == null ? c2797a.f25851d != null : !map2.equals(c2797a.f25851d)) {
            return false;
        }
        String str2 = this.f25853f;
        if (str2 == null ? c2797a.f25853f != null : !str2.equals(c2797a.f25853f)) {
            return false;
        }
        String str3 = this.f25849b;
        if (str3 == null ? c2797a.f25849b != null : !str3.equals(c2797a.f25849b)) {
            return false;
        }
        JSONObject jSONObject = this.f25852e;
        if (jSONObject == null ? c2797a.f25852e != null : !jSONObject.equals(c2797a.f25852e)) {
            return false;
        }
        Object obj2 = this.f25854g;
        if (obj2 == null ? c2797a.f25854g == null : obj2.equals(c2797a.f25854g)) {
            return this.f25855h == c2797a.f25855h && this.f25856i == c2797a.f25856i && this.f25857j == c2797a.f25857j && this.f25858k == c2797a.f25858k && this.f25859l == c2797a.f25859l && this.f25860m == c2797a.f25860m && this.f25861n == c2797a.f25861n && this.f25862o == c2797a.f25862o && this.f25863p == c2797a.f25863p && this.f25864q == c2797a.f25864q && this.f25865r == c2797a.f25865r;
        }
        return false;
    }

    /* renamed from: f */
    public String m14898f() {
        return this.f25848a;
    }

    /* renamed from: g */
    public Map m14899g() {
        return this.f25851d;
    }

    /* renamed from: h */
    public String m14900h() {
        return this.f25849b;
    }

    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.f25848a;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25853f;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25849b;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Object obj = this.f25854g;
        int m15873b = ((((this.f25863p.m15873b() + ((((((((((((((((((hashCode4 + (obj != null ? obj.hashCode() : 0)) * 31) + this.f25855h) * 31) + this.f25856i) * 31) + this.f25857j) * 31) + this.f25858k) * 31) + (this.f25859l ? 1 : 0)) * 31) + (this.f25860m ? 1 : 0)) * 31) + (this.f25861n ? 1 : 0)) * 31) + (this.f25862o ? 1 : 0)) * 31)) * 31) + (this.f25864q ? 1 : 0)) * 31) + (this.f25865r ? 1 : 0);
        Map map = this.f25850c;
        if (map != null) {
            m15873b = (m15873b * 31) + map.hashCode();
        }
        Map map2 = this.f25851d;
        if (map2 != null) {
            m15873b = (m15873b * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.f25852e;
        if (jSONObject == null) {
            return m15873b;
        }
        char[] charArray = jSONObject.toString().toCharArray();
        Arrays.sort(charArray);
        return new String(charArray).hashCode() + (m15873b * 31);
    }

    /* renamed from: i */
    public Map m14901i() {
        return this.f25850c;
    }

    /* renamed from: j */
    public int m14902j() {
        return this.f25856i;
    }

    /* renamed from: k */
    public int m14903k() {
        return this.f25858k;
    }

    /* renamed from: l */
    public int m14904l() {
        return this.f25857j;
    }

    /* renamed from: m */
    public boolean m14905m() {
        return this.f25862o;
    }

    /* renamed from: n */
    public boolean m14906n() {
        return this.f25859l;
    }

    /* renamed from: o */
    public boolean m14907o() {
        return this.f25865r;
    }

    /* renamed from: p */
    public boolean m14908p() {
        return this.f25860m;
    }

    /* renamed from: q */
    public boolean m14909q() {
        return this.f25861n;
    }

    /* renamed from: r */
    public boolean m14910r() {
        return this.f25864q;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HttpRequest {endpoint=");
        sb.append(this.f25848a);
        sb.append(", backupEndpoint=");
        sb.append(this.f25853f);
        sb.append(", httpMethod=");
        sb.append(this.f25849b);
        sb.append(", httpHeaders=");
        sb.append(this.f25851d);
        sb.append(", body=");
        sb.append(this.f25852e);
        sb.append(", emptyResponse=");
        sb.append(this.f25854g);
        sb.append(", initialRetryAttempts=");
        sb.append(this.f25855h);
        sb.append(", retryAttemptsLeft=");
        sb.append(this.f25856i);
        sb.append(", timeoutMillis=");
        sb.append(this.f25857j);
        sb.append(", retryDelayMillis=");
        sb.append(this.f25858k);
        sb.append(", exponentialRetries=");
        sb.append(this.f25859l);
        sb.append(", retryOnAllErrors=");
        sb.append(this.f25860m);
        sb.append(", retryOnNoConnection=");
        sb.append(this.f25861n);
        sb.append(", encodingEnabled=");
        sb.append(this.f25862o);
        sb.append(", encodingType=");
        sb.append(this.f25863p);
        sb.append(", trackConnectionSpeed=");
        sb.append(this.f25864q);
        sb.append(", gzipBodyEncoding=");
        return GD0.m2532n(sb, this.f25865r, '}');
    }

    /* renamed from: a */
    public void m14891a(String str) {
        this.f25853f = str;
    }

    /* renamed from: b */
    public JSONObject m14892b() {
        return this.f25852e;
    }

    /* renamed from: c */
    public int m14894c() {
        return this.f25855h - this.f25856i;
    }

    /* renamed from: a */
    public void m14890a(int i) {
        this.f25856i = i;
    }

    /* renamed from: a */
    public static a m14888a(C2782l c2782l) {
        return new a(c2782l);
    }
}

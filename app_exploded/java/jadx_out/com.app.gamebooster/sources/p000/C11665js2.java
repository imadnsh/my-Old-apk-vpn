package p000;

import java.util.List;
import java.util.Map;

/* renamed from: js2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11665js2 {

    /* renamed from: a */
    public final String f50424a;

    /* renamed from: b */
    public final String f50425b;

    /* renamed from: c */
    public final Map f50426c;

    /* renamed from: d */
    public final String f50427d;

    /* renamed from: e */
    public final boolean f50428e;

    /* renamed from: f */
    public final String f50429f;

    /* renamed from: g */
    public final boolean f50430g;

    /* renamed from: h */
    public final String f50431h;

    /* renamed from: i */
    public final boolean f50432i;

    /* renamed from: j */
    public final boolean f50433j;

    /* renamed from: k */
    public final boolean f50434k;

    /* renamed from: l */
    public final boolean f50435l;

    /* renamed from: m */
    public final boolean f50436m;

    /* renamed from: n */
    public final boolean f50437n;

    /* renamed from: o */
    public final Object f50438o;

    /* renamed from: p */
    public final Object f50439p;

    /* renamed from: q */
    public final Object f50440q;

    /* renamed from: r */
    public final Object f50441r;

    /* renamed from: s */
    public final boolean f50442s;

    /* renamed from: t */
    public final String f50443t;

    /* renamed from: u */
    public final Object f50444u;

    /* renamed from: v */
    public final long f50445v;

    public C11665js2(String str, String str2, Map map, String str3, boolean z, String str4, boolean z2, String str5, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, List list, List list2, List list3, List list4, boolean z9, String str6, List list5, long j) {
        this.f50424a = str;
        this.f50425b = str2;
        this.f50426c = map;
        this.f50427d = str3;
        this.f50428e = z;
        this.f50429f = str4;
        this.f50430g = z2;
        this.f50431h = str5;
        this.f50432i = z3;
        this.f50433j = z4;
        this.f50434k = z5;
        this.f50435l = z6;
        this.f50436m = z7;
        this.f50437n = z8;
        this.f50438o = list;
        this.f50439p = list2;
        this.f50440q = list3;
        this.f50441r = list4;
        this.f50442s = z9;
        this.f50443t = str6;
        this.f50444u = list5;
        this.f50445v = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11665js2)) {
            return false;
        }
        C11665js2 c11665js2 = (C11665js2) obj;
        return this.f50424a.equals(c11665js2.f50424a) && this.f50425b.equals(c11665js2.f50425b) && this.f50426c.equals(c11665js2.f50426c) && this.f50427d.equals(c11665js2.f50427d) && this.f50428e == c11665js2.f50428e && this.f50429f.equals(c11665js2.f50429f) && this.f50430g == c11665js2.f50430g && this.f50431h.equals(c11665js2.f50431h) && this.f50432i == c11665js2.f50432i && this.f50433j == c11665js2.f50433j && this.f50434k == c11665js2.f50434k && this.f50435l == c11665js2.f50435l && this.f50436m == c11665js2.f50436m && this.f50437n == c11665js2.f50437n && this.f50438o.equals(c11665js2.f50438o) && this.f50439p.equals(c11665js2.f50439p) && this.f50440q.equals(c11665js2.f50440q) && this.f50441r.equals(c11665js2.f50441r) && this.f50442s == c11665js2.f50442s && this.f50443t.equals(c11665js2.f50443t) && this.f50444u.equals(c11665js2.f50444u) && this.f50445v == c11665js2.f50445v;
    }

    public final int hashCode() {
        return Long.hashCode(this.f50445v) + ((this.f50444u.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34587e((this.f50441r.hashCode() + ((this.f50440q.hashCode() + ((this.f50439p.hashCode() + ((this.f50438o.hashCode() + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(AbstractC0804Lz.m4588e(AbstractC13186t92.m34585c(this.f50424a.hashCode() * 31, 31, this.f50425b), 31, this.f50426c), 31, this.f50427d), 31, this.f50428e), 31, this.f50429f), 31, this.f50430g), 31, this.f50431h), 31, this.f50432i), 31, this.f50433j), 31, this.f50434k), 31, this.f50435l), 31, this.f50436m), 31, this.f50437n)) * 31)) * 31)) * 31)) * 31, 31, this.f50442s), 31, this.f50443t)) * 31);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("WebViewOptions(instanceId=", this.f50424a, ", url=", this.f50425b, ", headers=");
        m34593k.append(this.f50426c);
        m34593k.append(", backgroundColor=");
        m34593k.append(this.f50427d);
        m34593k.append(", showCloseButton=");
        m34593k.append(this.f50428e);
        m34593k.append(", closeButtonPosition=");
        m34593k.append(this.f50429f);
        m34593k.append(", showLoadingIndicator=");
        m34593k.append(this.f50430g);
        m34593k.append(", loadingIndicatorColor=");
        m34593k.append(this.f50431h);
        m34593k.append(", javaScriptEnabled=");
        m34593k.append(this.f50432i);
        m34593k.append(", domStorageEnabled=");
        m34593k.append(this.f50433j);
        m34593k.append(", cacheEnabled=");
        m34593k.append(this.f50434k);
        m34593k.append(", incognito=");
        m34593k.append(this.f50435l);
        m34593k.append(", sharedCookiesEnabled=");
        m34593k.append(this.f50436m);
        m34593k.append(", androidBackGoesBack=");
        m34593k.append(this.f50437n);
        m34593k.append(", closeOnUrlPatterns=");
        m34593k.append(this.f50438o);
        m34593k.append(", blockedUrlPatterns=");
        m34593k.append(this.f50439p);
        m34593k.append(", externalUrlPatterns=");
        m34593k.append(this.f50440q);
        m34593k.append(", singleLoadUrlPatterns=");
        m34593k.append(this.f50441r);
        m34593k.append(", clearHistoryAfterFirstNonSingleLoad=");
        m34593k.append(this.f50442s);
        m34593k.append(", messageHandlerName=");
        m34593k.append(this.f50443t);
        m34593k.append(", messageAllowedOrigins=");
        m34593k.append(this.f50444u);
        m34593k.append(", initialLoadTimeoutMs=");
        m34593k.append(this.f50445v);
        m34593k.append(")");
        return m34593k.toString();
    }
}

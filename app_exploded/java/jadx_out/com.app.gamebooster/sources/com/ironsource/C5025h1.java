package com.ironsource;

/* renamed from: com.ironsource.h1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5025h1 extends C3337Ce {

    /* renamed from: h */
    private static String f35143h = "type";

    /* renamed from: i */
    private static String f35144i = "numOfAdUnits";

    /* renamed from: j */
    private static String f35145j = "firstCampaignCredits";

    /* renamed from: k */
    private static String f35146k = "totalNumberCredits";

    /* renamed from: l */
    private static String f35147l = "productType";

    /* renamed from: b */
    private String f35148b;

    /* renamed from: c */
    private String f35149c;

    /* renamed from: d */
    private String f35150d;

    /* renamed from: e */
    private String f35151e;

    /* renamed from: f */
    private String f35152f;

    /* renamed from: g */
    private boolean f35153g;

    public C5025h1(String str) {
        super(str);
        if (m17941a(f35143h)) {
            m21864k(m17945d(f35143h));
        }
        if (m17941a(f35144i)) {
            m21861h(m17945d(f35144i));
            m21853a(true);
        } else {
            m21853a(false);
        }
        if (m17941a(f35145j)) {
            m21859g(m17945d(f35145j));
        }
        if (m17941a(f35146k)) {
            m21863j(m17945d(f35146k));
        }
        if (m17941a(f35147l)) {
            m21862i(m17945d(f35147l));
        }
    }

    /* renamed from: a */
    private void m21853a(boolean z) {
        this.f35153g = z;
    }

    /* renamed from: b */
    public String m21854b() {
        return this.f35151e;
    }

    /* renamed from: c */
    public String m21855c() {
        return this.f35150d;
    }

    /* renamed from: d */
    public String m21856d() {
        return this.f35149c;
    }

    /* renamed from: e */
    public String m21857e() {
        return this.f35152f;
    }

    /* renamed from: f */
    public String m21858f() {
        return this.f35148b;
    }

    /* renamed from: g */
    public void m21859g(String str) {
        this.f35151e = str;
    }

    /* renamed from: h */
    public void m21861h(String str) {
        this.f35150d = str;
    }

    /* renamed from: i */
    public void m21862i(String str) {
        this.f35149c = str;
    }

    /* renamed from: j */
    public void m21863j(String str) {
        this.f35152f = str;
    }

    /* renamed from: k */
    public void m21864k(String str) {
        this.f35148b = str;
    }

    /* renamed from: g */
    public boolean m21860g() {
        return this.f35153g;
    }
}

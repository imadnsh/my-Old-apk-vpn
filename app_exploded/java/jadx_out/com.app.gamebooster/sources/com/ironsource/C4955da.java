package com.ironsource;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.da */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4955da {

    /* renamed from: a */
    private final boolean f34858a;

    /* renamed from: b */
    private String f34859b;

    /* renamed from: c */
    private String f34860c;

    /* renamed from: d */
    private boolean f34861d;

    /* renamed from: e */
    private C5364u8 f34862e;

    /* renamed from: f */
    private Map<String, String> f34863f;

    /* renamed from: g */
    private InterfaceC4958dd f34864g;

    /* renamed from: h */
    private String f34865h;

    /* renamed from: i */
    private boolean f34866i;

    /* renamed from: j */
    private boolean f34867j;

    public C4955da(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, String str3, Map<String, String> map, InterfaceC4958dd interfaceC4958dd, C5364u8 c5364u8) {
        this.f34859b = str;
        this.f34860c = str2;
        this.f34858a = z;
        this.f34861d = z2;
        this.f34863f = map;
        this.f34864g = interfaceC4958dd;
        this.f34862e = c5364u8;
        this.f34866i = z3;
        this.f34867j = z4;
        this.f34865h = str3;
    }

    /* renamed from: a */
    public Map<String, String> m21443a() {
        HashMap hashMap = new HashMap();
        hashMap.put("instanceId", this.f34859b);
        hashMap.put("instanceName", this.f34860c);
        hashMap.put("rewarded", Boolean.toString(this.f34858a));
        hashMap.put("inAppBidding", Boolean.toString(this.f34861d));
        hashMap.put("isOneFlow", Boolean.toString(this.f34866i));
        hashMap.put(C5126m4.f35753s, String.valueOf(2));
        C5364u8 c5364u8 = this.f34862e;
        hashMap.put("width", c5364u8 != null ? Integer.toString(c5364u8.m24372c()) : "0");
        C5364u8 c5364u82 = this.f34862e;
        hashMap.put("height", c5364u82 != null ? Integer.toString(c5364u82.m24370a()) : "0");
        C5364u8 c5364u83 = this.f34862e;
        hashMap.put("label", c5364u83 != null ? c5364u83.m24371b() : "");
        hashMap.put(C5126m4.f35757w, Boolean.toString(m21453i()));
        if (this.f34867j) {
            hashMap.put("isMultipleAdObjects", "true");
        }
        String str = this.f34865h;
        if (str != null) {
            hashMap.put("adUnitId", str);
        }
        Map<String, String> map = this.f34863f;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    /* renamed from: b */
    public final InterfaceC4958dd m21446b() {
        return this.f34864g;
    }

    /* renamed from: c */
    public String m21447c() {
        return this.f34865h;
    }

    /* renamed from: d */
    public Map<String, String> m21448d() {
        return this.f34863f;
    }

    /* renamed from: e */
    public String m21449e() {
        return this.f34859b;
    }

    /* renamed from: f */
    public String m21450f() {
        return this.f34860c.replaceAll("IronSource_", "");
    }

    /* renamed from: g */
    public String m21451g() {
        return this.f34860c;
    }

    /* renamed from: h */
    public C5364u8 m21452h() {
        return this.f34862e;
    }

    /* renamed from: i */
    public boolean m21453i() {
        return m21452h() != null && m21452h().m24373d();
    }

    /* renamed from: j */
    public boolean m21454j() {
        return this.f34861d;
    }

    /* renamed from: k */
    public boolean m21455k() {
        return m21454j() || m21457m();
    }

    /* renamed from: l */
    public boolean m21456l() {
        return this.f34867j;
    }

    /* renamed from: m */
    public boolean m21457m() {
        return this.f34866i;
    }

    /* renamed from: n */
    public boolean m21458n() {
        return this.f34858a;
    }

    /* renamed from: a */
    public void m21444a(InterfaceC4958dd interfaceC4958dd) {
        this.f34864g = interfaceC4958dd;
    }

    /* renamed from: a */
    public void m21445a(String str) {
        this.f34865h = str;
    }
}

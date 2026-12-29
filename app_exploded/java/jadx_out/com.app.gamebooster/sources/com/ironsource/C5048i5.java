package com.ironsource;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.i5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5048i5 {

    /* renamed from: h */
    public static final int f35233h = 0;

    /* renamed from: i */
    public static final int f35234i = 1;

    /* renamed from: j */
    public static final int f35235j = 2;

    /* renamed from: k */
    public static final int f35236k = 3;

    /* renamed from: l */
    public static final int f35237l = -1;

    /* renamed from: a */
    private String f35238a;

    /* renamed from: b */
    private String f35239b;

    /* renamed from: c */
    private int f35240c;

    /* renamed from: d */
    private Map<String, String> f35241d;

    /* renamed from: e */
    private int f35242e;

    /* renamed from: f */
    private boolean f35243f;

    /* renamed from: g */
    private C4955da f35244g;

    public C5048i5(String str, String str2, Map<String, String> map, InterfaceC4958dd interfaceC4958dd) {
        this.f35240c = -1;
        this.f35239b = str;
        this.f35238a = str2;
        this.f35241d = map;
        this.f35242e = 0;
        this.f35243f = false;
        this.f35244g = null;
    }

    /* renamed from: a */
    public void m22003a(boolean z) {
        this.f35243f = z;
    }

    /* renamed from: b */
    public synchronized void m22006b(int i) {
        this.f35242e = i;
    }

    /* renamed from: c */
    public C4955da m22007c() {
        return this.f35244g;
    }

    /* renamed from: d */
    public boolean m22009d() {
        return this.f35243f;
    }

    /* renamed from: e */
    public int m22010e() {
        return this.f35242e;
    }

    /* renamed from: f */
    public String m22011f() {
        return this.f35238a;
    }

    /* renamed from: g */
    public Map<String, String> m22012g() {
        return this.f35241d;
    }

    /* renamed from: h */
    public String m22013h() {
        return this.f35239b;
    }

    /* renamed from: i */
    public InterfaceC4958dd m22014i() {
        if (this.f35244g != null) {
            return m22007c().m21446b();
        }
        return null;
    }

    /* renamed from: j */
    public int m22015j() {
        return this.f35240c;
    }

    /* renamed from: k */
    public boolean m22016k() {
        Map<String, String> map = this.f35241d;
        if (map == null || !map.containsKey("rewarded")) {
            return false;
        }
        return Boolean.parseBoolean(this.f35241d.get("rewarded"));
    }

    /* renamed from: a */
    public boolean m22004a(int i) {
        return this.f35240c == i;
    }

    /* renamed from: b */
    public Map<String, String> m22005b() {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceId", this.f35239b);
        hashMap.put("demandSourceName", this.f35238a);
        Map<String, String> map = this.f35241d;
        if (map != null) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    /* renamed from: c */
    public void m22008c(int i) {
        this.f35240c = i;
    }

    /* renamed from: a */
    public void m22002a() {
        Map<String, String> map = this.f35241d;
        if (map != null) {
            map.clear();
        }
        this.f35241d = null;
    }

    public C5048i5(C4955da c4955da) {
        this(c4955da.m21449e(), c4955da.m21451g(), c4955da.m21443a(), c4955da.m21446b());
        this.f35244g = c4955da;
    }
}

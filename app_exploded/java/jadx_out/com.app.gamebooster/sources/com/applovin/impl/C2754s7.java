package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.UUID;

/* renamed from: com.applovin.impl.s7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2754s7 {

    /* renamed from: a */
    private final C2782l f25486a;

    /* renamed from: b */
    private String f25487b;

    /* renamed from: c */
    private final String f25488c = m14123a(C2568e5.f24018l);

    /* renamed from: d */
    private final String f25489d = m14123a(C2568e5.f24019m);

    /* renamed from: e */
    private String f25490e = (String) C2578f5.m12269a(C2568e5.f24020n, (Object) null, C2782l.m14609p());

    /* renamed from: f */
    private String f25491f = (String) C2578f5.m12269a(C2568e5.f24021o, (Object) null, C2782l.m14609p());

    public C2754s7(C2782l c2782l) {
        this.f25486a = c2782l;
        m14127a(m14125f());
    }

    /* renamed from: f */
    private String m14125f() {
        if (!((Boolean) this.f25486a.m14652a(C2548c5.f23570S3)).booleanValue()) {
            this.f25486a.m14676c(C2568e5.f24017k);
        }
        String str = (String) this.f25486a.m14653a(C2568e5.f24017k);
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        this.f25486a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25486a.m14635Q().m15050a("AppLovinSdk", "Using identifier (" + str + ") from previous session");
        }
        return str;
    }

    /* renamed from: a */
    public String m14126a() {
        return this.f25489d;
    }

    /* renamed from: b */
    public String m14128b() {
        return this.f25490e;
    }

    /* renamed from: c */
    public String m14130c() {
        return this.f25488c;
    }

    /* renamed from: d */
    public String m14132d() {
        return this.f25491f;
    }

    /* renamed from: e */
    public String m14133e() {
        return this.f25487b;
    }

    /* renamed from: a */
    private String m14123a(C2568e5 c2568e5) {
        String str = (String) C2578f5.m12269a(c2568e5, (Object) null, C2782l.m14609p());
        if (StringUtils.isValidString(str)) {
            return str;
        }
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        C2578f5.m12275b(c2568e5, lowerCase, C2782l.m14609p());
        return lowerCase;
    }

    /* renamed from: b */
    public void m14129b(String str) {
        this.f25490e = str;
        C2578f5.m12275b(C2568e5.f24020n, str, C2782l.m14609p());
    }

    /* renamed from: c */
    public void m14131c(String str) {
        this.f25491f = str;
        C2578f5.m12275b(C2568e5.f24021o, str, C2782l.m14609p());
    }

    /* renamed from: a */
    public void m14127a(String str) {
        if (((Boolean) this.f25486a.m14652a(C2548c5.f23570S3)).booleanValue()) {
            this.f25486a.m14671b(C2568e5.f24017k, str);
        }
        this.f25487b = str;
        this.f25486a.m14709u().m14558b(str, m14126a());
    }

    /* renamed from: a */
    public static String m14124a(C2782l c2782l) {
        C2568e5 c2568e5 = C2568e5.f24022p;
        String str = (String) c2782l.m14653a(c2568e5);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String valueOf = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        c2782l.m14671b(c2568e5, valueOf);
        return valueOf;
    }
}

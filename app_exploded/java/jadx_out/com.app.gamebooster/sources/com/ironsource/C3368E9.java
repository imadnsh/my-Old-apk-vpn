package com.ironsource;

import com.ironsource.C5126m4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.E9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3368E9 {

    /* renamed from: a */
    private final String f28335a;

    /* renamed from: b */
    private final String f28336b;

    /* renamed from: c */
    private final EnumC3404G9 f28337c;

    /* renamed from: d */
    private final JSONObject f28338d;

    public C3368E9(String str, String str2, EnumC3404G9 enumC3404G9, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(str2, C5126m4.f.f35841c);
        AbstractC10379bz0.m10865q(enumC3404G9, C5126m4.f.f35843e);
        this.f28335a = str;
        this.f28336b = str2;
        this.f28337c = enumC3404G9;
        this.f28338d = jSONObject;
    }

    /* renamed from: a */
    public final String m18205a() {
        return this.f28335a;
    }

    /* renamed from: b */
    public final String m18206b() {
        return this.f28336b;
    }

    /* renamed from: c */
    public final EnumC3404G9 m18207c() {
        return this.f28337c;
    }

    /* renamed from: d */
    public final JSONObject m18208d() {
        return this.f28338d;
    }

    /* renamed from: e */
    public final JSONObject m18209e() {
        return this.f28338d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3368E9)) {
            return false;
        }
        C3368E9 c3368e9 = (C3368E9) obj;
        return AbstractC10379bz0.m10859k(this.f28335a, c3368e9.f28335a) && AbstractC10379bz0.m10859k(this.f28336b, c3368e9.f28336b) && this.f28337c == c3368e9.f28337c && AbstractC10379bz0.m10859k(this.f28338d, c3368e9.f28338d);
    }

    /* renamed from: f */
    public final String m18210f() {
        return this.f28336b;
    }

    /* renamed from: g */
    public final EnumC3404G9 m18211g() {
        return this.f28337c;
    }

    /* renamed from: h */
    public final String m18212h() {
        return this.f28335a;
    }

    public int hashCode() {
        int hashCode = (this.f28337c.hashCode() + AbstractC13186t92.m34585c(this.f28335a.hashCode() * 31, 31, this.f28336b)) * 31;
        JSONObject jSONObject = this.f28338d;
        return hashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        String str = this.f28335a;
        String str2 = this.f28336b;
        EnumC3404G9 enumC3404G9 = this.f28337c;
        JSONObject jSONObject = this.f28338d;
        StringBuilder m34593k = AbstractC13186t92.m34593k("InlineStoreRequest(url=", str, ", storePackage=", str2, ", strategy=");
        m34593k.append(enumC3404G9);
        m34593k.append(", extras=");
        m34593k.append(jSONObject);
        m34593k.append(")");
        return m34593k.toString();
    }

    /* renamed from: a */
    public final C3368E9 m18204a(String str, String str2, EnumC3404G9 enumC3404G9, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(str2, C5126m4.f.f35841c);
        AbstractC10379bz0.m10865q(enumC3404G9, C5126m4.f.f35843e);
        return new C3368E9(str, str2, enumC3404G9, jSONObject);
    }

    /* renamed from: a */
    public static /* synthetic */ C3368E9 m18203a(C3368E9 c3368e9, String str, String str2, EnumC3404G9 enumC3404G9, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3368e9.f28335a;
        }
        if ((i & 2) != 0) {
            str2 = c3368e9.f28336b;
        }
        if ((i & 4) != 0) {
            enumC3404G9 = c3368e9.f28337c;
        }
        if ((i & 8) != 0) {
            jSONObject = c3368e9.f28338d;
        }
        return c3368e9.m18204a(str, str2, enumC3404G9, jSONObject);
    }

    public /* synthetic */ C3368E9(String str, String str2, EnumC3404G9 enumC3404G9, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? EnumC3404G9.f28526c : enumC3404G9, (i & 8) != 0 ? null : jSONObject);
    }
}

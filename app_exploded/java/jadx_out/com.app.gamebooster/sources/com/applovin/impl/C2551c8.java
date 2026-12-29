package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.c8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2551c8 implements InterfaceC2834v4 {

    /* renamed from: a */
    private a f23872a;

    /* renamed from: b */
    private Uri f23873b;

    /* renamed from: c */
    private String f23874c;

    /* renamed from: com.applovin.impl.c8$a */
    public enum a {
        UNSPECIFIED,
        STATIC,
        IFRAME,
        HTML
    }

    private C2551c8() {
    }

    /* renamed from: a */
    public static C2551c8 m12006a(C2818t8 c2818t8, C2551c8 c2551c8, C2782l c2782l) {
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c2551c8 == null) {
            try {
                c2551c8 = new C2551c8();
            } catch (Throwable th) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("VastNonVideoResource", "Error occurred while initializing", th);
                }
                c2782l.m14617E().m14054a("VastNonVideoResource", th);
                return null;
            }
        }
        if (c2551c8.f23873b == null && !StringUtils.isValidString(c2551c8.f23874c)) {
            String m12008a = m12008a(c2818t8, "StaticResource");
            if (URLUtil.isValidUrl(m12008a)) {
                c2551c8.f23873b = Uri.parse(m12008a);
                c2551c8.f23872a = a.STATIC;
                return c2551c8;
            }
            String m12008a2 = m12008a(c2818t8, "IFrameResource");
            if (StringUtils.isValidString(m12008a2)) {
                c2551c8.f23872a = a.IFRAME;
                if (URLUtil.isValidUrl(m12008a2)) {
                    c2551c8.f23873b = Uri.parse(m12008a2);
                    return c2551c8;
                }
                c2551c8.f23874c = m12008a2;
                return c2551c8;
            }
            String m12008a3 = m12008a(c2818t8, "HTMLResource");
            if (StringUtils.isValidString(m12008a3)) {
                c2551c8.f23872a = a.HTML;
                if (URLUtil.isValidUrl(m12008a3)) {
                    c2551c8.f23873b = Uri.parse(m12008a3);
                    return c2551c8;
                }
                c2551c8.f23874c = m12008a3;
            }
        }
        return c2551c8;
    }

    /* renamed from: b */
    public String m12011b() {
        return this.f23874c;
    }

    /* renamed from: c */
    public Uri m12012c() {
        return this.f23873b;
    }

    /* renamed from: d */
    public a m12013d() {
        return this.f23872a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2551c8)) {
            return false;
        }
        C2551c8 c2551c8 = (C2551c8) obj;
        if (this.f23872a != c2551c8.f23872a) {
            return false;
        }
        Uri uri = this.f23873b;
        if (uri == null ? c2551c8.f23873b != null : !uri.equals(c2551c8.f23873b)) {
            return false;
        }
        String str = this.f23874c;
        String str2 = c2551c8.f23874c;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        a aVar = this.f23872a;
        int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Uri uri = this.f23873b;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str = this.f23874c;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastNonVideoResource{type=");
        sb.append(this.f23872a);
        sb.append(", resourceUri=");
        sb.append(this.f23873b);
        sb.append(", resourceContents='");
        return AbstractC0804Lz.m4595l(this.f23874c, "'}", sb);
    }

    /* renamed from: a */
    private static String m12008a(C2818t8 c2818t8, String str) {
        C2818t8 m15248c = c2818t8.m15248c(str);
        if (m15248c != null) {
            return m15248c.m15250d();
        }
        return null;
    }

    /* renamed from: a */
    public void m12009a(Uri uri) {
        this.f23873b = uri;
    }

    /* renamed from: a */
    public void m12010a(String str) {
        this.f23874c = str;
    }

    /* renamed from: a */
    public static C2551c8 m12007a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "type", null);
        a valueOf = string == null ? null : a.valueOf(string);
        String string2 = JsonUtils.getString(jSONObject, "resource_uri", null);
        Uri parse = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        C2551c8 c2551c8 = new C2551c8();
        c2551c8.f23872a = valueOf;
        c2551c8.f23873b = parse;
        c2551c8.f23874c = JsonUtils.getString(jSONObject, "resource_contents", null);
        return c2551c8;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        a aVar = this.f23872a;
        JsonUtils.putString(jSONObject, "type", aVar == null ? null : aVar.toString());
        Uri uri = this.f23873b;
        JsonUtils.putString(jSONObject, "resource_uri", uri != null ? uri.toString() : null);
        JsonUtils.putString(jSONObject, "resource_contents", this.f23874c);
        return jSONObject;
    }
}

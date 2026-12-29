package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.adjust.sdk.Constants;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2622k {

    /* renamed from: a */
    private final C2782l f24574a;

    /* renamed from: b */
    private final String f24575b;

    /* renamed from: com.applovin.impl.k$a */
    public enum a {
        UNSPECIFIED("UNSPECIFIED"),
        REGULAR("REGULAR"),
        AD_RESPONSE_JSON("AD_RESPONSE_JSON");


        /* renamed from: a */
        private final String f24580a;

        a(String str) {
            this.f24580a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f24580a;
        }
    }

    public C2622k(String str, C2782l c2782l) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Identifier is empty");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f24575b = str;
        this.f24574a = c2782l;
    }

    /* renamed from: a */
    public JSONObject m12764a() {
        if (m12766c() != a.AD_RESPONSE_JSON) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(AppLovinNetworkBridge.stringInit(Base64.decode(this.f24575b.substring(m12767d().length()), 0), Constants.ENCODING));
                this.f24574a.m14635Q();
                if (!C2803p.m15039a()) {
                    return jSONObject;
                }
                this.f24574a.m14635Q().m15050a("AdToken", "Decoded token into ad response: " + jSONObject);
                return jSONObject;
            } catch (JSONException e) {
                this.f24574a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24574a.m14635Q().m15051a("AdToken", "Unable to decode token '" + this.f24575b + "' into JSON", e);
                }
                this.f24574a.m14617E().m14049a("AdToken", "decodeFullAdResponseStr", e);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            this.f24574a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24574a.m14635Q().m15051a("AdToken", AbstractC0804Lz.m4595l(this.f24575b, "'", new StringBuilder("Unable to process ad response from token '")), e2);
            }
            this.f24574a.m14617E().m14049a("AdToken", "decodeFullAdResponse", e2);
            return null;
        }
    }

    /* renamed from: b */
    public String m12765b() {
        return this.f24575b;
    }

    /* renamed from: c */
    public a m12766c() {
        return m12763a(C2548c5.f23836x0) != null ? a.REGULAR : m12763a(C2548c5.f23845y0) != null ? a.AD_RESPONSE_JSON : a.UNSPECIFIED;
    }

    /* renamed from: d */
    public String m12767d() {
        String m12763a = m12763a(C2548c5.f23836x0);
        if (!TextUtils.isEmpty(m12763a)) {
            return m12763a;
        }
        String m12763a2 = m12763a(C2548c5.f23845y0);
        if (TextUtils.isEmpty(m12763a2)) {
            return null;
        }
        return m12763a2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2622k)) {
            return false;
        }
        String str = this.f24575b;
        String str2 = ((C2622k) obj).f24575b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.f24575b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("AdToken{id=", StringUtils.prefixToIndex(32, this.f24575b), ", type=");
        m4597n.append(m12766c());
        m4597n.append('}');
        return m4597n.toString();
    }

    /* renamed from: a */
    private String m12763a(C2548c5 c2548c5) {
        for (String str : this.f24574a.m14674c(c2548c5)) {
            if (this.f24575b.startsWith(str)) {
                return str;
            }
        }
        return null;
    }
}

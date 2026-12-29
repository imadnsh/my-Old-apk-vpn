package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3197g;
import java.net.URL;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VerificationScriptResource {
    private final URL resourceUrl;
    private final String vendorKey;
    private final String verificationParameters;

    private VerificationScriptResource(String str, URL url, String str2) {
        this.vendorKey = str;
        this.resourceUrl = url;
        this.verificationParameters = str2;
    }

    public static VerificationScriptResource createVerificationScriptResourceWithParameters(String str, URL url, String str2) {
        C3197g.m17080a(str, "VendorKey is null or empty");
        C3197g.m17078a(url, "ResourceURL is null");
        C3197g.m17080a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C3197g.m17078a(url, "ResourceURL is null");
        return new VerificationScriptResource(null, url, null);
    }

    public URL getResourceUrl() {
        return this.resourceUrl;
    }

    public String getVendorKey() {
        return this.vendorKey;
    }

    public String getVerificationParameters() {
        return this.verificationParameters;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "vendorKey", this.vendorKey);
        C3193c.m17050a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C3193c.m17050a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}

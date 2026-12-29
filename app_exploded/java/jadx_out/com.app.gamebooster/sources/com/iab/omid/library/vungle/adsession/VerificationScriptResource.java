package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3267g;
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
        C3267g.m17405a(str, "VendorKey is null or empty");
        C3267g.m17403a(url, "ResourceURL is null");
        C3267g.m17405a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C3267g.m17403a(url, "ResourceURL is null");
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
        C3263c.m17371a(jSONObject, "vendorKey", this.vendorKey);
        C3263c.m17371a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C3263c.m17371a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}

package com.iab.omid.library.applovin.publisher;

import android.webkit.WebView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.attestation.InterfaceC3154b;
import com.iab.omid.library.applovin.internal.C3177g;
import com.iab.omid.library.applovin.internal.C3178h;
import com.iab.omid.library.applovin.utils.C3191a;
import com.iab.omid.library.applovin.utils.C3192b;
import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3194d;
import com.iab.omid.library.applovin.utils.C3196f;
import com.iab.omid.library.applovin.weakreference.C3213b;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private String f27697a;

    /* renamed from: b */
    private C3213b f27698b;

    /* renamed from: c */
    private AdEvents f27699c;

    /* renamed from: d */
    private MediaEvents f27700d;

    /* renamed from: e */
    private EnumC3188a f27701e;

    /* renamed from: f */
    private long f27702f;

    /* renamed from: com.iab.omid.library.applovin.publisher.AdSessionStatePublisher$a */
    public enum EnumC3188a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        m16999a();
        this.f27697a = str;
        this.f27698b = new C3213b(null);
    }

    /* renamed from: a */
    private JSONArray m16995a(List<InterfaceC3154b> list) {
        JSONArray jSONArray = new JSONArray();
        for (InterfaceC3154b interfaceC3154b : list) {
            Iterator<String> it = interfaceC3154b.mo16867c().iterator();
            while (it.hasNext()) {
                jSONArray.put(m16996a(interfaceC3154b, it.next()));
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    public void mo17013b() {
        this.f27698b.clear();
    }

    /* renamed from: c */
    public AdEvents m17018c() {
        return this.f27699c;
    }

    /* renamed from: d */
    public MediaEvents m17019d() {
        return this.f27700d;
    }

    /* renamed from: e */
    public boolean m17020e() {
        return this.f27698b.get() != null;
    }

    /* renamed from: f */
    public void m17021f() {
        C3178h.m16949a().m16950a(getWebView(), this.f27697a);
    }

    /* renamed from: g */
    public void m17022g() {
        C3178h.m16949a().m16961b(getWebView(), this.f27697a);
    }

    public WebView getWebView() {
        return this.f27698b.get();
    }

    /* renamed from: h */
    public void m17023h() {
        m17016b((JSONObject) null);
    }

    /* renamed from: i */
    public void mo17024i() {
    }

    /* renamed from: a */
    private JSONObject m16996a(InterfaceC3154b interfaceC3154b, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mechanism", interfaceC3154b.mo16864a());
        jSONObject.put("executionEnvironment", interfaceC3154b.mo16866b().toString());
        jSONObject.put("version", str);
        return jSONObject;
    }

    /* renamed from: b */
    public void m17014b(String str, long j) {
        if (j >= this.f27702f) {
            this.f27701e = EnumC3188a.AD_STATE_VISIBLE;
            C3178h.m16949a().m16962b(getWebView(), this.f27697a, str);
        }
    }

    /* renamed from: a */
    private JSONObject m16997a(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "supportedAttestationMechanisms", jSONArray);
        return jSONObject;
    }

    /* renamed from: b */
    public void m17015b(List<InterfaceC3154b> list) {
        try {
            m16998a(m16997a(m16995a(list)));
        } catch (JSONException e) {
            C3194d.m17066a("Error creating JSON object publishSupportedAttestationMechanisms", e);
        }
    }

    /* renamed from: a */
    public void m16999a() {
        this.f27702f = C3196f.m17073b();
        this.f27701e = EnumC3188a.AD_STATE_IDLE;
    }

    /* renamed from: b */
    public void m17016b(JSONObject jSONObject) {
        C3178h.m16949a().m16963b(getWebView(), this.f27697a, jSONObject);
    }

    /* renamed from: a */
    public void m17000a(float f) {
        C3178h.m16949a().m16951a(getWebView(), this.f27697a, f);
    }

    /* renamed from: b */
    public void m17017b(boolean z) {
        if (m17020e()) {
            C3178h.m16949a().m16953a(getWebView(), this.f27697a, z ? "locked" : "unlocked");
        }
    }

    /* renamed from: a */
    public void m17001a(WebView webView) {
        this.f27698b = new C3213b(webView);
    }

    /* renamed from: a */
    public void m17002a(AdEvents adEvents) {
        this.f27699c = adEvents;
    }

    /* renamed from: a */
    public void m17003a(AdSessionConfiguration adSessionConfiguration) {
        C3178h.m16949a().m16955a(getWebView(), this.f27697a, adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m17004a(ErrorType errorType, String str) {
        C3178h.m16949a().m16952a(getWebView(), this.f27697a, errorType, str);
    }

    /* renamed from: a */
    public void mo17005a(C3152a c3152a, AdSessionContext adSessionContext) {
        m17006a(c3152a, adSessionContext, null);
    }

    /* renamed from: a */
    public void m17006a(C3152a c3152a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String m16850c = c3152a.m16850c();
        JSONObject jSONObject2 = new JSONObject();
        C3193c.m17050a(jSONObject2, "environment", PangleCreativeInfo.f40277a);
        C3193c.m17050a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C3193c.m17050a(jSONObject2, "deviceInfo", C3192b.m17041d());
        C3193c.m17050a(jSONObject2, "deviceCategory", C3191a.m17036a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C3193c.m17050a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C3193c.m17050a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C3193c.m17050a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C3193c.m17050a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C3193c.m17050a(jSONObject4, "libraryVersion", "1.6.2-Applovin");
        C3193c.m17050a(jSONObject4, RemoteConfigConstants.RequestFieldKey.APP_ID, C3177g.m16946b().m16947a().getApplicationContext().getPackageName());
        C3193c.m17050a(jSONObject2, PangleCreativeInfo.f40277a, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C3193c.m17050a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C3193c.m17050a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        if (adSessionContext.getUniversalAdId() != null) {
            C3193c.m17050a(jSONObject2, "universalAdId", adSessionContext.getUniversalAdId());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C3193c.m17050a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C3178h.m16949a().m16956a(getWebView(), m16850c, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m17007a(MediaEvents mediaEvents) {
        this.f27700d = mediaEvents;
    }

    /* renamed from: a */
    public void m17008a(String str) {
        m17010a(str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m17009a(String str, long j) {
        if (j >= this.f27702f) {
            EnumC3188a enumC3188a = this.f27701e;
            EnumC3188a enumC3188a2 = EnumC3188a.AD_STATE_NOTVISIBLE;
            if (enumC3188a != enumC3188a2) {
                this.f27701e = enumC3188a2;
                C3178h.m16949a().m16962b(getWebView(), this.f27697a, str);
            }
        }
    }

    /* renamed from: a */
    public void m17010a(String str, JSONObject jSONObject) {
        C3178h.m16949a().m16954a(getWebView(), this.f27697a, str, jSONObject);
    }

    /* renamed from: a */
    public void m17011a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C3178h.m16949a().m16959a(getWebView(), jSONObject);
    }

    /* renamed from: a */
    private void m16998a(JSONObject jSONObject) {
        C3178h.m16949a().m16964b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m17012a(boolean z) {
        if (m17020e()) {
            C3178h.m16949a().m16965c(getWebView(), this.f27697a, z ? "foregrounded" : "backgrounded");
        }
    }
}

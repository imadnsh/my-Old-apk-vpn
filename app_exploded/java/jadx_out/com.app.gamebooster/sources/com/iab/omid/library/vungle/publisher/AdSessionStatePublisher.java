package com.iab.omid.library.vungle.publisher;

import android.webkit.WebView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.adsession.ErrorType;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.adsession.media.MediaEvents;
import com.iab.omid.library.vungle.attestation.InterfaceC3222b;
import com.iab.omid.library.vungle.internal.C3246g;
import com.iab.omid.library.vungle.internal.C3247h;
import com.iab.omid.library.vungle.utils.C3261a;
import com.iab.omid.library.vungle.utils.C3262b;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3264d;
import com.iab.omid.library.vungle.utils.C3266f;
import com.iab.omid.library.vungle.weakreference.C3283b;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private String f27865a;

    /* renamed from: b */
    private C3283b f27866b;

    /* renamed from: c */
    private AdEvents f27867c;

    /* renamed from: d */
    private MediaEvents f27868d;

    /* renamed from: e */
    private EnumC3258a f27869e;

    /* renamed from: f */
    private long f27870f;

    /* renamed from: com.iab.omid.library.vungle.publisher.AdSessionStatePublisher$a */
    public enum EnumC3258a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        m17315a();
        this.f27865a = str;
        this.f27866b = new C3283b(null);
    }

    /* renamed from: a */
    private JSONArray m17311a(List<InterfaceC3222b> list) {
        JSONArray jSONArray = new JSONArray();
        for (InterfaceC3222b interfaceC3222b : list) {
            Iterator<String> it = interfaceC3222b.mo17179c().iterator();
            while (it.hasNext()) {
                jSONArray.put(m17312a(interfaceC3222b, it.next()));
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    public void mo17329b() {
        this.f27866b.clear();
    }

    /* renamed from: c */
    public AdEvents m17334c() {
        return this.f27867c;
    }

    /* renamed from: d */
    public MediaEvents m17335d() {
        return this.f27868d;
    }

    /* renamed from: e */
    public boolean m17336e() {
        return this.f27866b.get() != null;
    }

    /* renamed from: f */
    public void m17337f() {
        C3247h.m17263a().m17264a(getWebView(), this.f27865a);
    }

    /* renamed from: g */
    public void m17338g() {
        C3247h.m17263a().m17275b(getWebView(), this.f27865a);
    }

    public WebView getWebView() {
        return this.f27866b.get();
    }

    /* renamed from: h */
    public void m17339h() {
        m17332b((JSONObject) null);
    }

    /* renamed from: i */
    public void mo17340i() {
    }

    /* renamed from: a */
    private JSONObject m17312a(InterfaceC3222b interfaceC3222b, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mechanism", interfaceC3222b.mo17178b());
        jSONObject.put("executionEnvironment", interfaceC3222b.mo17176a().toString());
        jSONObject.put("version", str);
        return jSONObject;
    }

    /* renamed from: b */
    public void m17330b(String str, long j) {
        if (j >= this.f27870f) {
            this.f27869e = EnumC3258a.AD_STATE_VISIBLE;
            C3247h.m17263a().m17276b(getWebView(), this.f27865a, str);
        }
    }

    /* renamed from: a */
    private JSONObject m17313a(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "supportedAttestationMechanisms", jSONArray);
        return jSONObject;
    }

    /* renamed from: b */
    public void m17331b(List<InterfaceC3222b> list) {
        try {
            m17314a(m17313a(m17311a(list)));
        } catch (JSONException e) {
            C3264d.m17391a("Error creating JSON object publishSupportedAttestationMechanisms", e);
        }
    }

    /* renamed from: a */
    public void m17315a() {
        this.f27870f = C3266f.m17398b();
        this.f27869e = EnumC3258a.AD_STATE_IDLE;
    }

    /* renamed from: b */
    public void m17332b(JSONObject jSONObject) {
        C3247h.m17263a().m17277b(getWebView(), this.f27865a, jSONObject);
    }

    /* renamed from: a */
    public void m17316a(float f) {
        C3247h.m17263a().m17265a(getWebView(), this.f27865a, f);
    }

    /* renamed from: b */
    public void m17333b(boolean z) {
        if (m17336e()) {
            C3247h.m17263a().m17267a(getWebView(), this.f27865a, z ? "locked" : "unlocked");
        }
    }

    /* renamed from: a */
    public void m17317a(WebView webView) {
        this.f27866b = new C3283b(webView);
    }

    /* renamed from: a */
    public void m17318a(AdEvents adEvents) {
        this.f27867c = adEvents;
    }

    /* renamed from: a */
    public void m17319a(AdSessionConfiguration adSessionConfiguration) {
        C3247h.m17263a().m17269a(getWebView(), this.f27865a, adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m17320a(ErrorType errorType, String str) {
        C3247h.m17263a().m17266a(getWebView(), this.f27865a, errorType, str);
    }

    /* renamed from: a */
    public void mo17321a(C3220a c3220a, AdSessionContext adSessionContext) {
        m17322a(c3220a, adSessionContext, null);
    }

    /* renamed from: a */
    public void m17322a(C3220a c3220a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String m17162c = c3220a.m17162c();
        JSONObject jSONObject2 = new JSONObject();
        C3263c.m17371a(jSONObject2, "environment", PangleCreativeInfo.f40277a);
        C3263c.m17371a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C3263c.m17371a(jSONObject2, "deviceInfo", C3262b.m17359d());
        C3263c.m17371a(jSONObject2, "deviceCategory", C3261a.m17352a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C3263c.m17371a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C3263c.m17371a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C3263c.m17371a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C3263c.m17371a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C3263c.m17371a(jSONObject4, "libraryVersion", "1.6.9-Vungle");
        C3263c.m17371a(jSONObject4, RemoteConfigConstants.RequestFieldKey.APP_ID, C3246g.m17260b().m17261a().getApplicationContext().getPackageName());
        C3263c.m17371a(jSONObject2, PangleCreativeInfo.f40277a, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C3263c.m17371a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C3263c.m17371a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        if (adSessionContext.getUniversalAdId() != null) {
            C3263c.m17371a(jSONObject2, "universalAdId", adSessionContext.getUniversalAdId());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C3263c.m17371a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C3247h.m17263a().m17270a(getWebView(), m17162c, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m17323a(MediaEvents mediaEvents) {
        this.f27868d = mediaEvents;
    }

    /* renamed from: a */
    public void m17324a(String str) {
        m17326a(str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m17325a(String str, long j) {
        if (j >= this.f27870f) {
            EnumC3258a enumC3258a = this.f27869e;
            EnumC3258a enumC3258a2 = EnumC3258a.AD_STATE_NOTVISIBLE;
            if (enumC3258a != enumC3258a2) {
                this.f27869e = enumC3258a2;
                C3247h.m17263a().m17276b(getWebView(), this.f27865a, str);
            }
        }
    }

    /* renamed from: a */
    public void m17326a(String str, JSONObject jSONObject) {
        C3247h.m17263a().m17268a(getWebView(), this.f27865a, str, jSONObject);
    }

    /* renamed from: a */
    public void m17327a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C3247h.m17263a().m17273a(getWebView(), jSONObject);
    }

    /* renamed from: a */
    private void m17314a(JSONObject jSONObject) {
        C3247h.m17263a().m17278b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m17328a(boolean z) {
        if (m17336e()) {
            C3247h.m17263a().m17279c(getWebView(), this.f27865a, z ? "foregrounded" : "backgrounded");
        }
    }
}

package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2643m0;
import com.applovin.impl.privacy.cmp.C2725a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import java.util.HashMap;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.C0281EH;
import p000.C12003lw2;
import p000.C1531X5;
import p000.RunnableC1397V5;

/* renamed from: com.applovin.impl.privacy.cmp.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2725a {

    /* renamed from: a */
    private final C2782l f25263a;

    /* renamed from: b */
    private final C2803p f25264b;

    /* renamed from: c */
    private ConsentForm f25265c;

    /* renamed from: d */
    private int f25266d;

    /* renamed from: com.applovin.impl.privacy.cmp.a$a */
    public interface a {
        void onFlowHidden(Bundle bundle);

        void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl);

        void onFlowLoaded(Bundle bundle);

        void onFlowShowFailed(CmpErrorImpl cmpErrorImpl);
    }

    public C2725a(C2782l c2782l) {
        this.f25263a = c2782l;
        this.f25264b = c2782l.m14635Q();
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(C2782l.m14609p());
        m13737a("Initializing with SDK Version: " + m13751b() + ", consentStatus: " + consentInformation.getConsentStatus() + ", consentFormAvailable: " + consentInformation.isConsentFormAvailable());
    }

    /* renamed from: a */
    public void m13749a() {
        if (this.f25265c != null) {
            this.f25265c = null;
        }
        this.f25266d = 0;
    }

    /* renamed from: b */
    public String m13751b() {
        return null;
    }

    /* renamed from: c */
    public void m13753c() {
        m13737a("Resetting consent information");
        UserMessagingPlatform.getConsentInformation(C2782l.m14609p()).reset();
    }

    /* renamed from: d */
    public boolean m13754d() {
        return true;
    }

    /* renamed from: e */
    public boolean m13755e() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13738b(a aVar, FormError formError) {
        m13741b("Failed to request consent info with error: " + formError.getMessage());
        aVar.onFlowLoadFailed(m13728a(formError, "Consent info update failed"));
    }

    /* renamed from: c */
    private boolean m13743c(String str) {
        if (!this.f25263a.m14674c(C2548c5.f23762o7).contains(str)) {
            return false;
        }
        Integer num = (Integer) this.f25263a.m14652a(C2548c5.f23753n7);
        return num.intValue() < 0 || this.f25266d < num.intValue();
    }

    /* renamed from: a */
    public void m13750a(Activity activity, C2643m0 c2643m0, a aVar) {
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder();
        if (AbstractC2817t7.m15214c(this.f25263a) && c2643m0.m12968a() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) {
            builder.setConsentDebugSettings(new ConsentDebugSettings.Builder(activity).setForceTesting(true).setDebugGeography(1).addTestDeviceHashedId(StringUtils.emptyIfNull(this.f25263a.m14700p0().getExtraParameters().get("google_test_device_hashed_id"))).build());
        }
        UserMessagingPlatform.getConsentInformation(activity).requestConsentInfoUpdate(activity, builder.build(), new C1531X5(this, activity, aVar), new C12003lw2(this, aVar));
    }

    /* renamed from: b */
    public void m13752b(Activity activity, final C2643m0 c2643m0, final a aVar) {
        if (this.f25265c == null) {
            m13741b("Failed to show - not ready yet");
            aVar.onFlowShowFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form not ready"));
        } else {
            m13737a("Showing consent form...");
            this.f25265c.show(activity, new ConsentForm.OnConsentFormDismissedListener() { // from class: mw2
                @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
                public final void onConsentFormDismissed(FormError formError) {
                    C2725a.this.m13730a(c2643m0, aVar, formError);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m13736a(FormError formError, C2643m0 c2643m0, a aVar) {
        m13737a("Retrying to load and show consent form...");
        this.f25266d++;
        UserMessagingPlatform.loadConsentForm(C2782l.m14609p(), new C0281EH(this, aVar, formError, c2643m0, 3), new C1531X5(this, aVar, formError, 19));
    }

    /* renamed from: b */
    private void m13741b(String str) {
        if (C2803p.m15039a()) {
            this.f25264b.m15053b("GoogleCmpAdapter", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13729a(Activity activity, a aVar) {
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(activity);
        boolean isConsentFormAvailable = consentInformation.isConsentFormAvailable();
        int consentStatus = consentInformation.getConsentStatus();
        m13737a("Loaded parameters consentStatus: " + consentStatus + ", consentFormAvailable: " + isConsentFormAvailable);
        if (!isConsentFormAvailable) {
            m13741b("Failed to load form.");
            aVar.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form unavailable"));
        } else if (consentStatus != 2) {
            m13741b(AbstractC9327Mm1.m4805l(consentStatus, "Failed to load with consent status: "));
            aVar.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_NOT_REQUIRED, AbstractC9327Mm1.m4805l(consentStatus, "Consent form not required for consent status: ")));
        } else {
            m13737a("Successfully requested consent info");
            m13737a("Loading consent form...");
            UserMessagingPlatform.loadConsentForm(activity, new C12003lw2(this, aVar), new C12003lw2(this, aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13731a(a aVar, ConsentForm consentForm) {
        m13737a("Successfully loaded consent form");
        this.f25265c = consentForm;
        aVar.onFlowLoaded(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13732a(a aVar, FormError formError) {
        m13741b("Failed to load with error: " + formError.getMessage());
        aVar.onFlowLoadFailed(m13728a(formError, "Consent form load failed"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13730a(C2643m0 c2643m0, a aVar, FormError formError) {
        if (formError != null) {
            String valueOf = String.valueOf(formError.getErrorCode());
            String message = formError.getMessage();
            HashMap hashMap = new HashMap(2);
            hashMap.put("error_code", valueOf);
            hashMap.put("error_message", message);
            this.f25263a.m14617E().m12564a(C2595h2.f24287a1, "googleConsentFormDismissed", hashMap);
            if (m13743c(valueOf)) {
                m13737a(AbstractC8323vk.m35202m("Consent form was dismissed due to error: ", message));
                AppLovinSdkUtils.runOnUiThread(new RunnableC1397V5(this, formError, c2643m0, aVar, 21));
                return;
            } else {
                m13741b(AbstractC8323vk.m35202m("Failed to show with error: ", message));
                aVar.onFlowShowFailed(m13728a(formError, "Consent form show failed"));
                return;
            }
        }
        m13737a("Consent form finished showing");
        aVar.onFlowHidden(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13733a(a aVar, FormError formError, C2643m0 c2643m0, ConsentForm consentForm) {
        m13737a("Successfully re-loaded consent form");
        this.f25265c = consentForm;
        Activity m14714w0 = this.f25263a.m14714w0();
        if (m14714w0 == null) {
            aVar.onFlowShowFailed(m13728a(formError, "Consent form show failed"));
        } else {
            m13752b(m14714w0, c2643m0, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13734a(a aVar, FormError formError, FormError formError2) {
        m13741b("Retry to load failed with error: " + formError2.getMessage());
        aVar.onFlowShowFailed(m13728a(formError, "Consent form show failed"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
    
        if (r1 != 4) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.applovin.impl.privacy.cmp.CmpErrorImpl m13728a(com.google.android.ump.FormError r4, java.lang.String r5) {
        /*
            r3 = this;
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.UNSPECIFIED
            int r1 = r4.getErrorCode()
            r2 = 1
            if (r1 == r2) goto L16
            r2 = 2
            if (r1 == r2) goto L16
            r2 = 3
            if (r1 == r2) goto L13
            r2 = 4
            if (r1 == r2) goto L16
            goto L18
        L13:
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.INTEGRATION_ERROR
            goto L18
        L16:
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.FORM_UNAVAILABLE
        L18:
            com.applovin.impl.privacy.cmp.CmpErrorImpl r1 = new com.applovin.impl.privacy.cmp.CmpErrorImpl
            int r2 = r4.getErrorCode()
            java.lang.String r4 = r4.getMessage()
            r1.<init>(r0, r5, r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.privacy.cmp.C2725a.m13728a(com.google.android.ump.FormError, java.lang.String):com.applovin.impl.privacy.cmp.CmpErrorImpl");
    }

    /* renamed from: a */
    private void m13737a(String str) {
        if (C2803p.m15039a()) {
            this.f25264b.m15050a("GoogleCmpAdapter", str);
        }
    }
}

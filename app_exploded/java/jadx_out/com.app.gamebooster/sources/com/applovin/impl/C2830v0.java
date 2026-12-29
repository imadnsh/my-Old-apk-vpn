package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.privacy.consentFlow.TermsAndPrivacyPolicyFlowSettingsImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdError;
import com.ironsource.C5266r2;
import com.speedchecker.android.sdk.Models.Config.Debug;
import io.sentry.android.core.C6954g;
import io.sentry.util.C7391g;
import java.util.Map;
import org.json.JSONObject;
import p000.DialogInterfaceOnClickListenerC0421GS;
import p000.DialogInterfaceOnClickListenerC10655di0;
import p000.FA2;

/* renamed from: com.applovin.impl.v0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2830v0 implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {

    /* renamed from: a */
    private final C2782l f26100a;

    /* renamed from: b */
    private final C2498a1 f26101b;

    /* renamed from: com.applovin.impl.v0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f26102a;

        static {
            int[] iArr = new int[AppLovinSdkConfiguration.ConsentFlowUserGeography.values().length];
            f26102a = iArr;
            try {
                iArr[AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26102a[AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26102a[AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.applovin.impl.v0$b */
    public static class b {

        /* renamed from: a */
        private boolean f26103a;

        /* renamed from: b */
        private boolean f26104b;

        /* renamed from: c */
        private boolean f26105c;

        /* renamed from: d */
        private AppLovinCmpError f26106d;

        /* renamed from: e */
        private C2810t0 f26107e;

        public b() {
        }

        /* renamed from: b */
        public boolean m15424b() {
            return this.f26103a;
        }

        /* renamed from: c */
        public void m15425c() {
            this.f26105c = true;
            this.f26103a = true;
        }

        /* renamed from: d */
        public void m15426d() {
            this.f26104b = true;
            this.f26103a = true;
        }

        public b(C2810t0 c2810t0) {
            this.f26107e = c2810t0;
        }

        /* renamed from: a */
        public boolean m15423a() {
            return this.f26105c;
        }

        /* renamed from: a */
        public void m15422a(AppLovinCmpError appLovinCmpError) {
            this.f26106d = appLovinCmpError;
        }

        /* renamed from: a */
        public void m15421a(C2810t0 c2810t0) {
            this.f26107e = c2810t0;
        }
    }

    /* renamed from: com.applovin.impl.v0$c */
    public interface c {
        /* renamed from: a */
        void mo14722a(b bVar);
    }

    public C2830v0(C2782l c2782l) {
        this.f26100a = c2782l;
        this.f26101b = new C2498a1(c2782l);
        if (AbstractC2817t7.m15239k(C2782l.m14609p())) {
            AppLovinCommunicator.getInstance(C2782l.m14609p()).subscribe(this, "start_sdk_consent_flow");
        }
    }

    /* renamed from: f */
    public Uri m15412f() {
        return m15404c().getPrivacyPolicyUri();
    }

    /* renamed from: g */
    public String m15413g() {
        return "Migrate to the new Terms and Privacy Policy Flow by following these steps:\n\t1. Delete the 'terms_flow_settings' entry from your 'applovin_settings.xml' file.\n\t2. Follow the integration instructions in our documentation: " + m15393a();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "consent_flow_manager";
    }

    /* renamed from: h */
    public Uri m15414h() {
        return m15404c().getTermsOfServiceUri();
    }

    /* renamed from: i */
    public boolean m15415i() {
        return this.f26101b.m11508a();
    }

    /* renamed from: j */
    public boolean m15416j() {
        Map<String, String> extraParameters = this.f26100a.m14700p0().getExtraParameters();
        return extraParameters.containsKey("consent_flow_enabled") ? Boolean.parseBoolean(extraParameters.get("consent_flow_enabled")) : m15404c().isEnabled();
    }

    /* renamed from: k */
    public boolean m15417k() {
        if (AbstractC2817t7.m15214c(this.f26100a)) {
            int i = a.f26102a[m15410d().ordinal()];
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
        }
        return this.f26100a.m14713w().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
    }

    /* renamed from: l */
    public boolean m15418l() {
        return this.f26100a.m14700p0().getExtraParameters().containsKey("terms_flow_settings");
    }

    /* renamed from: m */
    public boolean m15419m() {
        return m15404c().shouldShowTermsAndPrivacyPolicyAlertInGdpr();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f26101b.m11507a(this.f26100a.m14714w0(), new C7391g(this, 5));
    }

    /* renamed from: a */
    public static TermsAndPrivacyPolicyFlowSettingsImpl m15394a(Context context) {
        if (context == null) {
            C2803p.m15046h("ConsentFlowManager", "Failed to get default Terms and Privacy Policy flow settings.");
            return new TermsAndPrivacyPolicyFlowSettingsImpl(false, false, AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN, null, null);
        }
        String m15149a = AbstractC2817t7.m15149a(context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName()), context, (C2782l) null);
        JSONObject jSONObject = JsonUtils.getJSONObject(StringUtils.isValidString(m15149a) ? JsonUtils.jsonObjectFromJsonString(m15149a, new JSONObject()) : new JSONObject(), "consent_flow_settings", new JSONObject());
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = JsonUtils.getBoolean(jSONObject, "consent_flow_enabled", bool);
        Boolean bool3 = JsonUtils.getBoolean(jSONObject, "consent_flow_show_terms_and_privacy_policy_alert_in_gdpr", bool);
        String string = JsonUtils.getString(jSONObject, "consent_flow_debug_user_geography", "");
        String string2 = JsonUtils.getString(jSONObject, "consent_flow_terms_of_service", null);
        Uri parse = URLUtil.isValidUrl(string2) ? Uri.parse(string2) : null;
        String string3 = JsonUtils.getString(jSONObject, "consent_flow_privacy_policy", null);
        return new TermsAndPrivacyPolicyFlowSettingsImpl(bool2.booleanValue(), bool3.booleanValue(), m15395a(string), URLUtil.isValidUrl(string3) ? Uri.parse(string3) : null, parse);
    }

    /* renamed from: c */
    private TermsAndPrivacyPolicyFlowSettingsImpl m15404c() {
        return (TermsAndPrivacyPolicyFlowSettingsImpl) this.f26100a.m14700p0().getTermsAndPrivacyPolicyFlowSettings();
    }

    /* renamed from: b */
    public JSONObject m15409b() {
        TermsAndPrivacyPolicyFlowSettingsImpl m15404c = m15404c();
        Uri privacyPolicyUri = m15404c.getPrivacyPolicyUri();
        Uri termsOfServiceUri = m15404c.getTermsOfServiceUri();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "enabled", String.valueOf(m15416j()));
        JsonUtils.putString(jSONObject, "privacy_policy_url", privacyPolicyUri != null ? privacyPolicyUri.toString() : "");
        JsonUtils.putString(jSONObject, "terms_of_service_url", termsOfServiceUri != null ? termsOfServiceUri.toString() : "");
        return jSONObject;
    }

    /* renamed from: d */
    public AppLovinSdkConfiguration.ConsentFlowUserGeography m15410d() {
        return m15404c().getDebugUserGeography();
    }

    /* renamed from: e */
    public String m15411e() {
        Object m15412f = m15412f();
        Object m15414h = m15414h();
        StringBuilder sb = new StringBuilder("\nConsent Flow Enabled - ");
        sb.append(m15416j());
        sb.append("\nTerms of Service - ");
        if (m15414h == null) {
            m15414h = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(m15414h);
        sb.append("\nPrivacy Policy - ");
        if (m15412f == null) {
            m15412f = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(m15412f);
        return sb.toString();
    }

    /* renamed from: b */
    private void m15401b(Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new FA2(21, this, activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15402b(Uri uri, DialogInterface dialogInterface, int i) {
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    /* renamed from: a */
    public void m15408a(Activity activity, c cVar) {
        if (!m15416j()) {
            cVar.mo14722a(new b(new C2810t0(C2810t0.f25964c, "Failed to start consent flow. Please make sure that the consent flow is enabled.")));
        } else if (m15404c().getPrivacyPolicyUri() == null) {
            m15401b(activity);
        } else {
            this.f26101b.m11507a(activity, new C6954g(12, this, cVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15399a(c cVar, b bVar) {
        if (bVar.f26107e == null) {
            this.f26100a.m14671b(C2568e5.f24026t, Boolean.FALSE);
        }
        cVar.mo14722a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15398a(b bVar) {
        if (bVar.f26107e == null) {
            this.f26100a.m14671b(C2568e5.f24026t, Boolean.FALSE);
        }
        AppLovinCommunicator.getInstance(C2782l.m14609p()).getMessagingService().publish(new AppLovinCommunicatorMessage(new Bundle(), "sdk_consent_flow_finished", this));
    }

    /* renamed from: a */
    private static AppLovinSdkConfiguration.ConsentFlowUserGeography m15395a(String str) {
        if (Debug.UNIQUE_ID_GDPR_MODE.equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
        }
        if (C5266r2.f37146d.equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER;
        }
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15396a(Activity activity) {
        Uri m15393a = m15393a();
        new AlertDialog.Builder(activity).setTitle("Missing Privacy Policy URL").setMessage("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL").setNeutralButton("Go To Documentation", new DialogInterfaceOnClickListenerC0421GS(2, this, m15393a)).setNegativeButton("DISMISS", new DialogInterfaceOnClickListenerC10655di0(m15393a, 3)).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15397a(Uri uri, DialogInterface dialogInterface, int i) {
        AbstractC2734q7.m13870a(uri, C2782l.m14609p(), this.f26100a);
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    /* renamed from: a */
    private Uri m15393a() {
        return Uri.parse((String) this.f26100a.m14652a(this.f26100a.m14627J0() ? C2548c5.f23735l7 : C2548c5.f23726k7));
    }
}

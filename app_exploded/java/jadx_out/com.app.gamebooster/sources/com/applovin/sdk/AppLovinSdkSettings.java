package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2830v0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2783m;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AppLovinSdkSettings {

    /* renamed from: a */
    private boolean f26540a;

    /* renamed from: b */
    private boolean f26541b;

    /* renamed from: e */
    private String f26544e;

    /* renamed from: f */
    private String f26545f;

    /* renamed from: g */
    private String f26546g;

    /* renamed from: j */
    private final AppLovinTermsAndPrivacyPolicyFlowSettings f26549j;

    /* renamed from: k */
    private C2782l f26550k;

    /* renamed from: l */
    private String f26551l;

    /* renamed from: d */
    private boolean f26543d = true;

    /* renamed from: h */
    private final Map f26547h = AbstractC8432xM.m35727m();

    /* renamed from: i */
    private final Map f26548i = AbstractC8432xM.m35727m();

    /* renamed from: c */
    private boolean f26542c = true;

    public AppLovinSdkSettings(Context context) {
        this.f26551l = "";
        if (context == null) {
            C2803p.m15046h("AppLovinSdkSettings", "context cannot be null. Please provide a valid context.");
        }
        Context m15223e = AbstractC2817t7.m15223e(context);
        this.f26540a = AbstractC2817t7.m15242m(m15223e);
        this.f26549j = C2830v0.m15394a(m15223e);
        this.f26551l = m15223e.getPackageName();
        m15982a(m15223e);
    }

    /* renamed from: a */
    private void m15982a(Context context) {
        int identifier = context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName());
        if (identifier == 0) {
            return;
        }
        String m15149a = AbstractC2817t7.m15149a(identifier, context, (C2782l) null);
        this.f26547h.putAll(JsonUtils.tryToStringMap(StringUtils.isValidString(m15149a) ? JsonUtils.jsonObjectFromJsonString(m15149a, new JSONObject()) : new JSONObject()));
    }

    public void attachAppLovinSdk(C2782l c2782l) {
        this.f26550k = c2782l;
        if (StringUtils.isValidString(this.f26544e)) {
            c2782l.m14710u0().m12938a(Arrays.asList(this.f26544e.split(",")));
            this.f26544e = null;
        }
        if (this.f26545f != null) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(new StringBuilder("Setting user id: "), this.f26545f, c2782l.m14635Q(), "AppLovinSdkSettings");
            }
            c2782l.m14718y0().m14127a(this.f26545f);
            this.f26545f = null;
        }
        if (StringUtils.isValidString(this.f26546g)) {
            C2783m.m14756a(this.f26546g, c2782l);
            this.f26546g = null;
        }
        for (Map.Entry entry : this.f26548i.entrySet()) {
            c2782l.m14716x0().m12564a(C2595h2.f24320m, "preInitExtraParameter", CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, ((String) entry.getKey()) + ":" + ((String) entry.getValue())));
        }
        this.f26548i.clear();
    }

    public Map<String, String> getExtraParameters() {
        Map<String, String> map;
        synchronized (this.f26547h) {
            map = CollectionUtils.map(this.f26547h);
        }
        return map;
    }

    public AppLovinTermsAndPrivacyPolicyFlowSettings getTermsAndPrivacyPolicyFlowSettings() {
        return this.f26549j;
    }

    public String getUserIdentifier() {
        C2782l c2782l = this.f26550k;
        return c2782l == null ? this.f26545f : c2782l.m14718y0().m14133e();
    }

    public boolean isCreativeDebuggerEnabled() {
        return this.f26542c;
    }

    public boolean isMuted() {
        return this.f26541b;
    }

    public boolean isVerboseLoggingEnabled() {
        return this.f26540a;
    }

    public void setCreativeDebuggerEnabled(boolean z) {
        C2803p.m15044e("AppLovinSdkSettings", "setCreativeDebuggerEnabled(creativeDebuggerEnabled=" + z + ")");
        if (this.f26542c == z) {
            return;
        }
        this.f26542c = z;
        C2782l c2782l = this.f26550k;
        if (c2782l == null) {
            return;
        }
        if (z) {
            c2782l.m14719z().m12227l();
        } else {
            c2782l.m14719z().m12226k();
        }
    }

    public void setExtraParameter(String str, String str2) {
        C2803p.m15044e("AppLovinSdkSettings", AbstractC0804Lz.m4594k("setExtraParameter(key=", str, ", value=", str2, ")"));
        if (TextUtils.isEmpty(str)) {
            C2803p.m15046h("AppLovinSdkSettings", "Failed to set extra parameter for null or empty key: " + str);
            return;
        }
        String trim = str2 != null ? str2.trim() : null;
        if ("test_mode_network".equalsIgnoreCase(str)) {
            if (this.f26550k == null) {
                this.f26544e = trim;
            } else if (StringUtils.isValidString(trim)) {
                this.f26550k.m14710u0().m12938a(Arrays.asList(trim.split(",")));
            } else {
                this.f26550k.m14710u0().m12937a((String) null);
            }
        } else if ("fan".equals(str) || "esc".equals(str)) {
            if (!this.f26551l.startsWith("com.unity.")) {
                return;
            }
        } else if ("disable_all_logs".equals(str)) {
            C2803p.m15038a(Boolean.parseBoolean(trim));
        } else if ("package_name_override".equals(str)) {
            C2782l c2782l = this.f26550k;
            if (c2782l != null) {
                C2783m.m14756a(trim, c2782l);
            } else {
                this.f26546g = trim;
            }
        }
        if (this.f26550k != null) {
            this.f26550k.m14716x0().m12564a(C2595h2.f24320m, "postInitExtraParameter", CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str + ":" + str2));
        } else {
            this.f26548i.put(str, trim);
        }
        this.f26547h.put(str, trim);
    }

    public void setMuted(boolean z) {
        C2803p.m15044e("AppLovinSdkSettings", "setMuted(muted=" + z + ")");
        this.f26541b = z;
    }

    public void setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(boolean z) {
        C2803p.m15044e("AppLovinSdkSettings", "setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(shouldFailAdDisplayIfDontKeepActivitiesIsEnabled=" + z + ")");
        this.f26543d = z;
    }

    public void setUserIdentifier(String str) {
        C2803p.m15044e("AppLovinSdkSettings", "setUserIdentifier(userIdentifier=" + str + ")");
        if (StringUtils.isValidString(str) && str.length() > AbstractC2817t7.m15216d(8)) {
            C2803p.m15046h("AppLovinSdk", "Provided user id longer than supported (" + str.length() + " bytes, " + AbstractC2817t7.m15216d(8) + " maximum)");
        }
        C2782l c2782l = this.f26550k;
        if (c2782l == null) {
            this.f26545f = str;
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Setting user id: ", str, this.f26550k.m14635Q(), "AppLovinSdkSettings");
        }
        this.f26550k.m14718y0().m14127a(str);
    }

    public void setVerboseLogging(boolean z) {
        C2803p.m15044e("AppLovinSdkSettings", "setVerboseLogging(isVerboseLoggingEnabled=" + z + ")");
        if (!AbstractC2817t7.m15240l()) {
            this.f26540a = z;
            return;
        }
        C2803p.m15046h("AppLovinSdkSettings", "Ignoring setting of verbose logging - it is configured from Android manifest already.");
        if (AbstractC2817t7.m15242m(null) != z) {
            C2803p.m15046h("AppLovinSdkSettings", "Attempted to programmatically set verbose logging flag to value different from value configured in Android Manifest.");
        }
    }

    public boolean shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() {
        return this.f26543d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppLovinSdkSettings{isVerboseLoggingEnabled=");
        sb.append(this.f26540a);
        sb.append(", muted=");
        sb.append(this.f26541b);
        sb.append(", creativeDebuggerEnabled=");
        return GD0.m2532n(sb, this.f26542c, '}');
    }
}

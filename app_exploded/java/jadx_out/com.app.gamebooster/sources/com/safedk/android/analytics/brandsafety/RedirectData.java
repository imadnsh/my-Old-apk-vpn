package com.safedk.android.analytics.brandsafety;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.PersistableBase;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class RedirectData extends PersistableBase {

    /* renamed from: a */
    public static final String f39045a = "is_redirect";

    /* renamed from: b */
    public static final String f39046b = "is_expand";

    /* renamed from: c */
    public static final String f39047c = "is_auto_expand";

    /* renamed from: d */
    public static final String f39048d = "redirect_url";

    /* renamed from: e */
    public static final String f39049e = "redirect_request_url";

    /* renamed from: f */
    public static final String f39050f = "redirect_type";

    /* renamed from: g */
    public static final String f39051g = "is_website_opened";

    /* renamed from: h */
    public static final String f39052h = "is_auto_website_opened";
    private static final long serialVersionUID = 1;

    /* renamed from: i */
    public boolean f39053i = false;

    /* renamed from: j */
    public boolean f39054j = false;

    /* renamed from: k */
    public boolean f39055k = false;

    /* renamed from: l */
    public boolean f39056l = false;

    /* renamed from: m */
    public String f39057m = null;

    /* renamed from: n */
    public String f39058n = null;

    /* renamed from: o */
    public String f39059o = null;

    /* renamed from: p */
    public String f39060p = null;

    /* renamed from: q */
    public String f39061q = null;

    /* renamed from: r */
    public String f39062r;

    /* renamed from: s */
    public long f39063s;

    /* renamed from: t */
    public BrandSafetyEvent.AdFormatType f39064t;

    public RedirectData() {
    }

    public RedirectData(String sdkPackageName, BrandSafetyEvent.AdFormatType adFormatType) {
        this.f39062r = sdkPackageName;
        this.f39064t = adFormatType;
    }

    /* renamed from: a */
    public void m25664a(String str, String str2, String str3) {
        this.f39053i = true;
        this.f39057m = str2;
        this.f39058n = str;
        this.f39059o = str3;
        this.f39063s = System.currentTimeMillis();
    }

    /* renamed from: b */
    public void m25665b(String str, String str2, String str3) {
        this.f39054j = true;
        this.f39058n = str;
        if (str2 != null) {
            str = str2;
        }
        this.f39057m = str;
        this.f39060p = str3;
        this.f39063s = System.currentTimeMillis();
    }

    /* renamed from: a */
    public void m25663a(String str, String str2) {
        this.f39055k = true;
        this.f39058n = str;
        if (str2 != null) {
            str = str2;
        }
        this.f39057m = str;
        this.f39063s = System.currentTimeMillis();
    }

    /* renamed from: a */
    public synchronized void m25662a(String str) {
        if (str != null) {
            if (this.f39061q == null) {
                this.f39061q = str;
            } else if (!this.f39061q.contains(str)) {
                this.f39061q += C5626m.f40460ac + str;
            }
        }
    }

    /* renamed from: a */
    public synchronized Bundle m25661a() {
        Bundle bundle;
        bundle = new Bundle();
        if (this.f39053i && this.f39056l) {
            bundle.putBoolean(f39045a, true);
        }
        if (this.f39054j) {
            bundle.putBoolean(this.f39056l ? f39047c : f39046b, true);
        }
        if (this.f39055k) {
            bundle.putBoolean(this.f39056l ? f39052h : f39051g, true);
        }
        if (!TextUtils.isEmpty(this.f39057m)) {
            bundle.putString("redirect_url", this.f39057m);
        }
        if (!TextUtils.isEmpty(this.f39058n)) {
            bundle.putString(f39049e, this.f39058n);
        }
        if (!TextUtils.isEmpty(this.f39059o)) {
            bundle.putString("redirect_type", this.f39059o);
        }
        return bundle;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isRedirect", this.f39053i);
        jSONObject.put("isExpand", this.f39054j);
        jSONObject.put("isWebsiteOpened", this.f39055k);
        jSONObject.put("isAuto", this.f39056l);
        jSONObject.put("redirectUrl", this.f39057m);
        jSONObject.put("redirectRequestUrl", this.f39058n);
        jSONObject.put("redirectType", this.f39059o);
        jSONObject.put("expandedWebviewAddress", this.f39060p);
        jSONObject.put("debugInfo", this.f39061q);
        jSONObject.put("sdkPackageName", this.f39062r);
        jSONObject.put("redirectTimestamp", this.f39063s);
        if (this.f39064t != null) {
            jSONObject.put("adFormatType", this.f39064t.name());
        }
        return jSONObject;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            this.f39053i = jSONObject.optBoolean("isRedirect", false);
            this.f39054j = jSONObject.optBoolean("isExpand", false);
            this.f39055k = jSONObject.optBoolean("isWebsiteOpened", false);
            this.f39056l = jSONObject.optBoolean("isAuto", false);
            this.f39057m = jSONObject.optString("redirectUrl", "");
            this.f39058n = jSONObject.optString("redirectRequestUrl", "");
            this.f39059o = jSONObject.optString("redirectType", "");
            this.f39060p = jSONObject.optString("expandedWebviewAddress", "");
            this.f39061q = jSONObject.optString("debugInfo", "");
            this.f39062r = jSONObject.optString("sdkPackageName", "");
            this.f39063s = jSONObject.optLong("redirectTimestamp", 0L);
            String optString = jSONObject.optString("adFormatType", "");
            this.f39064t = optString.isEmpty() ? null : BrandSafetyEvent.AdFormatType.valueOf(optString);
        }
    }
}

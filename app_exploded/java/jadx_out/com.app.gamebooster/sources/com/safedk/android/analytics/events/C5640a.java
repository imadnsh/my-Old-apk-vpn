package com.safedk.android.analytics.events;

import android.os.Bundle;
import android.text.TextUtils;
import com.ironsource.C5216o9;
import com.safedk.android.utils.InterfaceC5664f;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.events.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5640a implements InterfaceC5664f, Comparable<C5640a> {

    /* renamed from: a */
    public static final String f40741a = "event";

    /* renamed from: b */
    public static final String f40742b = "ts";

    /* renamed from: c */
    public static final String f40743c = "ad_format";

    /* renamed from: d */
    public static final String f40744d = "network";

    /* renamed from: e */
    public static final String f40745e = "creative_id";

    /* renamed from: f */
    public static final String f40746f = "dsp_name";

    /* renamed from: g */
    private static final String f40747g = "MaxEvent";

    /* renamed from: h */
    private String f40748h;

    /* renamed from: i */
    private Long f40749i;

    /* renamed from: j */
    private String f40750j;

    /* renamed from: k */
    private String f40751k;

    /* renamed from: l */
    private String f40752l;

    /* renamed from: m */
    private String f40753m;

    /* renamed from: a */
    public String m26621a() {
        return this.f40753m;
    }

    /* renamed from: b */
    public String m26623b() {
        return this.f40748h;
    }

    /* renamed from: a */
    public void m26622a(String str) {
        this.f40748h = str;
    }

    /* renamed from: c */
    public long m26624c() {
        return this.f40749i.longValue();
    }

    /* renamed from: d */
    public String m26625d() {
        return this.f40750j;
    }

    /* renamed from: e */
    public String m26626e() {
        return this.f40751k;
    }

    /* renamed from: f */
    public String m26627f() {
        return this.f40752l;
    }

    public C5640a() {
    }

    public C5640a(String str, long j, String str2, String str3, String str4, String str5) {
        this.f40748h = str;
        this.f40749i = Long.valueOf(j);
        this.f40750j = str2;
        this.f40751k = str3;
        this.f40753m = str4;
        this.f40752l = str5;
        Logger.m26788d(f40747g, "New MaxEvent created , event=", str, ", timestamp=", Long.valueOf(j), ", adFormat=", str2, ", network=", str3, ", creativeId=", str4, ", dspName=", str5);
    }

    public C5640a(C5640a c5640a) {
        this.f40748h = c5640a.f40748h;
        this.f40749i = c5640a.f40749i;
        this.f40750j = c5640a.f40750j;
        this.f40751k = c5640a.f40751k;
        this.f40753m = c5640a.f40753m;
        this.f40752l = c5640a.f40752l;
    }

    /* renamed from: g */
    public Bundle m26628g() {
        Bundle bundle = new Bundle();
        bundle.putString("event", this.f40748h);
        bundle.putLong("ts", this.f40749i.longValue());
        bundle.putString("ad_format", this.f40750j);
        bundle.putString("network", this.f40751k);
        bundle.putString("creative_id", this.f40753m);
        if (this.f40752l != null) {
            bundle.putString("dsp_name", this.f40752l);
        }
        Logger.m26788d(f40747g, "MaxEvent toBundle : ", bundle.toString());
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("event:" + this.f40748h + ",");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ts:");
        sb2.append(this.f40749i);
        sb.append(sb2.toString());
        sb.append("(" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(this.f40749i.longValue() * 1000)) + "),");
        sb.append("ad_format:" + this.f40750j + ",");
        sb.append("network:" + this.f40751k + ",");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("creative_id:");
        sb3.append(this.f40753m);
        sb.append(sb3.toString());
        if (this.f40752l != null) {
            sb.append(",DSP_NAME:" + this.f40752l);
        }
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C5640a c5640a) {
        return this.f40749i.compareTo(c5640a.f40749i);
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timestamp", this.f40749i);
        if (!TextUtils.isEmpty(this.f40748h)) {
            jSONObject.put("event", this.f40748h);
        }
        if (!TextUtils.isEmpty(this.f40750j)) {
            jSONObject.put(C5216o9.f36907f, this.f40750j);
        }
        if (!TextUtils.isEmpty(this.f40751k)) {
            jSONObject.put("network", this.f40751k);
        }
        if (!TextUtils.isEmpty(this.f40752l)) {
            jSONObject.put("dspName", this.f40752l);
        }
        if (!TextUtils.isEmpty(this.f40753m)) {
            jSONObject.put(C5216o9.f36920s, this.f40753m);
        }
        return jSONObject;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            this.f40749i = Long.valueOf(jSONObject.optLong("timestamp", 0L));
            this.f40748h = jSONObject.optString("event", "");
            this.f40750j = jSONObject.optString(C5216o9.f36907f, "");
            this.f40751k = jSONObject.optString("network", "");
            this.f40752l = jSONObject.optString("dspName", "");
            this.f40753m = jSONObject.optString(C5216o9.f36920s, "");
        }
    }
}

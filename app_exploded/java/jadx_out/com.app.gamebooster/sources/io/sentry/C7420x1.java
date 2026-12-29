package io.sentry;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adjust.sdk.Constants;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.x1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7420x1 implements InterfaceC6831M0 {

    /* renamed from: A */
    public final Map f49484A;

    /* renamed from: C */
    public ConcurrentHashMap f49486C;

    /* renamed from: a */
    public final File f49487a;

    /* renamed from: b */
    public final Callable f49488b;

    /* renamed from: c */
    public int f49489c;

    /* renamed from: e */
    public String f49491e;

    /* renamed from: f */
    public String f49492f;

    /* renamed from: g */
    public String f49493g;

    /* renamed from: h */
    public String f49494h;

    /* renamed from: i */
    public String f49495i;

    /* renamed from: j */
    public boolean f49496j;

    /* renamed from: k */
    public String f49497k;

    /* renamed from: m */
    public String f49499m;

    /* renamed from: n */
    public String f49500n;

    /* renamed from: o */
    public String f49501o;

    /* renamed from: p */
    public final ArrayList f49502p;

    /* renamed from: q */
    public String f49503q;

    /* renamed from: r */
    public String f49504r;

    /* renamed from: s */
    public String f49505s;

    /* renamed from: t */
    public String f49506t;

    /* renamed from: u */
    public String f49507u;

    /* renamed from: v */
    public String f49508v;

    /* renamed from: w */
    public String f49509w;

    /* renamed from: x */
    public String f49510x;

    /* renamed from: y */
    public String f49511y;

    /* renamed from: z */
    public Date f49512z;

    /* renamed from: l */
    public List f49498l = new ArrayList();

    /* renamed from: B */
    public String f49485B = null;

    /* renamed from: d */
    public String f49490d = Locale.getDefault().toString();

    public C7420x1(File file, Date date, ArrayList arrayList, String str, String str2, String str3, String str4, int i, String str5, Callable callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map map) {
        this.f49487a = file;
        this.f49512z = date;
        this.f49497k = str5;
        this.f49488b = callable;
        this.f49489c = i;
        this.f49491e = str6 == null ? "" : str6;
        this.f49492f = str7 == null ? "" : str7;
        this.f49495i = str8 != null ? str8 : "";
        this.f49496j = bool != null ? bool.booleanValue() : false;
        this.f49499m = str9 != null ? str9 : "0";
        this.f49493g = "";
        this.f49494h = "android";
        this.f49500n = "android";
        this.f49501o = str10 != null ? str10 : "";
        this.f49502p = arrayList;
        this.f49503q = str.isEmpty() ? "unknown" : str;
        this.f49504r = str4;
        this.f49505s = "";
        this.f49506t = str11 != null ? str11 : "";
        this.f49507u = str2;
        this.f49508v = str3;
        this.f49509w = AbstractC7152a.m31052v();
        this.f49510x = str12 != null ? str12 : "production";
        this.f49511y = str13;
        if (!str13.equals(Constants.NORMAL) && !this.f49511y.equals("timeout") && !this.f49511y.equals("backgrounded")) {
            this.f49511y = Constants.NORMAL;
        }
        this.f49484A = map;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("android_api_level").mo30647u(iLogger, Integer.valueOf(this.f49489c));
        interfaceC7263p1.mo30639l("device_locale").mo30647u(iLogger, this.f49490d);
        interfaceC7263p1.mo30639l("device_manufacturer").mo30640n(this.f49491e);
        interfaceC7263p1.mo30639l("device_model").mo30640n(this.f49492f);
        interfaceC7263p1.mo30639l("device_os_build_number").mo30640n(this.f49493g);
        interfaceC7263p1.mo30639l("device_os_name").mo30640n(this.f49494h);
        interfaceC7263p1.mo30639l("device_os_version").mo30640n(this.f49495i);
        interfaceC7263p1.mo30639l("device_is_emulator").mo30634e(this.f49496j);
        interfaceC7263p1.mo30639l("architecture").mo30647u(iLogger, this.f49497k);
        interfaceC7263p1.mo30639l("device_cpu_frequencies").mo30647u(iLogger, this.f49498l);
        interfaceC7263p1.mo30639l("device_physical_memory_bytes").mo30640n(this.f49499m);
        interfaceC7263p1.mo30639l("platform").mo30640n(this.f49500n);
        interfaceC7263p1.mo30639l("build_id").mo30640n(this.f49501o);
        interfaceC7263p1.mo30639l("transaction_name").mo30640n(this.f49503q);
        interfaceC7263p1.mo30639l("duration_ns").mo30640n(this.f49504r);
        interfaceC7263p1.mo30639l("version_name").mo30640n(this.f49506t);
        interfaceC7263p1.mo30639l("version_code").mo30640n(this.f49505s);
        ArrayList arrayList = this.f49502p;
        if (!arrayList.isEmpty()) {
            interfaceC7263p1.mo30639l("transactions").mo30647u(iLogger, arrayList);
        }
        interfaceC7263p1.mo30639l("transaction_id").mo30640n(this.f49507u);
        interfaceC7263p1.mo30639l("trace_id").mo30640n(this.f49508v);
        interfaceC7263p1.mo30639l(AnalyticsEventTypeAdapter.PROFILE_ID).mo30640n(this.f49509w);
        interfaceC7263p1.mo30639l("environment").mo30640n(this.f49510x);
        interfaceC7263p1.mo30639l("truncation_reason").mo30640n(this.f49511y);
        if (this.f49485B != null) {
            interfaceC7263p1.mo30639l("sampled_profile").mo30640n(this.f49485B);
        }
        String mo30641o = interfaceC7263p1.mo30641o();
        interfaceC7263p1.mo30643q("");
        interfaceC7263p1.mo30639l("measurements").mo30647u(iLogger, this.f49484A);
        interfaceC7263p1.mo30643q(mo30641o);
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, this.f49512z);
        ConcurrentHashMap concurrentHashMap = this.f49486C;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49486C, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}

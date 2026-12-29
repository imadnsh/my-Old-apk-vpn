package com.safedk.android.internal;

import android.os.Bundle;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.internal.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5655h {

    /* renamed from: a */
    public static final String f41051a = "master";

    /* renamed from: b */
    public static final String f41052b = "collect_host_urls";

    /* renamed from: c */
    private static final String f41053c = "SafeDKToggles";

    /* renamed from: d */
    private static final String f41054d = "network";

    /* renamed from: e */
    private static final String f41055e = "location";

    /* renamed from: f */
    private static final String f41056f = "calllog";

    /* renamed from: g */
    private static final String f41057g = "accounts";

    /* renamed from: h */
    private static final String f41058h = "contacts";

    /* renamed from: i */
    private static final String f41059i = "calendar";

    /* renamed from: j */
    private static final String f41060j = "browser";

    /* renamed from: k */
    private static final String f41061k = "sms";

    /* renamed from: l */
    private static final String f41062l = "files";

    /* renamed from: m */
    private static final String f41063m = "camera";

    /* renamed from: n */
    private static final String f41064n = "microphone";

    /* renamed from: o */
    private static final String f41065o = "accelerometer";

    /* renamed from: p */
    private static final String f41066p = "notifications";

    /* renamed from: q */
    private static final String f41067q = "packagemanager";

    /* renamed from: r */
    private static final String f41068r = "advertising_identifier";

    /* renamed from: s */
    private boolean f41078s = true;

    /* renamed from: t */
    private boolean f41079t = true;

    /* renamed from: u */
    private boolean f41080u = true;

    /* renamed from: v */
    private boolean f41081v = true;

    /* renamed from: w */
    private boolean f41082w = true;

    /* renamed from: x */
    private boolean f41083x = true;

    /* renamed from: y */
    private boolean f41084y = true;

    /* renamed from: z */
    private boolean f41085z = true;

    /* renamed from: A */
    private boolean f41069A = true;

    /* renamed from: B */
    private boolean f41070B = true;

    /* renamed from: C */
    private boolean f41071C = true;

    /* renamed from: D */
    private boolean f41072D = true;

    /* renamed from: E */
    private boolean f41073E = true;

    /* renamed from: F */
    private boolean f41074F = true;

    /* renamed from: G */
    private boolean f41075G = true;

    /* renamed from: H */
    private boolean f41076H = true;

    /* renamed from: I */
    private boolean f41077I = false;

    public C5655h(boolean z) {
        m26750b(z);
    }

    /* renamed from: b */
    private void m26750b(boolean z) {
        this.f41076H = z;
        this.f41075G = z;
        this.f41074F = z;
        this.f41073E = z;
        this.f41072D = z;
        this.f41071C = z;
        this.f41070B = z;
        this.f41069A = z;
        this.f41085z = z;
        this.f41084y = z;
        this.f41083x = z;
        this.f41082w = z;
        this.f41081v = z;
        this.f41080u = z;
        this.f41079t = z;
        this.f41078s = z;
        this.f41077I = false;
    }

    public C5655h(String str) {
        m26749a(str);
    }

    public C5655h(JSONObject jSONObject) {
        m26754a(jSONObject);
    }

    /* renamed from: s */
    private Bundle m26751s() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f41051a, this.f41078s);
        bundle.putBoolean("network", this.f41079t);
        bundle.putBoolean("location", this.f41080u);
        bundle.putBoolean(f41057g, this.f41082w);
        bundle.putBoolean(f41056f, this.f41081v);
        bundle.putBoolean(f41058h, this.f41083x);
        bundle.putBoolean(f41059i, this.f41084y);
        bundle.putBoolean(f41060j, this.f41085z);
        bundle.putBoolean(f41061k, this.f41069A);
        bundle.putBoolean("files", this.f41070B);
        bundle.putBoolean(f41063m, this.f41071C);
        bundle.putBoolean(f41064n, this.f41072D);
        bundle.putBoolean(f41065o, this.f41073E);
        bundle.putBoolean("notifications", this.f41074F);
        bundle.putBoolean(f41067q, this.f41075G);
        bundle.putBoolean(f41068r, this.f41076H);
        bundle.putBoolean(f41052b, this.f41077I);
        return bundle;
    }

    /* renamed from: a */
    private void m26749a(String str) {
        try {
            m26754a(new JSONObject(str));
        } catch (JSONException e) {
            Logger.m26790e(f41053c, "Failed to convert toggles to json", e);
        }
    }

    /* renamed from: a */
    public void m26754a(JSONObject jSONObject) {
        try {
            if (jSONObject.has(f41051a)) {
                this.f41078s = jSONObject.getBoolean(f41051a);
            }
            if (jSONObject.has("network")) {
                this.f41079t = jSONObject.getBoolean("network");
            }
            if (jSONObject.has("location")) {
                this.f41080u = jSONObject.getBoolean("location");
            }
            if (jSONObject.has(f41057g)) {
                this.f41082w = jSONObject.getBoolean(f41057g);
            }
            if (jSONObject.has(f41056f)) {
                this.f41081v = jSONObject.getBoolean(f41056f);
            }
            if (jSONObject.has(f41058h)) {
                this.f41083x = jSONObject.getBoolean(f41058h);
            }
            if (jSONObject.has(f41059i)) {
                this.f41084y = jSONObject.getBoolean(f41059i);
            }
            if (jSONObject.has(f41060j)) {
                this.f41085z = jSONObject.getBoolean(f41060j);
            }
            if (jSONObject.has(f41061k)) {
                this.f41069A = jSONObject.getBoolean(f41061k);
            }
            if (jSONObject.has("files")) {
                this.f41070B = jSONObject.getBoolean("files");
            }
            if (jSONObject.has(f41063m)) {
                this.f41071C = jSONObject.getBoolean(f41063m);
            }
            if (jSONObject.has(f41064n)) {
                this.f41072D = jSONObject.getBoolean(f41064n);
            }
            if (jSONObject.has(f41065o)) {
                this.f41073E = jSONObject.getBoolean(f41065o);
            }
            if (jSONObject.has("notifications")) {
                this.f41074F = jSONObject.getBoolean("notifications");
            }
            if (jSONObject.has(f41067q)) {
                this.f41075G = jSONObject.getBoolean(f41067q);
            }
            if (jSONObject.has(f41068r)) {
                this.f41076H = jSONObject.getBoolean(f41068r);
            }
            if (jSONObject.has(f41052b)) {
                this.f41077I = jSONObject.getBoolean(f41052b);
            }
        } catch (Throwable th) {
            Object[] objArr = new Object[3];
            objArr[0] = "Failed to parse toggles: ";
            objArr[1] = jSONObject == null ? "null" : jSONObject.toString();
            objArr[2] = th;
            Logger.m26790e(f41053c, objArr);
            new CrashReporter().caughtException(th);
            m26750b(true);
        }
    }

    /* renamed from: a */
    public ArrayList<String> m26752a() {
        return m26753a(true);
    }

    /* renamed from: a */
    public ArrayList<String> m26753a(boolean z) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Bundle m26751s = m26751s();
            for (String str : m26751s.keySet()) {
                if (!str.equals(f41052b) && !m26751s.getBoolean(str)) {
                    arrayList.add(str);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f41053c, "caught exception", th);
            if (z) {
                new CrashReporter().caughtException(th);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public boolean m26755b() {
        return this.f41078s;
    }

    /* renamed from: c */
    public boolean m26756c() {
        return this.f41079t;
    }

    /* renamed from: d */
    public boolean m26757d() {
        return this.f41080u;
    }

    /* renamed from: e */
    public boolean m26758e() {
        return this.f41082w;
    }

    /* renamed from: f */
    public boolean m26759f() {
        return this.f41081v;
    }

    /* renamed from: g */
    public boolean m26760g() {
        return this.f41083x;
    }

    /* renamed from: h */
    public boolean m26761h() {
        return this.f41084y;
    }

    /* renamed from: i */
    public boolean m26762i() {
        return this.f41085z;
    }

    /* renamed from: j */
    public boolean m26763j() {
        return this.f41069A;
    }

    /* renamed from: k */
    public boolean m26764k() {
        return this.f41070B;
    }

    /* renamed from: l */
    public boolean m26765l() {
        return this.f41071C;
    }

    /* renamed from: m */
    public boolean m26766m() {
        return this.f41072D;
    }

    /* renamed from: n */
    public boolean m26767n() {
        return this.f41073E;
    }

    /* renamed from: o */
    public boolean m26768o() {
        return this.f41074F;
    }

    /* renamed from: p */
    public boolean m26769p() {
        return this.f41075G;
    }

    /* renamed from: q */
    public boolean m26770q() {
        return this.f41076H;
    }

    /* renamed from: r */
    public boolean m26771r() {
        return this.f41077I;
    }

    public String toString() {
        return "SafeDKToggles: master=" + this.f41078s + "; network=" + this.f41079t + "; location=" + this.f41080u + "; ; accounts=" + this.f41082w + "; call_log=" + this.f41081v + "; contacts=" + this.f41083x + "; calendar=" + this.f41084y + "; browser=" + this.f41085z + "; sms_mms=" + this.f41069A + "; files=" + this.f41070B + "; camera=" + this.f41071C + "; microphone=" + this.f41072D + "; accelerometer=" + this.f41073E + "; notifications=" + this.f41074F + "; packageManager=" + this.f41075G + "; advertisingId=" + this.f41076H;
    }
}

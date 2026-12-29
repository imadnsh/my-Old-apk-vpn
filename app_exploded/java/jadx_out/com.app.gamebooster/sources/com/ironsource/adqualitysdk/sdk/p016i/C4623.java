package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ἵ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4623 extends AbstractC4622 {

    /* renamed from: ᕄ */
    public static final String f33559;

    /* renamed from: ᖭ */
    public C3836d0 f33564;

    /* renamed from: ᖸ */
    public volatile long f33565;

    /* renamed from: ᖺ */
    public boolean f33566;

    /* renamed from: ᗀ */
    public ArrayList f33567;

    /* renamed from: ᘥ */
    public C3829b f33568;

    /* renamed from: ᵆ */
    public boolean f33569;

    /* renamed from: Ḟ */
    public int f33570;

    /* renamed from: Ḹ */
    public boolean f33571;

    /* renamed from: Ḽ */
    public C4212 f33572;

    /* renamed from: Ṿ */
    public ArrayList f33573;

    /* renamed from: Ὑ */
    public ArrayList f33574;

    /* renamed from: Ῠ */
    public C4211 f33575;

    /* renamed from: Ῡ */
    public C4855 f33576;

    /* renamed from: Ὺ */
    public C4133 f33577;

    /* renamed from: Ύ */
    public C4469 f33578;

    /* renamed from: K */
    public C3825Z0 f33579;

    /* renamed from: Ⅽ */
    public Handler f33580;

    /* renamed from: Ↄ */
    public C4592 f33581;

    /* renamed from: く */
    public C4510 f33582;

    /* renamed from: っ */
    public final String f33583;

    /* renamed from: へ */
    public final String f33584;

    /* renamed from: ゥ */
    public final int f33585;

    /* renamed from: ト */
    public final int f33586;

    /* renamed from: リ */
    public final int f33587;

    /* renamed from: ヮ */
    public final int f33588;

    /* renamed from: ヶ */
    public final String f33589;

    /* renamed from: 丫 */
    public final String f33590;

    /* renamed from: 乁 */
    public final String f33591;

    /* renamed from: 爫 */
    public final String f33592;

    /* renamed from: ﬤ */
    public final String f33593;

    /* renamed from: טּ */
    public final String f33594;

    /* renamed from: סּ */
    public final String f33595;

    /* renamed from: ףּ */
    public final String f33596;

    /* renamed from: ﭖ */
    public final String f33597;

    /* renamed from: ﭴ */
    public final String f33598;

    /* renamed from: ﭸ */
    public final String f33599;

    /* renamed from: ﮉ */
    public final String f33600;

    /* renamed from: ﮌ */
    public final String f33601;

    /* renamed from: ﮐ */
    public final String f33602;

    /* renamed from: ﱟ */
    public final String f33603;

    /* renamed from: ﱡ */
    public final String f33604;

    /* renamed from: ﺙ */
    public final String f33605;

    /* renamed from: ﻏ */
    public final String f33606;

    /* renamed from: ﻐ */
    public final String f33607;

    /* renamed from: ﻛ */
    public final String f33608 = StringFog.decrypt("7Zq1\n", "iPTDklyFg9Y=\n");

    /* renamed from: ᖫ */
    public static final String f33563 = StringFog.decrypt("nNt+HHqFLkyg2HoU\n", "zr4Tcw7gbSM=\n");

    /* renamed from: ᖩ */
    public static final String f33562 = StringFog.decrypt("ADbHBAyOsEMRNMsCDw==\n", "clWoamrn120=\n");

    /* renamed from: ᖅ */
    public static final String f33561 = StringFog.decrypt("rH6Yx/68iFizIpLStbqLFapplMvvu4pUtmqQww==\n", "2Az5pJve6Ts=\n");

    /* renamed from: ᕆ */
    public static final String f33560 = StringFog.decrypt("6EfqlmX/fzL+S/eefbNmM/hH650=\n", "myiF+wmeUkE=\n");

    static {
        StringFog.decrypt("p82E\n", "1KnoS5nSNdg=\n");
        f33559 = StringFog.decrypt("R4AIMhGDhC0FgwcmS6GPMkWKBSFQkLUsT44SMGuLjTlYmwc4Tw==\n", "K+9mVT/i4Fw=\n");
    }

    public C4623() {
        StringFog.decrypt("SrU5\n", "L9hdSYaG7E8=\n");
        this.f33607 = StringFog.decrypt("4DhZdQ==\n", "g181AcVLGAw=\n");
        this.f33606 = StringFog.decrypt("Io/0yw==\n", "QfyYv6ttFh0=\n");
        this.f33605 = StringFog.decrypt("qcpNhg==\n", "x6Mo9l7D5lQ=\n");
        this.f33604 = StringFog.decrypt("s/EuKQ==\n", "0oVaS/N1roA=\n");
        this.f33603 = StringFog.decrypt("Fmf0og==\n", "dRSYxk6Srx0=\n");
        this.f33602 = StringFog.decrypt("qLLF\n", "296hailltvg=\n");
        this.f33601 = StringFog.decrypt("h8Q8KQ==\n", "4q1fT0Twfks=\n");
        this.f33600 = StringFog.decrypt("l6qe\n", "/sn6EQnvCTY=\n");
        this.f33599 = StringFog.decrypt("/UnQfQ==\n", "iSK+HhyLoV0=\n");
        this.f33598 = StringFog.decrypt("Y8QvKw==\n", "EaNXSFwKXN4=\n");
        this.f33597 = StringFog.decrypt("oFa5Bw==\n", "wyTVYw5WRvc=\n");
        this.f33596 = StringFog.decrypt("CAKC5h8=\n", "f2T2knPh9jI=\n");
        this.f33595 = StringFog.decrypt("cuy0og==\n", "AY3F0dT4R7U=\n");
        this.f33594 = StringFog.decrypt("8ev+Qg==\n", "g4ifMZY4nMI=\n");
        this.f33593 = StringFog.decrypt("sNMG\n", "06RlTNQFBlk=\n");
        this.f33592 = StringFog.decrypt("qYAH\n", "3PNzV0ICRqY=\n");
        this.f33591 = StringFog.decrypt("oeRVug==\n", "zJAxznqO06Q=\n");
        this.f33590 = StringFog.decrypt("xttV\n", "q7ImkaK4v+o=\n");
        this.f33589 = StringFog.decrypt("jKH0Eg==\n", "/8KHe9CtIgY=\n");
        TimeUnit timeUnit = TimeUnit.HOURS;
        timeUnit.toMillis(24L);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        this.f33588 = (int) timeUnit2.toMillis(5L);
        this.f33587 = (int) timeUnit.toMillis(12L);
        this.f33586 = (int) timeUnit2.toMillis(3L);
        this.f33585 = (int) timeUnit2.toMillis(10L);
        this.f33584 = StringFog.decrypt("CyD1\n", "bk6WkBxEnV8=\n");
        this.f33583 = StringFog.decrypt("MPZc\n", "B9hs/kKqsOs=\n");
        this.f33570 = 0;
        this.f33567 = null;
        this.f33566 = false;
        this.f33565 = 0L;
    }

    /* renamed from: へ */
    public final synchronized void m20918() {
        this.f33571 = false;
    }

    /* renamed from: ゥ */
    public final synchronized void m20919() {
        Handler handler = this.f33580;
        if (handler != null) {
            handler.post(new C4702(this));
        }
    }

    /* renamed from: ト */
    public final boolean m20920() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(this.f33584, false);
    }

    /* renamed from: リ */
    public final synchronized C4592 m20921() {
        return this.f33581;
    }

    /* renamed from: ヮ */
    public final int m20922() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optInt(StringFog.decrypt("GEoBOA==\n", "dSltSr/ag6w=\n"), 3);
    }

    /* renamed from: ヶ */
    public final void m20923() {
        if (mo20903()) {
            C4253 c4253 = C4253.f32240;
            c4253.getClass();
            try {
                if (c4253.f32243 != null) {
                    return;
                }
                synchronized (c4253) {
                    try {
                        if (c4253.f32243 != null) {
                            return;
                        }
                        C3898y c3898y = C4384.f32684.f32687;
                        C4274 m20579 = c3898y == null ? null : c3898y.m20579();
                        if (m20579 != null) {
                            c4253.f32243 = m20579;
                        }
                    } finally {
                    }
                }
            } catch (Exception e) {
                String str = C4253.f32241;
                AbstractC4050.m20627(str, str, StringFog.decrypt("rDWikmGXvsqce7eEdYCkzYg+uIMmg7bXiT6y\n", "5VvW9wbl174=\n"), e, null, false);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: 丫 */
    public final boolean mo20896() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(this.f33603);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: 乁 */
    public final synchronized void mo20897() {
        this.f33580.removeCallbacksAndMessages(null);
        this.f33580 = null;
        AbstractC3865n.m20532(new C4764(this));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: 爫 */
    public final boolean mo20898() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(this.f33595);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﬤ */
    public final boolean mo20899() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(this.f33594);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: טּ */
    public final boolean mo20900() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(StringFog.decrypt("AslCuw==\n", "cK8h2skErUg=\n"), true);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: סּ */
    public final boolean mo20901() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        if (jSONObject == null) {
            return true;
        }
        return jSONObject.optBoolean(StringFog.decrypt("77tV\n", "h886qTBKjUU=\n"), true);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ףּ */
    public final boolean mo20902() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(StringFog.decrypt("bkxW\n", "HCgzh4eUie8=\n"), true);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﭖ */
    public final boolean mo20903() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(this.f33590, false);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﭴ */
    public final boolean mo20904() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject != null && jSONObject.optBoolean(this.f33599, false);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﭸ */
    public final boolean mo20905() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject != null && jSONObject.optBoolean(this.f33598, false);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﮉ */
    public final boolean mo20906() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.optBoolean(this.f33601, false);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﮌ */
    public final boolean mo20907() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optBoolean(StringFog.decrypt("0KWp\n", "tcPavpU2Y3w=\n"), false);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﮐ */
    public final synchronized boolean mo20908() {
        return this.f33571;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﱟ */
    public final String mo20909() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        if (jSONObject == null) {
            return null;
        }
        String optString = m20835().optString(StringFog.decrypt("68sgqw==\n", "j79E38U6TKI=\n"));
        return TextUtils.isEmpty(optString) ? this.f32992.f33720.optString(C4668.f33718, C4668.f33716) : optString;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﺙ */
    public final int mo20910() {
        synchronized (this) {
            try {
                JSONObject m20835 = m20835();
                if (m20835 == null) {
                    return BrandSafetyUtils.f38774h;
                }
                return m20835.optInt(this.f33600, BrandSafetyUtils.f38774h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﻏ */
    public final HashMap mo20911() {
        JSONObject jSONObject;
        HashMap hashMap = new HashMap();
        try {
            synchronized (this) {
                jSONObject = this.f32993;
            }
            String optString = jSONObject.optString(StringFog.decrypt("FxbH\n", "c3W0icxRyWk=\n"));
            if (TextUtils.isEmpty(optString)) {
                return hashMap;
            }
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(optString);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> keys = jsonObjectInit.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                linkedHashMap.put(next, new C4380(jsonObjectInit.optJSONObject(next)));
            }
            return linkedHashMap;
        } catch (JSONException e) {
            AbstractC4831.m21035(f33563, StringFog.decrypt("k4LUpUTofGj2l8O+dad7aLOT0qVEu0FpkpnVq1SkcA==\n", "1vCmyjbIFQY=\n"), (Throwable) e, false);
            return hashMap;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﻐ */
    public final int mo20912() {
        int optInt;
        synchronized (this) {
            optInt = m20835().optInt(this.f33602, 100);
        }
        return optInt;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﻛ */
    public final int mo20913() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optInt(this.f33606, this.f33585);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ｋ */
    public final int mo20914() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        if (jSONObject == null) {
            return 2000;
        }
        return Math.max(0, jSONObject.optInt(this.f33597, 2000));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﾇ */
    public final String mo20915() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optString(StringFog.decrypt("ceoZ\n", "Eo1vWEqW4OQ=\n"), this.f33583);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﾒ */
    public final void mo20917(Context context, C4592 c4592, C3829b c3829b, C4212 c4212, boolean z) {
        JSONObject jsonObjectInit;
        this.f33582 = new C4510(context, f33561, f33560);
        this.f33581 = c4592;
        this.f33571 = false;
        this.f33569 = z;
        this.f33568 = c3829b;
        this.f33580 = new Handler(Looper.getMainLooper());
        C4668 c4668 = new C4668();
        this.f33579 = new C3825Z0(c4668);
        this.f33578 = new C4469(c4668);
        this.f33577 = new C4133(c4668);
        this.f33576 = new C4855();
        String m20871 = this.f33582.m20871(f33562);
        if (m20871 != null) {
            try {
                jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(m20871);
            } catch (JSONException unused) {
            }
            mo20836(jsonObjectInit);
            this.f32992 = c4668;
            this.f33572 = c4212;
            this.f33574 = new ArrayList();
            this.f33573 = new ArrayList();
        }
        jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        mo20836(jsonObjectInit);
        this.f32992 = c4668;
        this.f33572 = c4212;
        this.f33574 = new ArrayList();
        this.f33573 = new ArrayList();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622
    /* renamed from: ﾒ */
    public final void mo20916(Context context, C3836d0 c3836d0, boolean z) {
        boolean z2;
        JSONObject jSONObject;
        String str = AbstractC3929.f31263;
        this.f33565 = SystemClock.elapsedRealtime();
        this.f33564 = c3836d0;
        if (z) {
            C4761 c4761 = new C4761(this);
            C4623 c4623 = (C4623) AbstractC4622.m20895();
            synchronized (c4623) {
                jSONObject = c4623.f32993;
            }
            AbstractC3865n.m20535(c4761, jSONObject.optInt(c4623.f33607, c4623.f33586));
        }
        m20918();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            String m20871 = this.f33582.m20871(f33559);
            jsonObjectInit = new C4049(context, c3836d0, !TextUtils.isEmpty(m20871) ? Long.parseLong(m20871) : 0L).m20617(m20921().f33489.m20883());
        } catch (JSONException e) {
            String str2 = f33563;
            AbstractC4050.m20627(str2, str2, StringFog.decrypt("EwgGd61m/PQzGwBxsSG/7zgTADitI+7zMwkA\n", "Vnp0GN9Gn4Y=\n"), e, null, false);
        }
        JSONObject jSONObject2 = jsonObjectInit;
        C4592 m20921 = m20921();
        C3829b c3829b = this.f33568;
        String decrypt = StringFog.decrypt("HHdHfA==\n", "dRkuCJjT6L0=\n");
        String str3 = c3829b.f30752;
        StringBuilder sb = new StringBuilder();
        if (str3 == null) {
            str3 = "";
        }
        MA2.m4668q(str3, "bg==\n", sb, "QUnVLwVDoiU=\n");
        if (decrypt == null) {
            decrypt = "";
        }
        sb.append(decrypt);
        String sb2 = sb.toString();
        boolean z3 = true;
        if (!m20920() || this.f33570 == m20922()) {
            z2 = true;
            z3 = false;
        } else {
            z2 = true;
        }
        C4720 c4720 = new C4720(this, context, c3836d0);
        m20921.getClass();
        if (!TextUtils.isEmpty(sb2)) {
            C4635 c4635 = new C4635(jSONObject2, sb2, c3836d0, context, z3);
            if (m20921.f33488) {
                AbstractC4050.m20618(C4592.f33487, StringFog.decrypt("xZdWBIP0+OniilIEiLrppraRVReD8fib84lOBJ/uvb7+nVVBov/pvvmKUCyN9Pyu84obFo3pvbr+\njU8Fg+3z\n", "lvg7Yeyanck=\n"));
                return;
            }
            C4593 c4593 = new C4593(m20921, c4720, c4635);
            String str4 = AbstractC3929.f31263;
            try {
                Executors.newSingleThreadExecutor().execute(c4593);
                return;
            } catch (Throwable th) {
                AbstractC4831.m21035(AbstractC3929.f31263, StringFog.decrypt("RBwP4uGkdPpkDQj5+up2omAdBOPwpGXjcgU=\n", "AW59jZOEEYI=\n"), th, false);
                return;
            }
        }
        String str5 = C4592.f33487;
        AbstractC4050.m20621(str5, str5, StringFog.decrypt("4/4A+gZlL6nZsBH3GXQvvsPjFfcHIH24x+UE6x4garTC+ATqSlVdkZb/E7gYZXyt2f4S/SJhYbna\n9RO4HWV9uJb+DuxKcH2ywPkF/Q4=\n", "tpBhmGoAD90=\n"), z2);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4486
    /* renamed from: ﾒ */
    public final synchronized void mo20836(JSONObject jSONObject) {
        try {
            if (jSONObject.has(StringFog.decrypt("HudkUtYY\n", "apUFO6JruwA=\n"))) {
                AbstractC4666.m20965(jSONObject, jSONObject.optJSONObject(StringFog.decrypt("kirFs3hU\n", "5lik2gwnp1g=\n")), false);
            }
            super.mo20836(jSONObject);
            this.f33579.mo20836(jSONObject);
            this.f33578.mo20836(jSONObject);
            this.f33577.mo20836(jSONObject);
            this.f33576.mo20836(jSONObject);
        } catch (Throwable th) {
            throw th;
        }
    }
}

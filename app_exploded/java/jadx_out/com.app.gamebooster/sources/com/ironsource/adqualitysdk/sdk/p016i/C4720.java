package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.בּ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4720 implements InterfaceC4135 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4623 f33933;

    /* renamed from: ﾇ */
    public final /* synthetic */ C3836d0 f33934;

    /* renamed from: ﾒ */
    public final /* synthetic */ Context f33935;

    public C4720(C4623 c4623, Context context, C3836d0 c3836d0) {
        this.f33933 = c4623;
        this.f33935 = context;
        this.f33934 = c3836d0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4135
    /* renamed from: ﾒ */
    public final void mo20662(C4413 c4413, String str) {
        JSONObject jSONObject;
        int i = c4413 != null ? c4413.f32804.f32809 : -1;
        AbstractC4050.m20620(StringFog.decrypt("9BgFDU0CBRnIGwEF\n", "pn1oYjlnRnY=\n"), StringFog.decrypt("KgVBl0oAAb8bA1qWXwAFtQERWp8YRhS1AldAnUpWA6hVVw==\n", "b3cz+DggZto=\n") + i);
        if (i != 403) {
            C4623 c4623 = this.f33933;
            int i2 = c4623.f33570;
            c4623.f33570 = i2 + 1;
            if (i2 < c4623.m20922()) {
                C4623 c46232 = this.f33933;
                synchronized (c46232) {
                    jSONObject = c46232.f32993;
                }
                m20999(jSONObject.optInt(StringFog.decrypt("pVeA\n", "xiX0ozLp6pA=\n"), c46232.f33588));
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4135
    /* renamed from: ﾒ */
    public final void mo20661(C4413 c4413) {
        JSONObject jSONObject;
        int i;
        String str;
        JSONObject jsonObjectInit;
        try {
            C4416 c4416 = c4413.f32804;
            i = c4416.f32809;
            str = c4416.f32808;
        } catch (Exception e) {
            try {
                AbstractC4831.m21036(StringFog.decrypt("UKkcnS08PW9sqhiV\n", "Asxx8llZfgA=\n"), StringFog.decrypt("PRJkf5Iki6MKE39+hySJpxUPYnXAZ5SsHglxMIp3lKw=\n", "eGAWEOAE+8I=\n"), e, false, true, false);
            } catch (Throwable unused) {
            }
        }
        if (i >= 200 && i <= 299) {
            if (!TextUtils.isEmpty(c4413.f32805)) {
                jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(c4413.f32805);
            } else {
                jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            }
            if (jsonObjectInit.optBoolean(StringFog.decrypt("8saR\n", "gaL9xD2oRsY=\n"))) {
                C4869.m21078().m21085();
            }
            String decrypt = StringFog.decrypt("sp+wgbcEXV2OnLSJ\n", "4Prd7sNhHjI=\n");
            AbstractC4050.m20626(decrypt, decrypt, StringFog.decrypt("up7R5Dkwx/ich97+fDHR/YyCxOI4Y9fxh43b4GY=\n", "6euyh1xDtJ4=\n"), jsonObjectInit, true);
            JSONObject m20963 = AbstractC4666.m20963(jsonObjectInit, false);
            C4623 c4623 = this.f33933;
            long optLong = m20963.optLong(StringFog.decrypt("HFwelw==\n", "cD9q5LJ0PiE=\n"), 0L);
            if (!c4623.f33566) {
                C4510 c4510 = c4623.f33582;
                c4510.getClass();
                C4510.m20869().post(new C4531(c4510, C4623.f33559, "" + optLong));
                c4623.f33566 = true;
            }
            m20963.remove(StringFog.decrypt("jg/q\n", "/XuZGuCsQ+E=\n"));
            C4510 c45102 = this.f33933.f33582;
            String decrypt2 = StringFog.decrypt("ijWVjH/wuoKbN5mKfA==\n", "+Fb64hmZ3aw=\n");
            String jSONObject2 = m20963.toString();
            c45102.getClass();
            C4510.m20869().post(new C4520(c45102, decrypt2, jSONObject2));
            String decrypt3 = StringFog.decrypt("c3E=\n", "BwL11gFzo5U=\n");
            String str2 = AbstractC3929.f31263;
            jsonObjectInit.put(decrypt3, Calendar.getInstance().getTimeInMillis());
            jsonObjectInit.put(StringFog.decrypt("n7Y=\n", "6sIphp33TKc=\n"), SystemClock.elapsedRealtime());
            jsonObjectInit.put(StringFog.decrypt("na+90g==\n", "8MLcpBPALZU=\n"), AbstractC4875.m21099(this.f33935));
            C4623 c46232 = this.f33933;
            long j = c4413.f32803;
            c46232.getClass();
            if (jsonObjectInit.has(StringFog.decrypt("MeLX\n", "Qpak8Tr8iMg=\n"))) {
                try {
                    jsonObjectInit.put(StringFog.decrypt("iLLX\n", "+8akL8xtess=\n"), jsonObjectInit.optLong(StringFog.decrypt("ETOM\n", "Ykf/72mKgBw=\n")) + (j / 2));
                } catch (JSONException unused2) {
                }
            }
            this.f33933.mo20836(jsonObjectInit);
            this.f33933.m20923();
            this.f33933.m20919();
            C4623 c46233 = this.f33933;
            synchronized (c46233) {
                jSONObject = c46233.f32993;
            }
            m20999(jSONObject.optInt(StringFog.decrypt("jYz+\n", "7u2K94pTqJg=\n"), c46233.f33587));
            if (this.f33933.m20920()) {
                C4623 c46234 = this.f33933;
                if (c46234.f33570 == c46234.m20922()) {
                    AbstractC4831.m21035(StringFog.decrypt("A/sppsgrvww/+C2u\n", "UZ5EybxO/GM=\n"), StringFog.decrypt("j+/sETlg4v294/ICODK29Pzv8AQua7Lv8+77BC5rsu/wqvcJNWar+rDj5AI4MrXyqOK+FzBzq/X8\n4/AOKDKw/q3/+xQo\n", "3IqeZ1wSwps=\n"), (Throwable) null, true);
                    return;
                }
                return;
            }
            return;
        }
        mo20662(c4413, str);
    }

    /* renamed from: ﾒ */
    public final void m20999(int i) {
        synchronized (this.f33933) {
            try {
                if (this.f33933.f33580 != null) {
                    AbstractC3865n.m20537(new C4753(this), i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

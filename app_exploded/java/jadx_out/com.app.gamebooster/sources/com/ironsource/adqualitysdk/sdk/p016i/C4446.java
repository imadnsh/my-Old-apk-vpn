package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔾ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4446 {

    /* renamed from: ﻐ */
    public static final String f32855;

    /* renamed from: ﻛ */
    public final ArrayList f32856 = new ArrayList();

    /* renamed from: ｋ */
    public final String f32857;

    /* renamed from: ﾇ */
    public final C4592 f32858;

    /* renamed from: ﾒ */
    public final C4510 f32859;

    static {
        StringFog.decrypt("mh72BfAQlJM=\n", "yHubaoR10NE=\n");
        StringFog.decrypt("gR1KAu/tF1aeQUAXpOsUG4cKRg7+6hJX\n", "9W8rYYqPdjU=\n");
        StringFog.decrypt("GYCWkCWXYTAPjIuYPdt4Jwg=\n", "au/5/Un2TEM=\n");
        f32855 = StringFog.decrypt("1QUCDIYnPMOdeiNYoSVihLNQelaPYSjekkc0EZ4iK97cZT9RnCJ/1cRLOQmPcX7DhUt4BIlmadml\nTCQvnlt+555HIQXBPg==\n", "8TVNYeoTG7A=\n");
    }

    public C4446(Context context, C4592 c4592, String str) {
        this.f32859 = new C4510(context, StringFog.decrypt("Z9phGLOArgx4hmsN+IatQWHNbRSih6sN\n", "E6gAe9biz28=\n"), StringFog.decrypt("Im/Y+sLU5d40Y8Xy2pj8yTM=\n", "UQC3l661yK0=\n"));
        this.f32858 = c4592;
        this.f32857 = str;
        AbstractC4622 m20895 = AbstractC4622.m20895();
        C4571 c4571 = new C4571(this);
        C4623 c4623 = (C4623) m20895;
        Handler handler = c4623.f33580;
        if (handler != null) {
            handler.post(new C4676(c4623, c4571));
        }
    }

    /* renamed from: ﾇ */
    public final void m20807(AbstractC4347 abstractC4347, InterfaceC4750 interfaceC4750) {
        String str;
        AbstractC4347 m20805 = m20805(abstractC4347);
        String mo20746 = m20805.mo20746();
        StringBuilder sb = new StringBuilder();
        synchronized (this) {
            str = this.f32857;
        }
        sb.append(str);
        String m20645 = AbstractC4070.m20645("gw==\n", "rPWW4xA4jy8=\n", sb, mo20746);
        String replace = m20805.mo20746().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"));
        if (AbstractC4622.m20895().mo20902() && (AbstractC4622.m20895().mo20900() || this.f32859.m20871(replace) == null)) {
            C4456 c4456 = new C4456(this, m20645, abstractC4347, replace, interfaceC4750);
            String str2 = AbstractC3929.f31263;
            try {
                Executors.newSingleThreadExecutor().execute(c4456);
            } catch (Throwable th) {
                AbstractC4831.m21035(AbstractC3929.f31263, StringFog.decrypt("RBwP4uGkdPpkDQj5+up2omAdBOPwpGXjcgU=\n", "AW59jZOEEYI=\n"), th, false);
            }
        }
    }

    /* renamed from: ﾒ */
    public final String m20808(AbstractC4347 abstractC4347, InterfaceC4750 interfaceC4750) {
        boolean z;
        if (TextUtils.isEmpty(abstractC4347.f32566) || TextUtils.isEmpty(abstractC4347.f32564)) {
            return null;
        }
        String replace = m20805(abstractC4347).mo20746().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"));
        synchronized (this) {
            try {
                if (AbstractC4622.m20895().mo20908()) {
                    z = true;
                } else {
                    this.f32856.add(new C4560(this, abstractC4347, interfaceC4750));
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m20807(abstractC4347, interfaceC4750);
        }
        return this.f32859.m20871(replace);
    }

    /* renamed from: ﾇ */
    public static AbstractC4347 m20805(AbstractC4347 abstractC4347) {
        JSONObject jSONObject;
        if (abstractC4347 instanceof C4387) {
            AbstractC4622 m20895 = AbstractC4622.m20895();
            C4623 c4623 = (C4623) m20895;
            synchronized (c4623) {
                jSONObject = c4623.f32993;
            }
            if (jSONObject.has(StringFog.decrypt("gBVu\n", "43IYImBCqiw=\n"))) {
                String mo20915 = m20895.mo20915();
                if (!mo20915.equals(abstractC4347.f32564)) {
                    abstractC4347 = ((C4387) abstractC4347).mo20748(mo20915);
                }
            }
        }
        m20806(abstractC4347);
        return abstractC4347;
    }

    /* renamed from: ﾒ */
    public static void m20806(AbstractC4347 abstractC4347) {
        String decrypt;
        JSONObject jSONObject;
        if (abstractC4347 instanceof C4387) {
            if (abstractC4347.f32561) {
                C4623 c4623 = (C4623) AbstractC4622.m20895();
                synchronized (c4623) {
                    jSONObject = c4623.f32993;
                }
                if (jSONObject.optBoolean(StringFog.decrypt("+s4C\n", "nbRhWxIWDIQ=\n"))) {
                    decrypt = StringFog.decrypt("K7AY/PXWgwskrRQ=\n", "QcN3ktux+SU=\n");
                    abstractC4347.f32563 = decrypt;
                }
            }
            decrypt = StringFog.decrypt("lNOnDuwXSRc=\n", "/qDIYMJyJ3Q=\n");
            abstractC4347.f32563 = decrypt;
        }
    }
}

package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺣ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4811 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4799 f34272;

    /* renamed from: ｋ */
    public final /* synthetic */ C4600 f34273;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4868 f34274;

    public C4811(C4799 c4799, C4868 c4868, C4600 c4600) {
        this.f34272 = c4799;
        this.f34274 = c4868;
        this.f34273 = c4600;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        int i;
        try {
            C4799 c4799 = this.f34272;
            C4510 c4510 = c4799.f34256;
            String str = c4799.f34257 + StringFog.decrypt("Ug==\n", "eAkTZM5TMU8=\n");
            C4112 c4112 = c4510.f33041;
            c4112.getClass();
            try {
                i = c4112.f31850.m20635(str);
            } catch (Throwable unused) {
                i = 0;
            }
            this.f34272.getClass();
            if (i <= 10000) {
                C4799 c47992 = this.f34272;
                C4868 c4868 = this.f34274;
                c47992.getClass();
                String str2 = c47992.f34257 + c4868.f34393;
                if (TextUtils.isEmpty(str2)) {
                    AbstractC4050.m20627(C4799.m21028(this.f34272), StringFog.decrypt("5CWsUu5adWvVJahf\n", "p0TPOosJAQQ=\n"), StringFog.decrypt("Owq4sVox3cgNA7XjWhvPhkgW8aUfLI6bGw2jox09joMKG/GkFSqOhw0ItKEO\n", "b2LRwnpYrug=\n"), null, null, true);
                    C4600 c4600 = this.f34273;
                    if (c4600 != null) {
                        AbstractC3865n.m20533(c4600);
                        return;
                    }
                    return;
                }
                try {
                    String jSONObject = this.f34274.m21075().toString();
                    AbstractC4050.m20626(C4799.m21028(this.f34272), StringFog.decrypt("TrowscyuJyJ/ujS8\n", "DdtT2an9U00=\n"), StringFog.decrypt("rGpTZTCsec6AaVpoOrYk\n", "7wswDVnCHu4=\n"), jSONObject, true);
                    this.f34272.f34256.m20872(str2, jSONObject);
                } catch (JSONException unused2) {
                    C4600 c46002 = this.f34273;
                    if (c46002 != null) {
                        AbstractC3865n.m20533(c46002);
                        return;
                    }
                    return;
                }
            }
        } finally {
            C4600 c46003 = this.f34273;
            if (c46003 != null) {
                AbstractC3865n.m20533(c46003);
            }
        }
    }
}

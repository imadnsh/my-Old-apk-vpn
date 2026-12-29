package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Calendar;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᕝ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4456 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ C4446 f32869;

    /* renamed from: ﻐ */
    public final /* synthetic */ InterfaceC4750 f32870;

    /* renamed from: ﻛ */
    public final /* synthetic */ String f32871;

    /* renamed from: ｋ */
    public final /* synthetic */ AbstractC4347 f32872;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f32873;

    public C4456(C4446 c4446, String str, AbstractC4347 abstractC4347, String str2, InterfaceC4750 interfaceC4750) {
        this.f32869 = c4446;
        this.f32873 = str;
        this.f32872 = abstractC4347;
        this.f32871 = str2;
        this.f32870 = interfaceC4750;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean z;
        int i;
        String str = this.f32873;
        AbstractC4347 abstractC4347 = this.f32872;
        String str2 = this.f32871;
        InterfaceC4750 interfaceC4750 = this.f32870;
        C4535 c4535 = this.f32869.f32858.f33489;
        synchronized (c4535) {
            z = c4535.f33283;
        }
        if (!z) {
            m20812(abstractC4347, interfaceC4750);
            return;
        }
        try {
            C4413 m20926 = AbstractC4638.m20926(str);
            if (m20926 == null || m20926.f32804.f32809 != 200) {
                boolean z2 = m20926 != null && ((i = m20926.f32804.f32809) == 403 || i == 404);
                if (!this.f32869.f32858.f33489.m20883()) {
                    m20812(abstractC4347, interfaceC4750);
                    return;
                }
                if (z2 && str.contains(StringFog.decrypt("oSvrgg==\n", "xEWdrRQpsUk=\n"))) {
                    abstractC4347.f32562 = false;
                    this.f32869.m20808(abstractC4347, interfaceC4750);
                    return;
                }
                if (z2 && str.endsWith(StringFog.decrypt("uRPAnNbLJ3G2Dsw=\n", "02Cv8visXV8=\n"))) {
                    abstractC4347.f32561 = false;
                    this.f32869.m20808(abstractC4347, interfaceC4750);
                    return;
                }
                int i2 = m20926 != null ? m20926.f32804.f32809 : -1;
                AbstractC4831.m21035(StringFog.decrypt("jKOlRR+C5Oc=\n", "3sbIKmvnoKU=\n"), StringFog.decrypt("+Q7U95LsVpPaG97znuYR1Q==\n", "v2+9m/eIdvU=\n") + str + StringFog.decrypt("uOje/J0alyi0q8LsmU4=\n", "lMitiPxu4ls=\n") + i2, (Throwable) null, false);
                this.f32869.getClass();
                AbstractC3865n.m20534(new C4454(interfaceC4750, str2, null));
                return;
            }
            String m20811 = m20811(m20926.f32805);
            if (!Charset.forName(StringFog.decrypt("KFwKv+1VoeY=\n", "fQ8n/r4W6K8=\n")).newEncoder().canEncode(m20811)) {
                AbstractC4831.m21035(StringFog.decrypt("t7DYIeIlS0Q=\n", "5dW1TpZADwY=\n"), StringFog.decrypt("D5NSpJhPfpkv1kKik1Zkm2uQQ7mMHw==\n", "S/Yx1uE/Cvw=\n") + str + StringFog.decrypt("2HCD0vnaEtCLM4XS+9oX15wzj9TsyQg=\n", "+BPsvI27e74=\n"), (Throwable) null, false);
                this.f32869.getClass();
                AbstractC3865n.m20534(new C4454(interfaceC4750, str2, null));
                return;
            }
            if (TextUtils.isEmpty(m20811)) {
                AbstractC4831.m21035(StringFog.decrypt("8RNoHkLLac8=\n", "o3YFcTauLY0=\n"), StringFog.decrypt("hhdEqCdT7MutWBS8LV7hxqxYAq87X64=\n", "yHhk3VQyjqc=\n") + str, (Throwable) null, false);
                this.f32869.getClass();
                AbstractC3865n.m20534(new C4454(interfaceC4750, str2, null));
                return;
            }
            C4510 c4510 = this.f32869.f32859;
            c4510.m20872(str2, m20811);
            String str3 = str2 + StringFog.decrypt("6yW3ht5g7yqkPbM=\n", "xUnW9aoVn04=\n");
            String str4 = AbstractC3929.f31263;
            c4510.m20872(str3, Long.toString(Calendar.getInstance().getTimeInMillis()));
            this.f32869.getClass();
            AbstractC3865n.m20534(new C4454(interfaceC4750, str2, m20811));
        } catch (Exception e) {
            if (!this.f32869.f32858.f33489.m20883()) {
                m20812(abstractC4347, interfaceC4750);
                return;
            }
            AbstractC4831.m21035(StringFog.decrypt("Bns1v/KU3QY=\n", "VB5Y0IbxmUQ=\n"), MA2.m4662k("bWbOsCvZu9ZcYNWxPtmu1kV7yLp5qqjBQXrb/z+Ls94I\n", "KBS831n53LM=\n", str), (Throwable) e, false);
            this.f32869.getClass();
            AbstractC3865n.m20534(new C4454(interfaceC4750, str2, null));
        }
    }

    /* renamed from: ﾒ */
    public static String m20811(String str) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
        String optString = jsonObjectInit.optString(StringFog.decrypt("wzUn\n", "pltEGcOj5Pg=\n"));
        if (TextUtils.isEmpty(optString)) {
            return str;
        }
        byte[] m20586 = AbstractC3929.m20586(optString, C4446.f32855, jsonObjectInit.optString(StringFog.decrypt("5KU=\n", "jdP4tO6KaI8=\n")), jsonObjectInit.optString(StringFog.decrypt("BDp8dg==\n", "d1sQAn/Yda0=\n")));
        if (m20586 == null) {
            return "";
        }
        try {
            if (m20586.length >= 2 && (m20586[0] & 255) == 31 && (m20586[1] & 255) == 139) {
                m20586 = AbstractC3980.m20603(m20586);
            }
            return new String(m20586, StringFog.decrypt("jL/ERzI=\n", "2euCagp3+N8=\n"));
        } catch (IOException e) {
            AbstractC4831.m21035(StringFog.decrypt("djAtI8EC528=\n", "JFVATLVnoy0=\n"), StringFog.decrypt("6tdDux6KMuPJyVCgBcQ8rcjfWKQczz+t38RIuAPLPw==\n", "r6Ux1GyqW40=\n"), (Throwable) e, false);
            return "";
        }
    }

    /* renamed from: ﾒ */
    public final void m20812(AbstractC4347 abstractC4347, InterfaceC4750 interfaceC4750) {
        C4535 c4535 = this.f32869.f32858.f33489;
        C4554 c4554 = new C4554(this, abstractC4347, interfaceC4750);
        synchronized (c4535) {
            c4535.f33282.add(c4554);
        }
    }
}

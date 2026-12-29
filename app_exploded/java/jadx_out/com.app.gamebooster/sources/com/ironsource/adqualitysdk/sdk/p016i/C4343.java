package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4343 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4145 f32550;

    /* renamed from: ﻛ */
    public final /* synthetic */ String f32551;

    /* renamed from: ｋ */
    public final /* synthetic */ String f32552;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4656 f32553;

    public C4343(C4145 c4145, C4656 c4656, String str, String str2) {
        this.f32550 = c4145;
        this.f32553 = c4656;
        this.f32552 = str;
        this.f32551 = str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        JSONObject jSONObject;
        JSONObject m20668 = C4145.m20668(this.f32550, this.f32553);
        m20668.put(StringFog.decrypt("sBc=\n", "1W8diu+4x2g=\n"), true);
        C4145.m20665(this.f32550).put(this.f32553.f33685.f32710, m20668);
        String m20647 = this.f32553.f33682.m20647();
        C4058 c4058 = this.f32550.f31927;
        if (StringFog.decrypt("v6ElnI+sqd4=\n", "++h23c3g7Jo=\n").equals(m20647)) {
            AbstractC4050.m20625(StringFog.decrypt("uaaKM4shbgmIhIUzjyV/FA==\n", "+snkXe5CGmY=\n"), this.f32553.f33685.f32709 + StringFog.decrypt("uUNZluWpX1z2UhaR+OxYQepBVJTuqA==\n", "mSA2+IvMPCg=\n"));
            if (c4058 != null) {
                AbstractC3865n.m20532(new C4103(c4058, this.f32552, EnumC4125.f31890));
            }
        } else if (this.f32550.m20682(this.f32552)) {
            AbstractC4050.m20625(StringFog.decrypt("8PXLtGRvY7nB18S0YGtypA==\n", "s5ql2gEMF9Y=\n"), this.f32553.f33685.f32709 + StringFog.decrypt("E3WPyOw8EoVcZMDR4ypRlVplgcTuPBXRVWSPy6ItGZQTZYXU9DwD\n", "MxbgpoJZcfE=\n"));
            if (c4058 != null) {
                AbstractC3865n.m20532(new C4103(c4058, this.f32552, EnumC4125.f31890));
            }
            m20668.put(StringFog.decrypt("+CW/\n", "nEbMJoi/TMA=\n"), true);
        } else {
            this.f32550.getClass();
            C4623 c4623 = (C4623) AbstractC4622.m20895();
            synchronized (c4623) {
                jSONObject = c4623.f32993;
            }
            if (!jSONObject.optBoolean(c4623.f33593)) {
                C4145 c4145 = this.f32550;
                C4656 c4656 = this.f32553;
                c4145.getClass();
                if (!C4145.f31921.equals(m20647) && (TextUtils.isEmpty(m20647) || AbstractC4334.m20739(m20647, c4656.f33685.f32707) < 0 || AbstractC4334.m20739(m20647, c4656.f33685.f32706) > 0)) {
                    m20668.put(StringFog.decrypt("WEpg\n", "KzwToM1bnnQ=\n"), false);
                    if (c4058 != null) {
                        AbstractC3865n.m20532(new C4121(c4058, this.f32552, EnumC4132.f31907));
                    }
                    String decrypt = StringFog.decrypt("iMLPxddwrO+54MDF03S98g==\n", "y62hq7IT2IA=\n");
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f32551);
                    AbstractC4831.m21036(decrypt, AbstractC4697.m20998("3RVJ/jAbWySEGU7+LQFfdJIOTrs6VE193QhSu34XQGqTGVmqMQY=\n", "/Xw63l50LwQ=\n", AbstractC4229.m20707("C1eKWmaE8LtYbaF/Zg==\n", "KwTOEUbylck=\n", sb, m20647)), null, true, true, false);
                    if (this.f32553.m20952()) {
                        ISAdQualityInitListener m20676 = this.f32550.m20676();
                        ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_VERSION_NOT_SUPPORTED_YET;
                        StringBuilder sb2 = new StringBuilder();
                        MA2.m4668q(this.f32553.f33685.f32709, "EeRVCmsjY5JC3n4vaw==\n", sb2, "MbcRQUtVBuA=\n");
                        sb2.append(this.f32553.f33682.m20647());
                        ((C4072) m20676).adQualitySdkInitFailed(iSAdQualityInitError, AbstractC4697.m20998("D1li8v7OCLhWVWXy49QM6EBCZbf0gR7hD0R5t7DCE/ZBVXKm/9M=\n", "LzAR0pChfJg=\n", sb2));
                    }
                }
            }
            C4145 c41452 = this.f32550;
            C4656 c46562 = this.f32553;
            String str = this.f32552;
            c41452.getClass();
            C4258 c4258 = new C4258(c41452, c46562, str);
            if (this.f32553.m20952()) {
                AbstractC3865n.m20536(c4258);
            } else if (c4058 != null) {
                String str2 = this.f32552;
                C4375 c4375 = c4058.f31610;
                if (c4375 == null) {
                    AbstractC3865n.m20536(c4258);
                } else {
                    RunnableC4122 runnableC4122 = new RunnableC4122(c4258);
                    if (c4375.f32658) {
                        AbstractC3865n.m20536(c4258);
                    } else {
                        c4375.f32659.add(new C4376(str2, runnableC4122, System.currentTimeMillis()));
                        if (c4375.f32657) {
                            Iterator it = new ArrayList(c4375.f32659).iterator();
                            while (it.hasNext()) {
                                C4376 c4376 = (C4376) it.next();
                                if (!c4376.f32661) {
                                    c4376.f32661 = true;
                                    C4058 c40582 = c4375.f32660;
                                    String str3 = c4376.f32664;
                                    EnumC4132 enumC4132 = EnumC4132.f31902;
                                    c40582.getClass();
                                    AbstractC3865n.m20532(new C4121(c40582, str3, enumC4132));
                                }
                            }
                        }
                    }
                }
            }
        }
        m20668.remove(StringFog.decrypt("Ypw=\n", "B+ROaJLicoo=\n"));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20717(Throwable th) {
        C4058 c4058 = this.f32550.f31927;
        if (c4058 != null) {
            AbstractC3865n.m20532(new C4121(c4058, this.f32552, EnumC4132.f31903));
        }
        AbstractC4831.m21036(StringFog.decrypt("Fhm0jyHcp0onO7uPJdi2Vw==\n", "VXba4US/0yU=\n"), StringFog.decrypt("z/DCuD0t6S7j9tm2I2T6KeTlkLQgY+4l6fbfpW8=\n", "ioKw108NgEA=\n") + this.f32552, th, true, true, true);
    }
}

package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ก */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4270 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4264 f32369;

    public C4270(C4264 c4264) {
        this.f32369 = c4264;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4058 c4058;
        boolean mo20589;
        if (C4145.m20667(this.f32369.f32261).containsKey(this.f32369.f32268.f33685.f32710) || (c4058 = this.f32369.f32261.f31927) == null) {
            return;
        }
        AbstractC3865n.m20532(new C4121(c4058, this.f32369.f32268.f33685.f32710, EnumC4132.f31908));
        C4264 c4264 = this.f32369;
        JSONObject m20668 = C4145.m20668(c4264.f32261, c4264.f32268);
        try {
            m20668.put(StringFog.decrypt("9CvH\n", "lV20LLGJZso=\n"), false);
        } catch (JSONException unused) {
        }
        C4145.m20665(this.f32369.f32261).put(this.f32369.f32268.f33685.f32710, m20668);
        C4123 m20642 = c4058.m20642(this.f32369.f32268.f33685.f32710);
        String m20657 = m20642 != null ? m20642.m20657(m20642.f31878) : null;
        C4145.m20667(this.f32369.f32261).put(this.f32369.f32268.f33685.f32710, m20657);
        C4656 c4656 = this.f32369.f32268;
        synchronized (c4656) {
            mo20589 = c4656.f33682.mo20589();
        }
        if (mo20589) {
            ISAdQualityInitListener m20676 = this.f32369.f32261.m20676();
            ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_SDK_REQUIRES_NEWER_AD_QUALITY_SDK;
            StringBuilder sb = new StringBuilder();
            MA2.m4668q(this.f32369.f32268.f33685.f32709, "R98aNOjGpIkUxREx6A==\n", sb, "Z6x+X8iwwfs=\n");
            sb.append(this.f32369.f32268.f33682.m20647());
            sb.append(StringFog.decrypt("m/DFRFJz3rnIovNaSHfAvZvxxF4HbMmuyOvPWwc=\n", "u4KgNScarNw=\n"));
            sb.append(this.f32369.f32268.m20953());
            ((C4072) m20676).adQualitySdkInitFailed(iSAdQualityInitError, AbstractC4697.m20998("EdO/IuZzF9JD\n", "MbzNAogWYLc=\n", sb));
        }
        AbstractC4831.m21036(StringFog.decrypt("f8+pvSfiibxO7aa9I+aYoQ==\n", "PKDH00KB/dM=\n"), m20657, null, true, true, false);
    }
}

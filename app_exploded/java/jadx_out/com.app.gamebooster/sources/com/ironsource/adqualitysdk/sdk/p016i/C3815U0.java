package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.U0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3815U0 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C3817V0 f30660;

    /* renamed from: ﾇ */
    public final /* synthetic */ WebView f30661;

    public C3815U0(C3817V0 c3817v0, WebView webView) {
        this.f30660 = c3817v0;
        this.f30661 = webView;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        String str;
        JSONObject jSONObject;
        C3817V0 c3817v0 = this.f30660;
        c3817v0.getClass();
        String str2 = C3817V0.f30663.f30655;
        try {
            String decrypt = StringFog.decrypt("UH4ZCqwMQRtUcxEWuQdDAk54DQ==\n", "CyVQROZJAk8=\n");
            C4133 c4133 = ((C4623) AbstractC4622.m20895()).f33577;
            synchronized (c4133) {
                jSONObject = c4133.f32993;
            }
            String replace = str2.replace(decrypt, jSONObject.optString(StringFog.decrypt("+S3L\n", "k0SlTzbsZuw=\n"), c4133.f31910)).replace(StringFog.decrypt("w5o+C6hApA7Hiy4ZuA==\n", "mMF9ROUN60A=\n"), C3817V0.f30663.f30654);
            str = (c3817v0.f30665 ? replace.replace(StringFog.decrypt("elYRcLMwFmlrXgl1\n", "IQ1UKOdiVzY=\n"), C3817V0.f30663.f30653) : replace.replace(StringFog.decrypt("TUjjhKcgGORcQPuB\n", "FhOm3PNyWbs=\n"), "")).replace(StringFog.decrypt("/Y61rKVEu6rymqS8oVmjtA==\n", "ptX24+sK/uk=\n"), c3817v0.f30666);
        } catch (Throwable th) {
            AbstractC4050.m20618(C3817V0.f30664, StringFog.decrypt("xHTNrNHdwrChYdq36Y7/scho1abAiZH+\n", "gQa/w6P9q94=\n") + th.getLocalizedMessage());
            str = str2;
        }
        AbstractC3865n.m20532(new C3813T0(this, AbstractC4116.m20652(str.getBytes())));
    }
}

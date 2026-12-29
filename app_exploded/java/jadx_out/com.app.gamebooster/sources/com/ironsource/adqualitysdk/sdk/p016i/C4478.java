package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᗁ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4478 extends AbstractRunnableC4637 {

    /* renamed from: ﺙ */
    public final /* synthetic */ C4474 f32974;

    /* renamed from: ﻏ */
    public final /* synthetic */ C4598 f32975;

    /* renamed from: ﻐ */
    public final /* synthetic */ boolean f32976;

    /* renamed from: ﻛ */
    public final /* synthetic */ JSONObject f32977;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f32978;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f32979;

    public C4478(C4474 c4474, String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z, C4598 c4598) {
        this.f32974 = c4474;
        this.f32979 = str;
        this.f32978 = jSONObject;
        this.f32977 = jSONObject2;
        this.f32976 = z;
        this.f32975 = c4598;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (this.f32979.equals(StringFog.decrypt("0GfgTMbpQLrXY95N1w==\n", "pBe/P6OaM+U=\n"))) {
            this.f32974.f32964++;
        }
        C4474 c4474 = this.f32974;
        int i = c4474.f32963;
        c4474.f32963 = i + 1;
        JSONObject m20963 = AbstractC4666.m20963(this.f32978, false);
        m20963.put(StringFog.decrypt("xbt64g==\n", "q9oXh4ZOc6w=\n"), this.f32979);
        m20963.put(StringFog.decrypt("MMc=\n", "VamKj9iTEHs=\n"), i);
        String decrypt = StringFog.decrypt("ueRIeEpVLnim\n", "zZYpGy83Txs=\n");
        JSONObject jSONObject = this.f32977;
        if (jSONObject != null) {
            decrypt = jSONObject.optString(AbstractC4760.f34164);
            String str = AbstractC4760.f34118;
            m20963.put(str, this.f32977.optString(str, null));
        }
        if (TextUtils.isEmpty(decrypt)) {
            decrypt = StringFog.decrypt("mnStaw==\n", "9BvDDtb9PsM=\n");
        }
        m20963.put(AbstractC4760.f34163, decrypt);
        String str2 = AbstractC4760.f34162;
        if (!m20963.has(str2)) {
            m20963.put(str2, decrypt);
        }
        AbstractC3865n.m20533(new C4483(this, this.f32974.mo20616(m20963, this.f32976, true, this.f32979.equals(StringFog.decrypt("Arapet2ruw==\n", "dsb2E7PCz04=\n")))));
    }
}

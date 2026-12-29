package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﾌ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4888 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4869 f34466;

    /* renamed from: ﾇ */
    public final /* synthetic */ ISAdQualitySegment f34467;

    public C4888(C4869 c4869, ISAdQualitySegment iSAdQualitySegment) {
        this.f34466 = c4869;
        this.f34467 = iSAdQualitySegment;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean z;
        C4869 c4869 = this.f34466;
        synchronized (c4869) {
            z = c4869.f34414;
        }
        if (!z) {
            AbstractC4050.m20620(StringFog.decrypt("OTvQcdtO7QgBDMVP\n", "eF+BBLoihHw=\n"), StringFog.decrypt("zn852n0wkHf5PiSYbn2GfPk+et1AQ6J23Gs2kWBkmjLeWhzdYGPDfOJqd5RneZd77HI+h2x0zQ==\n", "jR5X/QkQ4xI=\n"));
            return;
        }
        C4328 c4328 = this.f34466.f34398;
        if (c4328 != null) {
            ISAdQualitySegment iSAdQualitySegment = this.f34467;
            C4490 c4490 = c4328.f32523;
            String decrypt = StringFog.decrypt("0GXxinqpdM/GbvE=\n", "owCF1QnME6I=\n");
            JSONObject jSONObject = new JSONObject(iSAdQualitySegment.getCustomData());
            try {
                if (!TextUtils.isEmpty(iSAdQualitySegment.getName())) {
                    jSONObject.put(StringFog.decrypt("3bj+dQ==\n", "rt+QGKh8vw4=\n"), iSAdQualitySegment.getName());
                }
                if (iSAdQualitySegment.getAge() != -1) {
                    jSONObject.put(StringFog.decrypt("c/riYA==\n", "AJuFBQr/AWE=\n"), iSAdQualitySegment.getAge());
                }
                if (!TextUtils.isEmpty(iSAdQualitySegment.getGender())) {
                    jSONObject.put(StringFog.decrypt("S/pDtA==\n", "OJ0m2vfUGHo=\n"), iSAdQualitySegment.getGender());
                }
                if (iSAdQualitySegment.getLevel() != -1) {
                    jSONObject.put(StringFog.decrypt("ru8Ciw==\n", "3YN055A8uO0=\n"), iSAdQualitySegment.getLevel());
                }
                if (iSAdQualitySegment.getIsPaying() != null) {
                    jSONObject.put(StringFog.decrypt("8DPhQg==\n", "g0OAO7vt2Ls=\n"), iSAdQualitySegment.getIsPaying().get());
                }
                if (iSAdQualitySegment.getInAppPurchasesTotal() != -1.0d) {
                    jSONObject.put(StringFog.decrypt("/rGLxx4=\n", "jdjqt2rGylI=\n"), iSAdQualitySegment.getInAppPurchasesTotal());
                }
                if (iSAdQualitySegment.getUserCreationDate() != 0) {
                    jSONObject.put(StringFog.decrypt("KvRV4A==\n", "WYE2hCJLMmk=\n"), iSAdQualitySegment.getUserCreationDate());
                }
            } catch (JSONException unused) {
            }
            c4490.m20858(decrypt, jSONObject);
        }
    }
}

package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｕ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4854 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4828 f34370;

    /* renamed from: ﾇ */
    public final /* synthetic */ int f34371;

    public C4854(C4828 c4828, int i) {
        this.f34370 = c4828;
        this.f34371 = i;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        int i;
        JSONObject jSONObject;
        C4491 c4491 = this.f34370.f34331;
        if (this.f34371 >= c4491.f33019.m20855().m20828()) {
            i = 0;
        } else {
            C4490 c4490 = c4491.f33019;
            if (c4490.m20855() == null || ((C4623) AbstractC4622.m20895()).f33569) {
                i = 100;
            } else {
                C4469 m20855 = c4490.m20855();
                synchronized (m20855) {
                    jSONObject = m20855.f32993;
                }
                i = jSONObject.optInt(StringFog.decrypt("KgpA\n", "T3k06N0Sseo=\n"), m20855.f32956);
            }
        }
        C4490 c44902 = c4491.f33019;
        c44902.f33013.removeCallbacksAndMessages(null);
        c44902.f33013.postDelayed(new C4689(c44902), i);
    }
}

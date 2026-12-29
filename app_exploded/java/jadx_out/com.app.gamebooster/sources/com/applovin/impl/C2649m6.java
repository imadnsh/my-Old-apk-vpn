package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.C2795b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.m6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2649m6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final JSONObject f24771g;

    /* renamed from: h */
    private final AppLovinNativeAdLoadListener f24772h;

    public C2649m6(JSONObject jSONObject, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C2782l c2782l) {
        super("TaskProcessNativeAdResponse", c2782l);
        this.f24771g = jSONObject;
        this.f24772h = appLovinNativeAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray m34595m = AbstractC13186t92.m34595m("ads", this.f24771g);
        if (m34595m.length() > 0) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Processing ad...");
            }
            this.f25138a.m14706s0().m12641a(new C2795b(JsonUtils.getJSONObject(m34595m, 0, new JSONObject()), this.f24771g, this.f24772h, this.f25138a));
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15057k(this.f25139b, "No ads were returned from the server");
        }
        AbstractC2817t7.m15177a("native_native", MaxAdFormat.NATIVE, this.f24771g, this.f25138a);
        this.f24772h.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}

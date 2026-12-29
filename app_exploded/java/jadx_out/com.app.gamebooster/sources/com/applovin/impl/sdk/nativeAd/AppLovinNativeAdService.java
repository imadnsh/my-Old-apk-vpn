package com.applovin.impl.sdk.nativeAd;

import android.text.TextUtils;
import com.applovin.impl.AbstractC2747s0;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2549c6;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2622k;
import com.applovin.impl.C2649m6;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AppLovinNativeAdService {
    private static final String TAG = "AppLovinNativeAdService";
    private final C2803p logger;
    private final C2782l sdk;

    public AppLovinNativeAdService(C2782l c2782l) {
        this.sdk = c2782l;
        this.logger = c2782l.m14635Q();
    }

    public void loadNextAdForAdToken(String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        String trim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(trim)) {
            C2803p.m15046h(TAG, "Empty ad token");
            AbstractC2850x2.m15584b(appLovinNativeAdLoadListener, new AppLovinError(-8, "Empty ad token"));
            return;
        }
        C2622k c2622k = new C2622k(trim, this.sdk);
        if (c2622k.m12766c() == C2622k.a.REGULAR) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(TAG, "Loading next ad for token: " + c2622k);
            }
            this.sdk.m14706s0().m12642a((AbstractRunnableC2695n5) new C2549c6(c2622k, appLovinNativeAdLoadListener, this.sdk), C2609i6.b.CORE);
            return;
        }
        if (c2622k.m12766c() != C2622k.a.AD_RESPONSE_JSON) {
            AppLovinError appLovinError = new AppLovinError(-8, "Invalid token type");
            C2803p.m15046h(TAG, "Invalid token type");
            AbstractC2850x2.m15584b(appLovinNativeAdLoadListener, appLovinError);
            return;
        }
        JSONObject m12764a = c2622k.m12764a();
        if (m12764a == null) {
            String str2 = "Unable to retrieve ad response JSON from token: " + c2622k.m12765b();
            AppLovinError appLovinError2 = new AppLovinError(-8, str2);
            C2803p.m15046h(TAG, str2);
            AbstractC2850x2.m15584b(appLovinNativeAdLoadListener, appLovinError2);
            return;
        }
        AbstractC2747s0.m14043c(m12764a, this.sdk);
        AbstractC2747s0.m14041b(m12764a, this.sdk);
        AbstractC2747s0.m14032a(m12764a, this.sdk);
        if (JsonUtils.getJSONArray(m12764a, "ads", new JSONArray()).length() > 0) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(TAG, "Rendering ad for token: " + c2622k);
            }
            this.sdk.m14706s0().m12642a((AbstractRunnableC2695n5) new C2649m6(m12764a, appLovinNativeAdLoadListener, this.sdk), C2609i6.b.CORE);
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15053b(TAG, "No ad returned from the server for token: " + c2622k);
        }
        AbstractC2850x2.m15584b(appLovinNativeAdLoadListener, AppLovinError.NO_FILL);
    }
}

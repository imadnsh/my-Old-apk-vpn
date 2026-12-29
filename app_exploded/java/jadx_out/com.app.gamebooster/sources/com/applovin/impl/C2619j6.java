package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.gms.ads.AdError;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.j6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2619j6 extends AbstractRunnableC2695n5 implements InterfaceC2729q2 {

    /* renamed from: g */
    private final JSONObject f24551g;

    /* renamed from: h */
    private final C2819u f24552h;

    /* renamed from: i */
    private final long f24553i;

    /* renamed from: j */
    private final AppLovinAdLoadListener f24554j;

    /* renamed from: k */
    private final boolean f24555k;

    public C2619j6(JSONObject jSONObject, C2819u c2819u, long j, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        this(jSONObject, c2819u, j, false, appLovinAdLoadListener, c2782l);
    }

    /* renamed from: a */
    private void m12737a(JSONObject jSONObject) {
        String string = JsonUtils.getString(jSONObject, "type", AdError.UNDEFINED_DOMAIN);
        if ("applovin".equalsIgnoreCase(string)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Starting task for AppLovin ad...");
            }
            this.f25138a.m14706s0().m12641a(new C2716p6(jSONObject, this.f24551g, this.f24553i, this, this.f25138a));
            return;
        }
        if (CreativeInfo.f40189r.equalsIgnoreCase(string)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Starting task for VAST ad...");
            }
            this.f25138a.m14706s0().m12641a(AbstractC2696n6.m13524a(jSONObject, this.f24551g, this, this.f25138a));
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Unable to process ad of unknown type: " + string);
        }
        failedToReceiveAdV2(new AppLovinError(AppLovinErrorCodes.INVALID_RESPONSE, AbstractC8323vk.m35202m("Unknown ad type: ", string)));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f24554j;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(appLovinAd);
        }
        if (this.f24555k || !(appLovinAd instanceof AbstractC2770b)) {
            return;
        }
        this.f25138a.m14683g().m12182a(C2595h2.f24240D, (AbstractC2770b) appLovinAd);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        failedToReceiveAdV2(new AppLovinError(i, ""));
    }

    @Override // com.applovin.impl.InterfaceC2729q2
    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f24554j;
        if (appLovinAdLoadListener == null) {
            return;
        }
        if (appLovinAdLoadListener instanceof InterfaceC2729q2) {
            ((InterfaceC2729q2) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
        if (this.f24555k) {
            return;
        }
        this.f25138a.m14683g().m12184a(C2595h2.f24242E, this.f24552h, appLovinError);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray m34595m = AbstractC13186t92.m34595m("ads", this.f24551g);
        if (m34595m.length() > 0) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Processing ad...");
            }
            m12737a(JsonUtils.getJSONObject(m34595m, 0, new JSONObject()));
        } else {
            if (C2803p.m15039a()) {
                this.f25140c.m15057k(this.f25139b, "No ads were returned from the server");
            }
            AbstractC2817t7.m15177a(this.f24552h.m15266e(), this.f24552h.m15265d(), this.f24551g, this.f25138a);
            failedToReceiveAdV2(AppLovinError.NO_FILL);
        }
    }

    public C2619j6(JSONObject jSONObject, C2819u c2819u, long j, boolean z, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        super("TaskProcessAdResponse", c2782l);
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c2819u == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        this.f24551g = jSONObject;
        this.f24552h = c2819u;
        this.f24553i = j;
        this.f24554j = appLovinAdLoadListener;
        this.f24555k = z;
    }
}

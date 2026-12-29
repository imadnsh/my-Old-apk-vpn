package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.d6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2559d6 extends AbstractC2844w5 {

    /* renamed from: i */
    private final long f23957i;

    /* renamed from: j */
    private final AppLovinAdLoadListener f23958j;

    public C2559d6(C2819u c2819u, long j, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        this(c2819u, j, appLovinAdLoadListener, "TaskFetchNextAd", c2782l);
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: a */
    public AbstractRunnableC2695n5 mo12113a(JSONObject jSONObject) {
        return new C2619j6(jSONObject, this.f26266g, this.f23957i, this.f23958j, this.f25138a);
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: e */
    public String mo12115e() {
        return AbstractC2747s0.m14028a(this.f25138a);
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: f */
    public String mo12116f() {
        return AbstractC2747s0.m14039b(this.f25138a);
    }

    public C2559d6(C2819u c2819u, long j, AppLovinAdLoadListener appLovinAdLoadListener, String str, C2782l c2782l) {
        super(c2819u, str, c2782l);
        this.f23957i = j;
        this.f23958j = appLovinAdLoadListener;
    }

    @Override // com.applovin.impl.AbstractC2844w5
    /* renamed from: a */
    public void mo12114a(int i, String str) {
        super.mo12114a(i, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.f23958j;
        if (!(appLovinAdLoadListener instanceof InterfaceC2729q2)) {
            appLovinAdLoadListener.failedToReceiveAd(i);
        } else {
            ((InterfaceC2729q2) this.f23958j).failedToReceiveAdV2(new AppLovinError(i, str));
        }
    }
}

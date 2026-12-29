package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﮐ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4767 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4733 f34176;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f34177;

    public C4767(C4733 c4733, Activity activity) {
        this.f34176 = c4733;
        this.f34177 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (C4733.m21002(this.f34176, this.f34177)) {
            AbstractC3865n.m20536(new C4777(this));
            C4733 c4733 = this.f34176;
            c4733.f34040 = false;
            c4733.f34041 = true;
            if ((!c4733.f34042 || c4733.f34039) && !this.f34177.isFinishing()) {
                C4733 c47332 = this.f34176;
                Activity activity = this.f34177;
                c47332.getClass();
                String hexString = Integer.toHexString(activity.hashCode());
                if (c47332.f34042) {
                    JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
                    try {
                        jsonObjectInit.put(AbstractC4760.f34115, true);
                    } catch (JSONException e) {
                        AbstractC4050.m20618(C4733.f34037, StringFog.decrypt("G1Y2CCQ1YMU6TSoAdnFu7zFQFwI4cSHVMQQuFDl7O4E=\n", "XiREZ1YVAaE=\n") + e.getLocalizedMessage());
                    }
                    c47332.m20634(jsonObjectInit, activity, hexString);
                } else {
                    c47332.f34042 = true;
                    c47332.m20634(IronSourceNetworkBridge.jsonObjectInit(), activity, hexString);
                }
            }
            this.f34176.f34039 = false;
        }
    }
}

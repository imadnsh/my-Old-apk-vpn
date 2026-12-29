package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ϛ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4072 implements ISAdQualityInitListener {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4051 f31729;

    public C4072(C4051 c4051) {
        this.f31729 = c4051;
    }

    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
    public final void adQualitySdkInitFailed(ISAdQualityInitError iSAdQualityInitError, String str) {
        C4691 c4691 = this.f31729.f31591.f34400;
        c4691.m20975(c4691.f33788, iSAdQualityInitError, str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
    public final void adQualitySdkInitSuccess() {
        long j;
        C4691 c4691 = this.f31729.f31591.f34400;
        if (c4691.f33784) {
            String decrypt = StringFog.decrypt("/FkI5d3nXL7CTgzZ1+xGucJeGNbY61Sp9g==\n", "nT15urSJNco=\n");
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            try {
                String decrypt2 = StringFog.decrypt("G/2A\n", "cpn0CtsV9dg=\n");
                synchronized (c4691) {
                    j = c4691.f33786;
                }
                if (j > 0) {
                    String str = AbstractC3929.f31263;
                    jsonObjectInit.put(decrypt2, SystemClock.elapsedRealtime() - j);
                }
            } catch (JSONException unused) {
            }
            if (c4691.f33785.compareAndSet(false, true)) {
                AbstractC3865n.m20536(new C4705(c4691, decrypt, jsonObjectInit));
            }
        }
        AbstractC3865n.m20532(new C4708(c4691));
    }
}

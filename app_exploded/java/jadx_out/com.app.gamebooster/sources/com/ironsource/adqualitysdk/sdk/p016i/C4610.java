package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ỉ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4610 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final HashMap f33538 = new HashMap();

    public C4610(HashMap hashMap) {
        for (String str : hashMap.keySet()) {
            this.f33538.put(AbstractC4016.m20615(str), (AbstractC4631) hashMap.get(str));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        HashMap hashMap = this.f33538;
        HashMap hashMap2 = ((C4610) obj).f33538;
        return hashMap != null ? hashMap.equals(hashMap2) : hashMap2 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        HashMap hashMap = this.f33538;
        if (hashMap != null) {
            return hashMap.hashCode();
        }
        return 0;
    }

    public final String toString() {
        if (this.f33538.isEmpty()) {
            return StringFog.decrypt("AxY=\n", "eGu95gFbcGM=\n");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("O5I=\n", "QLJQXU26R9U=\n"));
        boolean z = true;
        for (String str : this.f33538.keySet()) {
            if (!z) {
                sb.append(StringFog.decrypt("O2c=\n", "F0eniZ7tztI=\n"));
            }
            sb.append(StringFog.decrypt("sw==\n", "kQukCCoGnvU=\n"));
            sb.append(str);
            sb.append(StringFog.decrypt("6HUR\n", "yk8x9XLHOtc=\n"));
            sb.append(this.f33538.get(str));
            z = false;
        }
        sb.append(StringFog.decrypt("k/Y=\n", "s4upk2UZ8Wk=\n"));
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        for (String str : this.f33538.keySet()) {
            C4574 m20925 = ((AbstractC4631) this.f33538.get(str)).m20925(c4431, c4740);
            try {
                jsonObjectInit.put(str, m20925.f33461);
            } catch (JSONException e) {
                StringBuilder sb = new StringBuilder();
                sb.append(StringFog.decrypt("IUs+R1WJJYMQTSVGQIk8lQtXbF5GxSODRA==\n", "ZDlMKCepVuY=\n"));
                sb.append(m20925.f33461);
                throw new C4833(c4740, c4431, AbstractC4070.m20645("E2YYNjnSYPcT\n", "MwB3RBm5BY4=\n", sb, str), e);
            }
        }
        return new C4574(jsonObjectInit);
    }
}

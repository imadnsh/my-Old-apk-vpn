package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﾍ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4889 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str = AbstractC4875.f34450;
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (intent != null) {
            try {
                jsonObjectInit.put(AbstractC4875.f34426, intent.hasExtra(StringFog.decrypt("3NWHIfjUHg==\n", "rLnyRp+xesA=\n")) ? intent.getIntExtra(StringFog.decrypt("CHwA9l5l4g==\n", "eBB1kTkAhuM=\n"), -1) : -1);
                jsonObjectInit.put(AbstractC4875.f34425, Math.round(((intent.hasExtra(StringFog.decrypt("1PHj1Gk=\n", "uJSVsQUzDa8=\n")) ? intent.getIntExtra(StringFog.decrypt("oQPh6Hk=\n", "zWaXjRUmOfk=\n"), -1) : -1) * 100.0f) / (intent.hasExtra(StringFog.decrypt("QWBX9wY=\n", "MgM2m2P90bs=\n")) ? intent.getIntExtra(StringFog.decrypt("vo+IT+M=\n", "zezpI4bSUDE=\n"), -1) : -1)));
            } catch (Throwable th) {
                AbstractC4050.m20618(AbstractC4875.f34450, StringFog.decrypt("fodhnARcZCpfnH2UVh5kOk+QYYpWEGA4Xplg0wITJSRImn3JVg==\n", "O/UT83Z8BU4=\n") + th.getLocalizedMessage());
            }
        }
        synchronized (AbstractC4875.class) {
            AbstractC4875.f34423 = jsonObjectInit;
        }
    }
}

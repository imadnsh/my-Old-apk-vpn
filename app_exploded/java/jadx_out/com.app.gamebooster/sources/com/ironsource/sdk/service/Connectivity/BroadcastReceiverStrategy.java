package com.ironsource.sdk.service.Connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ironsource.C3327C4;
import com.ironsource.C5066j4;
import com.ironsource.InterfaceC3420H7;
import com.ironsource.InterfaceC3438I7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class BroadcastReceiverStrategy implements InterfaceC3420H7 {

    /* renamed from: a */
    private final InterfaceC3438I7 f37773a;

    /* renamed from: b */
    private BroadcastReceiver f37774b = new BroadcastReceiver() { // from class: com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String m22084b = C5066j4.m22084b(context);
            if (m22084b.equals("none")) {
                BroadcastReceiverStrategy.this.f37773a.mo18593a();
            } else {
                BroadcastReceiverStrategy.this.f37773a.mo18594a(m22084b, IronSourceNetworkBridge.jsonObjectInit());
            }
        }
    };

    public BroadcastReceiverStrategy(InterfaceC3438I7 interfaceC3438I7) {
        this.f37773a = interfaceC3438I7;
    }

    @Override // com.ironsource.InterfaceC3420H7
    /* renamed from: b */
    public void mo18138b(Context context) {
        try {
            context.registerReceiver(this.f37774b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3420H7
    /* renamed from: c */
    public JSONObject mo18139c(Context context) {
        return IronSourceNetworkBridge.jsonObjectInit();
    }

    @Override // com.ironsource.InterfaceC3420H7
    /* renamed from: a */
    public void mo18137a(Context context) {
        try {
            context.unregisterReceiver(this.f37774b);
        } catch (IllegalArgumentException e) {
            C3327C4.m17884d().m17887a(e);
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            Log.e("ContentValues", "unregisterConnectionReceiver - " + e2);
        }
    }

    @Override // com.ironsource.InterfaceC3420H7
    /* renamed from: a */
    public void mo18136a() {
        this.f37774b = null;
    }
}

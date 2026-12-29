package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000.C13996y80;
import p000.RunnableC8478y4;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f21507a = C13996y80.m35990l("ConstrntProxyUpdtRecvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            Zu2.m9092e(context).f19692d.m35079a(new RunnableC8478y4(intent, context, goAsync(), false, 2));
            return;
        }
        C13996y80.m35989h().m35991e(f21507a, "Ignoring unknown action " + action);
    }
}

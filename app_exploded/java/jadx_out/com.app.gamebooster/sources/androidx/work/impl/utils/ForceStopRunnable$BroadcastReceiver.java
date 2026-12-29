package androidx.work.impl.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import p000.C13996y80;
import p000.RunnableC13411uc0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f21523a = C13996y80.m35990l("ForceStopRunnable$Rcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            return;
        }
        if (C13996y80.m35989h().f60941b <= 2) {
            Log.v(f21523a, "Rescheduling alarm that keeps track of force-stops.");
        }
        RunnableC13411uc0.m34927c(context);
    }
}

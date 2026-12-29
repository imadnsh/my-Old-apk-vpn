package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C13996y80;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f21517a = C13996y80.m35990l("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        C13996y80 m35989h = C13996y80.m35989h();
        String str = f21517a;
        m35989h.m35991e(str, "Requesting diagnostics");
        try {
            Zu2.m9092e(context).m10457a((C10810ef1) new C10647df1(DiagnosticsWorker.class).m7862b());
        } catch (IllegalStateException e) {
            C13996y80.m35989h().m35993g(str, "WorkManager is not initialized", e);
        }
    }
}

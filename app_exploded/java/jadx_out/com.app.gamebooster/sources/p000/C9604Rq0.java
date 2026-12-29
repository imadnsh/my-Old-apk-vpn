package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.List;

/* renamed from: Rq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9604Rq0 extends BroadcastReceiver {

    /* renamed from: b */
    public static final List f13383b;

    /* renamed from: c */
    public static final IntentFilter f13384c;

    /* renamed from: a */
    public final C6539f3 f13385a;

    static {
        List m7484S = Uv2.m7484S("android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED", "android.os.action.LOW_POWER_STANDBY_ENABLED_CHANGED");
        f13383b = m7484S;
        IntentFilter intentFilter = new IntentFilter();
        Iterator it = m7484S.iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        f13384c = intentFilter;
    }

    public C9604Rq0(C6539f3 c6539f3) {
        this.f13385a = c6539f3;
    }

    /* renamed from: a */
    public final void m6478a(Context context) {
        int i = Build.VERSION.SDK_INT;
        Object systemService = context.getSystemService("power");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService;
        boolean m33563a = C7971qe.f55696a.m33563a(powerManager);
        if (i >= 33) {
            m33563a = m33563a || C8518ye.f61309a.m36167a(powerManager);
        }
        if (m33563a) {
            this.f13385a.invoke();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (AbstractC8207tz.m34790L0(f13383b, intent.getAction())) {
            m6478a(context);
        }
    }
}

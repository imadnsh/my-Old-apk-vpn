package p000;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Wq2 {

    /* renamed from: a */
    public static final String f17213a;

    static {
        String m35990l = C13996y80.m35990l("WakeLocks");
        AbstractC10379bz0.m10864p(m35990l, "tagWithPrefix(\"WakeLocks\")");
        f17213a = m35990l;
    }

    /* renamed from: a */
    public static final PowerManager.WakeLock m8018a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (Xq2.f18017a) {
        }
        AbstractC10379bz0.m10864p(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}

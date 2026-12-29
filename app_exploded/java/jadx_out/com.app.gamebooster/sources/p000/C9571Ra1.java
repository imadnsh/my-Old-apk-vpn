package p000;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* renamed from: Ra1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9571Ra1 {

    /* renamed from: d */
    public static String f13215d;

    /* renamed from: g */
    public static ServiceConnectionC9517Qa1 f13218g;

    /* renamed from: a */
    public final Context f13219a;

    /* renamed from: b */
    public final NotificationManager f13220b;

    /* renamed from: c */
    public static final Object f13214c = new Object();

    /* renamed from: e */
    public static HashSet f13216e = new HashSet();

    /* renamed from: f */
    public static final Object f13217f = new Object();

    public C9571Ra1(Context context) {
        this.f13219a = context;
        this.f13220b = (NotificationManager) context.getSystemService("notification");
    }

    /* renamed from: a */
    public final void m6437a(int i, Notification notification) {
        NotificationManager notificationManager = this.f13220b;
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(null, i, notification);
            return;
        }
        C9355Na1 c9355Na1 = new C9355Na1(this.f13219a.getPackageName(), i, notification);
        synchronized (f13217f) {
            try {
                if (f13218g == null) {
                    f13218g = new ServiceConnectionC9517Qa1(this.f13219a.getApplicationContext());
                }
                f13218g.f12541b.obtainMessage(0, c9355Na1).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        notificationManager.cancel(null, i);
    }
}

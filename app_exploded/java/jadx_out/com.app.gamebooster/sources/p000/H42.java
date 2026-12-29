package p000;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import androidx.work.impl.foreground.SystemForegroundService;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class H42 {
    /* renamed from: a */
    public static void m2960a(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException e) {
            C13996y80 m35989h = C13996y80.m35989h();
            String str = SystemForegroundService.f21518f;
            if (m35989h.f60941b <= 5) {
                AbstractC6925S.m30742A(str, "Unable to start foreground service", e);
            }
        }
    }
}

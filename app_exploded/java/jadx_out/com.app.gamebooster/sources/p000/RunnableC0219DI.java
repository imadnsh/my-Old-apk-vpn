package p000;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.work.impl.foreground.SystemForegroundService;

/* renamed from: DI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0219DI implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f2560a = 0;

    /* renamed from: b */
    public final /* synthetic */ int f2561b;

    /* renamed from: c */
    public final /* synthetic */ int f2562c;

    /* renamed from: d */
    public final /* synthetic */ Parcelable f2563d;

    /* renamed from: e */
    public final /* synthetic */ Object f2564e;

    public RunnableC0219DI(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.f2564e = systemForegroundService;
        this.f2561b = i;
        this.f2563d = notification;
        this.f2562c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2560a) {
            case 0:
                ((BinderC0347FI) this.f2564e).f4134b.onActivityResized(this.f2561b, this.f2562c, (Bundle) this.f2563d);
                break;
            default:
                Notification notification = (Notification) this.f2563d;
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.f2564e;
                int i = Build.VERSION.SDK_INT;
                int i2 = this.f2562c;
                int i3 = this.f2561b;
                if (i < 31) {
                    if (i < 29) {
                        systemForegroundService.startForeground(i3, notification);
                        break;
                    } else {
                        G42.m2486a(systemForegroundService, i3, notification, i2);
                        break;
                    }
                } else {
                    H42.m2960a(systemForegroundService, i3, notification, i2);
                    break;
                }
        }
    }

    public RunnableC0219DI(BinderC0347FI binderC0347FI, int i, int i2, Bundle bundle) {
        this.f2564e = binderC0347FI;
        this.f2561b = i;
        this.f2562c = i2;
        this.f2563d = bundle;
    }
}

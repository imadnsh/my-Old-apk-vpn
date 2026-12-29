package p000;

import android.app.ActivityManager;
import android.app.Application;
import androidx.media3.common.util.Util;
import com.adapty.internal.utils.LifecycleAwareRequestRunner;
import com.ironsource.C5218ob;
import com.unity3d.coherence.C5803f;

/* renamed from: Tj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1311Tj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f14965a;

    /* renamed from: b */
    public final /* synthetic */ long f14966b;

    /* renamed from: c */
    public final /* synthetic */ Object f14967c;

    public /* synthetic */ RunnableC1311Tj(long j, Application application) {
        this.f14965a = 2;
        this.f14966b = j;
        this.f14967c = application;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14965a) {
            case 0:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) ((C10251bA2) this.f14967c).f21692b)).onAudioPositionAdvancing(this.f14966b);
                break;
            case 1:
                LifecycleAwareRequestRunner.handleAppOpenedEvent$lambda$1$lambda$0((LifecycleAwareRequestRunner) this.f14967c, this.f14966b);
                break;
            case 2:
                long j = this.f14966b;
                Application application = (Application) this.f14967c;
                try {
                    ComponentCallbacks2C12959ro1 componentCallbacks2C12959ro1 = new ComponentCallbacks2C12959ro1(new C5803f(j));
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C12959ro1);
                    application.registerComponentCallbacks(componentCallbacks2C12959ro1);
                    ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                    boolean z = false;
                    if (activityManager != null) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (runningAppProcessInfo.importance == 100) {
                            z = true;
                        }
                    }
                    C5803f c5803f = componentCallbacks2C12959ro1.f56472a;
                    c5803f.m27285a(1, 1, null);
                    if (z) {
                        componentCallbacks2C12959ro1.f56474c = true;
                        c5803f.m27285a(2, 1, null);
                        break;
                    }
                } catch (RuntimeException unused) {
                    return;
                }
                break;
            default:
                C5218ob.m23248a((C5218ob) this.f14967c, this.f14966b);
                break;
        }
    }

    public /* synthetic */ RunnableC1311Tj(Object obj, long j, int i) {
        this.f14965a = i;
        this.f14967c = obj;
        this.f14966b = j;
    }
}

package p000;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;

/* renamed from: yy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C14130yy2 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final /* synthetic */ int f61528a;

    /* renamed from: b */
    public boolean f61529b;

    /* renamed from: c */
    public boolean f61530c;

    /* renamed from: d */
    public Object f61531d;

    /* renamed from: b */
    private void m36236b(boolean z) {
    }

    /* renamed from: c */
    private void m36237c(boolean z) {
    }

    /* renamed from: e */
    private final void m36238e(Activity activity, Bundle bundle) {
    }

    /* renamed from: f */
    private final void m36239f(Activity activity, Bundle bundle) {
    }

    /* renamed from: g */
    private final void m36240g(Activity activity) {
    }

    /* renamed from: h */
    private final void m36241h(Activity activity) {
    }

    /* renamed from: i */
    private final void m36242i(Activity activity) {
    }

    /* renamed from: j */
    private final void m36243j(Activity activity) {
    }

    /* renamed from: k */
    private final void m36244k(Activity activity) {
    }

    /* renamed from: l */
    private final void m36245l(Activity activity) {
    }

    /* renamed from: m */
    private final void m36246m(Activity activity, Bundle bundle) {
    }

    /* renamed from: n */
    private final void m36247n(Activity activity, Bundle bundle) {
    }

    /* renamed from: a */
    public void mo31820a(boolean z) {
        int i = this.f61528a;
    }

    /* renamed from: d */
    public boolean mo31821d() {
        switch (this.f61528a) {
        }
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i = this.f61528a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i = this.f61528a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i = this.f61528a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i = this.f61528a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i = this.f61528a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f61528a) {
            case 0:
                if (!this.f61530c) {
                    this.f61530c = true;
                    if (this.f61529b) {
                        mo31820a(true);
                        InterfaceC12172my2 interfaceC12172my2 = (InterfaceC12172my2) this.f61531d;
                        if (interfaceC12172my2 != null) {
                            interfaceC12172my2.mo6120a(true);
                            break;
                        }
                    }
                }
                break;
            default:
                if (!this.f61530c) {
                    this.f61530c = true;
                    if (this.f61529b) {
                        mo31820a(true);
                        InterfaceC12335ny2 interfaceC12335ny2 = (InterfaceC12335ny2) this.f61531d;
                        if (interfaceC12335ny2 != null) {
                            interfaceC12335ny2.mo1424a(true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f61528a) {
            case 0:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                boolean z = runningAppProcessInfo.importance == 100 || mo31821d();
                if (this.f61530c != z) {
                    this.f61530c = z;
                    if (this.f61529b) {
                        mo31820a(z);
                        InterfaceC12172my2 interfaceC12172my2 = (InterfaceC12172my2) this.f61531d;
                        if (interfaceC12172my2 != null) {
                            interfaceC12172my2.mo6120a(z);
                            break;
                        }
                    }
                }
                break;
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo2);
                boolean z2 = runningAppProcessInfo2.importance == 100 || mo31821d();
                if (this.f61530c != z2) {
                    this.f61530c = z2;
                    if (this.f61529b) {
                        mo31820a(z2);
                        InterfaceC12335ny2 interfaceC12335ny2 = (InterfaceC12335ny2) this.f61531d;
                        if (interfaceC12335ny2 != null) {
                            interfaceC12335ny2.mo1424a(z2);
                            break;
                        }
                    }
                }
                break;
        }
    }
}

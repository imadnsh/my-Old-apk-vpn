package com.ironsource;

import android.app.Activity;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.lang.ref.WeakReference;

/* renamed from: com.ironsource.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5080k implements InterfaceC3680Vg {

    /* renamed from: a */
    private WeakReference<Activity> f35348a;

    /* renamed from: b */
    private final boolean f35349b;

    public C5080k(Activity activity, boolean z) {
        this.f35348a = new WeakReference<>(activity);
        this.f35349b = z;
    }

    @Override // com.ironsource.InterfaceC3680Vg
    /* renamed from: a */
    public void mo19997a() {
        WindowInsetsController windowInsetsController;
        int statusBars;
        Activity activity = this.f35348a.get();
        if (activity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            activity.getWindow().setFlags(1024, 1024);
            return;
        }
        windowInsetsController = activity.getWindow().getDecorView().getWindowInsetsController();
        if (windowInsetsController != null) {
            if (this.f35349b) {
                windowInsetsController.setSystemBarsBehavior(2);
            }
            statusBars = WindowInsets.Type.statusBars();
            windowInsetsController.hide(statusBars);
        }
    }
}

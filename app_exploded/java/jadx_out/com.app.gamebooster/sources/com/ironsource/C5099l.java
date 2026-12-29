package com.ironsource;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* renamed from: com.ironsource.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5099l implements InterfaceC3680Vg {

    /* renamed from: a */
    private WeakReference<Activity> f35421a;

    public C5099l(Activity activity) {
        this.f35421a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.InterfaceC3680Vg
    /* renamed from: a */
    public void mo19997a() {
        Activity activity = this.f35421a.get();
        if (activity != null) {
            activity.requestWindowFeature(1);
        }
    }
}

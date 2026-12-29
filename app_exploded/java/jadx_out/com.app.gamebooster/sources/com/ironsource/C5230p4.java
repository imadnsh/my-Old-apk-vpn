package com.ironsource;

import android.app.Activity;
import android.content.MutableContextWrapper;

/* renamed from: com.ironsource.p4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5230p4 {

    /* renamed from: a */
    MutableContextWrapper f36988a;

    /* renamed from: a */
    public synchronized void m23392a(Activity activity) {
        try {
            if (this.f36988a == null) {
                this.f36988a = new MutableContextWrapper(activity);
            }
            this.f36988a.setBaseContext(activity);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public synchronized void m23393b() {
        this.f36988a = null;
    }

    /* renamed from: a */
    public Activity m23391a() {
        return (Activity) this.f36988a.getBaseContext();
    }
}

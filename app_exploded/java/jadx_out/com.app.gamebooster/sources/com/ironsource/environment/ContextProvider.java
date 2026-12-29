package com.ironsource.environment;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C3643Tf;
import com.ironsource.C4957dc;
import com.ironsource.C5281rh;
import com.ironsource.InterfaceC5249q4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ContextProvider {

    /* renamed from: b */
    private static volatile ContextProvider f34998b;

    /* renamed from: a */
    private InterfaceC5249q4 f34999a = new C3643Tf();

    private ContextProvider() {
    }

    public static ContextProvider getInstance() {
        if (f34998b == null) {
            synchronized (ContextProvider.class) {
                try {
                    if (f34998b == null) {
                        f34998b = new ContextProvider();
                    }
                } finally {
                }
            }
        }
        return f34998b;
    }

    public Context getActiveContext() {
        Activity mo19811a = this.f34999a.mo19811a();
        return mo19811a != null ? mo19811a : this.f34999a.mo19814b();
    }

    public Context getApplicationContext() {
        Context mo19814b = this.f34999a.mo19814b();
        Activity mo19811a = this.f34999a.mo19811a();
        return (mo19814b != null || mo19811a == null) ? mo19814b : mo19811a.getApplicationContext();
    }

    public Activity getCurrentActiveActivity() {
        return this.f34999a.mo19811a();
    }

    public void updateActivity(Activity activity) {
        if (activity != null) {
            this.f34999a.mo19812a(activity);
        }
    }

    public void updateAppContext(Context context) {
        if (context != null) {
            this.f34999a.mo19813a(context);
        }
    }

    public void updateStrategyIfNeeded() {
        if (C4957dc.m21521o0().mo20259h().mo18102x()) {
            this.f34999a = new C5281rh(this.f34999a.mo19811a(), this.f34999a.mo19814b());
        }
    }
}

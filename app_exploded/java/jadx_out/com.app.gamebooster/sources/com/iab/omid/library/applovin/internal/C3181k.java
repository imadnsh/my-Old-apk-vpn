package com.iab.omid.library.applovin.internal;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.iab.omid.library.applovin.adsession.C3152a;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.applovin.internal.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3181k {

    /* renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C3181k f27684d = new C3181k();

    /* renamed from: a */
    private WeakReference<Context> f27685a;

    /* renamed from: b */
    private boolean f27686b = false;

    /* renamed from: c */
    private boolean f27687c = false;

    /* renamed from: com.iab.omid.library.applovin.internal.k$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C3181k c3181k;
            boolean z;
            boolean z2;
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                c3181k = C3181k.this;
                z = c3181k.f27687c;
                z2 = true;
            } else {
                if (!intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    return;
                }
                c3181k = C3181k.this;
                z = c3181k.f27687c;
                z2 = false;
            }
            c3181k.m16982a(z2, z);
            C3181k.this.f27686b = z2;
        }
    }

    /* renamed from: b */
    public static C3181k m16979b() {
        return f27684d;
    }

    /* renamed from: a */
    public void m16980a() {
        KeyguardManager keyguardManager;
        Context context = this.f27685a.get();
        if (context == null || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null) {
            return;
        }
        boolean isDeviceLocked = keyguardManager.isDeviceLocked();
        m16982a(this.f27686b, isDeviceLocked);
        this.f27687c = isDeviceLocked;
    }

    /* renamed from: a */
    public void m16981a(Context context) {
        if (context == null) {
            return;
        }
        this.f27685a = new WeakReference<>(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new a(), intentFilter);
    }

    /* renamed from: a */
    public void m16982a(boolean z, boolean z2) {
        if ((z2 || z) == (this.f27687c || this.f27686b)) {
            return;
        }
        Iterator<C3152a> it = C3173c.m16920c().m16923b().iterator();
        while (it.hasNext()) {
            it.next().m16851d().m17017b(z2 || z);
        }
    }
}

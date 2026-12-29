package com.iab.omid.library.vungle.internal;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.iab.omid.library.vungle.adsession.C3220a;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.vungle.internal.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3250k {

    /* renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static C3250k f27852d = new C3250k();

    /* renamed from: a */
    private WeakReference<Context> f27853a;

    /* renamed from: b */
    private boolean f27854b = false;

    /* renamed from: c */
    private boolean f27855c = false;

    /* renamed from: com.iab.omid.library.vungle.internal.k$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C3250k c3250k;
            boolean z;
            boolean z2;
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                c3250k = C3250k.this;
                z = c3250k.f27855c;
                z2 = true;
            } else {
                if (!intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    return;
                }
                c3250k = C3250k.this;
                z = c3250k.f27855c;
                z2 = false;
            }
            c3250k.m17297a(z2, z);
            C3250k.this.f27854b = z2;
        }
    }

    /* renamed from: b */
    public static C3250k m17294b() {
        return f27852d;
    }

    /* renamed from: a */
    public void m17295a() {
        KeyguardManager keyguardManager;
        Context context = this.f27853a.get();
        if (context == null || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null) {
            return;
        }
        boolean isDeviceLocked = keyguardManager.isDeviceLocked();
        m17297a(this.f27854b, isDeviceLocked);
        this.f27855c = isDeviceLocked;
    }

    /* renamed from: a */
    public void m17296a(Context context) {
        if (context == null) {
            return;
        }
        this.f27853a = new WeakReference<>(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new a(), intentFilter);
    }

    /* renamed from: a */
    public void m17297a(boolean z, boolean z2) {
        if ((z2 || z) == (this.f27855c || this.f27854b)) {
            return;
        }
        Iterator<C3220a> it = C3242c.m17233c().m17236b().iterator();
        while (it.hasNext()) {
            it.next().m17163d().m17333b(z2 || z);
        }
    }
}

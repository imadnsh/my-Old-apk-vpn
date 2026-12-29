package com.iab.omid.library.vungle;

import android.content.Context;
import android.webkit.WebSettings;
import com.iab.omid.library.vungle.internal.C3240a;
import com.iab.omid.library.vungle.internal.C3241b;
import com.iab.omid.library.vungle.internal.C3246g;
import com.iab.omid.library.vungle.internal.C3248i;
import com.iab.omid.library.vungle.internal.C3250k;
import com.iab.omid.library.vungle.utils.C3261a;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3264d;
import com.iab.omid.library.vungle.utils.C3265e;
import com.iab.omid.library.vungle.utils.C3267g;
import java.util.concurrent.Executors;

/* renamed from: com.iab.omid.library.vungle.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3232b {

    /* renamed from: a */
    private boolean f27801a;

    /* renamed from: com.iab.omid.library.vungle.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f27802a;

        public a(C3232b c3232b, Context context) {
            this.f27802a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebSettings.getDefaultUserAgent(this.f27802a);
            } catch (Throwable unused) {
                C3264d.m17390a("Ignoring failure while retrieving default WebView user agent");
            }
        }
    }

    /* renamed from: b */
    private void m17197b(Context context) {
        C3267g.m17403a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    public String m17199a() {
        return "1.6.9-Vungle";
    }

    /* renamed from: c */
    public void m17203c() {
        C3267g.m17400a();
        C3240a.m17224a().m17229d();
    }

    /* renamed from: c */
    private void m17198c(Context context) {
        Executors.newSingleThreadExecutor().execute(new a(this, context));
    }

    /* renamed from: a */
    public void m17200a(Context context) {
        m17197b(context);
        if (m17202b()) {
            return;
        }
        m17201a(true);
        C3248i.m17283c().m17284a(context);
        C3241b.m17230h().m17242a(context);
        C3261a.m17354a(context);
        C3263c.m17365a(context);
        C3265e.m17397a(context);
        C3246g.m17260b().m17262a(context);
        C3240a.m17224a().m17226a(context);
        C3250k.m17294b().m17296a(context);
        m17198c(context);
    }

    /* renamed from: b */
    public boolean m17202b() {
        return this.f27801a;
    }

    /* renamed from: a */
    public void m17201a(boolean z) {
        this.f27801a = z;
    }
}

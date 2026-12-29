package com.iab.omid.library.applovin;

import android.content.Context;
import android.webkit.WebSettings;
import com.iab.omid.library.applovin.internal.C3171a;
import com.iab.omid.library.applovin.internal.C3172b;
import com.iab.omid.library.applovin.internal.C3177g;
import com.iab.omid.library.applovin.internal.C3179i;
import com.iab.omid.library.applovin.internal.C3181k;
import com.iab.omid.library.applovin.utils.C3191a;
import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3194d;
import com.iab.omid.library.applovin.utils.C3195e;
import com.iab.omid.library.applovin.utils.C3197g;
import java.util.concurrent.Executors;

/* renamed from: com.iab.omid.library.applovin.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3164b {

    /* renamed from: a */
    private boolean f27633a;

    /* renamed from: com.iab.omid.library.applovin.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f27634a;

        public a(C3164b c3164b, Context context) {
            this.f27634a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebSettings.getDefaultUserAgent(this.f27634a);
            } catch (Throwable unused) {
                C3194d.m17065a("Ignoring failure while retrieving default WebView user agent");
            }
        }
    }

    /* renamed from: b */
    private void m16885b(Context context) {
        C3197g.m17078a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    public String m16887a() {
        return "1.6.2-Applovin";
    }

    /* renamed from: c */
    public void m16891c() {
        C3197g.m17075a();
        C3171a.m16911a().m16916d();
    }

    /* renamed from: c */
    private void m16886c(Context context) {
        Executors.newSingleThreadExecutor().execute(new a(this, context));
    }

    /* renamed from: a */
    public void m16888a(Context context) {
        m16885b(context);
        if (m16890b()) {
            return;
        }
        m16889a(true);
        C3179i.m16969c().m16970a(context);
        C3172b.m16917g().m16929a(context);
        C3191a.m17037a(context);
        C3193c.m17045a(context);
        C3195e.m17072a(context);
        C3177g.m16946b().m16948a(context);
        C3171a.m16911a().m16913a(context);
        C3181k.m16979b().m16981a(context);
        m16886c(context);
    }

    /* renamed from: b */
    public boolean m16890b() {
        return this.f27633a;
    }

    /* renamed from: a */
    public void m16889a(boolean z) {
        this.f27633a = z;
    }
}

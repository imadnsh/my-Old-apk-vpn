package com.ironsource;

import android.util.Log;
import android.util.Pair;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.Z5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3741Z5 {

    /* renamed from: e */
    private static final String f30324e = "EventsTracker";

    /* renamed from: a */
    private InterfaceC3330C7 f30325a;

    /* renamed from: b */
    private C3633T5 f30326b;

    /* renamed from: c */
    private InterfaceC3671V7 f30327c;

    /* renamed from: d */
    private ExecutorService f30328d;

    /* renamed from: com.ironsource.Z5$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f30329a;

        public a(String str) {
            this.f30329a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C5038he c5038he = new C5038he();
                ArrayList<Pair<String, String>> m19664d = C3741Z5.this.f30326b.m19664d();
                if ("POST".equals(C3741Z5.this.f30326b.m19665e())) {
                    c5038he = C5291s8.m23691b(C3741Z5.this.f30326b.m19662b(), this.f30329a, m19664d);
                } else if (C3335Cc.f28222a.equals(C3741Z5.this.f30326b.m19665e())) {
                    c5038he = C5291s8.m23684a(C3741Z5.this.f30326b.m19662b(), this.f30329a, m19664d);
                }
                C3741Z5.this.m20337a("response status code: " + c5038he.f35188a);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
            }
        }
    }

    public C3741Z5(C3633T5 c3633t5, InterfaceC3330C7 interfaceC3330C7) {
        if (c3633t5 == null) {
            throw new InvalidParameterException("Null configuration not supported ");
        }
        if (c3633t5.m19663c() == null) {
            throw new InvalidParameterException("Null formatter not supported ");
        }
        this.f30326b = c3633t5;
        this.f30325a = interfaceC3330C7;
        this.f30327c = c3633t5.m19663c();
        this.f30328d = Executors.newSingleThreadExecutor();
    }

    /* renamed from: b */
    private void m20340b(String str) {
        this.f30328d.submit(new a(str));
    }

    /* renamed from: a */
    public void m20341a(String str, Map<String, Object> map) {
        Locale locale = Locale.ENGLISH;
        m20337a(AbstractC8323vk.m35212w(str, " ", map.toString()));
        if (this.f30326b.m19661a() && !str.isEmpty()) {
            HashMap m34594l = AbstractC13186t92.m34594l(C5607h.f39709W, str);
            m20338a(m34594l, this.f30325a.mo17897a());
            m20338a(m34594l, map);
            m20340b(this.f30327c.mo18946a(m34594l));
        }
    }

    /* renamed from: a */
    private void m20338a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20337a(String str) {
        if (this.f30326b.m19666f()) {
            Log.d(f30324e, str);
        }
    }
}

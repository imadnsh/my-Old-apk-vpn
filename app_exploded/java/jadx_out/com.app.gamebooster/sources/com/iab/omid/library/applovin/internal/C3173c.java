package com.iab.omid.library.applovin.internal;

import com.iab.omid.library.applovin.adsession.C3152a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.applovin.internal.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3173c {

    /* renamed from: c */
    private static C3173c f27660c = new C3173c();

    /* renamed from: a */
    private final ArrayList<C3152a> f27661a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C3152a> f27662b = new ArrayList<>();

    private C3173c() {
    }

    /* renamed from: c */
    public static C3173c m16920c() {
        return f27660c;
    }

    /* renamed from: a */
    public Collection<C3152a> m16921a() {
        return Collections.unmodifiableCollection(this.f27662b);
    }

    /* renamed from: b */
    public Collection<C3152a> m16923b() {
        return Collections.unmodifiableCollection(this.f27661a);
    }

    /* renamed from: d */
    public boolean m16926d() {
        return this.f27662b.size() > 0;
    }

    /* renamed from: a */
    public void m16922a(C3152a c3152a) {
        this.f27661a.add(c3152a);
    }

    /* renamed from: b */
    public void m16924b(C3152a c3152a) {
        boolean m16926d = m16926d();
        this.f27661a.remove(c3152a);
        this.f27662b.remove(c3152a);
        if (!m16926d || m16926d()) {
            return;
        }
        C3179i.m16969c().m16973e();
    }

    /* renamed from: c */
    public void m16925c(C3152a c3152a) {
        boolean m16926d = m16926d();
        this.f27662b.add(c3152a);
        if (m16926d) {
            return;
        }
        C3179i.m16969c().m16972d();
    }
}

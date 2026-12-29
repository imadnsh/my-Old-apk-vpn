package com.iab.omid.library.vungle.internal;

import com.iab.omid.library.vungle.adsession.C3220a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.iab.omid.library.vungle.internal.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3242c {

    /* renamed from: c */
    private static C3242c f27828c = new C3242c();

    /* renamed from: a */
    private final ArrayList<C3220a> f27829a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C3220a> f27830b = new ArrayList<>();

    private C3242c() {
    }

    /* renamed from: c */
    public static C3242c m17233c() {
        return f27828c;
    }

    /* renamed from: a */
    public Collection<C3220a> m17234a() {
        return Collections.unmodifiableCollection(this.f27830b);
    }

    /* renamed from: b */
    public Collection<C3220a> m17236b() {
        return Collections.unmodifiableCollection(this.f27829a);
    }

    /* renamed from: d */
    public boolean m17239d() {
        return this.f27830b.size() > 0;
    }

    /* renamed from: a */
    public void m17235a(C3220a c3220a) {
        this.f27829a.add(c3220a);
    }

    /* renamed from: b */
    public void m17237b(C3220a c3220a) {
        boolean m17239d = m17239d();
        this.f27829a.remove(c3220a);
        this.f27830b.remove(c3220a);
        if (!m17239d || m17239d()) {
            return;
        }
        C3248i.m17283c().m17288f();
    }

    /* renamed from: c */
    public void m17238c(C3220a c3220a) {
        boolean m17239d = m17239d();
        this.f27830b.add(c3220a);
        if (m17239d) {
            return;
        }
        C3248i.m17283c().m17287e();
    }
}

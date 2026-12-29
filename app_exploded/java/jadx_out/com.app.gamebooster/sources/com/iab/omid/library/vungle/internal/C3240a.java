package com.iab.omid.library.vungle.internal;

import android.content.Context;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.internal.C3243d;
import com.iab.omid.library.vungle.utils.C3266f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.vungle.internal.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3240a implements C3243d.a {

    /* renamed from: f */
    private static C3240a f27821f = new C3240a(new C3243d());

    /* renamed from: a */
    public C3266f f27822a = new C3266f();

    /* renamed from: b */
    private Date f27823b;

    /* renamed from: c */
    private boolean f27824c;

    /* renamed from: d */
    private C3243d f27825d;

    /* renamed from: e */
    private boolean f27826e;

    private C3240a(C3243d c3243d) {
        this.f27825d = c3243d;
    }

    /* renamed from: a */
    public static C3240a m17224a() {
        return f27821f;
    }

    /* renamed from: c */
    private void m17225c() {
        if (!this.f27824c || this.f27823b == null) {
            return;
        }
        Iterator<C3220a> it = C3242c.m17233c().m17234a().iterator();
        while (it.hasNext()) {
            it.next().m17163d().m17327a(m17228b());
        }
    }

    /* renamed from: b */
    public Date m17228b() {
        Date date = this.f27823b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m17229d() {
        Date m17399a = this.f27822a.m17399a();
        Date date = this.f27823b;
        if (date == null || m17399a.after(date)) {
            this.f27823b = m17399a;
            m17225c();
        }
    }

    /* renamed from: a */
    public void m17226a(Context context) {
        if (this.f27824c) {
            return;
        }
        this.f27825d.m17242a(context);
        this.f27825d.m17243a(this);
        this.f27825d.m17247f();
        this.f27826e = this.f27825d.m17245c();
        this.f27824c = true;
    }

    @Override // com.iab.omid.library.vungle.internal.C3243d.a
    /* renamed from: a */
    public void mo17227a(boolean z) {
        if (!this.f27826e && z) {
            m17229d();
        }
        this.f27826e = z;
    }
}

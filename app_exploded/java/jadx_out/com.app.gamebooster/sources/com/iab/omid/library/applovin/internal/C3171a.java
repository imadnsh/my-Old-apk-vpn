package com.iab.omid.library.applovin.internal;

import android.content.Context;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.internal.C3174d;
import com.iab.omid.library.applovin.utils.C3196f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.applovin.internal.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3171a implements C3174d.a {

    /* renamed from: f */
    private static C3171a f27653f = new C3171a(new C3174d());

    /* renamed from: a */
    protected C3196f f27654a = new C3196f();

    /* renamed from: b */
    private Date f27655b;

    /* renamed from: c */
    private boolean f27656c;

    /* renamed from: d */
    private C3174d f27657d;

    /* renamed from: e */
    private boolean f27658e;

    private C3171a(C3174d c3174d) {
        this.f27657d = c3174d;
    }

    /* renamed from: a */
    public static C3171a m16911a() {
        return f27653f;
    }

    /* renamed from: c */
    private void m16912c() {
        if (!this.f27656c || this.f27655b == null) {
            return;
        }
        Iterator<C3152a> it = C3173c.m16920c().m16921a().iterator();
        while (it.hasNext()) {
            it.next().m16851d().m17011a(m16915b());
        }
    }

    /* renamed from: b */
    public Date m16915b() {
        Date date = this.f27655b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m16916d() {
        Date m17074a = this.f27654a.m17074a();
        Date date = this.f27655b;
        if (date == null || m17074a.after(date)) {
            this.f27655b = m17074a;
            m16912c();
        }
    }

    /* renamed from: a */
    public void m16913a(Context context) {
        if (this.f27656c) {
            return;
        }
        this.f27657d.m16929a(context);
        this.f27657d.m16930a(this);
        this.f27657d.m16933e();
        this.f27658e = this.f27657d.m16932c();
        this.f27656c = true;
    }

    @Override // com.iab.omid.library.applovin.internal.C3174d.a
    /* renamed from: a */
    public void mo16914a(boolean z) {
        if (!this.f27658e && z) {
            m16916d();
        }
        this.f27658e = z;
    }
}

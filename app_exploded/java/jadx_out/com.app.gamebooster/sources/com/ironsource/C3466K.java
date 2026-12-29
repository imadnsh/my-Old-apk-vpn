package com.ironsource;

import com.ironsource.C5449z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8539yz;

/* renamed from: com.ironsource.K */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3466K {

    /* renamed from: a */
    private final int f28787a;

    /* renamed from: b */
    private final List<C3430I> f28788b = new CopyOnWriteArrayList();

    public C3466K(int i) {
        this.f28787a = i;
    }

    /* renamed from: b */
    private final boolean m18732b() {
        return this.f28787a == 0;
    }

    /* renamed from: c */
    private final boolean m18733c() {
        return this.f28787a != -1;
    }

    /* renamed from: a */
    public final void m18734a(C3430I c3430i) {
        if (m18732b()) {
            return;
        }
        if (m18731a()) {
            AbstractC8539yz.m36249B0(this.f28788b);
        }
        if (c3430i == null) {
            c3430i = new C3430I(C5449z0.a.f38321f);
        }
        this.f28788b.add(c3430i);
    }

    /* renamed from: d */
    public final String m18735d() {
        List<C3430I> list = this.f28788b;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C3430I) it.next()).m18555b().ordinal()));
        }
        return AbstractC8207tz.m34802X0(arrayList, ",", null, null, null, 62);
    }

    /* renamed from: a */
    private final boolean m18731a() {
        return m18733c() && this.f28788b.size() >= this.f28787a;
    }
}

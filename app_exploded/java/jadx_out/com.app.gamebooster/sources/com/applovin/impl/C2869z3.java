package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.z3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C2869z3 {

    /* renamed from: a */
    private final List f26410a = Collections.synchronizedList(new ArrayList());

    /* renamed from: com.applovin.impl.z3$a */
    public interface a {
        /* renamed from: a */
        void mo13847a(AbstractC2546c3 abstractC2546c3);
    }

    /* renamed from: a */
    public void m15850a(a aVar) {
        this.f26410a.add(aVar);
    }

    /* renamed from: b */
    public void m15851b(a aVar) {
        this.f26410a.remove(aVar);
    }

    /* renamed from: a */
    public void m15849a(AbstractC2546c3 abstractC2546c3) {
        Iterator it = new ArrayList(this.f26410a).iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo13847a(abstractC2546c3);
        }
    }
}

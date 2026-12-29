package com.applovin.impl;

import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import java.lang.ref.WeakReference;

/* renamed from: com.applovin.impl.o6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2706o6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final WeakReference f25177g;

    /* renamed from: h */
    private final Object f25178h;

    public C2706o6(C2852x4 c2852x4, Object obj, String str, C2782l c2782l) {
        super(str, c2782l);
        this.f25177g = new WeakReference(c2852x4);
        this.f25178h = obj;
    }

    /* renamed from: a */
    public static void m13614a(long j, C2852x4 c2852x4, Object obj, String str, C2782l c2782l) {
        if (j <= 0) {
            return;
        }
        c2782l.m14706s0().m12643a(new C2706o6(c2852x4, obj, str, c2782l), C2609i6.b.TIMEOUT, j);
    }

    @Override // java.lang.Runnable
    public void run() {
        C2852x4 c2852x4 = (C2852x4) this.f25177g.get();
        if (c2852x4 == null || c2852x4.m15680d()) {
            return;
        }
        this.f25138a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25138a.m14635Q().m15054d(this.f25139b, "Attempting to timeout pending task " + c2852x4.m15679c() + " with " + this.f25178h);
        }
        c2852x4.m15678c(this.f25178h);
    }
}

package p000;

import androidx.core.util.Pools$SimplePool;
import com.ironsource.C3415H2;

/* renamed from: uq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13454uq1 extends Pools$SimplePool {

    /* renamed from: c */
    public final Object f58676c;

    public C13454uq1(int i) {
        super(i);
        this.f58676c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, p000.InterfaceC13291tq1
    /* renamed from: a */
    public final boolean mo3939a(Object obj) {
        boolean mo3939a;
        AbstractC10379bz0.m10865q(obj, C3415H2.f28555p);
        synchronized (this.f58676c) {
            mo3939a = super.mo3939a(obj);
        }
        return mo3939a;
    }

    @Override // androidx.core.util.Pools$SimplePool, p000.InterfaceC13291tq1
    /* renamed from: b */
    public final Object mo3940b() {
        Object mo3940b;
        synchronized (this.f58676c) {
            mo3940b = super.mo3940b();
        }
        return mo3940b;
    }
}

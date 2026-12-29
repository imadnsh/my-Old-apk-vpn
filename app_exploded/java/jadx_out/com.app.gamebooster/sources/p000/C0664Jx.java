package p000;

import com.ironsource.C3415H2;

/* renamed from: Jx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0664Jx implements InterfaceC13291tq1 {

    /* renamed from: a */
    public final Object[] f7529a = new Object[1024];

    /* renamed from: b */
    public int f7530b;

    @Override // p000.InterfaceC13291tq1
    /* renamed from: a */
    public final synchronized boolean mo3939a(Object obj) {
        AbstractC10379bz0.m10865q(obj, C3415H2.f28555p);
        int i = this.f7530b;
        Object[] objArr = this.f7529a;
        if (i == objArr.length) {
            return false;
        }
        objArr[i] = obj;
        this.f7530b = i + 1;
        return true;
    }

    @Override // p000.InterfaceC13291tq1
    /* renamed from: b */
    public final synchronized Object mo3940b() {
        int i = this.f7530b;
        if (i == 0) {
            return null;
        }
        int i2 = i - 1;
        this.f7530b = i2;
        Object obj = this.f7529a[i2];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type T of com.facebook.react.common.ClearableSynchronizedPool");
        this.f7529a[i2] = null;
        return obj;
    }

    /* renamed from: c */
    public final synchronized void m3941c() {
        try {
            int i = this.f7530b;
            for (int i2 = 0; i2 < i; i2++) {
                this.f7529a[i2] = null;
            }
            this.f7530b = 0;
        } catch (Throwable th) {
            throw th;
        }
    }
}

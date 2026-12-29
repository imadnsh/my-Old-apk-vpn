package p000;

import android.os.Build;
import java.util.ArrayList;

/* renamed from: JZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0629JZ extends AbstractC10369bv2 {

    /* renamed from: k */
    public final /* synthetic */ C0711KZ f7235k;

    public C0629JZ(C0711KZ c0711kz) {
        this.f7235k = c0711kz;
    }

    @Override // p000.AbstractC10369bv2
    /* renamed from: E */
    public final void mo3832E(Throwable th) {
        this.f7235k.f8042a.m5266f(th);
    }

    @Override // p000.AbstractC10369bv2
    /* renamed from: F */
    public final void mo3833F(C1320Ts c1320Ts) {
        C0711KZ c0711kz = this.f7235k;
        c0711kz.f8044c = c1320Ts;
        C1320Ts c1320Ts2 = c0711kz.f8044c;
        C0972OZ c0972oz = c0711kz.f8042a;
        c0711kz.f8043b = new C7473jU(c1320Ts2, c0972oz.f10962g, c0972oz.f10964i, Build.VERSION.SDK_INT >= 34 ? AbstractC1364UZ.m7356a() : Uv2.m7474G());
        C0972OZ c0972oz2 = c0711kz.f8042a;
        c0972oz2.getClass();
        ArrayList arrayList = new ArrayList();
        c0972oz2.f10956a.writeLock().lock();
        try {
            c0972oz2.f10958c = 1;
            arrayList.addAll(c0972oz2.f10957b);
            c0972oz2.f10957b.clear();
            c0972oz2.f10956a.writeLock().unlock();
            c0972oz2.f10959d.post(new RunnableC8598zt(arrayList, c0972oz2.f10958c, (Throwable) null));
        } catch (Throwable th) {
            c0972oz2.f10956a.writeLock().unlock();
            throw th;
        }
    }
}

package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8453xh extends AbstractC0392G {
    @Override // p000.InterfaceC8521yh
    /* renamed from: c */
    public final void mo239c(int i, int i2, int i3) {
        ArrayList m35820p = m35820p();
        int i4 = i > i2 ? i2 : i2 - i3;
        if (i3 != 1) {
            List subList = m35820p.subList(i, i3 + i);
            ArrayList m34826v1 = AbstractC8207tz.m34826v1(subList);
            subList.clear();
            m35820p.addAll(i4, m34826v1);
            return;
        }
        if (i == i2 + 1 || i == i2 - 1) {
            m35820p.set(i, m35820p.set(i2, m35820p.get(i)));
        } else {
            m35820p.add(i4, m35820p.remove(i));
        }
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: d */
    public final void mo240d(int i, int i2) {
        ArrayList m35820p = m35820p();
        if (i2 == 1) {
            m35820p.remove(i);
        } else {
            m35820p.subList(i, i2 + i).clear();
        }
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: f */
    public final void mo242f(int i, Object obj) {
        InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) obj;
        Object obj2 = this.f4719d;
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        int i2 = ((AbstractC0565IZ) obj2).f6463a;
        if (i2 <= 0) {
            StringBuilder sb = new StringBuilder("Too many embedded views for the current surface. The maximum depth is: ");
            Object obj3 = this.f4717b;
            AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
            sb.append(((AbstractC0565IZ) obj3).f6463a);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (interfaceC8578zZ instanceof AbstractC0565IZ) {
            AbstractC0565IZ abstractC0565IZ = (AbstractC0565IZ) interfaceC8578zZ;
            abstractC0565IZ.getClass();
            abstractC0565IZ.f6463a = i2 - 1;
        }
        m35820p().add(i, interfaceC8578zZ);
    }

    @Override // p000.AbstractC0392G
    /* renamed from: k */
    public final void mo2473k() {
        Object obj = this.f4717b;
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        ((AbstractC0565IZ) obj).f6464b.clear();
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: m */
    public final /* bridge */ /* synthetic */ void mo247m(int i, Object obj) {
    }

    /* renamed from: p */
    public final ArrayList m35820p() {
        InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) this.f4719d;
        if (interfaceC8578zZ instanceof AbstractC0565IZ) {
            return ((AbstractC0565IZ) interfaceC8578zZ).f6464b;
        }
        throw new IllegalStateException("Current node cannot accept children");
    }
}

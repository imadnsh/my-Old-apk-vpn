package p000;

import java.util.List;

/* renamed from: dP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10609dP0 extends AbstractC10935fP0 {
    @Override // p000.AbstractC10935fP0
    /* renamed from: a */
    public final void mo10646a(long j, Object obj) {
        ((AbstractC0871N1) ((InterfaceC11681jy0) AbstractC10663dk2.f43578c.m9360i(j, obj))).f9832a = false;
    }

    @Override // p000.AbstractC10935fP0
    /* renamed from: b */
    public final void mo10647b(Object obj, long j, Object obj2) {
        AbstractC10173ak2 abstractC10173ak2 = AbstractC10663dk2.f43578c;
        InterfaceC11681jy0 interfaceC11681jy0 = (InterfaceC11681jy0) abstractC10173ak2.m9360i(j, obj);
        InterfaceC11681jy0 interfaceC11681jy02 = (InterfaceC11681jy0) abstractC10173ak2.m9360i(j, obj2);
        int size = interfaceC11681jy0.size();
        int size2 = interfaceC11681jy02.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0871N1) interfaceC11681jy0).f9832a) {
                interfaceC11681jy0 = interfaceC11681jy0.mo3533g(size2 + size);
            }
            interfaceC11681jy0.addAll(interfaceC11681jy02);
        }
        if (size > 0) {
            interfaceC11681jy02 = interfaceC11681jy0;
        }
        AbstractC10663dk2.m28882p(obj, j, interfaceC11681jy02);
    }

    @Override // p000.AbstractC10935fP0
    /* renamed from: c */
    public final List mo10648c(long j, Object obj) {
        InterfaceC11681jy0 interfaceC11681jy0 = (InterfaceC11681jy0) AbstractC10663dk2.f43578c.m9360i(j, obj);
        if (((AbstractC0871N1) interfaceC11681jy0).f9832a) {
            return interfaceC11681jy0;
        }
        int size = interfaceC11681jy0.size();
        InterfaceC11681jy0 mo3533g = interfaceC11681jy0.mo3533g(size == 0 ? 10 : size * 2);
        AbstractC10663dk2.m28882p(obj, j, mo3533g);
        return mo3533g;
    }
}

package p000;

import java.util.List;

/* renamed from: cP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10445cP0 extends AbstractC10772eP0 {
    @Override // p000.AbstractC10772eP0
    /* renamed from: a */
    public final void mo9261a(long j, Object obj) {
        AbstractC0937O1 abstractC0937O1 = (AbstractC0937O1) ((InterfaceC11844ky0) AbstractC10826ek2.f44369c.m10722j(j, obj));
        if (abstractC0937O1.f10598a) {
            abstractC0937O1.f10598a = false;
        }
    }

    @Override // p000.AbstractC10772eP0
    /* renamed from: b */
    public final void mo9262b(Object obj, long j, Object obj2) {
        AbstractC10336bk2 abstractC10336bk2 = AbstractC10826ek2.f44369c;
        InterfaceC11844ky0 interfaceC11844ky0 = (InterfaceC11844ky0) abstractC10336bk2.m10722j(j, obj);
        InterfaceC11844ky0 interfaceC11844ky02 = (InterfaceC11844ky0) abstractC10336bk2.m10722j(j, obj2);
        int size = interfaceC11844ky0.size();
        int size2 = interfaceC11844ky02.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
                interfaceC11844ky0 = interfaceC11844ky0.mo2565g(size2 + size);
            }
            interfaceC11844ky0.addAll(interfaceC11844ky02);
        }
        if (size > 0) {
            interfaceC11844ky02 = interfaceC11844ky0;
        }
        AbstractC10826ek2.m29196n(obj, j, interfaceC11844ky02);
    }

    @Override // p000.AbstractC10772eP0
    /* renamed from: c */
    public final List mo9263c(long j, Object obj) {
        InterfaceC11844ky0 interfaceC11844ky0 = (InterfaceC11844ky0) AbstractC10826ek2.f44369c.m10722j(j, obj);
        if (((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            return interfaceC11844ky0;
        }
        int size = interfaceC11844ky0.size();
        InterfaceC11844ky0 mo2565g = interfaceC11844ky0.mo2565g(size == 0 ? 10 : size * 2);
        AbstractC10826ek2.m29196n(obj, j, mo2565g);
        return mo2565g;
    }
}

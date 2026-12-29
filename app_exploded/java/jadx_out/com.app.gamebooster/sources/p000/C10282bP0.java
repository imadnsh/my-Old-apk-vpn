package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: bP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10282bP0 extends AbstractC10935fP0 {

    /* renamed from: c */
    public static final Class f21779c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* renamed from: d */
    public static List m10645d(int i, long j, Object obj) {
        List list = (List) AbstractC10663dk2.f43578c.m9360i(j, obj);
        if (list.isEmpty()) {
            List im0 = list instanceof JM0 ? new IM0(i) : ((list instanceof InterfaceC9661Sr1) && (list instanceof InterfaceC11681jy0)) ? ((InterfaceC11681jy0) list).mo3533g(i) : new ArrayList(i);
            AbstractC10663dk2.m28882p(obj, j, im0);
            return im0;
        }
        if (f21779c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            AbstractC10663dk2.m28882p(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof C14247zj2) {
            IM0 im02 = new IM0(list.size() + i);
            im02.addAll((C14247zj2) list);
            AbstractC10663dk2.m28882p(obj, j, im02);
            return im02;
        }
        if ((list instanceof InterfaceC9661Sr1) && (list instanceof InterfaceC11681jy0)) {
            InterfaceC11681jy0 interfaceC11681jy0 = (InterfaceC11681jy0) list;
            if (!((AbstractC0871N1) interfaceC11681jy0).f9832a) {
                InterfaceC11681jy0 mo3533g = interfaceC11681jy0.mo3533g(list.size() + i);
                AbstractC10663dk2.m28882p(obj, j, mo3533g);
                return mo3533g;
            }
        }
        return list;
    }

    @Override // p000.AbstractC10935fP0
    /* renamed from: a */
    public final void mo10646a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) AbstractC10663dk2.f43578c.m9360i(j, obj);
        if (list instanceof JM0) {
            unmodifiableList = ((JM0) list).mo3532e();
        } else {
            if (f21779c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC9661Sr1) && (list instanceof InterfaceC11681jy0)) {
                AbstractC0871N1 abstractC0871N1 = (AbstractC0871N1) ((InterfaceC11681jy0) list);
                if (abstractC0871N1.f9832a) {
                    abstractC0871N1.f9832a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC10663dk2.m28882p(obj, j, unmodifiableList);
    }

    @Override // p000.AbstractC10935fP0
    /* renamed from: b */
    public final void mo10647b(Object obj, long j, Object obj2) {
        List list = (List) AbstractC10663dk2.f43578c.m9360i(j, obj2);
        List m10645d = m10645d(list.size(), j, obj);
        int size = m10645d.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            m10645d.addAll(list);
        }
        if (size > 0) {
            list = m10645d;
        }
        AbstractC10663dk2.m28882p(obj, j, list);
    }

    @Override // p000.AbstractC10935fP0
    /* renamed from: c */
    public final List mo10648c(long j, Object obj) {
        return m10645d(10, j, obj);
    }
}

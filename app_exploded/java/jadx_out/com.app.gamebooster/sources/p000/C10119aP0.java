package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: aP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10119aP0 extends AbstractC10772eP0 {

    /* renamed from: c */
    public static final Class f20042c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* renamed from: d */
    public static List m9260d(int i, long j, Object obj) {
        List list = (List) AbstractC10826ek2.f44369c.m10722j(j, obj);
        if (list.isEmpty()) {
            List gm0 = list instanceof KM0 ? new GM0(i) : ((list instanceof InterfaceC9715Tr1) && (list instanceof InterfaceC11844ky0)) ? ((InterfaceC11844ky0) list).mo2565g(i) : new ArrayList(i);
            AbstractC10826ek2.m29196n(obj, j, gm0);
            return gm0;
        }
        if (f20042c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            AbstractC10826ek2.m29196n(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof C13923xj2) {
            GM0 gm02 = new GM0(list.size() + i);
            gm02.addAll((C13923xj2) list);
            AbstractC10826ek2.m29196n(obj, j, gm02);
            return gm02;
        }
        if ((list instanceof InterfaceC9715Tr1) && (list instanceof InterfaceC11844ky0)) {
            InterfaceC11844ky0 interfaceC11844ky0 = (InterfaceC11844ky0) list;
            if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
                InterfaceC11844ky0 mo2565g = interfaceC11844ky0.mo2565g(list.size() + i);
                AbstractC10826ek2.m29196n(obj, j, mo2565g);
                return mo2565g;
            }
        }
        return list;
    }

    @Override // p000.AbstractC10772eP0
    /* renamed from: a */
    public final void mo9261a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) AbstractC10826ek2.f44369c.m10722j(j, obj);
        if (list instanceof KM0) {
            unmodifiableList = ((KM0) list).mo2564e();
        } else {
            if (f20042c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC9715Tr1) && (list instanceof InterfaceC11844ky0)) {
                AbstractC0937O1 abstractC0937O1 = (AbstractC0937O1) ((InterfaceC11844ky0) list);
                boolean z = abstractC0937O1.f10598a;
                if (z && z) {
                    abstractC0937O1.f10598a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC10826ek2.m29196n(obj, j, unmodifiableList);
    }

    @Override // p000.AbstractC10772eP0
    /* renamed from: b */
    public final void mo9262b(Object obj, long j, Object obj2) {
        List list = (List) AbstractC10826ek2.f44369c.m10722j(j, obj2);
        List m9260d = m9260d(list.size(), j, obj);
        int size = m9260d.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            m9260d.addAll(list);
        }
        if (size > 0) {
            list = m9260d;
        }
        AbstractC10826ek2.m29196n(obj, j, list);
    }

    @Override // p000.AbstractC10772eP0
    /* renamed from: c */
    public final List mo9263c(long j, Object obj) {
        return m9260d(10, j, obj);
    }
}

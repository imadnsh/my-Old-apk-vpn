package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: pC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7874pC implements InterfaceC9915Xj1 {

    /* renamed from: a */
    public final List f54635a;

    /* renamed from: b */
    public final String f54636b;

    public C7874pC(List list, String str) {
        AbstractC10379bz0.m10865q(str, "debugName");
        this.f54635a = list;
        this.f54636b = str;
        list.size();
        AbstractC8207tz.m34829y1(list).size();
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: a */
    public final boolean mo7595a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        List list = this.f54635a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!Cg2.m1310Z((InterfaceC9915Xj1) it.next(), c9576Rc0)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: b */
    public final void mo7596b(C9576Rc0 c9576Rc0, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        Iterator it = this.f54635a.iterator();
        while (it.hasNext()) {
            Cg2.m1292E((InterfaceC9915Xj1) it.next(), c9576Rc0, arrayList);
        }
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: j */
    public final Collection mo7598j(C9576Rc0 c9576Rc0, Function1 function1) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        HashSet hashSet = new HashSet();
        Iterator it = this.f54635a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((InterfaceC9915Xj1) it.next()).mo7598j(c9576Rc0, function1));
        }
        return hashSet;
    }

    public final String toString() {
        return this.f54636b;
    }
}

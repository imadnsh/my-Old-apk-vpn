package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class F20 implements InterfaceC12463om0 {

    /* renamed from: a */
    public final List f3923a;

    public F20() {
        List synchronizedList = Collections.synchronizedList(new ArrayList());
        AbstractC10379bz0.m10864p(synchronizedList, "synchronizedList(...)");
        this.f3923a = synchronizedList;
    }

    /* renamed from: a */
    public final void m2065a(Function1 function1) {
        List m34825u1;
        AbstractC10379bz0.m10865q(function1, "callback");
        synchronized (this.f3923a) {
            m34825u1 = AbstractC8207tz.m34825u1(this.f3923a);
        }
        Iterator it = m34825u1.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    /* renamed from: b */
    public final void m2066b(Function1 function1) {
        LV1.m4382g0(new D20(this, function1, null));
    }

    /* renamed from: c */
    public final boolean m2067c() {
        List list = this.f3923a;
        AbstractC10379bz0.m10865q(list, "<this>");
        return list instanceof Collection ? !list.isEmpty() : list.iterator().hasNext();
    }

    /* renamed from: e */
    public final void m2068e(Object obj) {
        synchronized (this.f3923a) {
            this.f3923a.remove(obj);
        }
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final void mo2069i(Object obj) {
        synchronized (this.f3923a) {
            this.f3923a.add(obj);
        }
    }
}

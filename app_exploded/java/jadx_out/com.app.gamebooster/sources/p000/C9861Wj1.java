package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: Wj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9861Wj1 implements InterfaceC9915Xj1 {

    /* renamed from: a */
    public final ArrayList f17155a;

    public C9861Wj1(ArrayList arrayList) {
        this.f17155a = arrayList;
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: a */
    public final boolean mo7595a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        ArrayList arrayList = this.f17155a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (AbstractC10379bz0.m10859k(((AbstractC9807Vj1) ((InterfaceC9753Uj1) it.next())).f16453f, c9576Rc0)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: b */
    public final void mo7596b(C9576Rc0 c9576Rc0, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        for (Object obj : this.f17155a) {
            if (AbstractC10379bz0.m10859k(((AbstractC9807Vj1) ((InterfaceC9753Uj1) obj)).f16453f, c9576Rc0)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: j */
    public final Collection mo7598j(C9576Rc0 c9576Rc0, Function1 function1) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        return AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34892i0(AbstractC13386uQ1.m34898o0(AbstractC8207tz.m34787I0(this.f17155a), C10.f1536z), new C6744iC(c9576Rc0, 1)));
    }
}

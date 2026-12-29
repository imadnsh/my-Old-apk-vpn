package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q70 implements InterfaceC1368Ud {

    /* renamed from: a */
    public final InterfaceC1368Ud f12240a;

    /* renamed from: b */
    public final C0824MH f12241b;

    public Q70(InterfaceC1368Ud interfaceC1368Ud, C0824MH c0824mh) {
        this.f12240a = interfaceC1368Ud;
        this.f12241b = c0824mh;
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: M */
    public final boolean mo4981M(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        if (((Boolean) this.f12241b.invoke(c9576Rc0)).booleanValue()) {
            return this.f12240a.mo4981M(c9576Rc0);
        }
        return false;
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: Q */
    public final InterfaceC0569Id mo4982Q(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        if (((Boolean) this.f12241b.invoke(c9576Rc0)).booleanValue()) {
            return this.f12240a.mo4982Q(c9576Rc0);
        }
        return null;
    }

    @Override // p000.InterfaceC1368Ud
    public final boolean isEmpty() {
        InterfaceC1368Ud interfaceC1368Ud = this.f12240a;
        if ((interfaceC1368Ud instanceof Collection) && ((Collection) interfaceC1368Ud).isEmpty()) {
            return false;
        }
        Iterator it = interfaceC1368Ud.iterator();
        while (it.hasNext()) {
            C9576Rc0 mo3619b = ((InterfaceC0569Id) it.next()).mo3619b();
            if (mo3619b != null && ((Boolean) this.f12241b.invoke(mo3619b)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f12240a) {
            C9576Rc0 mo3619b = ((InterfaceC0569Id) obj).mo3619b();
            if (mo3619b != null && ((Boolean) this.f12241b.invoke(mo3619b)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }
}

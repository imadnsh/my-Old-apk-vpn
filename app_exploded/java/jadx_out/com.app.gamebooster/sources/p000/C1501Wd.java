package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Wd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1501Wd implements InterfaceC1368Ud {

    /* renamed from: a */
    public final /* synthetic */ int f17068a;

    /* renamed from: b */
    public final Object f17069b;

    public /* synthetic */ C1501Wd(List list, int i) {
        this.f17068a = i;
        this.f17069b = list;
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: M */
    public final boolean mo4981M(C9576Rc0 c9576Rc0) {
        switch (this.f17068a) {
            case 1:
                AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
                Iterator it = ((Iterable) AbstractC8207tz.m34787I0((List) this.f17069b).f54213b).iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1368Ud) it.next()).mo4981M(c9576Rc0)) {
                        break;
                    }
                }
                break;
        }
        return AbstractC6490eM.m29050T(this, c9576Rc0);
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: Q */
    public final InterfaceC0569Id mo4982Q(C9576Rc0 c9576Rc0) {
        switch (this.f17068a) {
            case 0:
                return AbstractC6490eM.m29037D(this, c9576Rc0);
            case 1:
                AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
                return (InterfaceC0569Id) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0((List) this.f17069b), new C6744iC(c9576Rc0, 0)));
            default:
                AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
                if (c9576Rc0.equals((C9576Rc0) this.f17069b)) {
                    return C10222b10.f21623a;
                }
                return null;
        }
    }

    @Override // p000.InterfaceC1368Ud
    public final boolean isEmpty() {
        switch (this.f17068a) {
            case 0:
                return ((List) this.f17069b).isEmpty();
            case 1:
                List list = (List) this.f17069b;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC1368Ud) it.next()).isEmpty()) {
                        return false;
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f17068a) {
            case 0:
                return ((List) this.f17069b).iterator();
            case 1:
                return new C0840MX(new U80(AbstractC8207tz.m34787I0((List) this.f17069b), C0506Hd.f5899o, C13875xQ1.f60369b));
            default:
                return C12668q00.f55248a;
        }
    }

    public String toString() {
        switch (this.f17068a) {
            case 0:
                return ((List) this.f17069b).toString();
            default:
                return super.toString();
        }
    }

    public C1501Wd(InterfaceC1368Ud[] interfaceC1368UdArr) {
        this.f17068a = 1;
        this.f17069b = AbstractC7626li.m32278P0(interfaceC1368UdArr);
    }

    public C1501Wd(C9576Rc0 c9576Rc0) {
        this.f17068a = 2;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqNameToMatch");
        this.f17069b = c9576Rc0;
    }
}

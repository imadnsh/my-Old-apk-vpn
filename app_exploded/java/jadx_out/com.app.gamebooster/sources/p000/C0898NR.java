package p000;

import java.util.Iterator;
import java.util.List;

/* renamed from: NR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0898NR implements InterfaceC1368Ud {

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC12711qF0[] f10125b = {IF1.f6249a.mo3774h(new C8963Ft1(C0898NR.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* renamed from: a */
    public final C13550vR0 f10126a;

    public C0898NR(V02 v02, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(v02, "storageManager");
        this.f10126a = new C13550vR0((C14038yR0) v02, interfaceC13254te0);
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: M */
    public final boolean mo4981M(C9576Rc0 c9576Rc0) {
        return AbstractC6490eM.m29050T(this, c9576Rc0);
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: Q */
    public final InterfaceC0569Id mo4982Q(C9576Rc0 c9576Rc0) {
        return AbstractC6490eM.m29037D(this, c9576Rc0);
    }

    @Override // p000.InterfaceC1368Ud
    public boolean isEmpty() {
        return ((List) R81.m6211I(this.f10126a, f10125b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ((List) R81.m6211I(this.f10126a, f10125b[0])).iterator();
    }
}

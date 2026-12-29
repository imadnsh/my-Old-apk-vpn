package p000;

import java.util.Iterator;
import java.util.List;

/* renamed from: ni */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7755ni implements Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f53390a;

    /* renamed from: b */
    public final Object f53391b;

    public /* synthetic */ C7755ni(Object obj, int i) {
        this.f53390a = i;
        this.f53391b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f53390a) {
            case 0:
                return AbstractC12586pY0.m33297y((Object[]) this.f53391b);
            case 1:
                return new C0363FX((Iterator) ((InterfaceC13254te0) this.f53391b).invoke());
            case 2:
                return new C6732i1((List) this.f53391b, 3);
            case 3:
                return ((InterfaceC12571pQ1) this.f53391b).iterator();
            default:
                return new C6732i1((C13160t10) this.f53391b);
        }
    }
}

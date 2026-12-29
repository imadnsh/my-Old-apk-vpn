package p000;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: QD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1082QD implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final AtomicReference f12328a;

    public C1082QD(InterfaceC12571pQ1 interfaceC12571pQ1) {
        this.f12328a = new AtomicReference(interfaceC12571pQ1);
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        InterfaceC12571pQ1 interfaceC12571pQ1 = (InterfaceC12571pQ1) this.f12328a.getAndSet(null);
        if (interfaceC12571pQ1 != null) {
            return interfaceC12571pQ1.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}

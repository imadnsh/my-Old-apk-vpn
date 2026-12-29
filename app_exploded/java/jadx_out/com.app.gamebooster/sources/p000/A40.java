package p000;

import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A40 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f43a;

    /* renamed from: b */
    public final /* synthetic */ B40 f44b;

    public /* synthetic */ A40(B40 b40, int i) {
        this.f43a = i;
        this.f44b = b40;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f43a) {
            case 0:
                B40 b40 = this.f44b;
                C0463H c0463h = new C0463H(new WeakReference(b40), 13);
                B40.f804e.add(c0463h);
                b40.f805c = c0463h;
                break;
            default:
                LinkedHashSet linkedHashSet = B40.f804e;
                Cg2.m1330k(linkedHashSet).remove(this.f44b.f805c);
                break;
        }
        return Ti2.f14964a;
    }
}

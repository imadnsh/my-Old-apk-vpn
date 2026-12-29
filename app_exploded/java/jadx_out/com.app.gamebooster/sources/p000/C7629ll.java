package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: ll */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7629ll extends AbstractC10579dB0 {

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f51776h = AtomicReferenceFieldUpdater.newUpdater(C7629ll.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* renamed from: e */
    public final C7770nu f51777e;

    /* renamed from: f */
    public InterfaceC1167RU f51778f;

    /* renamed from: g */
    public final /* synthetic */ C7758nl f51779g;

    public C7629ll(C7758nl c7758nl, C7770nu c7770nu) {
        this.f51779g = c7758nl;
        this.f51777e = c7770nu;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: i */
    public final boolean mo7316i() {
        return false;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: j */
    public final void mo7317j(Throwable th) {
        C7770nu c7770nu = this.f51777e;
        if (th != null) {
            c7770nu.getClass();
            C7894pV m32856E = c7770nu.m32856E(new C1339UA(false, th), null);
            if (m32856E != null) {
                c7770nu.mo30171q(m32856E);
                C7695ml c7695ml = (C7695ml) f51776h.get(this);
                if (c7695ml != null) {
                    c7695ml.m32526b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C7758nl.f53432b;
        C7758nl c7758nl = this.f51779g;
        if (atomicIntegerFieldUpdater.decrementAndGet(c7758nl) == 0) {
            InterfaceC8235uQ[] interfaceC8235uQArr = c7758nl.f53433a;
            ArrayList arrayList = new ArrayList(interfaceC8235uQArr.length);
            for (InterfaceC8235uQ interfaceC8235uQ : interfaceC8235uQArr) {
                arrayList.add(interfaceC8235uQ.m34888e());
            }
            c7770nu.resumeWith(arrayList);
        }
    }
}

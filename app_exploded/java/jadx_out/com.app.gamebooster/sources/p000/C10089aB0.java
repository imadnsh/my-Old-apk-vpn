package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: aB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C10089aB0 extends C12209nB0 implements InterfaceC1147RA {

    /* renamed from: c */
    public final boolean f19877c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10089aB0(ZA0 za0) {
        super(true);
        boolean z = true;
        m32619O(za0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C12209nB0.f53002b;
        InterfaceC7926pw interfaceC7926pw = (InterfaceC7926pw) atomicReferenceFieldUpdater.get(this);
        C7992qw c7992qw = interfaceC7926pw instanceof C7992qw ? (C7992qw) interfaceC7926pw : null;
        if (c7992qw != null) {
            C12209nB0 m28791h = c7992qw.m28791h();
            while (!m28791h.mo9232J()) {
                InterfaceC7926pw interfaceC7926pw2 = (InterfaceC7926pw) atomicReferenceFieldUpdater.get(m28791h);
                C7992qw c7992qw2 = interfaceC7926pw2 instanceof C7992qw ? (C7992qw) interfaceC7926pw2 : null;
                if (c7992qw2 != null) {
                    m28791h = c7992qw2.m28791h();
                }
            }
            this.f19877c = z;
        }
        z = false;
        this.f19877c = z;
    }

    @Override // p000.C12209nB0
    /* renamed from: J */
    public final boolean mo9232J() {
        return this.f19877c;
    }

    @Override // p000.C12209nB0
    /* renamed from: K */
    public final boolean mo9233K() {
        return true;
    }
}

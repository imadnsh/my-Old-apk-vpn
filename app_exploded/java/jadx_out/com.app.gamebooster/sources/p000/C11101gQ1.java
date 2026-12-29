package p000;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: gQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11101gQ1 extends AbstractC10446cP1 {

    /* renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f45596e;

    public C11101gQ1(long j, C11101gQ1 c11101gQ1, int i) {
        super(j, c11101gQ1, i);
        this.f45596e = new AtomicReferenceArray(AbstractC10938fQ1.f44970f);
    }

    @Override // p000.AbstractC10446cP1
    /* renamed from: g */
    public final int mo5435g() {
        return AbstractC10938fQ1.f44970f;
    }

    @Override // p000.AbstractC10446cP1
    /* renamed from: h */
    public final void mo5436h(int i, InterfaceC0481HG interfaceC0481HG) {
        this.f45596e.set(i, AbstractC10938fQ1.f44969e);
        m11037i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f22495c + ", hashCode=" + hashCode() + ']';
    }
}

package p000;

/* renamed from: o02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12341o02 extends AbstractC12833r02 {

    /* renamed from: c */
    public AbstractC0669K1 f53696c;

    /* renamed from: d */
    public int f53697d;

    /* renamed from: e */
    public int f53698e;

    public C12341o02(long j, AbstractC0669K1 abstractC0669K1) {
        super(j);
        this.f53696c = abstractC0669K1;
    }

    @Override // p000.AbstractC12833r02
    /* renamed from: a */
    public final void mo7955a(AbstractC12833r02 abstractC12833r02) {
        synchronized (R81.f12913b) {
            AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f53696c = ((C12341o02) abstractC12833r02).f53696c;
            this.f53697d = ((C12341o02) abstractC12833r02).f53697d;
            this.f53698e = ((C12341o02) abstractC12833r02).f53698e;
        }
    }

    @Override // p000.AbstractC12833r02
    /* renamed from: b */
    public final AbstractC12833r02 mo7956b(long j) {
        return new C12341o02(j, this.f53696c);
    }
}

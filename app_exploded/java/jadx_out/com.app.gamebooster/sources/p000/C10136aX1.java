package p000;

/* renamed from: aX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10136aX1 extends AbstractC12833r02 {

    /* renamed from: c */
    public Object f20117c;

    public C10136aX1(long j, Object obj) {
        super(j);
        this.f20117c = obj;
    }

    @Override // p000.AbstractC12833r02
    /* renamed from: a */
    public final void mo7955a(AbstractC12833r02 abstractC12833r02) {
        AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f20117c = ((C10136aX1) abstractC12833r02).f20117c;
    }

    @Override // p000.AbstractC12833r02
    /* renamed from: b */
    public final AbstractC12833r02 mo7956b(long j) {
        return new C10136aX1(VW1.m7650j().mo5219g(), this.f20117c);
    }
}

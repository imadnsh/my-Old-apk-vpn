package p000;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class TN1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f14676a;

    /* renamed from: b */
    public final /* synthetic */ C10444cO1 f14677b;

    public /* synthetic */ TN1(C10444cO1 c10444cO1, int i) {
        this.f14676a = i;
        this.f14677b = c10444cO1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f14676a) {
            case 0:
                return Boolean.valueOf(this.f14677b.isAttached());
            default:
                C11612jb0 c11612jb0 = this.f14677b.f22481B;
                if (!c11612jb0.getNode().isAttached()) {
                    return null;
                }
                EnumC10797eb0 m31632w0 = c11612jb0.m31632w0();
                int ordinal = m31632w0.ordinal();
                if (ordinal != 0 && ordinal != 1 && ordinal != 2) {
                    if (ordinal == 3) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (m31632w0.m29161a()) {
                    return c11612jb0.m31630u0(null);
                }
                C11612jb0 m7678f = ((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).m7678f();
                if (m7678f != null) {
                    return m7678f.m31630u0(IK1.m3493r0(c11612jb0));
                }
                return null;
        }
    }
}

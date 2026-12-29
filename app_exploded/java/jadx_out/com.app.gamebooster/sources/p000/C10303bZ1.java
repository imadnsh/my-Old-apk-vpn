package p000;

/* renamed from: bZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10303bZ1 implements InterfaceC8489yF, InterfaceC1345UG {

    /* renamed from: a */
    public final InterfaceC8489yF f21855a;

    /* renamed from: b */
    public final InterfaceC0481HG f21856b;

    public C10303bZ1(InterfaceC8489yF interfaceC8489yF, InterfaceC0481HG interfaceC0481HG) {
        this.f21855a = interfaceC8489yF;
        this.f21856b = interfaceC0481HG;
    }

    @Override // p000.InterfaceC1345UG
    public final InterfaceC1345UG getCallerFrame() {
        InterfaceC8489yF interfaceC8489yF = this.f21855a;
        if (interfaceC8489yF instanceof InterfaceC1345UG) {
            return (InterfaceC1345UG) interfaceC8489yF;
        }
        return null;
    }

    @Override // p000.InterfaceC8489yF
    public final InterfaceC0481HG getContext() {
        return this.f21856b;
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        this.f21855a.resumeWith(obj);
    }
}

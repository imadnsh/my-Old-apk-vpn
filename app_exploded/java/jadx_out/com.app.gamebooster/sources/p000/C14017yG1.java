package p000;

/* renamed from: yG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14017yG1 extends AbstractC7997r0 implements InterfaceC0823MG {

    /* renamed from: a */
    public final /* synthetic */ C0606JC f60990a;

    /* renamed from: b */
    public final /* synthetic */ C14179zG1 f60991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14017yG1(C0606JC c0606jc, C14179zG1 c14179zG1) {
        super(C0756LG.f8560a);
        this.f60990a = c0606jc;
        this.f60991b = c14179zG1;
    }

    @Override // p000.InterfaceC0823MG
    public final void handleException(InterfaceC0481HG interfaceC0481HG, Throwable th) {
        C0606JC c0606jc = this.f60990a;
        C14179zG1 c14179zG1 = this.f60991b;
        AbstractC13263th0.m34707a0(th, new C1401V9(8, c0606jc, c14179zG1));
        InterfaceC0823MG interfaceC0823MG = (InterfaceC0823MG) c14179zG1.f61748a.get(C0756LG.f8560a);
        if (interfaceC0823MG == null) {
            throw th;
        }
        interfaceC0823MG.handleException(interfaceC0481HG, th);
    }
}

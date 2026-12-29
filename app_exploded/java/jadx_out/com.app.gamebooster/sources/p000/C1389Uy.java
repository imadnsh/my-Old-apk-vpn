package p000;

/* renamed from: Uy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1389Uy implements AutoCloseable, InterfaceC1218SG {

    /* renamed from: a */
    public final InterfaceC0481HG f15895a;

    public C1389Uy(InterfaceC0481HG interfaceC0481HG) {
        AbstractC10379bz0.m10865q(interfaceC0481HG, "coroutineContext");
        this.f15895a = interfaceC0481HG;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AbstractC13426uh0.m34967j(this.f15895a, null);
    }

    @Override // p000.InterfaceC1218SG
    public final InterfaceC0481HG getCoroutineContext() {
        return this.f15895a;
    }
}

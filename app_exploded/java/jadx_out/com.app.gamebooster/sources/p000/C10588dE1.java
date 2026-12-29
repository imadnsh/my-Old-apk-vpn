package p000;

/* renamed from: dE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10588dE1 implements InterfaceC10839ep0 {

    /* renamed from: a */
    public final InterfaceC9976Yn0 f43250a;

    /* renamed from: b */
    public final C9280Lq0 f43251b;

    /* renamed from: c */
    public final C7875pD f43252c;

    public C10588dE1(InterfaceC9976Yn0 interfaceC9976Yn0, C9280Lq0 c9280Lq0, C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "_operationRepo");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f43250a = interfaceC9976Yn0;
        this.f43251b = c9280Lq0;
        this.f43252c = c7875pD;
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        LV1.m4384h0(new C10424cE1(this, null), true);
    }
}

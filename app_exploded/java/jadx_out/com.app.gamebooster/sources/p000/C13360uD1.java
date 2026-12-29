package p000;

/* renamed from: uD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13360uD1 implements InterfaceC10711e02, InterfaceC13999y90, InterfaceC12276nf0 {

    /* renamed from: a */
    public final /* synthetic */ C11037g02 f58302a;

    public C13360uD1(C11037g02 c11037g02) {
        this.f58302a = c11037g02;
    }

    @Override // p000.InterfaceC12276nf0
    /* renamed from: a */
    public final InterfaceC13999y90 mo29679a(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        return (((i < 0 || i >= 2) && i != -2) || enumC6392cr != EnumC6392cr.f42843b) ? U51.m7260s(this, interfaceC0481HG, i, enumC6392cr) : this;
    }

    @Override // p000.InterfaceC13999y90
    public final Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        this.f58302a.collect(a90, interfaceC8489yF);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.InterfaceC10711e02
    public final Object getValue() {
        return this.f58302a.getValue();
    }
}

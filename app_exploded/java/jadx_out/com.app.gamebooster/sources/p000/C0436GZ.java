package p000;

/* renamed from: GZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0436GZ implements InterfaceC8578zZ {

    /* renamed from: a */
    public InterfaceC10978fh0 f5068a = C10652dh0.f43526a;

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        this.f5068a = interfaceC10978fh0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        return this.f5068a;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        C0436GZ c0436gz = new C0436GZ();
        c0436gz.f5068a = this.f5068a;
        return c0436gz;
    }

    public final String toString() {
        return "EmittableSpacer(modifier=" + this.f5068a + ')';
    }
}

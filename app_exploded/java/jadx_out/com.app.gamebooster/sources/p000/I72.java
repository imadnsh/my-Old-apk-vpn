package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class I72 implements InterfaceC0528Hz, InterfaceC9472Pe0 {

    /* renamed from: a */
    public final /* synthetic */ C12721qK0 f6201a;

    public I72(C12721qK0 c12721qK0) {
        this.f6201a = c12721qK0;
    }

    @Override // p000.InterfaceC0528Hz
    /* renamed from: a */
    public final long mo3392a() {
        return ((C8604zz) this.f6201a.get()).f62156a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC0528Hz) || !(obj instanceof InterfaceC9472Pe0)) {
            return false;
        }
        return this.f6201a.equals(((InterfaceC9472Pe0) obj).getFunctionDelegate());
    }

    @Override // p000.InterfaceC9472Pe0
    public final InterfaceC8986Ge0 getFunctionDelegate() {
        return this.f6201a;
    }

    public final int hashCode() {
        return this.f6201a.hashCode();
    }
}

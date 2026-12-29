package p000;

/* renamed from: Vz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C9839Vz1 implements InterfaceC8425xF, InterfaceC9472Pe0 {

    /* renamed from: a */
    public final /* synthetic */ C11599jV0 f16603a;

    public C9839Vz1(C11599jV0 c11599jV0) {
        this.f16603a = c11599jV0;
    }

    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final /* synthetic */ Object mo3716a(C12851r62 c12851r62) {
        return this.f16603a.invoke(c12851r62);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC8425xF) || !(obj instanceof InterfaceC9472Pe0)) {
            return false;
        }
        return this.f16603a.equals(((InterfaceC9472Pe0) obj).getFunctionDelegate());
    }

    @Override // p000.InterfaceC9472Pe0
    public final InterfaceC8986Ge0 getFunctionDelegate() {
        return this.f16603a;
    }

    public final int hashCode() {
        return this.f16603a.hashCode();
    }
}

package p000;

/* renamed from: DZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0236DZ implements InterfaceC8578zZ {

    /* renamed from: b */
    public InterfaceC8796Cr0 f2727b;

    /* renamed from: c */
    public C9845Wb2 f2728c;

    /* renamed from: a */
    public InterfaceC10978fh0 f2726a = C10652dh0.f43526a;

    /* renamed from: d */
    public int f2729d = 1;

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        this.f2726a = interfaceC10978fh0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        return this.f2726a;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        C0236DZ c0236dz = new C0236DZ();
        c0236dz.f2726a = this.f2726a;
        c0236dz.f2727b = this.f2727b;
        c0236dz.f2728c = this.f2728c;
        c0236dz.f2729d = this.f2729d;
        return c0236dz;
    }

    public final String toString() {
        return "EmittableImage(modifier=" + this.f2726a + ", provider=" + this.f2727b + ", colorFilterParams=" + this.f2728c + ", contentScale=" + ((Object) C1940bF.m10633a(this.f2729d)) + ')';
    }
}

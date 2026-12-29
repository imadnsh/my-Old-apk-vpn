package p000;

/* renamed from: HZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0502HZ implements InterfaceC8578zZ {

    /* renamed from: b */
    public E92 f5850b;

    /* renamed from: a */
    public String f5849a = "";

    /* renamed from: c */
    public int f5851c = Integer.MAX_VALUE;

    /* renamed from: d */
    public InterfaceC10978fh0 f5852d = C10652dh0.f43526a;

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        this.f5852d = interfaceC10978fh0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        return this.f5852d;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        C0502HZ c0502hz = new C0502HZ();
        c0502hz.f5852d = this.f5852d;
        c0502hz.f5849a = this.f5849a;
        c0502hz.f5850b = this.f5850b;
        c0502hz.f5851c = this.f5851c;
        return c0502hz;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmittableText(");
        sb.append(this.f5849a);
        sb.append(", style=");
        sb.append(this.f5850b);
        sb.append(", modifier=");
        sb.append(this.f5852d);
        sb.append(", maxLines=");
        return AbstractC8323vk.m35204o(sb, this.f5851c, ')');
    }
}

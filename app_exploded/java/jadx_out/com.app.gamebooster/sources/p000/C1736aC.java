package p000;

/* renamed from: aC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1736aC extends C0990Op {

    /* renamed from: d */
    public final boolean f19881d;

    public C1736aC(C6454dm c6454dm, boolean z) {
        super(c6454dm);
        this.f19881d = z;
    }

    @Override // p000.C0990Op
    /* renamed from: m */
    public final void mo5398m(byte b) {
        boolean z = this.f19881d;
        String m35185a = C13591vh2.m35185a(b);
        if (z) {
            mo5404s(m35185a);
        } else {
            m5402q(m35185a);
        }
    }

    @Override // p000.C0990Op
    /* renamed from: o */
    public final void mo5400o(int i) {
        boolean z = this.f19881d;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            mo5404s(unsignedString);
        } else {
            m5402q(unsignedString);
        }
    }

    @Override // p000.C0990Op
    /* renamed from: p */
    public final void mo5401p(long j) {
        boolean z = this.f19881d;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            mo5404s(unsignedString);
        } else {
            m5402q(unsignedString);
        }
    }

    @Override // p000.C0990Op
    /* renamed from: r */
    public final void mo5403r(short s) {
        boolean z = this.f19881d;
        String m33670a = C12779qi2.m33670a(s);
        if (z) {
            mo5404s(m33670a);
        } else {
            m5402q(m33670a);
        }
    }
}

package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XS1 implements InterfaceC1604YE {

    /* renamed from: a */
    public final String f17682a;

    /* renamed from: b */
    public final int f17683b;

    /* renamed from: c */
    public final C0909Nb f17684c;

    /* renamed from: d */
    public final boolean f17685d;

    public XS1(String str, int i, C0909Nb c0909Nb, boolean z) {
        this.f17682a = str;
        this.f17683b = i;
        this.f17684c = c0909Nb;
        this.f17685d = z;
    }

    @Override // p000.InterfaceC1604YE
    /* renamed from: a */
    public final InterfaceC0278EE mo4126a(IU0 iu0, C13393uU0 c13393uU0, AbstractC8526ym abstractC8526ym) {
        return new GS1(iu0, abstractC8526ym, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.f17682a);
        sb.append(", index=");
        return AbstractC8323vk.m35204o(sb, this.f17683b, '}');
    }
}

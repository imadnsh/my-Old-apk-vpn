package p000;

/* renamed from: mE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12055mE1 implements InterfaceC1604YE {

    /* renamed from: a */
    public final /* synthetic */ int f52279a = 1;

    /* renamed from: b */
    public final String f52280b;

    /* renamed from: c */
    public final C0974Ob f52281c;

    /* renamed from: d */
    public final boolean f52282d;

    /* renamed from: e */
    public final InterfaceC1429Vb f52283e;

    /* renamed from: f */
    public final Object f52284f;

    public C12055mE1(String str, C0974Ob c0974Ob, C0974Ob c0974Ob2, C1302Tb c1302Tb, boolean z) {
        this.f52280b = str;
        this.f52281c = c0974Ob;
        this.f52283e = c0974Ob2;
        this.f52284f = c1302Tb;
        this.f52282d = z;
    }

    @Override // p000.InterfaceC1604YE
    /* renamed from: a */
    public final InterfaceC0278EE mo4126a(IU0 iu0, C13393uU0 c13393uU0, AbstractC8526ym abstractC8526ym) {
        switch (this.f52279a) {
            case 0:
                return new C11892lE1(iu0, abstractC8526ym, this);
            default:
                return new C10430cH1(iu0, abstractC8526ym, this);
        }
    }

    public String toString() {
        switch (this.f52279a) {
            case 0:
                return "RectangleShape{position=" + this.f52283e + ", size=" + ((InterfaceC1429Vb) this.f52284f) + '}';
            default:
                return super.toString();
        }
    }

    public C12055mE1(String str, InterfaceC1429Vb interfaceC1429Vb, C0909Nb c0909Nb, C0974Ob c0974Ob, boolean z) {
        this.f52280b = str;
        this.f52283e = interfaceC1429Vb;
        this.f52284f = c0909Nb;
        this.f52281c = c0974Ob;
        this.f52282d = z;
    }
}

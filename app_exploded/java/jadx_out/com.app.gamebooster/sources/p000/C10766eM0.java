package p000;

/* renamed from: eM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C10766eM0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f44036a;

    /* renamed from: b */
    public final /* synthetic */ C11092gM0 f44037b;

    public /* synthetic */ C10766eM0(C11092gM0 c11092gM0, int i) {
        this.f44036a = i;
        this.f44037b = c11092gM0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f44036a) {
            case 0:
                return Float.valueOf(this.f44037b.f45553b.mo1870e());
            case 1:
                return Float.valueOf(this.f44037b.f45553b.mo1867b());
            default:
                C11092gM0 c11092gM0 = this.f44037b;
                return Float.valueOf(c11092gM0.f45553b.mo1869d() - c11092gM0.f45553b.mo1866a());
        }
    }
}

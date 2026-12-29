package p000;

/* renamed from: fS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6564fS implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f44975a;

    /* renamed from: b */
    public final C6629gS f44976b;

    /* renamed from: c */
    public final AbstractC6695hS f44977c;

    public /* synthetic */ C6564fS(C6629gS c6629gS, AbstractC6695hS abstractC6695hS, int i) {
        this.f44975a = i;
        this.f44976b = c6629gS;
        this.f44977c = abstractC6695hS;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f44975a) {
            case 0:
                return AbstractC11920lS1.m32220t0(this.f44976b.f45601a.keySet(), this.f44977c.mo7310o());
            default:
                return AbstractC11920lS1.m32220t0(this.f44976b.f45602b.keySet(), this.f44977c.mo7311p());
        }
    }
}

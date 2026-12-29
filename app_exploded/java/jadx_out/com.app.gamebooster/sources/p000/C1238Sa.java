package p000;

/* renamed from: Sa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1238Sa implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f13988a;

    /* renamed from: b */
    public final /* synthetic */ C1627Ya f13989b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC10405c72 f13990c;

    public /* synthetic */ C1238Sa(C1627Ya c1627Ya, InterfaceC10405c72 interfaceC10405c72, int i) {
        this.f13988a = i;
        this.f13989b = c1627Ya;
        this.f13990c = interfaceC10405c72;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f13988a) {
            case 0:
                C1627Ya c1627Ya = this.f13989b;
                C1301Ta c1301Ta = c1627Ya.f18674f;
                C1399V7 c1399v7 = new C1399V7(this.f13990c, 16);
                YE1 ye1 = new YE1();
                c1627Ya.f18673e.m32751c("dataBuilder", c1301Ta, new C1401V9(1, ye1, c1399v7));
                Object obj = ye1.f18428a;
                if (obj != null) {
                    return (C10242b72) obj;
                }
                AbstractC10379bz0.m10851d0("result");
                throw null;
            case 1:
                C1627Ya c1627Ya2 = this.f13989b;
                C1301Ta c1301Ta2 = c1627Ya2.f18675g;
                C1238Sa c1238Sa = new C1238Sa(c1627Ya2, this.f13990c, 2);
                YE1 ye12 = new YE1();
                c1627Ya2.f18673e.m32751c("positioner", c1301Ta2, new C1401V9(1, ye12, c1238Sa));
                Object obj2 = ye12.f18428a;
                if (obj2 != null) {
                    return (C11403iE1) obj2;
                }
                AbstractC10379bz0.m10851d0("result");
                throw null;
            default:
                Object invoke = this.f13989b.f18671c.invoke();
                if (!((YI0) invoke).mo8553k()) {
                    invoke = null;
                }
                YI0 yi0 = (YI0) invoke;
                return yi0 == null ? C11403iE1.f47004e : this.f13990c.mo10993M(yi0).m30274i(yi0.mo8551W(0L));
        }
    }
}

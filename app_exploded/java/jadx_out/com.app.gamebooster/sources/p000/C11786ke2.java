package p000;

/* renamed from: ke2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11786ke2 extends AbstractC11134ge2 {

    /* renamed from: a */
    public final /* synthetic */ int f51048a;

    /* renamed from: b */
    public AbstractC10481ce2 f51049b;

    public /* synthetic */ C11786ke2() {
        this.f51048a = 1;
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: d */
    public void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
        switch (this.f51048a) {
            case 0:
                C11949le2 c11949le2 = (C11949le2) this.f51049b;
                c11949le2.f51690G.remove(abstractC10481ce2);
                if (!c11949le2.mo11116t()) {
                    c11949le2.m11118y(c11949le2, C12732qP1.f55506d, false);
                    c11949le2.f22685s = true;
                    c11949le2.m11118y(c11949le2, C12732qP1.f55505c, false);
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: e */
    public void mo2965e(AbstractC10481ce2 abstractC10481ce2) {
        switch (this.f51048a) {
            case 1:
                C11949le2 c11949le2 = (C11949le2) this.f51049b;
                int i = c11949le2.f51692I - 1;
                c11949le2.f51692I = i;
                if (i == 0) {
                    c11949le2.f51693J = false;
                    c11949le2.m11111m();
                }
                abstractC10481ce2.mo11090B(this);
                break;
            case 2:
                this.f51049b.mo11093E();
                abstractC10481ce2.mo11090B(this);
                break;
        }
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: f */
    public void mo2966f(AbstractC10481ce2 abstractC10481ce2) {
        switch (this.f51048a) {
            case 1:
                C11949le2 c11949le2 = (C11949le2) this.f51049b;
                if (!c11949le2.f51693J) {
                    c11949le2.m11101M();
                    c11949le2.f51693J = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ C11786ke2(AbstractC10481ce2 abstractC10481ce2, int i) {
        this.f51048a = i;
        this.f51049b = abstractC10481ce2;
    }
}

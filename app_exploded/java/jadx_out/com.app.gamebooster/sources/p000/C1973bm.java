package p000;

/* renamed from: bm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1973bm extends AbstractC1474WD {

    /* renamed from: h */
    public int f22029h;

    /* renamed from: i */
    public int f22030i;

    /* renamed from: j */
    public C2040cm f22031j;

    public boolean getAllowsGoneWidget() {
        return this.f22031j.f22764t0;
    }

    public int getMargin() {
        return this.f22031j.f22765u0;
    }

    public int getType() {
        return this.f22029h;
    }

    @Override // p000.AbstractC1474WD
    /* renamed from: h */
    public final void mo7877h(C7662mE c7662mE, boolean z) {
        int i = this.f22029h;
        this.f22030i = i;
        if (z) {
            if (i == 5) {
                this.f22030i = 1;
            } else if (i == 6) {
                this.f22030i = 0;
            }
        } else if (i == 5) {
            this.f22030i = 0;
        } else if (i == 6) {
            this.f22030i = 1;
        }
        if (c7662mE instanceof C2040cm) {
            ((C2040cm) c7662mE).f22763s0 = this.f22030i;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f22031j.f22764t0 = z;
    }

    public void setDpMargin(int i) {
        this.f22031j.f22765u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.f22031j.f22765u0 = i;
    }

    public void setType(int i) {
        this.f22029h = i;
    }
}

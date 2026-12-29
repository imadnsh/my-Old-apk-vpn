package p000;

/* renamed from: uc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13413uc2 extends AbstractC14007yB2 {

    /* renamed from: i */
    public final /* synthetic */ int f58561i;

    /* renamed from: j */
    public boolean f58562j;

    /* renamed from: k */
    public int f58563k;

    /* renamed from: l */
    public final /* synthetic */ Object f58564l;

    public C13413uc2(C13576vc2 c13576vc2, int i) {
        this.f58561i = 0;
        this.f58564l = c13576vc2;
        this.f58563k = i;
        this.f58562j = false;
    }

    @Override // p000.AbstractC14007yB2, p000.Mo2
    /* renamed from: a */
    public void mo4824a() {
        switch (this.f58561i) {
            case 0:
                this.f58562j = true;
                break;
        }
    }

    @Override // p000.AbstractC14007yB2, p000.Mo2
    /* renamed from: b */
    public final void mo4825b() {
        switch (this.f58561i) {
            case 0:
                ((C13576vc2) this.f58564l).f59204a.setVisibility(0);
                break;
            default:
                if (!this.f58562j) {
                    this.f58562j = true;
                    Mo2 mo2 = ((Lo2) this.f58564l).f8959d;
                    if (mo2 != null) {
                        mo2.mo4825b();
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000.Mo2
    /* renamed from: c */
    public final void mo4826c() {
        switch (this.f58561i) {
            case 0:
                if (!this.f58562j) {
                    ((C13576vc2) this.f58564l).f59204a.setVisibility(this.f58563k);
                    break;
                }
                break;
            default:
                int i = this.f58563k + 1;
                this.f58563k = i;
                Lo2 lo2 = (Lo2) this.f58564l;
                if (i == lo2.f8956a.size()) {
                    Mo2 mo2 = lo2.f8959d;
                    if (mo2 != null) {
                        mo2.mo4826c();
                    }
                    this.f58563k = 0;
                    this.f58562j = false;
                    lo2.f8960e = false;
                    break;
                }
                break;
        }
    }

    public C13413uc2(Lo2 lo2) {
        this.f58561i = 1;
        this.f58564l = lo2;
        this.f58562j = false;
        this.f58563k = 0;
    }
}

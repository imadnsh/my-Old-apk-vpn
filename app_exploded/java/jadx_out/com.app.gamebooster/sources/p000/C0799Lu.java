package p000;

import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: Lu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0799Lu extends AbstractC1506Wi {

    /* renamed from: c */
    public final /* synthetic */ int f9004c;

    /* renamed from: d */
    public final /* synthetic */ CarouselLayoutManager f9005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0799Lu(CarouselLayoutManager carouselLayoutManager, int i) {
        super(1, 2);
        this.f9004c = i;
        switch (i) {
            case 1:
                this.f9005d = carouselLayoutManager;
                super(0, 2);
                break;
            default:
                this.f9005d = carouselLayoutManager;
                break;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: j */
    public final int mo4570j() {
        switch (this.f9004c) {
            case 0:
                return this.f9005d.f21458o;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f9005d;
                return carouselLayoutManager.f21458o - carouselLayoutManager.m10411D();
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: k */
    public final int mo4571k() {
        switch (this.f9004c) {
            case 0:
                return this.f9005d.m10412E();
            default:
                return 0;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: l */
    public final int mo4572l() {
        switch (this.f9004c) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.f9005d;
                return carouselLayoutManager.f21457n - carouselLayoutManager.m10413F();
            default:
                return this.f9005d.f21457n;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: m */
    public final int mo4573m() {
        switch (this.f9004c) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f9005d;
                if (carouselLayoutManager.m16433F0()) {
                    return carouselLayoutManager.f21457n;
                }
                return 0;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: n */
    public final int mo4574n() {
        switch (this.f9004c) {
            case 0:
                return 0;
            default:
                return this.f9005d.m10414G();
        }
    }
}

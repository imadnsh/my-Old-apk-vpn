package com.horcrux.svg;

/* renamed from: com.horcrux.svg.V */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC3116V implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f27465a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f27466b;

    public /* synthetic */ RunnableC3116V(Runnable runnable, int i) {
        this.f27465a = i;
        this.f27466b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27465a) {
            case 0:
                SvgView svgViewByTag = SvgViewManager.getSvgViewByTag(((RunnableC3117W) this.f27466b).f27467a);
                if (svgViewByTag != null) {
                    svgViewByTag.setToDataUrlTask(new RunnableC3116V(this, 2));
                    break;
                }
                break;
            case 1:
                RunnableC3117W runnableC3117W = (RunnableC3117W) this.f27466b;
                SvgViewModule.toDataURL(runnableC3117W.f27467a, runnableC3117W.f27468b, runnableC3117W.f27469c, runnableC3117W.f27470d + 1);
                break;
            default:
                RunnableC3117W runnableC3117W2 = (RunnableC3117W) ((RunnableC3116V) this.f27466b).f27466b;
                SvgViewModule.toDataURL(runnableC3117W2.f27467a, runnableC3117W2.f27468b, runnableC3117W2.f27469c, runnableC3117W2.f27470d + 1);
                break;
        }
    }
}

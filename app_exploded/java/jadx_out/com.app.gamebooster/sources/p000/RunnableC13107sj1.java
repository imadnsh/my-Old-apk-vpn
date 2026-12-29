package p000;

import com.app.gamebooster.features.overlay.OverlayService;

/* renamed from: sj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC13107sj1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f57176a;

    /* renamed from: b */
    public final /* synthetic */ OverlayService f57177b;

    public /* synthetic */ RunnableC13107sj1(OverlayService overlayService, int i) {
        this.f57176a = i;
        this.f57177b = overlayService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f57176a;
        OverlayService overlayService = this.f57177b;
        switch (i) {
            case 0:
                int i2 = OverlayService.f26618t;
                overlayService.m16026a();
                break;
            case 1:
                int i3 = OverlayService.f26618t;
                overlayService.m16026a();
                break;
            default:
                C11197gz2 c11197gz2 = overlayService.f26630m;
                c11197gz2.m29964m(new C13919xi1(((C9913Xi1) ((C13360uD1) c11197gz2.f45980c).f58302a.getValue()).f17931n));
                overlayService.m16035j();
                break;
        }
    }
}

package p000;

import com.app.gamebooster.features.overlay.OverlayService;

/* renamed from: qj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C12781qj1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f55731a;

    /* renamed from: b */
    public final /* synthetic */ OverlayService f55732b;

    public /* synthetic */ C12781qj1(OverlayService overlayService, int i) {
        this.f55731a = i;
        this.f55732b = overlayService;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f55731a;
        Ti2 ti2 = Ti2.f14964a;
        OverlayService overlayService = this.f55732b;
        switch (i) {
            case 0:
                int i2 = OverlayService.f26618t;
                overlayService.m16033h();
                if (overlayService.f26632o) {
                    overlayService.m16040o();
                    break;
                }
                break;
            case 1:
                overlayService.f26630m.m29964m(C14081yi1.f61344a);
                overlayService.m16034i();
                break;
            case 2:
                overlayService.f26630m.m29964m(C8833Di1.f2859a);
                overlayService.m16034i();
                break;
            case 3:
                overlayService.f26630m.m29964m(C8779Ci1.f2170a);
                overlayService.m16034i();
                break;
            case 4:
                overlayService.f26630m.m29964m(C9535Qi1.f12626a);
                overlayService.m16034i();
                break;
            default:
                overlayService.f26630m.m29964m(C8671Ai1.f469a);
                overlayService.m16034i();
                break;
        }
        return ti2;
    }
}

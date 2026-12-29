package p000;

import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class Gr2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f5314a;

    /* renamed from: b */
    public final /* synthetic */ boolean f5315b;

    public /* synthetic */ Gr2(boolean z, int i) {
        this.f5314a = i;
        this.f5315b = z;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        WebViewEvent sendFocusChange$lambda$20;
        WebViewEvent sendVisibilityChange$lambda$19;
        WebViewEvent sendMuteChange$lambda$18;
        switch (this.f5314a) {
            case 0:
                sendFocusChange$lambda$20 = WebViewAdPlayer.sendFocusChange$lambda$20(this.f5315b);
                return sendFocusChange$lambda$20;
            case 1:
                sendVisibilityChange$lambda$19 = WebViewAdPlayer.sendVisibilityChange$lambda$19(this.f5315b);
                return sendVisibilityChange$lambda$19;
            default:
                sendMuteChange$lambda$18 = WebViewAdPlayer.sendMuteChange$lambda$18(this.f5315b);
                return sendMuteChange$lambda$18;
        }
    }
}

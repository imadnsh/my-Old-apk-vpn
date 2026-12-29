package p000;

import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class Er2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f3771a;

    /* renamed from: b */
    public final /* synthetic */ byte[] f3772b;

    public /* synthetic */ Er2(byte[] bArr, int i) {
        this.f3771a = i;
        this.f3772b = bArr;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        WebViewEvent sendUserConsentChange$lambda$23;
        WebViewEvent sendPrivacyFsmChange$lambda$24;
        WebViewEvent onAllowedPiiChange$lambda$26;
        switch (this.f3771a) {
            case 0:
                sendUserConsentChange$lambda$23 = WebViewAdPlayer.sendUserConsentChange$lambda$23(this.f3772b);
                return sendUserConsentChange$lambda$23;
            case 1:
                sendPrivacyFsmChange$lambda$24 = WebViewAdPlayer.sendPrivacyFsmChange$lambda$24(this.f3772b);
                return sendPrivacyFsmChange$lambda$24;
            default:
                onAllowedPiiChange$lambda$26 = WebViewAdPlayer.onAllowedPiiChange$lambda$26(this.f3772b);
                return onAllowedPiiChange$lambda$26;
        }
    }
}

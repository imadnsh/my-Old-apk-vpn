package p000;

import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.domain.adquality.AndroidUpdateAdQualitySessionToken;

/* renamed from: nb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7748nb implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f53333a;

    /* renamed from: b */
    public final /* synthetic */ String f53334b;

    public /* synthetic */ C7748nb(String str, int i) {
        this.f53333a = i;
        this.f53334b = str;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        String invoke$lambda$0;
        WebViewEvent onBroadcastEvent$lambda$25;
        switch (this.f53333a) {
            case 0:
                invoke$lambda$0 = AndroidUpdateAdQualitySessionToken.invoke$lambda$0(this.f53334b);
                return invoke$lambda$0;
            default:
                onBroadcastEvent$lambda$25 = WebViewAdPlayer.onBroadcastEvent$lambda$25(this.f53334b);
                return onBroadcastEvent$lambda$25;
        }
    }
}

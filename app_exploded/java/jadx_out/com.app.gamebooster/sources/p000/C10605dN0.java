package p000;

import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.LegacyShowUseCase;

/* renamed from: dN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10605dN0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f43319a;

    /* renamed from: b */
    public final /* synthetic */ Listeners f43320b;

    /* renamed from: c */
    public final /* synthetic */ String f43321c;

    public /* synthetic */ C10605dN0(Listeners listeners, String str, int i) {
        this.f43319a = i;
        this.f43320b = listeners;
        this.f43321c = str;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Ti2 showClicked$lambda$7;
        Ti2 showStarted$lambda$6;
        Ti2 bannerLeftApplication$lambda$4;
        Ti2 showReceivedReward$lambda$3;
        switch (this.f43319a) {
            case 0:
                showClicked$lambda$7 = LegacyShowUseCase.showClicked$lambda$7(this.f43320b, this.f43321c);
                return showClicked$lambda$7;
            case 1:
                showStarted$lambda$6 = LegacyShowUseCase.showStarted$lambda$6(this.f43320b, this.f43321c);
                return showStarted$lambda$6;
            case 2:
                bannerLeftApplication$lambda$4 = LegacyShowUseCase.bannerLeftApplication$lambda$4(this.f43320b, this.f43321c);
                return bannerLeftApplication$lambda$4;
            default:
                showReceivedReward$lambda$3 = LegacyShowUseCase.showReceivedReward$lambda$3(this.f43320b, this.f43321c);
                return showReceivedReward$lambda$3;
        }
    }
}

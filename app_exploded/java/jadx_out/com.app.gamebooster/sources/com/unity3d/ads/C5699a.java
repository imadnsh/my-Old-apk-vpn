package com.unity3d.ads;

import com.unity3d.ads.BannerAd$1$1;
import com.unity3d.ads.InterstitialAd$1$1;
import com.unity3d.ads.RewardedAd$1$1;
import com.unity3d.ads.RewardedOffersAd$1$1;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.unity3d.ads.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C5699a implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f41348a;

    /* renamed from: b */
    public final /* synthetic */ Object f41349b;

    public /* synthetic */ C5699a(Object obj, int i) {
        this.f41348a = i;
        this.f41349b = obj;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Ti2 emit$lambda$0;
        Ti2 emit$lambda$02;
        Ti2 emit$lambda$03;
        Ti2 emit$lambda$04;
        switch (this.f41348a) {
            case 0:
                emit$lambda$0 = BannerAd$1$1.C56872.emit$lambda$0((BannerAd) this.f41349b);
                return emit$lambda$0;
            case 1:
                emit$lambda$02 = InterstitialAd$1$1.C56902.emit$lambda$0((InterstitialAd) this.f41349b);
                return emit$lambda$02;
            case 2:
                emit$lambda$03 = RewardedAd$1$1.C56942.emit$lambda$0((RewardedAd) this.f41349b);
                return emit$lambda$03;
            default:
                emit$lambda$04 = RewardedOffersAd$1$1.C56972.emit$lambda$0((RewardedOffersAd) this.f41349b);
                return emit$lambda$04;
        }
    }
}

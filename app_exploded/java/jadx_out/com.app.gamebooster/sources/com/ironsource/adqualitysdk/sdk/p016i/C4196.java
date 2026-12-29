package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.پ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4196 extends AdListener implements InterfaceC4213 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4170 f32138;

    /* renamed from: ﾇ */
    public final C4293 f32139;

    /* renamed from: ﾒ */
    public final AdListener f32140;

    public C4196(C4170 c4170, AdListener adListener, C4293 c4293) {
        this.f32138 = c4170;
        this.f32140 = adListener;
        this.f32139 = c4293;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("YYmyhWNkEHtFn9CDflERVkyCjYl0\n", "IO3+7BAQdRU=\n"), new Object[0]);
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdClosed();
        }
    }

    public final void onAdFailedToLoad(int i) {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("jV01BEBkP16pS1cCXVE+dq1QFQhXRDV8o1gd\n", "zDl5bTMQWjA=\n"), Integer.valueOf(i));
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdFailedToLoad(i);
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("BHCPKCzN5uAgZu0uMfjnxyhksSQsyurhKw==\n", "RRTDQV+5g44=\n"), new Object[0]);
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdImpression();
        }
    }

    public final void onAdLeftApplication() {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("PsN1KHMcYoQa1RcubiljphrBTQBwGGuDHMZNKG8G\n", "f6c5QQBoB+o=\n"), new Object[0]);
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdLeftApplication();
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("L+JjDgrkpiwL9AEIF9GnDgHnSwId\n", "boYvZ3mQw0I=\n"), new Object[0]);
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdLoaded();
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("kV5eAndlZa21SDwEalBkjKBffA5g\n", "0DoSawQRAMM=\n"), new Object[0]);
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdOpened();
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdSwipeGestureClicked() {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("SRt7cxSRgg5tDRl1CaSDM38WR38ggJQUfQ1SWQuMhAttGw==\n", "CH83Gmfl52A=\n"), new Object[0]);
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdSwipeGestureClicked();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4213
    /* renamed from: ﾒ */
    public final Object mo20488() {
        return this.f32140;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f32138.m20649(this, this.f32139, StringFog.decrypt("1+2hl6iEqWrz+8ORtbGoQvfggZu/pKNI+eiJqbKEpEXyzJ+MtII=\n", "lont/tvwzAQ=\n"), loadAdError);
        AdListener adListener = this.f32140;
        if (adListener != null) {
            adListener.onAdFailedToLoad(loadAdError);
        }
    }
}

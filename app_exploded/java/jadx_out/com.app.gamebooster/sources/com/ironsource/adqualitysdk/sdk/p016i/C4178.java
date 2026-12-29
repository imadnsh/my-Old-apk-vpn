package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ث */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4178 extends FullScreenContentCallback implements InterfaceC4213 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4170 f32115;

    /* renamed from: ﾇ */
    public final C4293 f32116;

    /* renamed from: ﾒ */
    public final FullScreenContentCallback f32117;

    public C4178(C4170 c4170, FullScreenContentCallback fullScreenContentCallback, C4293 c4293) {
        this.f32115 = c4170;
        this.f32117 = fullScreenContentCallback;
        this.f32116 = c4293;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        this.f32115.m20649(this, this.f32116, StringFog.decrypt("It11i87qAEwBxlqI8/0XRxDreIvx6xNKD4Z2idztMUUNy3KC+Q==\n", "ZKgZ552Jcik=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f32117;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdClicked();
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        this.f32115.m20649(this, this.f32116, StringFog.decrypt("W1/WjiZqp4p4RPmNG32wgWlp244Za7SMdgTVjDRtkYZuR9ORBmyxqWhG1rEWe7CKc2nVjAFsu5s=\n", "HSq64nUJ1e8=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f32117;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdDismissedFullScreenContent();
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        this.f32115.m20649(this, this.f32116, StringFog.decrypt("LnKh8wnq2y0NaY7wNP3MJhxErPM268grAymi8Rvt7ykBa6j7Dub6IAdwi+o25forGmKo8RnmxzwN\nabk=\n", "aAfNn1qJqUg=\n"), adError);
        FullScreenContentCallback fullScreenContentCallback = this.f32117;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdFailedToShowFullScreenContent(adError);
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        this.f32115.m20649(this, this.f32116, StringFog.decrypt("gdswz87Ux62iwB/M88PQprPtPc/x1dSrrIAzzdzT/KW33DnQ7t7apg==\n", "x65co523tcg=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f32117;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdImpression();
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        this.f32115.m20649(this, this.f32116, StringFog.decrypt("bCS3SSZx4JVPP5hKG2b3nl4SukkZcPOTQX+0SzR2wZhFJr5BM2f+nHkyqUAQfNGfRCW+SwE=\n", "KlHbJXUSkvA=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f32117;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdShowedFullScreenContent();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4213
    /* renamed from: ﾒ */
    public final Object mo20488() {
        return this.f32117;
    }
}

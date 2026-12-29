package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ĺ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3922 extends AbstractC4765 implements MediaPlayer.OnCompletionListener {

    /* renamed from: ｋ */
    public static final String f31197 = StringFog.decrypt("/DwvG8CvRV7HOwMa4bZaT9Y8CQbpukpUwTMYG98=\n", "s1JsdK3fKTs=\n");

    /* renamed from: ﾇ */
    public final InterfaceC3924 f31198;

    public C3922(MediaPlayer.OnCompletionListener onCompletionListener, InterfaceC3924 interfaceC3924) {
        super(onCompletionListener);
        this.f31198 = interfaceC3924;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/ĺ;->onCompletion(Landroid/media/MediaPlayer;)V");
        CreativeInfoManager.onVideoCompleted(C5666h.f41167f, mediaPlayer, "media-player");
        m36802safedk__onCompletion_2d90a0e6dd76115c07301e7a340dd88b(mediaPlayer);
    }

    /* renamed from: safedk_ĺ_onCompletion_2d90a0e6dd76115c07301e7a340dd88b, reason: contains not printable characters */
    public void m36802safedk__onCompletion_2d90a0e6dd76115c07301e7a340dd88b(MediaPlayer p0) {
        try {
            this.f31198.mo20583(this, p0);
        } catch (Throwable th) {
            AbstractC4831.m21035(f31197, StringFog.decrypt("4U0DmF6ucz+EUiWVYOdpJcFRFIUM4XQSy1IBm0n6cz7K\n", "pD9x9yyOGlE=\n"), th, false);
        }
        Object obj = this.f34172;
        if (obj != null) {
            ((MediaPlayer.OnCompletionListener) obj).onCompletion(p0);
        }
    }
}

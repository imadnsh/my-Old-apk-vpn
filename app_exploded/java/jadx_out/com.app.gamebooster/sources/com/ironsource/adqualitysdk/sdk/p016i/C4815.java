package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺫ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4815 extends AbstractC4765 implements MediaPlayer.OnPreparedListener {

    /* renamed from: ｋ */
    public static final String f34277 = StringFog.decrypt("nXMfmFieJMm3eQODTpog1bdvC49egTfapnI9\n", "0h1P6j3uRbs=\n");

    /* renamed from: ﾇ */
    public final InterfaceC4838 f34278;

    public C4815(MediaPlayer.OnPreparedListener onPreparedListener, InterfaceC4838 interfaceC4838) {
        super(onPreparedListener);
        this.f34278 = interfaceC4838;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        try {
            this.f34278.mo20585(this, mediaPlayer);
        } catch (Throwable th) {
            AbstractC4831.m21035(f34277, StringFog.decrypt("kW0tBq4TMBT0cgsLkFoqDrFxOhv8XDcqpnovCK5WPQ==\n", "1B9fadwzWXo=\n"), th, false);
        }
        Object obj = this.f34172;
        if (obj != null) {
            ((MediaPlayer.OnPreparedListener) obj).onPrepared(mediaPlayer);
        }
    }
}

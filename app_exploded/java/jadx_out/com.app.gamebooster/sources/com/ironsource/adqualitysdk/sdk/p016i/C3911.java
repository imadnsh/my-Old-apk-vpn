package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ī */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3911 extends AbstractC4765 implements MediaPlayer.OnInfoListener {

    /* renamed from: ｋ */
    public static final String f31162 = StringFog.decrypt("wZi/eshdy2L9gpN6y0DDbu2ZhHXaXfU=\n", "jvb2FK4yhws=\n");

    /* renamed from: ﾇ */
    public final InterfaceC3913 f31163;

    public C3911(MediaPlayer.OnInfoListener onInfoListener, InterfaceC3913 interfaceC3913) {
        super(onInfoListener);
        this.f31163 = interfaceC3913;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            this.f31163.mo20584(this, mediaPlayer, i, i2);
        } catch (Throwable th) {
            AbstractC4831.m21035(f31162, StringFog.decrypt("Tw+F5lzbSfgqEKPrYpJT4m8TkvsOlE7fZBuY\n", "Cn33iS77IJY=\n"), th, false);
        }
        Object obj = this.f34172;
        if (obj != null) {
            return ((MediaPlayer.OnInfoListener) obj).onInfo(mediaPlayer, i, i2);
        }
        return false;
    }
}

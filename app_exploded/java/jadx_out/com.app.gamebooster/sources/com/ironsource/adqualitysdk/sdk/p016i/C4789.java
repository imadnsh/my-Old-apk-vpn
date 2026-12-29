package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﹹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4789 extends AbstractC4765 implements MediaPlayer.OnSeekCompleteListener {

    /* renamed from: ｋ */
    public static final String f34219 = StringFog.decrypt("g27DCKmpvp6hcPwIuKexmL909QOpsLmUr2/iDLitjw==\n", "zACQbczC/fE=\n");

    /* renamed from: ﾇ */
    public final InterfaceC4795 f34220;

    public C4789(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener, InterfaceC4795 interfaceC4795) {
        super(onSeekCompleteListener);
        this.f34220 = interfaceC4795;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        try {
            this.f34220.mo20582(this, mediaPlayer);
        } catch (Throwable th) {
            AbstractC4831.m21035(f34219, StringFog.decrypt("iXZozScIr8/saU7AGUG11alqf9B1R6jyqWFx4TpFts2pcH8=\n", "zAQaolUoxqE=\n"), th, false);
        }
        Object obj = this.f34172;
        if (obj != null) {
            ((MediaPlayer.OnSeekCompleteListener) obj).onSeekComplete(mediaPlayer);
        }
    }
}

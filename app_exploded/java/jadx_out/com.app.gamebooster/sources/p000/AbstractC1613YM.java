package p000;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.media3.common.util.Util;

/* renamed from: YM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1613YM {
    /* renamed from: a */
    public static C0982Oj m8594a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        int playbackOffloadSupport;
        playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return C0982Oj.f11069d;
        }
        C0917Nj c0917Nj = new C0917Nj();
        boolean z2 = Util.SDK_INT > 32 && playbackOffloadSupport == 2;
        c0917Nj.f10400a = true;
        c0917Nj.f10401b = z2;
        c0917Nj.f10402c = z;
        return c0917Nj.m5026a();
    }
}

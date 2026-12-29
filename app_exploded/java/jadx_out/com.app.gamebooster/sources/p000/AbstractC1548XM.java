package p000;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* renamed from: XM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1548XM {
    /* renamed from: a */
    public static C0982Oj m8198a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        boolean isOffloadedPlaybackSupported;
        isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes);
        if (!isOffloadedPlaybackSupported) {
            return C0982Oj.f11069d;
        }
        C0917Nj c0917Nj = new C0917Nj();
        c0917Nj.f10400a = true;
        c0917Nj.f10402c = z;
        return c0917Nj.m5026a();
    }
}

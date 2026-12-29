package p000;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.util.Assertions;

/* renamed from: Fj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0375Fj {
    /* renamed from: a */
    public static void m2339a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
        ((AudioManager) Assertions.checkNotNull((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
    }

    /* renamed from: b */
    public static void m2340b(Context context, AudioDeviceCallback audioDeviceCallback) {
        ((AudioManager) Assertions.checkNotNull((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
    }
}

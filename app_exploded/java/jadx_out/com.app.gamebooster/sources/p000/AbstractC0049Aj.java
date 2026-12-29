package p000;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: Aj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0049Aj {
    /* renamed from: a */
    private static AbstractC13622vs0 m273a() {
        C13459us0 c13459us0 = new C13459us0(4);
        c13459us0.m29209b(8, 7);
        int i = Util.SDK_INT;
        if (i >= 31) {
            c13459us0.m29209b(26, 27);
        }
        if (i >= 33) {
            c13459us0.m29208a(30);
        }
        return c13459us0.mo35004h();
    }

    /* renamed from: b */
    public static boolean m274b(AudioManager audioManager, C0650Jj c0650Jj) {
        AudioDeviceInfo[] devices = c0650Jj == null ? ((AudioManager) Assertions.checkNotNull(audioManager)).getDevices(2) : new AudioDeviceInfo[]{c0650Jj.f7362a};
        AbstractC13622vs0 m273a = m273a();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (m273a.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return true;
            }
        }
        return false;
    }
}

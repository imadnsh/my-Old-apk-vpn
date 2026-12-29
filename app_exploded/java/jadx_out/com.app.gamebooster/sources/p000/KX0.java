package p000;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class KX0 {
    /* renamed from: a */
    public static void m4147a(InterfaceC1571Xj interfaceC1571Xj, Object obj) {
        C0650Jj c0650Jj;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
        C7671mN c7671mN = (C7671mN) interfaceC1571Xj;
        if (audioDeviceInfo == null) {
            c0650Jj = null;
        } else {
            c7671mN.getClass();
            c0650Jj = new C0650Jj(audioDeviceInfo);
        }
        c7671mN.f52407c0 = c0650Jj;
        C0575Ij c0575Ij = c7671mN.f52438y;
        if (c0575Ij != null) {
            c0575Ij.m3657b(audioDeviceInfo);
        }
        AudioTrack audioTrack = c7671mN.f52436w;
        if (audioTrack != null) {
            AbstractC1948bN.m10642a(audioTrack, c7671mN.f52407c0);
        }
    }
}

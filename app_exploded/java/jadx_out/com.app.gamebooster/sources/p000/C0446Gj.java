package p000;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Util;

/* renamed from: Gj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0446Gj extends AudioDeviceCallback {

    /* renamed from: a */
    public final /* synthetic */ C0575Ij f5197a;

    public C0446Gj(C0575Ij c0575Ij) {
        this.f5197a = c0575Ij;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0575Ij c0575Ij = this.f5197a;
        c0575Ij.m3656a(C0310Ej.m1952c((Context) c0575Ij.f6550b, (AudioAttributes) c0575Ij.f6558j, (C0650Jj) c0575Ij.f6557i));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0575Ij c0575Ij = this.f5197a;
        if (Util.contains(audioDeviceInfoArr, (C0650Jj) c0575Ij.f6557i)) {
            c0575Ij.f6557i = null;
        }
        c0575Ij.m3656a(C0310Ej.m1952c((Context) c0575Ij.f6550b, (AudioAttributes) c0575Ij.f6558j, (C0650Jj) c0575Ij.f6557i));
    }
}

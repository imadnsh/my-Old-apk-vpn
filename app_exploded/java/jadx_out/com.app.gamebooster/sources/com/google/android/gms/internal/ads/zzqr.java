package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzqr extends AudioDeviceCallback {
    final /* synthetic */ zzqv zza;

    public /* synthetic */ zzqr(zzqv zzqvVar, byte[] bArr) {
        Objects.requireNonNull(zzqvVar);
        this.zza = zzqvVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.zza.zzi();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        String str = zzfq.zza;
        int length = audioDeviceInfoArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            zzqv zzqvVar = this.zza;
            if (Objects.equals(audioDeviceInfoArr[i], zzqvVar.zzj())) {
                zzqvVar.zzk(null);
                break;
            }
            i++;
        }
        this.zza.zzi();
    }
}

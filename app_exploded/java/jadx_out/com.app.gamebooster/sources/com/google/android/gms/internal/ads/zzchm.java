package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzchm implements Runnable {
    final /* synthetic */ MediaPlayer zza;
    final /* synthetic */ zzchv zzb;

    public zzchm(zzchv zzchvVar, MediaPlayer mediaPlayer) {
        this.zza = mediaPlayer;
        Objects.requireNonNull(zzchvVar);
        this.zzb = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zzb;
        zzchvVar.zzs(this.zza);
        if (zzchvVar.zzt() != null) {
            zzchvVar.zzt().zzb();
        }
    }
}

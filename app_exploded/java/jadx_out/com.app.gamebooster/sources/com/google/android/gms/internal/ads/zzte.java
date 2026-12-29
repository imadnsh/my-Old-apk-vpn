package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzte extends AudioTrack$StreamEventCallback {
    final /* synthetic */ zztg zza;

    public zzte(zztg zztgVar) {
        Objects.requireNonNull(zztgVar);
        this.zza = zztgVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        zzeg zzv = this.zza.zza.zzv();
        zzv.zze(-1, zztd.zza);
        zzv.zzf();
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        zzeg zzv = this.zza.zza.zzv();
        zzv.zze(-1, zztb.zza);
        zzv.zzf();
    }

    public final void onTearDown(AudioTrack audioTrack) {
        zzeg zzv = this.zza.zza.zzv();
        zzv.zze(-1, zztc.zza);
        zzv.zzf();
    }
}

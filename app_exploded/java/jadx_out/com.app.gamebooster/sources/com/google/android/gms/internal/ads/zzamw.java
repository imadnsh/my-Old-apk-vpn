package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzamw {
    public final zzane zza;
    public final zzanh zzb;
    public final zzaia zzc;
    public final zzaib zzd;
    public int zze;
    private final boolean zzf;
    private final boolean zzg;
    private zzv zzh;

    public zzamw(zzane zzaneVar, zzanh zzanhVar, zzaia zzaiaVar) {
        this.zza = zzaneVar;
        this.zzb = zzanhVar;
        this.zzc = zzaiaVar;
        this.zzf = zzaneVar.zzb == 2;
        this.zzg = Objects.equals(zzaneVar.zzg.zzp, "application/x-itut-t35");
        this.zzd = MimeTypes.AUDIO_TRUEHD.equals(zzaneVar.zzg.zzp) ? new zzaib() : null;
    }

    public final /* synthetic */ boolean zza() {
        return this.zzf;
    }

    public final /* synthetic */ boolean zzb() {
        return this.zzg;
    }

    public final /* synthetic */ zzv zzc() {
        return this.zzh;
    }

    public final /* synthetic */ void zzd(zzv zzvVar) {
        this.zzh = zzvVar;
    }
}

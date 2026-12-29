package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zztv {
    private final zzv zza;
    private final zzv zzb;
    private final int zzc;
    private final int zzd;
    private final zzrm zze;
    private final zzck zzf;
    private final zzbf zzg;
    private final Object zzh;

    private zztv(zzv zzvVar, zzv zzvVar2, int i, int i2, zzrm zzrmVar, zzck zzckVar, zzbf zzbfVar, Object obj) {
        this.zza = zzvVar;
        this.zzb = zzvVar2;
        this.zzc = i;
        this.zzd = i2;
        this.zze = zzrmVar;
        this.zzf = zzckVar;
        this.zzg = zzbfVar;
        this.zzh = obj;
    }

    public final /* synthetic */ zztv zza(zzrm zzrmVar) {
        return new zztv(this.zza, this.zzb, this.zzc, this.zzd, zzrmVar, this.zzf, this.zzg, this.zzh);
    }

    public final /* synthetic */ long zzb(long j) {
        return zzfq.zzu(j, this.zza.zzK);
    }

    public final /* synthetic */ long zzc(long j) {
        return zzfq.zzu(j, this.zze.zzb);
    }

    public final /* synthetic */ zzsg zzd() {
        zzrm zzrmVar = this.zze;
        return new zzsg(zzrmVar.zza, zzrmVar.zzb, zzrmVar.zzc, false, false, zzrmVar.zze);
    }

    public final /* synthetic */ boolean zze() {
        return Objects.equals(this.zza.zzp, MimeTypes.AUDIO_RAW);
    }

    public final /* synthetic */ zzv zzf() {
        return this.zza;
    }

    public final /* synthetic */ zzv zzg() {
        return this.zzb;
    }

    public final /* synthetic */ int zzh() {
        return this.zzc;
    }

    public final /* synthetic */ int zzi() {
        return this.zzd;
    }

    public final /* synthetic */ zzrm zzj() {
        return this.zze;
    }

    public final /* synthetic */ zzck zzk() {
        return this.zzf;
    }

    public final /* synthetic */ zzbf zzl() {
        return this.zzg;
    }

    public final /* synthetic */ Object zzm() {
        return this.zzh;
    }

    public /* synthetic */ zztv(zzv zzvVar, zzv zzvVar2, int i, int i2, zzrm zzrmVar, zzck zzckVar, zzbf zzbfVar, Object obj, byte[] bArr) {
        this(zzvVar, zzvVar2, i, i2, zzrmVar, zzckVar, zzbfVar, obj);
    }
}

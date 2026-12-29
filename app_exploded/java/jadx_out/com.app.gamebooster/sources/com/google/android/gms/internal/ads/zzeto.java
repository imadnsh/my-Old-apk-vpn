package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeto extends com.google.android.gms.ads.internal.client.zzbp {
    final zzfmi zza;
    final zzdrn zzb;
    private final Context zzc;
    private final zzcoo zzd;
    private com.google.android.gms.ads.internal.client.zzbh zze;

    public zzeto(zzcoo zzcooVar, Context context, String str) {
        zzfmi zzfmiVar = new zzfmi();
        this.zza = zzfmiVar;
        this.zzb = new zzdrn();
        this.zzd = zzcooVar;
        zzfmiVar.zzg(str);
        this.zzc = context;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final com.google.android.gms.ads.internal.client.zzbn zze() {
        zzdro zzg = this.zzb.zzg();
        ArrayList zzh = zzg.zzh();
        zzfmi zzfmiVar = this.zza;
        zzfmiVar.zzm(zzh);
        zzfmiVar.zzn(zzg.zzi());
        if (zzfmiVar.zzf() == null) {
            zzfmiVar.zzc(com.google.android.gms.ads.internal.client.zzr.zzb());
        }
        return new zzetp(this.zzc, this.zzd, zzfmiVar, zzg, this.zze);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzf(com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
        this.zze = zzbhVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzg(zzbob zzbobVar) {
        this.zzb.zzb(zzbobVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzh(zzboe zzboeVar) {
        this.zzb.zza(zzboeVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzi(String str, zzbok zzbokVar, zzboh zzbohVar) {
        this.zzb.zzf(str, zzbokVar, zzbohVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzj(zzbmv zzbmvVar) {
        this.zza.zzo(zzbmvVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzk(zzboo zzbooVar, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        this.zzb.zzd(zzbooVar);
        this.zza.zzc(zzrVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzl(PublisherAdViewOptions publisherAdViewOptions) {
        this.zza.zzr(publisherAdViewOptions);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzm(zzbor zzborVar) {
        this.zzb.zzc(zzborVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzn(zzbtf zzbtfVar) {
        this.zza.zzq(zzbtfVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzo(zzbto zzbtoVar) {
        this.zzb.zze(zzbtoVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzp(AdManagerAdViewOptions adManagerAdViewOptions) {
        this.zza.zzs(adManagerAdViewOptions);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbq
    public final void zzq(com.google.android.gms.ads.internal.client.zzcp zzcpVar) {
        this.zza.zzab(zzcpVar);
    }
}

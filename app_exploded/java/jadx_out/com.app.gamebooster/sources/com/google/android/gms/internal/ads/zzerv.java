package com.google.android.gms.internal.ads;

import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzerv extends zzcdd {
    final /* synthetic */ zzdgn zza;
    final /* synthetic */ zzdea zzb;
    final /* synthetic */ zzdfj zzc;
    final /* synthetic */ zzdms zzd;

    public zzerv(zzerw zzerwVar, zzdgn zzdgnVar, zzdea zzdeaVar, zzdfj zzdfjVar, zzdms zzdmsVar) {
        this.zza = zzdgnVar;
        this.zzb = zzdeaVar;
        this.zzc = zzdfjVar;
        this.zzd = zzdmsVar;
        Objects.requireNonNull(zzerwVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zze(IObjectWrapper iObjectWrapper) {
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzf(IObjectWrapper iObjectWrapper, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzg(IObjectWrapper iObjectWrapper) {
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzh(IObjectWrapper iObjectWrapper) {
        this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzi(IObjectWrapper iObjectWrapper) {
        this.zzd.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzj(IObjectWrapper iObjectWrapper) {
        this.zza.zzdX(4);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzk(IObjectWrapper iObjectWrapper, zzcdf zzcdfVar) {
        this.zzd.zzb(zzcdfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzl(IObjectWrapper iObjectWrapper) {
        this.zzb.onAdClicked();
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzm(IObjectWrapper iObjectWrapper, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzn(IObjectWrapper iObjectWrapper) {
        this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzo(IObjectWrapper iObjectWrapper) {
        this.zzc.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzcde
    public final void zzp(IObjectWrapper iObjectWrapper) {
        this.zzd.zzb(null);
    }
}

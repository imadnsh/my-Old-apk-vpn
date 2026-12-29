package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzddh {
    private final zzfqv zza;
    private final VersionInfoParcel zzb;
    private final ApplicationInfo zzc;
    private final String zzd;
    private final List zze;
    private final PackageInfo zzf;
    private final zzioz zzg;
    private final String zzh;
    private final zzfdy zzi;
    private final com.google.android.gms.ads.internal.util.zzg zzj;
    private final zzfmj zzk;
    private final zzdjv zzl;

    public zzddh(zzfqv zzfqvVar, VersionInfoParcel versionInfoParcel, ApplicationInfo applicationInfo, String str, List list, PackageInfo packageInfo, zzioz zziozVar, com.google.android.gms.ads.internal.util.zzg zzgVar, String str2, zzfdy zzfdyVar, zzfmj zzfmjVar, zzdjv zzdjvVar) {
        this.zza = zzfqvVar;
        this.zzb = versionInfoParcel;
        this.zzc = applicationInfo;
        this.zzd = str;
        this.zze = list;
        this.zzf = packageInfo;
        this.zzg = zziozVar;
        this.zzh = str2;
        this.zzi = zzfdyVar;
        this.zzj = zzgVar;
        this.zzk = zzfmjVar;
        this.zzl = zzdjvVar;
    }

    public final ListenableFuture zza(Bundle bundle) {
        this.zzl.zza();
        zzfqp zzfqpVar = zzfqp.SIGNALS;
        zzfqv zzfqvVar = this.zza;
        Objects.requireNonNull(zzfqvVar);
        return zzfqg.zza(this.zzi.zza(new Bundle(), bundle), zzfqpVar, zzfqvVar).zzi();
    }

    public final ListenableFuture zzb() {
        final Bundle bundle = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue()) {
            Bundle bundle2 = this.zzk.zzt;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        final ListenableFuture zza = zza(bundle);
        return this.zza.zzb(zzfqp.REQUEST_PARCEL, zza, (ListenableFuture) this.zzg.zzb()).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzddg
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzddh.this.zzc(zza, bundle);
            }
        }).zzi();
    }

    public final /* synthetic */ zzcch zzc(ListenableFuture listenableFuture, Bundle bundle) {
        Bundle bundle2 = (Bundle) listenableFuture.get();
        String str = (String) ((ListenableFuture) this.zzg.zzb()).get();
        boolean z = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzik)).booleanValue() && this.zzj.zzx()) {
            z = true;
        }
        boolean z2 = z;
        String str2 = this.zzh;
        PackageInfo packageInfo = this.zzf;
        List list = this.zze;
        String str3 = this.zzd;
        return new zzcch(bundle2, this.zzb, this.zzc, str3, list, packageInfo, str, str2, null, null, z2, this.zzk.zza(), bundle);
    }
}

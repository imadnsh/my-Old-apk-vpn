package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzegs implements zzhed {
    final /* synthetic */ zzegv zza;

    public zzegs(zzegv zzegvVar) {
        Objects.requireNonNull(zzegvVar);
        this.zza = zzegvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        Pattern pattern;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
            String message = th.getMessage();
            pattern = zzegv.zzh;
            Matcher matcher = pattern.matcher(message);
            if (matcher.matches()) {
                String group = matcher.group(1);
                zzegv zzegvVar = this.zza;
                zzegvVar.zzc().zzc(Integer.parseInt(group));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfmb zzfmbVar = (zzfmb) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
            zzegv zzegvVar = this.zza;
            zzflt zzfltVar = zzfmbVar.zzb.zzb;
            zzegvVar.zzc().zzc(zzfltVar.zzf);
            zzegvVar.zzc().zze(zzfltVar.zzg);
        }
    }
}

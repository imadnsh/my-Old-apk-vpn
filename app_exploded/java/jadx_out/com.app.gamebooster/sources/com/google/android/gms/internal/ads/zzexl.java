package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzexl implements zzfdv {
    final Context zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;
    private final zzdao zze;
    private final zzfnr zzf;
    private final zzfmj zzg;
    private final com.google.android.gms.ads.internal.util.zzg zzh = com.google.android.gms.ads.internal.zzt.zzh().zzp();
    private final zzear zzi;
    private final zzdbc zzj;

    public zzexl(Context context, String str, String str2, zzdao zzdaoVar, zzfnr zzfnrVar, zzfmj zzfmjVar, zzear zzearVar, zzdbc zzdbcVar, long j) {
        this.zza = context;
        this.zzb = str;
        this.zzc = str2;
        this.zze = zzdaoVar;
        this.zzf = zzfnrVar;
        this.zzg = zzfmjVar;
        this.zzi = zzearVar;
        this.zzj = zzdbcVar;
        this.zzd = j;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        Bundle bundle = new Bundle();
        zzear zzearVar = this.zzi;
        Map zzc = zzearVar.zzc();
        String str = this.zzb;
        zzc.put("seq_num", str);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue()) {
            zzearVar.zzd("tsacc", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zzd));
            com.google.android.gms.ads.internal.zzt.zzc();
            zzearVar.zzd("foreground", true != com.google.android.gms.ads.internal.util.zzs.zzJ(this.zza) ? "1" : "0");
        }
        zzdao zzdaoVar = this.zze;
        zzfmj zzfmjVar = this.zzg;
        zzdaoVar.zzi(zzfmjVar.zzd);
        bundle.putAll(this.zzf.zzc());
        return zzheh.zza(new zzexm(this.zza, bundle, str, this.zzc, this.zzh, zzfmjVar.zzg, this.zzj));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 12;
    }
}

package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.internal.ads.zzbiw;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzela implements zzfqw {
    private final zzeko zza;
    private final zzeks zzb;

    public zzela(zzeko zzekoVar, zzeks zzeksVar) {
        this.zza = zzekoVar;
        this.zzb = zzeksVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdM(zzfqp zzfqpVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdN(zzfqp zzfqpVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
            if (zzfqp.RENDERER == zzfqpVar) {
                this.zza.zzg(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime());
                return;
            }
            if (zzfqp.PRELOADED_LOADER == zzfqpVar || zzfqp.SERVER_TRANSACTION == zzfqpVar) {
                zzeko zzekoVar = this.zza;
                zzekoVar.zza(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime());
                final zzeks zzeksVar = this.zzb;
                final long zzb = zzekoVar.zzb();
                zzeksVar.zza.zza(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzekr
                    @Override // com.google.android.gms.internal.ads.zzfpv
                    public final /* synthetic */ Object zza(Object obj) {
                        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                        if (zzeks.this.zzf()) {
                            return null;
                        }
                        long j = zzb;
                        zzbiw.zzaf.zza.C8618zza zzz = zzbiw.zzaf.zza.zzz();
                        zzz.zzad(j);
                        byte[] zzaN = zzz.zzbu().zzaN();
                        zzekz.zzf(sQLiteDatabase, false, false);
                        zzekz.zze(sQLiteDatabase, j, zzaN);
                        return null;
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdO(zzfqp zzfqpVar, String str, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue() && zzfqp.RENDERER == zzfqpVar) {
            zzeko zzekoVar = this.zza;
            if (zzekoVar.zzh() != 0) {
                zzekoVar.zzi(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzekoVar.zzh());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdP(zzfqp zzfqpVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue() && zzfqp.RENDERER == zzfqpVar) {
            zzeko zzekoVar = this.zza;
            if (zzekoVar.zzh() != 0) {
                zzekoVar.zzi(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzekoVar.zzh());
            }
        }
    }
}

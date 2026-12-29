package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeiy {
    private final Context zza;
    private final zzher zzb;
    private final zzher zzc;
    private final zzioz zzd;
    private final VersionInfoParcel zze;
    private final zzeiu zzf;
    private final zzeaw zzg;

    public zzeiy(Context context, zzher zzherVar, zzher zzherVar2, zzioz zziozVar, VersionInfoParcel versionInfoParcel, zzeiu zzeiuVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = zzherVar;
        this.zzc = zzherVar2;
        this.zzd = zziozVar;
        this.zze = versionInfoParcel;
        this.zzf = zzeiuVar;
        this.zzg = zzeawVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zze, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzc() {
        try {
            ((zzejt) this.zzd.zzb()).zzi(this.zze.afmaVersion);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqf)).booleanValue()) {
                zzeav zza = this.zzg.zza();
                zza.zzc("action", "ptard");
                zza.zzc("ptard", "l");
                zza.zzd();
            }
        } catch (RemoteException | NullPointerException e) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqg)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "Preconnect Local");
            }
        }
    }

    public final void zza() {
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(this.zza.getPackageName())) {
            this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeiw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeiy.this.zzb();
                }
            });
            return;
        }
        zzeiv zzeivVar = new zzeiv(this);
        zzeja zzb = this.zzf.zzb();
        zzb.zzb(zzeivVar);
        final zzehi zza = zzb.zza().zza();
        zzher zzherVar = this.zzb;
        Objects.requireNonNull(zza);
        zzherVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeix
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzehi.this.zza();
            }
        });
    }

    public final /* synthetic */ zzeaw zzd() {
        return this.zzg;
    }
}

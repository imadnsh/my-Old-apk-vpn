package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfrw implements Runnable {
    public static Boolean zzb;
    private final Context zze;
    private final VersionInfoParcel zzf;
    private int zzi;
    private final zzdyk zzj;
    private final List zzk;
    private final zzcol zzl;
    private final zzccp zzn;
    public static final Object zza = new Object();
    private static final Object zzc = new Object();
    private static final Object zzd = new Object();
    private final zzfsa zzg = zzfsd.zzb();
    private String zzh = "";
    private boolean zzm = false;

    public zzfrw(Context context, VersionInfoParcel versionInfoParcel, zzdyk zzdykVar, zzejy zzejyVar, zzccp zzccpVar, zzcol zzcolVar) {
        this.zze = context;
        this.zzf = versionInfoParcel;
        this.zzj = zzdykVar;
        this.zzn = zzccpVar;
        this.zzl = zzcolVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkr)).booleanValue()) {
            this.zzk = com.google.android.gms.ads.internal.util.zzs.zzj();
        } else {
            this.zzk = zzgzb.zzi();
        }
    }

    public static boolean zza() {
        boolean booleanValue;
        synchronized (zza) {
            try {
                if (zzb == null) {
                    if (((Boolean) zzbll.zzb.zze()).booleanValue()) {
                        zzb = Boolean.valueOf(Math.random() < ((Double) zzbll.zza.zze()).doubleValue());
                    } else {
                        zzb = Boolean.FALSE;
                    }
                }
                booleanValue = zzb.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return booleanValue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] zzaN;
        if (zza()) {
            Object obj = zzc;
            synchronized (obj) {
                try {
                    if (this.zzg.zza() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            zzfsa zzfsaVar = this.zzg;
                            zzaN = ((zzfsd) zzfsaVar.zzbu()).zzaN();
                            zzfsaVar.zzc();
                        }
                        new zzejx(this.zze, this.zzf.afmaVersion, this.zzn, Binder.getCallingUid(), null).zza(new zzejv((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkl), 60000, new HashMap(), zzaN, CommonGatewayClient.HEADER_PROTOBUF, false));
                    } catch (Exception e) {
                        if ((e instanceof zzefo) && ((zzefo) e).zza() == 3) {
                            return;
                        }
                        com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "CuiMonitor.sendCuiPing");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void zzb(final zzfrm zzfrmVar) {
        zzcgv.zza.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfrv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfrw.this.zzc(zzfrmVar);
            }
        });
    }

    public final /* synthetic */ void zzc(zzfrm zzfrmVar) {
        synchronized (zzd) {
            try {
                if (!this.zzm) {
                    this.zzm = true;
                    if (zza()) {
                        try {
                            com.google.android.gms.ads.internal.zzt.zzc();
                            this.zzh = com.google.android.gms.ads.internal.util.zzs.zzr(this.zze);
                        } catch (RemoteException | RuntimeException e) {
                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CuiMonitor.gettingAppIdFromManifest");
                        }
                        this.zzi = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zze);
                        int intValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkm)).intValue();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznL)).booleanValue()) {
                            long j = intValue;
                            zzcgv.zzd.scheduleWithFixedDelay(this, j, j, TimeUnit.MILLISECONDS);
                        } else {
                            long j2 = intValue;
                            zzcgv.zzd.scheduleAtFixedRate(this, j2, j2, TimeUnit.MILLISECONDS);
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue()) {
                            this.zzl.zza();
                        }
                    }
                }
            } finally {
            }
        }
        if (zza() && zzfrmVar != null) {
            synchronized (zzc) {
                try {
                    zzfsa zzfsaVar = this.zzg;
                    if (zzfsaVar.zza() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkn)).intValue()) {
                        return;
                    }
                    zzfrx zza2 = zzfrz.zza();
                    zza2.zzv(zzfrmVar.zzm());
                    zza2.zza(zzfrmVar.zzb());
                    zza2.zzb(zzfrmVar.zza());
                    zza2.zzw(3);
                    zza2.zzd(this.zzf.afmaVersion);
                    zza2.zze(this.zzh);
                    zza2.zzf(Build.VERSION.RELEASE);
                    zza2.zzg(Build.VERSION.SDK_INT);
                    zza2.zzx(zzfrmVar.zzo());
                    zza2.zzi(zzfrmVar.zzc());
                    zza2.zzj(this.zzi);
                    zza2.zzy(zzfrmVar.zzn());
                    zza2.zzk(zzfrmVar.zzd());
                    zza2.zzl(zzfrmVar.zze());
                    zza2.zzm(zzfrmVar.zzf());
                    zza2.zzn(this.zzj.zzd(zzfrmVar.zzf()));
                    zza2.zzo(zzfrmVar.zzg());
                    zza2.zzs(zzfrmVar.zzh());
                    zza2.zzr(zzfrmVar.zzk());
                    zza2.zzp(zzfrmVar.zzi());
                    zza2.zzq(zzfrmVar.zzj());
                    zza2.zzc(zzfrmVar.zzl());
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkr)).booleanValue()) {
                        zza2.zzh(this.zzk);
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue()) {
                        zzcol zzcolVar = this.zzl;
                        zzikj zzd2 = zzcolVar.zzd();
                        String zzc2 = zzcolVar.zzc();
                        if (zzd2 != null) {
                            zza2.zzt(zzd2);
                        }
                        if (zzc2 != null) {
                            zza2.zzu(zzc2);
                        }
                    }
                    zzfsb zza3 = zzfsc.zza();
                    zza3.zza(zza2);
                    zzfsaVar.zzb(zza3);
                } finally {
                }
            }
        }
    }
}

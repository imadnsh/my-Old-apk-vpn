package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcgh {
    private final Object zza = new Object();
    private final com.google.android.gms.ads.internal.util.zzj zzb;
    private final zzcgm zzc;
    private boolean zzd;
    private Context zze;
    private VersionInfoParcel zzf;
    private String zzg;
    private zzbjw zzh;
    private zzeaw zzi;
    private Boolean zzj;
    private final AtomicInteger zzk;
    private final AtomicInteger zzl;
    private final zzcgg zzm;
    private final Object zzn;
    private ListenableFuture zzo;
    private final AtomicBoolean zzp;
    private final AtomicBoolean zzq;

    public zzcgh() {
        com.google.android.gms.ads.internal.util.zzj zzjVar = new com.google.android.gms.ads.internal.util.zzj();
        this.zzb = zzjVar;
        this.zzc = new zzcgm(com.google.android.gms.ads.internal.client.zzay.zzf(), zzjVar);
        this.zzd = false;
        this.zzh = null;
        this.zzi = null;
        this.zzj = null;
        this.zzk = new AtomicInteger(0);
        this.zzl = new AtomicInteger(0);
        this.zzm = new zzcgg(null);
        this.zzn = new Object();
        this.zzp = new AtomicBoolean();
        this.zzq = new AtomicBoolean(false);
    }

    public final /* synthetic */ Context zzA() {
        return this.zze;
    }

    public final /* synthetic */ VersionInfoParcel zzB() {
        return this.zzf;
    }

    public final /* synthetic */ zzbjw zzC() {
        return this.zzh;
    }

    public final /* synthetic */ AtomicBoolean zzD() {
        return this.zzp;
    }

    public final zzbjw zza() {
        zzbjw zzbjwVar;
        synchronized (this.zza) {
            zzbjwVar = this.zzh;
        }
        return zzbjwVar;
    }

    public final void zzb(Boolean bool) {
        synchronized (this.zza) {
            this.zzj = bool;
        }
    }

    public final Boolean zzc() {
        Boolean bool;
        synchronized (this.zza) {
            bool = this.zzj;
        }
        return bool;
    }

    public final void zzd() {
        this.zzm.zza();
    }

    public final boolean zze(boolean z) {
        return this.zzq.getAndSet(true);
    }

    public final void zzf(Context context, VersionInfoParcel versionInfoParcel, zzeaw zzeawVar) {
        zzbjw zzbjwVar;
        synchronized (this.zza) {
            try {
                if (!this.zzd) {
                    this.zze = context.getApplicationContext();
                    this.zzf = versionInfoParcel;
                    com.google.android.gms.ads.internal.zzt.zzg().zzb(this.zzc);
                    this.zzb.zza(this.zze);
                    zzcbc.zzb(this.zze, this.zzf);
                    this.zzi = zzeawVar;
                    com.google.android.gms.ads.internal.zzt.zzm();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcQ)).booleanValue()) {
                        zzbjwVar = new zzbjw();
                    } else {
                        com.google.android.gms.ads.internal.util.zze.zza("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                        zzbjwVar = null;
                    }
                    this.zzh = zzbjwVar;
                    if (zzbjwVar != null) {
                        zzcgy.zza(new zzcgd(this).zzb(), "AppState.registerCsiReporter", zzcgv.zzh);
                    }
                    Context context2 = this.zze;
                    if (PlatformVersion.isAtLeastO()) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjU)).booleanValue()) {
                            try {
                                ((ConnectivityManager) context2.getSystemService("connectivity")).registerDefaultNetworkCallback(new zzcge(this));
                            } catch (RuntimeException e) {
                                int i = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to register network callback", e);
                                this.zzp.set(true);
                            }
                        }
                    }
                    this.zzd = true;
                    zzr();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpV)).booleanValue()) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzc().zze(context, versionInfoParcel.afmaVersion);
    }

    public final Resources zzg() {
        if (this.zzf.isClientJar) {
            return this.zze.getResources();
        }
        try {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmG)).booleanValue()) {
                return com.google.android.gms.ads.internal.util.client.zzs.zzb(this.zze).getResources();
            }
            com.google.android.gms.ads.internal.util.client.zzs.zzb(this.zze).getResources();
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot load resource from dynamite apk or local jar", e);
            return null;
        }
    }

    public final void zzh(Throwable th, String str) {
        zzcbc.zzb(this.zze, this.zzf).zzh(th, str);
    }

    public final void zzi(Throwable th, String str) {
        zzcbc.zzb(this.zze, this.zzf).zzi(th, str, ((Double) zzbmb.zzf.zze()).floatValue());
    }

    public final void zzj(Throwable th, String str) {
        zzcbc.zzd(this.zze, this.zzf).zzh(th, str);
    }

    public final void zzk() {
        this.zzk.incrementAndGet();
    }

    public final void zzl() {
        this.zzk.decrementAndGet();
    }

    public final int zzm() {
        return this.zzk.get();
    }

    public final void zzn() {
        this.zzl.incrementAndGet();
    }

    public final int zzo() {
        return this.zzl.get();
    }

    public final com.google.android.gms.ads.internal.util.zzg zzp() {
        com.google.android.gms.ads.internal.util.zzj zzjVar;
        synchronized (this.zza) {
            zzjVar = this.zzb;
        }
        return zzjVar;
    }

    public final Context zzq() {
        return this.zze;
    }

    public final ListenableFuture zzr() {
        if (this.zze != null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzea)).booleanValue()) {
                synchronized (this.zzn) {
                    try {
                        ListenableFuture listenableFuture = this.zzo;
                        if (listenableFuture != null) {
                            return listenableFuture;
                        }
                        ListenableFuture submit = zzcgv.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzcgf
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return zzcgh.this.zzy();
                            }
                        });
                        this.zzo = submit;
                        return submit;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return zzheh.zza(new ArrayList());
    }

    public final zzcgm zzs() {
        return this.zzc;
    }

    public final boolean zzt(Context context) {
        if (PlatformVersion.isAtLeastO()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjU)).booleanValue()) {
                return this.zzp.get();
            }
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void zzu(String str) {
        this.zzg = str;
    }

    public final String zzv() {
        return this.zzg;
    }

    public final zzeaw zzw() {
        return this.zzi;
    }

    public final ActivityManager.MemoryInfo zzx() {
        return com.google.android.gms.ads.internal.util.client.zzf.zze(this.zze);
    }

    public final /* synthetic */ ArrayList zzy() {
        Context zza = zzccr.zza(this.zze);
        ArrayList arrayList = new ArrayList();
        try {
            PackageInfo packageInfo = Wrappers.packageManager(zza).getPackageInfo(zza.getApplicationInfo().packageName, 4096);
            if (packageInfo.requestedPermissions != null && packageInfo.requestedPermissionsFlags != null) {
                int i = 0;
                while (true) {
                    String[] strArr = packageInfo.requestedPermissions;
                    if (i >= strArr.length) {
                        break;
                    }
                    if ((packageInfo.requestedPermissionsFlags[i] & 2) != 0) {
                        arrayList.add(strArr[i]);
                    }
                    i++;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return arrayList;
    }

    public final /* synthetic */ Object zzz() {
        return this.zza;
    }
}

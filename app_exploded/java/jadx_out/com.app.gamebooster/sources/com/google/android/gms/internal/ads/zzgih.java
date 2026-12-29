package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzgih implements zzgic, zzghy, zzgin {
    private static final zzbej zza;
    private final Context zzb;
    private final zzghg zzc;
    private final ExecutorService zzd;
    private final zzggz zze;
    private final boolean zzf;
    private final String zzg;
    private final long zzh;
    private final long zzi;
    private final double zzj;
    private final String zzk;
    private final long zzl;
    private final AtomicBoolean zzm = new AtomicBoolean(false);
    private final Object zzn = new Object();
    private final Object zzo = new Object();
    private final Object zzp = new Object();
    private final zzaxm zzq = zzaxn.zza();
    private final List zzr = new ArrayList();
    private boolean zzs = false;
    private final HashMap zzt = new HashMap();
    private final int zzu;

    static {
        zzbei zza2 = zzbej.zza();
        zza2.zza(17);
        zza = (zzbej) zza2.zzbu();
    }

    public zzgih(Context context, zzghg zzghgVar, ExecutorService executorService, zzggz zzggzVar, Random random, String str, long j, long j2, double d, String str2, int i, long j3) {
        this.zzb = context;
        this.zzc = zzghgVar;
        this.zzd = executorService;
        this.zze = zzggzVar;
        this.zzg = str;
        this.zzh = j;
        this.zzi = j2;
        this.zzj = d;
        this.zzk = str2;
        this.zzu = i;
        this.zzl = j3;
        this.zzf = random.nextDouble() < d;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final ListenableFuture zza() {
        return zzheh.zze(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgif
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgih.this.zzg();
            }
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzgic
    public final void zzb(int i, long j, Throwable th, String str) {
        long longValue;
        if (this.zzf) {
            synchronized (this.zzo) {
                try {
                    List list = this.zzr;
                    synchronized (this.zzp) {
                        try {
                            HashMap hashMap = this.zzt;
                            Integer valueOf = Integer.valueOf(i);
                            Long l = (Long) hashMap.get(valueOf);
                            if (l == null) {
                                l = 0L;
                            }
                            longValue = 1 + l.longValue();
                            hashMap.put(valueOf, Long.valueOf(longValue));
                        } finally {
                        }
                    }
                    list.add(new zzgie(i, j, th, str, longValue));
                    if (!this.zzs) {
                        this.zzs = true;
                        this.zzc.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgig
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzgih.this.zze();
                            }
                        }, this.zzi);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgin
    public final void zzc(zzgim zzgimVar) {
        synchronized (this.zzn) {
            this.zzq.zzj(zzgimVar.zza());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgin
    public final void zzd(List list) {
        synchronized (this.zzn) {
            this.zzq.zzm(list);
        }
    }

    public final void zze() {
        zzaxm zzaxmVar;
        zzgzb zzp;
        String str;
        synchronized (this.zzn) {
            zzaxmVar = (zzaxm) this.zzq.clone();
        }
        synchronized (this.zzo) {
            List list = this.zzr;
            zzp = zzgzb.zzp(list);
            list.clear();
            this.zzs = false;
        }
        int size = zzp.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            zzgie zzgieVar = (zzgie) zzp.get(i);
            if (i2 >= this.zzh) {
                zzf((zzaxn) zzaxmVar.zzbu());
                zzaxmVar.zzb();
                i2 = 0;
            }
            zzaye zza2 = zzayf.zza();
            zza2.zza(zzgieVar.zza);
            zza2.zzb(zzgieVar.zzb);
            zza2.zze(zzgieVar.zze);
            String str2 = zzgieVar.zzd;
            if (str2 != null) {
                zza2.zzf(str2);
            }
            Throwable th = zzgieVar.zzc;
            zza2.zzg(th == null ? 2 : 3);
            if (th != null) {
                zza2.zzc(th.getClass().getName());
                try {
                    StringWriter stringWriter = new StringWriter();
                    try {
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        try {
                            th.printStackTrace(printWriter);
                            str = stringWriter.toString();
                            printWriter.close();
                            stringWriter.close();
                        } catch (Throwable th2) {
                            try {
                                printWriter.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            stringWriter.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (IOException unused) {
                    str = "";
                }
                zza2.zzd(str);
            }
            zzaxmVar.zza((zzayf) zza2.zzbu());
            i++;
            i2++;
        }
        if (i2 > 0) {
            zzf((zzaxn) zzaxmVar.zzbu());
            zzaxmVar.zzb();
        }
    }

    public final void zzf(zzaxn zzaxnVar) {
        try {
            zzbeq zza2 = zzber.zza();
            zza2.zzb(zza);
            zzbeo zza3 = zzbep.zza();
            zza3.zza(zzaxnVar);
            zza2.zza((zzbep) zza3.zzbu());
            this.zze.zzb(this.zzg, ((zzber) zza2.zzbu()).zzaN(), CommonGatewayClient.HEADER_PROTOBUF);
        } catch (RuntimeException unused) {
        }
    }

    public final /* synthetic */ void zzg() {
        int i;
        if (!this.zzf || this.zzm.getAndSet(true)) {
            return;
        }
        Context context = this.zzb;
        String str = this.zzk;
        int i2 = this.zzu;
        double d = this.zzj;
        long j = this.zzl;
        Locale locale = Locale.getDefault();
        int zzb = zzbew.zzb(zzgfw.zza(i2));
        zzaxm zza2 = zzaxn.zza();
        zza2.zzc(Build.VERSION.SDK_INT);
        zza2.zzd(Build.MODEL);
        zza2.zze(locale.getLanguage());
        zza2.zzf(locale.getCountry());
        zza2.zzi(str);
        zza2.zzo(zzb);
        zza2.zzp(3);
        zza2.zzg(context.getPackageName());
        zza2.zzl(j);
        if (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            zza2.zzk(Math.round(1.0d / d));
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            zza2.zzh(packageManager.getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception unused) {
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                i = 5;
            } else if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                i = 4;
            } else if (packageManager.hasSystemFeature("android.hardware.type.pc")) {
                i = 7;
            } else {
                UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
                i = (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? 2 : 6;
            }
            zza2.zzn(i);
        } catch (RuntimeException unused2) {
        }
        zzaxn zzaxnVar = (zzaxn) zza2.zzbu();
        synchronized (this.zzn) {
            this.zzq.zzbo(zzaxnVar);
        }
    }
}

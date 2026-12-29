package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqv implements zzhdo {
    private final zzfqv zza;
    private final zzdee zzb;
    private final zzftt zzc;
    private final zzftx zzd;
    private final Executor zze;
    private final ScheduledExecutorService zzf;
    private final zzczb zzg;
    private final zzeqo zzh;
    private final zzeni zzi;
    private final Context zzj;
    private final zzfrt zzk;
    private final zzepy zzl;
    private final zzear zzm;

    public zzeqv(Context context, zzfqv zzfqvVar, zzeqo zzeqoVar, zzdee zzdeeVar, zzftt zzfttVar, zzftx zzftxVar, zzczb zzczbVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzeni zzeniVar, zzfrt zzfrtVar, zzepy zzepyVar, zzear zzearVar) {
        this.zzj = context;
        this.zza = zzfqvVar;
        this.zzh = zzeqoVar;
        this.zzb = zzdeeVar;
        this.zzc = zzfttVar;
        this.zzd = zzftxVar;
        this.zzg = zzczbVar;
        this.zze = executor;
        this.zzf = scheduledExecutorService;
        this.zzi = zzeniVar;
        this.zzk = zzfrtVar;
        this.zzl = zzepyVar;
        this.zzm = zzearVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzgN)).booleanValue() == false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String zzb(com.google.android.gms.internal.ads.zzfmb r5) {
        /*
            com.google.android.gms.internal.ads.zzbji r0 = com.google.android.gms.internal.ads.zzbjr.zzgO
            com.google.android.gms.internal.ads.zzbjp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r1.zzd(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "No fill."
            r2 = 1
            if (r2 == r0) goto L18
            java.lang.String r0 = "No ad config."
            goto L19
        L18:
            r0 = r1
        L19:
            com.google.android.gms.internal.ads.zzfma r5 = r5.zzb
            com.google.android.gms.internal.ads.zzflt r5 = r5.zzb
            int r2 = r5.zzf
            if (r2 == 0) goto L5b
            r3 = 200(0xc8, float:2.8E-43)
            r4 = 300(0x12c, float:4.2E-43)
            if (r2 < r3) goto L3c
            if (r2 >= r4) goto L3c
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzgN
            com.google.android.gms.internal.ads.zzbjp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r3.zzd(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L5b
            goto L5c
        L3c:
            if (r2 < r4) goto L45
            r0 = 400(0x190, float:5.6E-43)
            if (r2 >= r0) goto L45
            java.lang.String r1 = "No location header to follow redirect or too many redirects."
            goto L5c
        L45:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 35
            r1.<init>(r0)
            java.lang.String r0 = "Received error HTTP response code: "
            java.lang.String r1 = p000.AbstractC13186t92.m34591i(r2, r0, r1)
            goto L5c
        L5b:
            r1 = r0
        L5c:
            com.google.android.gms.internal.ads.zzfls r5 = r5.zzj
            if (r5 == 0) goto L65
            java.lang.String r5 = r5.zza()
            return r5
        L65:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeqv.zzb(com.google.android.gms.internal.ads.zzfmb):java.lang.String");
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ ListenableFuture zza(Object obj) throws Exception {
        int i;
        Bundle bundle;
        final zzfmb zzfmbVar = (zzfmb) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle = zzfmbVar.zzb.zzd) != null) {
            this.zzm.zzg(bundle);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcW)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_START.zza(), this.zzm);
        }
        String zzb = zzb(zzfmbVar);
        zzeni zzeniVar = this.zzi;
        zzfma zzfmaVar = zzfmbVar.zzb;
        zzflt zzfltVar = zzfmaVar.zzb;
        zzeniVar.zza(zzfltVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjP)).booleanValue() && (i = zzfltVar.zzf) != 0 && (i < 200 || i >= 300)) {
            return zzheh.zzc(new zzeqs(3, zzb));
        }
        String str = zzfltVar.zzq;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue() || TextUtils.isEmpty(str)) {
            for (zzflq zzflqVar : zzfmaVar.zza) {
                zzeniVar.zzb(zzflqVar);
                Iterator it = zzflqVar.zza.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzeniVar.zze(zzflqVar, 0L, zzfnl.zzd(1, null, null));
                        break;
                    }
                    zzend zza = this.zzg.zza(zzflqVar.zzb, (String) it.next());
                    if (zza == null || !zza.zza(zzfmbVar, zzflqVar)) {
                    }
                }
            }
        } else {
            zzeniVar.zzc(str, zzfmaVar.zza);
        }
        zzdee zzdeeVar = this.zzb;
        zzcus zzcusVar = new zzcus(zzfmbVar, this.zzd, this.zzc);
        Executor executor = this.zze;
        zzdeeVar.zzq(zzcusVar, executor);
        if (zzfltVar.zzr > 1) {
            return this.zzl.zza(zzfmbVar);
        }
        String zzb2 = zzb(zzfmbVar);
        zzfqv zzfqvVar = this.zza;
        zzfqp zzfqpVar = zzfqp.RENDER_CONFIG_INIT;
        Objects.requireNonNull(zzfqvVar);
        zzfqc zzi = zzfqg.zza(zzheh.zzc(new zzeqs(3, zzb2)), zzfqpVar, zzfqvVar).zzi();
        final zzeqo zzeqoVar = this.zzh;
        zzeqoVar.zza();
        int i2 = 0;
        for (final zzflq zzflqVar2 : zzfmaVar.zza) {
            Iterator it2 = zzflqVar2.zza.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str2 = (String) it2.next();
                final zzend zza2 = this.zzg.zza(zzflqVar2.zzb, str2);
                if (zza2 != null && zza2.zza(zzfmbVar, zzflqVar2)) {
                    zzfqm zza3 = zzfqvVar.zza(zzfqp.RENDER_CONFIG_WATERFALL, zzi);
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(str2).length());
                    sb.append("render-config-");
                    sb.append(i2);
                    sb.append("-");
                    sb.append(str2);
                    zzi = zza3.zza(sb.toString()).zzg(Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzequ
                        @Override // com.google.android.gms.internal.ads.zzhdo
                        public final /* synthetic */ ListenableFuture zza(Object obj2) {
                            return zzeqv.this.zzc(zzflqVar2, zzfmbVar, zza2, (Throwable) obj2);
                        }
                    }).zzi();
                    break;
                }
            }
            i2++;
        }
        zzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeqt
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzeqo.this.zzb();
            }
        }, executor);
        return zzi;
    }

    public final /* synthetic */ ListenableFuture zzc(zzflq zzflqVar, zzfmb zzfmbVar, zzend zzendVar, Throwable th) {
        zzfrj zzn = zzfrj.zzn(this.zzj, 12);
        zzn.zzi(zzflqVar.zzE);
        zzn.zza();
        ListenableFuture zzi = zzheh.zzi(zzendVar.zzb(zzfmbVar, zzflqVar), zzflqVar.zzR, TimeUnit.MILLISECONDS, this.zzf);
        this.zzh.zze(zzfmbVar, zzflqVar, zzi, this.zzc);
        zzfrs.zzd(zzi, this.zzk, zzn);
        return zzi;
    }
}

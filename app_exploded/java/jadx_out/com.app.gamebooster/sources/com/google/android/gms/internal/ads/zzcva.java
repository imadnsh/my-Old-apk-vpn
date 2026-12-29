package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcva implements zzdec, zzdfq, zzdew, com.google.android.gms.ads.internal.client.zza, zzdes, zzdma, zzdgx {
    private final Context zza;
    private final Executor zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzd;
    private final zzfmb zze;
    private final zzflq zzf;
    private final zzftt zzg;
    private final zzfmw zzh;
    private final zzbbo zzi;
    private final zzbky zzj;
    private final WeakReference zzk;
    private final WeakReference zzl;
    private final zzddf zzm;
    private final zzdgr zzn;
    private final zzdcx zzo;
    private final Set zzp;
    private boolean zzq;
    private final AtomicBoolean zzr = new AtomicBoolean();
    private zzcgi zzs = null;

    public zzcva(Context context, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, zzfmb zzfmbVar, zzflq zzflqVar, zzftt zzfttVar, zzfmw zzfmwVar, View view, zzcly zzclyVar, zzbbo zzbboVar, zzbky zzbkyVar, zzbla zzblaVar, zzfrt zzfrtVar, zzddf zzddfVar, zzdgr zzdgrVar, zzdcx zzdcxVar, Set set) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = executor2;
        this.zzd = scheduledExecutorService;
        this.zze = zzfmbVar;
        this.zzf = zzflqVar;
        this.zzg = zzfttVar;
        this.zzh = zzfmwVar;
        this.zzi = zzbboVar;
        this.zzk = new WeakReference(view);
        this.zzl = new WeakReference(zzclyVar);
        this.zzj = zzbkyVar;
        this.zzm = zzddfVar;
        this.zzn = zzdgrVar;
        this.zzo = zzdcxVar;
        this.zzp = set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzA, reason: merged with bridge method [inline-methods] */
    public final List zzp() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznj)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzc();
            Context context = this.zza;
            if (com.google.android.gms.ads.internal.util.zzs.zzE(context)) {
                com.google.android.gms.ads.internal.zzt.zzc();
                Integer zzu = com.google.android.gms.ads.internal.util.zzs.zzu(context);
                if (zzu != null) {
                    int min = Math.min(zzu.intValue(), 20);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = this.zzf.zzd.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Uri.parse((String) it.next()).buildUpon().appendQueryParameter("dspct", Integer.toString(min)).toString());
                    }
                    return arrayList;
                }
            }
        }
        return this.zzf.zzd;
    }

    private final void zzy(final int i, final int i2) {
        View view;
        if (i <= 0 || !((view = (View) this.zzk.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            zzo();
        } else {
            this.zzd.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcuw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcva.this.zzm(i, i2);
                }
            }, i2, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public final void zzo() {
        String str;
        int i;
        zzflq zzflqVar = this.zzf;
        List list = zzflqVar.zzd;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpN)).booleanValue() && this.zzs == null) {
            this.zzs = com.google.android.gms.ads.internal.zzt.zzh().zzs().zzm(this.zzp, this.zze.zza.zza.zzg);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeH)).booleanValue()) {
            str = this.zzi.zzb().zzj(this.zza, (View) this.zzk.get(), null);
        } else {
            str = null;
        }
        if ((((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbk)).booleanValue() && this.zze.zzb.zzb.zzh) || !((Boolean) zzblr.zzh.zze()).booleanValue()) {
            this.zzh.zza(this.zzg.zza(this.zze, zzflqVar, false, str, null, zzp(), this.zzo, this.zzs), this.zzn);
            return;
        }
        if (((Boolean) zzblr.zzg.zze()).booleanValue() && ((i = zzflqVar.zzb) == 1 || i == 2 || i == 5)) {
        }
        zzheh.zzs((zzhdy) zzheh.zzi(zzhdy.zzw(zzheh.zza(null)), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbP)).longValue(), TimeUnit.MILLISECONDS, this.zzd), new zzcuu(this, str), this.zzb);
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        if (!(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbk)).booleanValue() && this.zze.zzb.zzb.zzh) && ((Boolean) zzblr.zzd.zze()).booleanValue()) {
            zzheh.zzs((zzhdy) zzheh.zzg(zzhdy.zzw(this.zzj.zzb()), Throwable.class, zzcuz.zza, zzcgv.zzh), new zzcut(this), this.zzb);
            return;
        }
        zzfmw zzfmwVar = this.zzh;
        zzftt zzfttVar = this.zzg;
        zzfmb zzfmbVar = this.zze;
        zzflq zzflqVar = this.zzf;
        zzfmwVar.zzb(zzfttVar.zza(zzfmbVar, zzflqVar, false, "", "", zzflqVar.zzc, null, null), true == com.google.android.gms.ads.internal.zzt.zzh().zzt(this.zza) ? 2 : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzd(zzcct zzcctVar, String str, String str2) {
        zzftt zzfttVar = this.zzg;
        zzfmw zzfmwVar = this.zzh;
        zzflq zzflqVar = this.zzf;
        zzfmwVar.zza(zzfttVar.zzb(zzflqVar, zzflqVar.zzh, zzcctVar), null);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdL() {
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        if (this.zzr.compareAndSet(false, true)) {
            int intValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeQ)).intValue();
            if (intValue > 0) {
                zzy(intValue, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeR)).intValue());
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeP)).booleanValue()) {
                this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcuv
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzcva.this.zzl();
                    }
                });
            } else {
                zzo();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdt() {
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdu() {
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zze() {
        zzftt zzfttVar = this.zzg;
        zzfmb zzfmbVar = this.zze;
        zzflq zzflqVar = this.zzf;
        this.zzh.zza(zzfttVar.zza(zzfmbVar, zzflqVar, false, "", "", zzflqVar.zzg, null, null), null);
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzf() {
        zzftt zzfttVar = this.zzg;
        zzfmb zzfmbVar = this.zze;
        zzflq zzflqVar = this.zzf;
        this.zzh.zza(zzfttVar.zza(zzfmbVar, zzflqVar, false, "", "", zzflqVar.zzi, null, null), null);
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final synchronized void zzg() {
        zzddf zzddfVar;
        try {
            if (this.zzq) {
                ArrayList arrayList = new ArrayList(zzp());
                zzflq zzflqVar = this.zzf;
                arrayList.addAll(zzflqVar.zzf);
                this.zzh.zza(this.zzg.zza(this.zze, zzflqVar, true, null, null, arrayList, null, null), null);
            } else {
                zzfmw zzfmwVar = this.zzh;
                zzftt zzfttVar = this.zzg;
                zzfmb zzfmbVar = this.zze;
                zzflq zzflqVar2 = this.zzf;
                zzfmwVar.zza(zzfttVar.zza(zzfmbVar, zzflqVar2, false, "", "", zzflqVar2.zzm, null, null), null);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeM)).booleanValue() && (zzddfVar = this.zzm) != null) {
                    List list = zzddfVar.zzb().zzm;
                    String zzg = zzddfVar.zzc().zzg();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(zzftt.zzc((String) it.next(), "@gw_adnetstatus@", zzg));
                    }
                    long zzh = zzddfVar.zzc().zzh();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(zzftt.zzc((String) it2.next(), "@gw_ttr@", Long.toString(zzh, 10)));
                    }
                    zzfmwVar.zza(zzfttVar.zza(zzddfVar.zza(), zzddfVar.zzb(), false, "", "", arrayList3, null, null), null);
                }
                zzfmwVar.zza(zzfttVar.zza(zzfmbVar, zzflqVar2, false, "", "", zzflqVar2.zzf, null, null), null);
            }
            this.zzq = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdma
    public final void zzi() {
        zzftt zzfttVar = this.zzg;
        zzfmb zzfmbVar = this.zze;
        zzflq zzflqVar = this.zzf;
        this.zzh.zza(zzfttVar.zza(zzfmbVar, zzflqVar, false, "", "", zzflqVar.zzau, null, null), null);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzj(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzco)).booleanValue()) {
            int i = zzeVar.zza;
            zzflq zzflqVar = this.zzf;
            ArrayList arrayList = new ArrayList();
            for (String str : zzflqVar.zzo) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2);
                sb.append("2.");
                sb.append(i);
                arrayList.add(zzftt.zzc(str, "@gw_mpe@", sb.toString()));
            }
            this.zzh.zza(this.zzg.zza(this.zze, zzflqVar, false, "", "", arrayList, null, null), null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgx
    public final void zzk() {
        zzflq zzflqVar = this.zzf;
        if (zzflqVar.zze == 4) {
            this.zzh.zza(this.zzg.zza(this.zze, zzflqVar, false, "", "", zzflqVar.zzaA, null, null), null);
        }
    }

    public final /* synthetic */ void zzl() {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcuy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcva.this.zzo();
            }
        });
    }

    public final /* synthetic */ void zzm(final int i, final int i2) {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcux
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcva.this.zzn(i, i2);
            }
        });
    }

    public final /* synthetic */ void zzn(int i, int i2) {
        zzy(i - 1, i2);
    }

    public final /* synthetic */ Context zzq() {
        return this.zza;
    }

    public final /* synthetic */ zzfmb zzr() {
        return this.zze;
    }

    public final /* synthetic */ zzflq zzs() {
        return this.zzf;
    }

    public final /* synthetic */ zzftt zzt() {
        return this.zzg;
    }

    public final /* synthetic */ zzfmw zzu() {
        return this.zzh;
    }

    public final /* synthetic */ zzdgr zzv() {
        return this.zzn;
    }

    public final /* synthetic */ zzdcx zzw() {
        return this.zzo;
    }

    public final /* synthetic */ zzcgi zzx() {
        return this.zzs;
    }
}

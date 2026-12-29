package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzfvw {
    protected final ClientApi zza;
    protected final Context zzb;
    protected final int zzc;
    protected final zzfnf zzd;
    protected AtomicReference zze;
    protected final zzfui zzf;
    protected AtomicBoolean zzg;
    protected com.google.android.gms.ads.internal.client.zzce zzh;
    protected final ScheduledExecutorService zzi;
    private com.google.android.gms.ads.internal.client.zzcb zzj;
    private final Queue zzk;
    private final zzfur zzl;
    private final String zzm;
    private AtomicBoolean zzn;
    private final zzfpz zzo;
    private AtomicBoolean zzp;
    private zzfuy zzq;
    private final Clock zzr;
    private final zzfvf zzs;

    public zzfvw(ClientApi clientApi, Context context, int i, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzcb zzcbVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock) {
        this("none", clientApi, context, i, zzfnfVar, zzfpVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock, null);
        this.zzj = zzcbVar;
    }

    private final void zzR(boolean z) {
        zzfui zzfuiVar = this.zzf;
        if (zzfuiVar != null) {
            if (z) {
                this.zzl.zzc();
            }
            zzfuiVar.zza(this);
        } else {
            zzfur zzfurVar = this.zzl;
            if (zzfurVar.zze()) {
                return;
            }
            if (z) {
                zzfurVar.zzc();
            }
            this.zzi.schedule(new zzfvk(this), zzfurVar.zzb(), TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzS, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzF() {
        boolean z;
        int i;
        int i2;
        Queue queue = this.zzk;
        synchronized (queue) {
            try {
                Iterator it = queue.iterator();
                z = false;
                i = 0;
                while (it.hasNext()) {
                    if (((zzfvh) it.next()).zzb()) {
                        it.remove();
                        i++;
                    }
                }
                if (i > 0 && queue.isEmpty()) {
                    z = true;
                }
                i2 = (i <= 0 || !queue.isEmpty()) ? i : i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        zzfui zzfuiVar = this.zzf;
        if (zzfuiVar != null && i > 0) {
            zzfuiVar.zzd(this, i2);
        }
        if (z) {
            zzT();
        }
    }

    private final void zzT() {
        if (this.zzp.get()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new zzfvo(this));
        }
        this.zzi.execute(new zzfvp(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzU, reason: merged with bridge method [inline-methods] */
    public final String zzM() {
        return true != "none".equals(this.zzm) ? CommonGetHeaderBiddingToken.HB_TOKEN_VERSION : "1";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzV(com.google.android.gms.ads.internal.client.zzdx zzdxVar) {
        if (zzdxVar instanceof zzddv) {
            return ((zzddv) zzdxVar).zzd();
        }
        return null;
    }

    public final void zzA(final int i) {
        int size;
        zzfui zzfuiVar;
        boolean z = true;
        int i2 = 0;
        Preconditions.checkArgument(i > 0);
        com.google.android.gms.ads.internal.client.zzfp zzfpVar = (com.google.android.gms.ads.internal.client.zzfp) this.zze.getAndUpdate(new UnaryOperator() { // from class: com.google.android.gms.internal.ads.zzfvr
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return ((com.google.android.gms.ads.internal.client.zzfp) obj).zza(i);
            }
        });
        AdFormat adFormat = AdFormat.getAdFormat(zzfpVar.zzb);
        int i3 = zzfpVar.zzd;
        Queue queue = this.zzk;
        synchronized (queue) {
            try {
                size = queue.size();
                if (queue.size() > i) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzB)).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        while (i2 < i) {
                            zzfvh zzfvhVar = (zzfvh) queue.poll();
                            if (zzfvhVar != null) {
                                arrayList.add(zzfvhVar);
                            }
                            i2++;
                        }
                        queue.clear();
                        queue.addAll(arrayList);
                        i2 = arrayList.size();
                    }
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z && size > i2 && (zzfuiVar = this.zzf) != null) {
            int i4 = size - i2;
            if (i2 == 0) {
                i4--;
            }
            zzfuiVar.zzd(this, i4);
        }
        zzfuy zzfuyVar = this.zzq;
        if (zzfuyVar == null || adFormat == null) {
            return;
        }
        zzfuyVar.zzc(i3, i, this.zzr.currentTimeMillis(), new zzfvf(new zzfve(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza, adFormat), null));
    }

    public final void zzB(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzG)).booleanValue()) {
            Bundle bundle = zzmVar.zzC;
            bundle.putInt("plcs", zzt());
            bundle.putInt("plbs", zzs());
            bundle.putString("plid", this.zzm);
        }
    }

    public final long zzC() {
        long zzb = zzb();
        if (zzb >= 0) {
            return zzb;
        }
        return ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzU)).longValue();
    }

    public final /* synthetic */ void zzD(int i, zzfvh zzfvhVar, zzfvh zzfvhVar2, long j, int i2, int i3, boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzQ)).booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzP)).booleanValue()) {
                this.zzl.zza();
            } else if (i == 1) {
                this.zzl.zza();
            }
        }
        if (zzfvhVar != null && zzfvhVar2 != null) {
            AdFormat adFormat = AdFormat.getAdFormat(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzb);
            String zzV = zzV(zzc(zzfvhVar.zza()));
            if (adFormat != null && zzV != null && zzfvhVar2.zzd() < zzfvhVar.zzd()) {
                this.zzq.zzg(j, i2, i3, zzV, this.zzs, zzM());
            }
        }
        zzfui zzfuiVar = this.zzf;
        if (zzfuiVar != null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzZ)).booleanValue()) {
                zzfuiVar.zzb(this);
            }
        } else {
            long zzC = zzC();
            if (zzC > 0) {
                this.zzi.schedule(new zzfvk(this), zzC, TimeUnit.MILLISECONDS);
            } else {
                zzy();
            }
        }
        if (z) {
            zzT();
        }
    }

    public final /* synthetic */ void zzG(Object obj) {
        Object obj2;
        if (obj != null) {
            this.zzl.zza();
            com.google.android.gms.ads.internal.client.zzdx zzc = zzc(obj);
            double zzk = !(zzc instanceof zzddv) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : ((zzddv) zzc).zzk();
            com.google.android.gms.ads.internal.client.zzdx zzc2 = zzc(obj);
            obj2 = obj;
            zzfvh zzfvhVar = new zzfvh(obj2, this.zzr, zzk, zzc2 instanceof zzddv ? ((zzddv) zzc2).zzl() : 2);
            Queue queue = this.zzk;
            synchronized (queue) {
                queue.add(zzfvhVar);
            }
            com.google.android.gms.ads.internal.client.zzdx zzc3 = zzc(obj2);
            long currentTimeMillis = this.zzr.currentTimeMillis();
            if (this.zzp.get()) {
                com.google.android.gms.ads.internal.util.zzs.zza.post(new zzfvl(this, zzc3));
            }
            ScheduledExecutorService scheduledExecutorService = this.zzi;
            scheduledExecutorService.execute(new zzfvm(this, currentTimeMillis, zzc3));
            if (this.zzf != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzI)).booleanValue()) {
                    this.zzo.zzb(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfvu
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzfvw.this.zzF();
                        }
                    }, zzfvhVar.zzc(), TimeUnit.MILLISECONDS);
                } else {
                    scheduledExecutorService.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfvt
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzfvw.this.zzE();
                        }
                    }, zzfvhVar.zzc(), TimeUnit.MILLISECONDS);
                }
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzI)).booleanValue()) {
                    this.zzo.zzb(new zzfvk(this), zzfvhVar.zzc(), TimeUnit.MILLISECONDS);
                } else {
                    scheduledExecutorService.schedule(new zzfvk(this), zzfvhVar.zzc(), TimeUnit.MILLISECONDS);
                }
            }
        } else {
            obj2 = obj;
        }
        this.zzn.set(false);
        if (obj2 == null || this.zzf == null) {
            zzR(obj2 == null);
        }
    }

    public final /* synthetic */ void zzH(Throwable th) {
        this.zzn.set(false);
        if ((th instanceof zzfuj) && ((zzfuj) th).zza() == 0) {
            throw null;
        }
        zzR(true);
    }

    public final /* synthetic */ void zzI(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (this.zzp.get()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new zzfvn(this, zzeVar));
        }
        this.zzn.set(false);
        int i = zzeVar.zza;
        if (i != 1 && i != 8 && i != 10 && i != 11) {
            zzR(true);
            return;
        }
        int i2 = ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzb;
        String str = ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza;
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + length + 26 + 61);
        MA2.m4664m(i2, "Preloading ", ", for adUnitId:", str, sb);
        sb.append(", Ad load failed. Stop preloading due to non-retriable error:");
        String sb2 = sb.toString();
        int i3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh(sb2);
        this.zzg.set(false);
        zzfui zzfuiVar = this.zzf;
        if (zzfuiVar != null) {
            zzfuiVar.zza(this);
        }
        zzfve zzfveVar = new zzfve(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza, zzq());
        zzfveVar.zza(this.zzm);
        this.zzq.zzk(this.zzr.currentTimeMillis(), new zzfvf(zzfveVar, null), zzeVar, zzs(), zzt(), zzM());
    }

    public final /* synthetic */ void zzJ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.client.zzce zzceVar = this.zzh;
        if (zzceVar != null) {
            try {
                zzceVar.zzg(this.zzm, zzeVar);
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to call onAdFailedToPreload");
            }
        }
    }

    public final /* synthetic */ void zzK(com.google.android.gms.ads.internal.client.zzdx zzdxVar) {
        com.google.android.gms.ads.internal.client.zzcb zzcbVar = this.zzj;
        if (zzcbVar != null) {
            try {
                zzcbVar.zze((com.google.android.gms.ads.internal.client.zzfp) this.zze.get());
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to call onAdsAvailable");
            }
        }
        com.google.android.gms.ads.internal.client.zzce zzceVar = this.zzh;
        if (zzceVar != null) {
            try {
                zzceVar.zze(this.zzm, zzdxVar);
            } catch (RemoteException unused2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to call onAdPreloaded");
            }
        }
    }

    public final /* synthetic */ void zzL() {
        com.google.android.gms.ads.internal.client.zzcb zzcbVar = this.zzj;
        if (zzcbVar != null) {
            try {
                zzcbVar.zzf((com.google.android.gms.ads.internal.client.zzfp) this.zze.get());
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to call onAdsExhausted");
            }
        }
        com.google.android.gms.ads.internal.client.zzce zzceVar = this.zzh;
        if (zzceVar != null) {
            try {
                zzceVar.zzf(this.zzm);
            } catch (RemoteException unused2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to call onAdsExhausted");
            }
        }
    }

    public final /* synthetic */ zzfuy zzN() {
        return this.zzq;
    }

    public final /* synthetic */ Clock zzO() {
        return this.zzr;
    }

    public final /* synthetic */ zzfvf zzP() {
        return this.zzs;
    }

    public abstract ListenableFuture zza(Context context);

    public long zzb() {
        throw null;
    }

    public abstract com.google.android.gms.ads.internal.client.zzdx zzc(Object obj);

    public final zzfvw zzd() {
        this.zzi.submit(new zzfvk(this));
        return this;
    }

    public final void zze() {
        if (this.zzn.compareAndSet(false, true)) {
            if (!this.zzg.get() || zzt() >= ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzd) {
                this.zzn.set(false);
            } else {
                this.zzi.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfvv
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzfvw.this.zzz();
                    }
                });
            }
        }
    }

    public final boolean zzf() {
        boolean isEmpty;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzO)).booleanValue()) {
            this.zzl.zza();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzH)).booleanValue() && this.zzf == null) {
            zzy();
        } else {
            zzF();
        }
        Queue queue = this.zzk;
        synchronized (queue) {
            isEmpty = queue.isEmpty();
        }
        return !isEmpty;
    }

    public final Object zzg() {
        final zzfvh zzfvhVar;
        final boolean z;
        final zzfvh zzfvhVar2;
        zzfui zzfuiVar;
        final int zzt = zzt();
        Queue queue = this.zzk;
        synchronized (queue) {
            try {
                zzfvhVar = (zzfvh) queue.poll();
                boolean z2 = false;
                if (zzfvhVar != null && queue.isEmpty()) {
                    z2 = true;
                }
                z = z2;
                zzfvhVar2 = (zzfvhVar == null || queue.isEmpty()) ? null : (zzfvh) queue.peek();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzZ)).booleanValue() && (zzfuiVar = this.zzf) != null) {
            zzfuiVar.zzb(this);
        }
        final long currentTimeMillis = this.zzr.currentTimeMillis();
        final int zzs = zzs();
        final int zzt2 = zzt();
        this.zzi.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfvq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfvw.this.zzD(zzt, zzfvhVar, zzfvhVar2, currentTimeMillis, zzs, zzt2, z);
            }
        });
        if (zzfvhVar == null) {
            return null;
        }
        return zzfvhVar.zza();
    }

    public final void zzh() {
        this.zzg.set(false);
        this.zzp.set(false);
    }

    public final void zzi() {
        this.zzg.set(false);
    }

    public final void zzj() {
        this.zzg.set(true);
        this.zzp.set(true);
        zzfui zzfuiVar = this.zzf;
        if (zzfuiVar == null) {
            this.zzi.submit(new zzfvk(this));
        } else {
            zzfuiVar.zzd(this, 0);
        }
    }

    public final boolean zzk(com.google.android.gms.ads.internal.client.zzfp zzfpVar) {
        return ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).equals(zzfpVar);
    }

    public final String zzl() {
        zzfvh zzfvhVar;
        Queue queue = this.zzk;
        synchronized (queue) {
            zzfvhVar = (zzfvh) queue.peek();
        }
        Object zza = zzfvhVar == null ? null : zzfvhVar.zza();
        return zzV(zza != null ? zzc(zza) : null);
    }

    public final void zzm(zzfuy zzfuyVar) {
        this.zzq = zzfuyVar;
    }

    public final void zzn(int i) {
        Preconditions.checkArgument(i >= 5);
        this.zzl.zzf(i);
    }

    public final com.google.android.gms.ads.internal.client.zzfp zzo() {
        return (com.google.android.gms.ads.internal.client.zzfp) this.zze.get();
    }

    public final String zzp() {
        return this.zzm;
    }

    public final AdFormat zzq() {
        return AdFormat.getAdFormat(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzb);
    }

    public final String zzr() {
        return ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza;
    }

    public final int zzs() {
        return ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzd;
    }

    public final int zzt() {
        int size;
        Queue queue = this.zzk;
        synchronized (queue) {
            size = queue.size();
        }
        return size;
    }

    public final boolean zzu() {
        if (!this.zzg.get() || this.zzn.get() || zzt() >= zzs()) {
            return false;
        }
        zzfur zzfurVar = this.zzl;
        return (zzfurVar.zzd() || zzfurVar.zze()) ? false : true;
    }

    public final void zzv() {
        Queue queue = this.zzk;
        synchronized (queue) {
            queue.clear();
        }
    }

    public final boolean zzw() {
        return this.zzn.get();
    }

    public final int zzx() {
        int zzt = zzt();
        int i = zzt - 1;
        if (!this.zzn.get()) {
            zzt = i;
        }
        return Math.max(zzt, 0);
    }

    public final void zzy() {
        zzF();
        if (this.zzn.compareAndSet(false, true)) {
            if (!this.zzg.get() || zzt() >= ((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzd) {
                this.zzn.set(false);
            } else {
                zzz();
            }
        }
    }

    public final void zzz() {
        ListenableFuture zza;
        Activity zzd = com.google.android.gms.ads.internal.zzt.zzg().zzd();
        if (zzd == null) {
            String valueOf = String.valueOf(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zza);
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Empty activity context at preloading: ".concat(valueOf));
            zza = zza(this.zzb);
        } else {
            zza = zza(zzd);
        }
        zzheh.zzs(zza, new zzfvi(this), this.zzi);
    }

    public zzfvw(String str, ClientApi clientApi, Context context, int i, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock, zzfui zzfuiVar) {
        this(str, clientApi, context, i, zzfnfVar, zzfpVar, scheduledExecutorService, zzfpzVar, zzfurVar, clock, zzfuiVar);
        this.zzh = zzceVar;
    }

    private zzfvw(String str, ClientApi clientApi, Context context, int i, zzfnf zzfnfVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, ScheduledExecutorService scheduledExecutorService, zzfpz zzfpzVar, zzfur zzfurVar, Clock clock, zzfui zzfuiVar) {
        Queue priorityQueue;
        this.zzm = str;
        this.zza = clientApi;
        this.zzb = context;
        this.zzc = i;
        this.zzd = zzfnfVar;
        this.zze = new AtomicReference(zzfpVar);
        int max = Math.max(1, zzfpVar.zzd);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzah)).booleanValue()) {
            priorityQueue = new zzfvz();
        } else {
            priorityQueue = new PriorityQueue(max, zzfvs.zza);
        }
        this.zzk = priorityQueue;
        this.zzg = new AtomicBoolean(true);
        this.zzn = new AtomicBoolean(false);
        this.zzi = scheduledExecutorService;
        this.zzo = zzfpzVar;
        this.zzl = zzfurVar;
        this.zzp = new AtomicBoolean(true);
        this.zzr = clock;
        zzfve zzfveVar = new zzfve(zzfpVar.zza, AdFormat.getAdFormat(((com.google.android.gms.ads.internal.client.zzfp) this.zze.get()).zzb));
        zzfveVar.zza(str);
        this.zzs = new zzfvf(zzfveVar, null);
        this.zzf = zzfuiVar;
    }
}

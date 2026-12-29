package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.common.C1848C;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaeg implements zzbt {
    private final Context zza;
    private final zzbs zzb;
    private final SparseArray zzc;
    private final boolean zzd;
    private final zzafk zze;
    private final zzdp zzf;
    private final CopyOnWriteArraySet zzg;
    private final long zzh;
    private final zzael zzi;
    private zzfm zzj = new zzfm(10);
    private zzv zzk;
    private zzea zzl;
    private Pair zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private long zzq;
    private int zzr;

    public /* synthetic */ zzaeg(zzady zzadyVar, byte[] bArr) {
        this.zza = zzadyVar.zze();
        zzbs zzg = zzadyVar.zzg();
        zzg.getClass();
        this.zzb = zzg;
        this.zzc = new SparseArray();
        zzgzb.zzi();
        this.zzd = zzadyVar.zzh();
        zzdp zzi = zzadyVar.zzi();
        this.zzf = zzi;
        this.zzh = -zzadyVar.zzj();
        zzael zzk = zzadyVar.zzk();
        this.zzi = zzk;
        this.zze = new zzadi(zzadyVar.zzf(), zzk, zzi);
        new zzadx(this);
        this.zzg = new CopyOnWriteArraySet();
        this.zzk = new zzt().zzQ();
        this.zzp = C1848C.TIME_UNSET;
        this.zzq = C1848C.TIME_UNSET;
        this.zzr = -1;
        this.zzo = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zzi zzC(zzi zziVar) {
        return (zziVar == null || !zziVar.zzf()) ? zzi.zza : zziVar;
    }

    public final /* synthetic */ void zzA(long j) {
        this.zzq = j;
    }

    public final void zza(int i) {
        this.zzr = 1;
    }

    public final zzafk zzb(int i) {
        SparseArray sparseArray = this.zzc;
        if (zzfq.zza(sparseArray, 0)) {
            return (zzafk) sparseArray.get(0);
        }
        zzaea zzaeaVar = new zzaea(this, this.zza, 0);
        this.zzg.add(zzaeaVar);
        sparseArray.put(0, zzaeaVar);
        return zzaeaVar;
    }

    public final void zzc(Surface surface, zzez zzezVar) {
        Pair pair = this.zzm;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((zzez) this.zzm.second).equals(zzezVar)) {
            return;
        }
        this.zzm = Pair.create(surface, zzezVar);
        zzezVar.zza();
        zzezVar.zzb();
    }

    public final void zzd() {
        zzez zzezVar = zzez.zza;
        zzezVar.zza();
        zzezVar.zzb();
        this.zzm = null;
    }

    public final void zze() {
        this.zze.zza();
    }

    public final void zzf() {
        this.zze.zzb();
    }

    public final void zzg() {
        if (this.zzo == 2) {
            return;
        }
        zzea zzeaVar = this.zzl;
        if (zzeaVar != null) {
            zzeaVar.zzl(null);
        }
        this.zzm = null;
        this.zzo = 2;
    }

    public final /* synthetic */ void zzh() {
        this.zzn--;
    }

    public final /* synthetic */ boolean zzi(zzv zzvVar, int i) {
        zzgvz.zzh(this.zzo == 0);
        zzi zzC = zzC(zzvVar.zzG);
        try {
            int i2 = zzC.zzd;
            try {
                if (i2 == 7) {
                    if (Build.VERSION.SDK_INT < 34 && zzdy.zzd()) {
                        zzh zzd = zzC.zzd();
                        zzd.zzc(6);
                        zzC = zzd.zzg();
                        zzi zziVar = zzC;
                        zzdp zzdpVar = this.zzf;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        final zzea zzd2 = zzdpVar.zzd(myLooper, null);
                        this.zzl = zzd2;
                        zzbs zzbsVar = this.zzb;
                        Context context = this.zza;
                        zzl zzlVar = zzl.zzb;
                        Objects.requireNonNull(zzd2);
                        zzbsVar.zza(context, zziVar, zzlVar, this, new Executor() { // from class: com.google.android.gms.internal.ads.zzadz
                            @Override // java.util.concurrent.Executor
                            public final /* synthetic */ void execute(Runnable runnable) {
                                zzea.this.zzm(runnable);
                            }
                        }, 0L, false);
                        throw null;
                    }
                    i2 = 7;
                }
                if (!zzdy.zzc(i2) && Build.VERSION.SDK_INT >= 29) {
                    String str = zzfq.zza;
                    Locale locale = Locale.US;
                    zzeh.zzc("PlaybackVidGraphWrapper", "Color transfer " + i2 + " is not supported. Falling back to OpenGl tone mapping.");
                    zzC = zzi.zza;
                    zzi zziVar2 = zzC;
                    zzdp zzdpVar2 = this.zzf;
                    Looper myLooper2 = Looper.myLooper();
                    myLooper2.getClass();
                    final zzea zzd22 = zzdpVar2.zzd(myLooper2, null);
                    this.zzl = zzd22;
                    zzbs zzbsVar2 = this.zzb;
                    Context context2 = this.zza;
                    zzl zzlVar2 = zzl.zzb;
                    Objects.requireNonNull(zzd22);
                    zzbsVar2.zza(context2, zziVar2, zzlVar2, this, new Executor() { // from class: com.google.android.gms.internal.ads.zzadz
                        @Override // java.util.concurrent.Executor
                        public final /* synthetic */ void execute(Runnable runnable) {
                            zzea.this.zzm(runnable);
                        }
                    }, 0L, false);
                    throw null;
                }
                zzbs zzbsVar22 = this.zzb;
                Context context22 = this.zza;
                zzl zzlVar22 = zzl.zzb;
                Objects.requireNonNull(zzd22);
                zzbsVar22.zza(context22, zziVar2, zzlVar22, this, new Executor() { // from class: com.google.android.gms.internal.ads.zzadz
                    @Override // java.util.concurrent.Executor
                    public final /* synthetic */ void execute(Runnable runnable) {
                        zzea.this.zzm(runnable);
                    }
                }, 0L, false);
                throw null;
            } catch (zzbo e) {
                throw new zzafj(e, zzvVar);
            }
            if (i2 == 2 || i2 == 10) {
                zzC = zzi.zza;
            }
            zzi zziVar22 = zzC;
            zzdp zzdpVar22 = this.zzf;
            Looper myLooper22 = Looper.myLooper();
            myLooper22.getClass();
            final zzea zzd222 = zzdpVar22.zzd(myLooper22, null);
            this.zzl = zzd222;
        } catch (zzdx e2) {
            throw new zzafj(e2, zzvVar);
        }
    }

    public final /* synthetic */ boolean zzj(boolean z) {
        return this.zze.zzh(false);
    }

    public final /* synthetic */ void zzk() {
        this.zze.zzi();
    }

    public final /* synthetic */ void zzl(long j, long j2) {
        this.zze.zzv(j, j2);
    }

    public final /* synthetic */ void zzm(boolean z) {
        if (this.zzo == 1) {
            this.zzn++;
            zzafk zzafkVar = this.zze;
            zzafkVar.zzg(z);
            while (this.zzj.zzc() > 1) {
                this.zzj.zzd();
            }
            if (this.zzj.zzc() == 1) {
                zzaef zzaefVar = (zzaef) this.zzj.zzd();
                zzaefVar.getClass();
                zzafkVar.zzs(1, this.zzk, zzaefVar.zza, zzaefVar.zzb, zzgzb.zzi());
            }
            this.zzp = C1848C.TIME_UNSET;
            if (z) {
                this.zzq = C1848C.TIME_UNSET;
            }
            zzea zzeaVar = this.zzl;
            zzeaVar.getClass();
            zzeaVar.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaeb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzaeg.this.zzh();
                }
            });
        }
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zze.zzw(z);
    }

    public final /* synthetic */ void zzo() {
        this.zze.zzt();
    }

    public final /* synthetic */ void zzp(zzaeh zzaehVar) {
        this.zze.zzl(zzaehVar);
    }

    public final /* synthetic */ void zzq(float f) {
        this.zzi.zzc(f);
        this.zze.zzm(f);
    }

    public final /* synthetic */ void zzr(int i) {
        this.zze.zzr(i);
    }

    public final /* synthetic */ boolean zzs() {
        int i = this.zzr;
        return i != -1 && i == 0;
    }

    public final /* synthetic */ boolean zzt() {
        return this.zzd;
    }

    public final /* synthetic */ long zzu() {
        return this.zzh;
    }

    public final /* synthetic */ zzael zzv() {
        return this.zzi;
    }

    public final /* synthetic */ zzfm zzw() {
        return this.zzj;
    }

    public final /* synthetic */ void zzx(zzfm zzfmVar) {
        this.zzj = zzfmVar;
    }

    public final /* synthetic */ long zzy() {
        return this.zzp;
    }

    public final /* synthetic */ long zzz() {
        return this.zzq;
    }
}

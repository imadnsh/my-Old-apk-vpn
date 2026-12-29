package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzje implements zzni, zznk {
    private final int zzb;
    private zznl zzd;
    private int zze;
    private zzqn zzf;
    private zzdp zzg;
    private int zzh;
    private zzzm zzi;
    private zzv[] zzj;
    private long zzk;
    private long zzl;
    private boolean zzn;
    private boolean zzo;
    private zzxt zzq;
    private zznj zzs;
    private final Object zza = new Object();
    private final zzme zzc = new zzme();
    private long zzm = Long.MIN_VALUE;
    private zzbf zzp = zzbf.zza;
    private long zzr = C1848C.TIME_UNSET;

    public zzje(int i) {
        this.zzb = i;
    }

    private final void zzaf(long j, boolean z, boolean z2) throws zzjr {
        this.zzn = false;
        this.zzl = j;
        this.zzm = j;
        if (!z2) {
            z2 = zzS(j) != 0;
        }
        zzA(j, z, z2);
    }

    private final void zzag() {
        zzxt zzxtVar;
        int zze;
        if (this.zzp.zzg() || (zzxtVar = this.zzq) == null || (zze = this.zzp.zze(zzxtVar.zza)) == -1) {
            this.zzr = C1848C.TIME_UNSET;
            return;
        }
        zzbd zzd = this.zzp.zzd(zze, new zzbd(), false);
        this.zzr = zzd.zzd;
        int i = zzxtVar.zzb;
        if (i != -1) {
            this.zzr = zzd.zzg.zza(i).zzf[zzxtVar.zzc];
            return;
        }
        int i2 = zzxtVar.zze;
        if (i2 != -1) {
            long j = zzd.zzg.zza(i2).zza;
            this.zzr = 0L;
        }
    }

    public void zzA(long j, boolean z, boolean z2) throws zzjr {
        throw null;
    }

    public void zzB() throws zzjr {
    }

    public void zzC() {
    }

    public void zzD() {
        throw null;
    }

    public void zzE() {
    }

    public void zzF() {
    }

    public void zzG(zzbf zzbfVar) {
    }

    public final long zzH() {
        return this.zzl;
    }

    public final zzme zzI() {
        zzme zzmeVar = this.zzc;
        zzmeVar.zza = null;
        zzmeVar.zzb = null;
        return zzmeVar;
    }

    public final zzv[] zzJ() {
        zzv[] zzvVarArr = this.zzj;
        zzvVarArr.getClass();
        return zzvVarArr;
    }

    public final zznl zzK() {
        zznl zznlVar = this.zzd;
        zznlVar.getClass();
        return zznlVar;
    }

    public final zzqn zzL() {
        zzqn zzqnVar = this.zzf;
        zzqnVar.getClass();
        return zzqnVar;
    }

    public final zzdp zzM() {
        zzdp zzdpVar = this.zzg;
        zzdpVar.getClass();
        return zzdpVar;
    }

    public final zzbf zzN() {
        return this.zzp;
    }

    public final zzxt zzO() {
        return this.zzq;
    }

    public final long zzP() {
        return this.zzr;
    }

    public final zzjr zzQ(Throwable th, zzv zzvVar, boolean z, int i) {
        int i2 = 4;
        if (zzvVar != null && !this.zzo) {
            this.zzo = true;
            try {
                i2 = zzae(zzvVar) & 7;
            } catch (zzjr unused) {
            } finally {
                this.zzo = false;
            }
        }
        return zzjr.zzb(th, zzV(), this.zze, zzvVar, i2, this.zzq, z, i);
    }

    public final int zzR(zzme zzmeVar, zzjc zzjcVar, int i) {
        zzzm zzzmVar = this.zzi;
        zzzmVar.getClass();
        int zze = zzzmVar.zze(zzmeVar, zzjcVar, i);
        if (zze == -4) {
            int i2 = i & 1;
            if (zzjcVar.zzb()) {
                if (i2 == 0) {
                    this.zzm = Long.MIN_VALUE;
                }
                return this.zzn ? -4 : -3;
            }
            long j = zzjcVar.zzd + this.zzk;
            zzjcVar.zzd = j;
            if (i2 == 0) {
                this.zzm = Math.max(this.zzm, j);
                return -4;
            }
        } else if (zze == -5) {
            zzv zzvVar = zzmeVar.zzb;
            zzvVar.getClass();
            long j2 = zzvVar.zzu;
            if (j2 != Long.MAX_VALUE) {
                zzt zza = zzvVar.zza();
                zza.zzt(j2 + this.zzk);
                zzmeVar.zzb = zza.zzQ();
                return -5;
            }
        }
        return zze;
    }

    public final int zzS(long j) {
        zzzm zzzmVar = this.zzi;
        zzzmVar.getClass();
        return zzzmVar.zzf(j - this.zzk);
    }

    public final boolean zzT() {
        if (zzcX()) {
            return this.zzn;
        }
        zzzm zzzmVar = this.zzi;
        zzzmVar.getClass();
        return zzzmVar.zzc();
    }

    public final void zzU() {
        zznj zznjVar;
        synchronized (this.zza) {
            zznjVar = this.zzs;
        }
        if (zznjVar != null) {
            zznjVar.zza(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzni, com.google.android.gms.internal.ads.zznk
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final zznk zzb() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzc(int i, zzqn zzqnVar, zzdp zzdpVar) {
        this.zze = i;
        this.zzf = zzqnVar;
        this.zzg = zzdpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzcU() throws zzjr {
        zzgvz.zzh(this.zzh == 1);
        this.zzh = 2;
        zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzcV(zzv[] zzvVarArr, zzzm zzzmVar, long j, long j2, zzxt zzxtVar) throws zzjr {
        zzgvz.zzh(!this.zzn);
        this.zzi = zzzmVar;
        this.zzq = zzxtVar;
        zzag();
        if (this.zzm == Long.MIN_VALUE) {
            this.zzm = j;
        }
        this.zzj = zzvVarArr;
        this.zzk = j2;
        zzz(zzvVarArr, j, j2, zzxtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final zzzm zzcW() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final boolean zzcX() {
        return this.zzm == Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public zzmj zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final int zze() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzf(zznl zznlVar, zzv[] zzvVarArr, zzzm zzzmVar, long j, boolean z, boolean z2, long j2, long j3, zzxt zzxtVar) throws zzjr {
        zzgvz.zzh(this.zzh == 0);
        this.zzd = zznlVar;
        this.zzq = zzxtVar;
        this.zzh = 1;
        zzy(z, z2);
        zzcV(zzvVarArr, zzzmVar, j2, j3, zzxtVar);
        zzaf(j2, z, true);
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final long zzk() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzl() {
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final boolean zzm() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzn() throws IOException {
        zzzm zzzmVar = this.zzi;
        zzzmVar.getClass();
        zzzmVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzo(zzbf zzbfVar) {
        if (Objects.equals(this.zzp, zzbfVar)) {
            return;
        }
        this.zzp = zzbfVar;
        zzag();
        zzG(this.zzp);
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzp(long j, boolean z) throws zzjr {
        zzaf(j, false, z);
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzq() {
        zzgvz.zzh(this.zzh == 2);
        this.zzh = 1;
        zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzr() {
        zzgvz.zzh(this.zzh == 1);
        zzme zzmeVar = this.zzc;
        zzmeVar.zza = null;
        zzmeVar.zzb = null;
        this.zzh = 0;
        this.zzi = null;
        this.zzj = null;
        this.zzn = false;
        zzD();
        this.zzq = null;
        this.zzr = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzs() {
        zzgvz.zzh(this.zzh == 0);
        zzme zzmeVar = this.zzc;
        zzmeVar.zza = null;
        zzmeVar.zzb = null;
        zzE();
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzt() {
        zzgvz.zzh(this.zzh == 0);
        zzF();
    }

    @Override // com.google.android.gms.internal.ads.zznk
    public int zzu() throws zzjr {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zznk
    public final void zzv(zznj zznjVar) {
        synchronized (this.zza) {
            this.zzs = zznjVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zznk
    public final void zzw() {
        synchronized (this.zza) {
            this.zzs = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zznd
    public void zzx(int i, Object obj) throws zzjr {
    }

    public void zzy(boolean z, boolean z2) throws zzjr {
    }

    public void zzz(zzv[] zzvVarArr, long j, long j2, zzxt zzxtVar) throws zzjr {
    }
}

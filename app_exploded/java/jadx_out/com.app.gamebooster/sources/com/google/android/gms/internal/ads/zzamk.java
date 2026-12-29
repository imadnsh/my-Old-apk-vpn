package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzamk {
    public final zzaia zza;
    public zzanh zzd;
    public zzame zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    private zzv zzl;
    private zzv zzm;
    private boolean zzn;
    public final zzang zzb = new zzang();
    public final zzey zzc = new zzey();
    private final zzey zzj = new zzey(1);
    private final zzey zzk = new zzey();

    public zzamk(zzaia zzaiaVar, zzanh zzanhVar, zzame zzameVar, zzv zzvVar) {
        this.zza = zzaiaVar;
        this.zzd = zzanhVar;
        this.zze = zzameVar;
        this.zzm = zzvVar;
        if (zzagn.zza(zzvVar.zzp)) {
            this.zzl = zzvVar;
        }
        zza(zzanhVar, zzameVar);
    }

    public final void zza(zzanh zzanhVar, zzame zzameVar) {
        this.zzd = zzanhVar;
        this.zze = zzameVar;
        if (this.zzl == null) {
            this.zza.zzD(this.zzm);
        }
        zzc();
    }

    public final void zzb(zzq zzqVar) {
        zzane zzaneVar = this.zzd.zza;
        zzame zzameVar = this.zzb.zza;
        String str = zzfq.zza;
        zzanf zza = zzaneVar.zza(zzameVar.zza);
        zzq zzb = zzqVar.zzb(zza != null ? zza.zzb : null);
        zzt zza2 = this.zzm.zza();
        zza2.zzs(zzb);
        zzv zzQ = zza2.zzQ();
        if (this.zzl != null) {
            this.zzl = zzQ;
        } else {
            this.zza.zzD(zzQ);
        }
    }

    public final void zzc() {
        zzang zzangVar = this.zzb;
        zzangVar.zzd = 0;
        zzangVar.zzp = 0L;
        zzangVar.zzq = false;
        zzangVar.zzk = false;
        zzangVar.zzo = false;
        zzangVar.zzm = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzn = false;
    }

    public final long zzd() {
        if (!this.zzn) {
            return this.zzd.zzf[this.zzf];
        }
        zzang zzangVar = this.zzb;
        return zzangVar.zzi[this.zzf];
    }

    public final long zze() {
        return !this.zzn ? this.zzd.zzc[this.zzf] : this.zzb.zzf[this.zzh];
    }

    public final int zzf() {
        return !this.zzn ? this.zzd.zzd[this.zzf] : this.zzb.zzh[this.zzf];
    }

    public final int zzg() {
        int i = !this.zzn ? this.zzd.zzg[this.zzf] : this.zzb.zzj[this.zzf] ? 1 : 0;
        return zzj() != null ? i | 1073741824 : i;
    }

    public final boolean zzh() {
        this.zzf++;
        if (!this.zzn) {
            return false;
        }
        int i = this.zzg + 1;
        this.zzg = i;
        int[] iArr = this.zzb.zzg;
        int i2 = this.zzh;
        if (i != iArr[i2]) {
            return true;
        }
        this.zzh = i2 + 1;
        this.zzg = 0;
        return false;
    }

    public final int zzi(int i, int i2) {
        zzey zzeyVar;
        zzanf zzj = zzj();
        if (zzj == null) {
            return 0;
        }
        int i3 = zzj.zzd;
        if (i3 != 0) {
            zzeyVar = this.zzb.zzn;
        } else {
            byte[] bArr = zzj.zze;
            String str = zzfq.zza;
            zzey zzeyVar2 = this.zzk;
            int length = bArr.length;
            zzeyVar2.zzb(bArr, length);
            zzeyVar = zzeyVar2;
            i3 = length;
        }
        zzang zzangVar = this.zzb;
        boolean zzb = zzangVar.zzb(this.zzf);
        boolean z = zzb || i2 != 0;
        zzey zzeyVar3 = this.zzj;
        zzeyVar3.zzi()[0] = (byte) ((true != z ? 0 : 128) | i3);
        zzeyVar3.zzh(0);
        zzaia zzaiaVar = this.zza;
        zzaiaVar.zzd(zzeyVar3, 1, 1);
        zzaiaVar.zzd(zzeyVar, i3, 1);
        if (!z) {
            return i3 + 1;
        }
        if (!zzb) {
            zzey zzeyVar4 = this.zzc;
            zzeyVar4.zza(8);
            byte[] zzi = zzeyVar4.zzi();
            zzi[0] = 0;
            zzi[1] = 1;
            zzi[2] = 0;
            zzi[3] = (byte) i2;
            zzi[4] = (byte) ((i >> 24) & 255);
            zzi[5] = (byte) ((i >> 16) & 255);
            zzi[6] = (byte) ((i >> 8) & 255);
            zzi[7] = (byte) (i & 255);
            zzaiaVar.zzd(zzeyVar4, 8, 1);
            return i3 + 9;
        }
        int i4 = i3 + 1;
        zzey zzeyVar5 = zzangVar.zzn;
        int zzt = zzeyVar5.zzt();
        zzeyVar5.zzk(-2);
        int i5 = (zzt * 6) + 2;
        if (i2 != 0) {
            zzey zzeyVar6 = this.zzc;
            zzeyVar6.zza(i5);
            byte[] zzi2 = zzeyVar6.zzi();
            zzeyVar5.zzm(zzi2, 0, i5);
            int i6 = (((zzi2[2] & 255) << 8) | (zzi2[3] & 255)) + i2;
            zzi2[2] = (byte) ((i6 >> 8) & 255);
            zzi2[3] = (byte) (i6 & 255);
            zzeyVar5 = zzeyVar6;
        }
        zzaiaVar.zzd(zzeyVar5, i5, 1);
        return i4 + i5;
    }

    public final zzanf zzj() {
        if (!this.zzn) {
            return null;
        }
        zzang zzangVar = this.zzb;
        zzame zzameVar = zzangVar.zza;
        String str = zzfq.zza;
        int i = zzameVar.zza;
        zzanf zzanfVar = zzangVar.zzm;
        if (zzanfVar == null) {
            zzanfVar = this.zzd.zza.zza(i);
        }
        if (zzanfVar == null || !zzanfVar.zza) {
            return null;
        }
        return zzanfVar;
    }

    public final /* synthetic */ zzv zzk() {
        return this.zzl;
    }

    public final /* synthetic */ void zzl(zzv zzvVar) {
        this.zzl = null;
    }

    public final /* synthetic */ zzv zzm() {
        return this.zzm;
    }

    public final /* synthetic */ void zzn(zzv zzvVar) {
        this.zzm = zzvVar;
    }

    public final /* synthetic */ boolean zzo() {
        return this.zzn;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzn = true;
    }
}

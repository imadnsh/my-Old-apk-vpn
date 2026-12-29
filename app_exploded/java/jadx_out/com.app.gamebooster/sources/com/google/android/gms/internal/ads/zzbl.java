package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class zzbl {
    public final boolean zzB;
    public final zzgze zzH;
    public final zzgzl zzI;
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zzi;
    public final int zzj;
    public final boolean zzk;
    public final boolean zzl;
    public final zzgzb zzm;
    public final zzgzb zzn;
    public final zzgzb zzo;
    public final zzgzb zzq;
    public final zzgzb zzr;
    public final int zzt;
    public final int zzu;
    public final zzgzb zzv;
    public final zzbj zzw;
    public final zzgzb zzy;
    public final zzgzb zzz;
    public final int zze = 0;
    public final int zzf = 0;
    public final int zzg = 0;
    public final int zzh = 0;
    public final int zzp = 0;
    public final int zzs = 0;
    public final boolean zzx = false;
    public final int zzA = 0;
    public final int zzC = 0;
    public final boolean zzD = false;
    public final boolean zzE = false;
    public final boolean zzF = false;
    public final boolean zzG = false;

    static {
        new zzbl(new zzbk());
        String str = zzfq.zza;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
        Integer.toString(35, 36);
        Integer.toString(36, 36);
        Integer.toString(37, 36);
        Integer.toString(38, 36);
    }

    public zzbl(zzbk zzbkVar) {
        this.zza = zzbkVar.zzb();
        this.zzb = zzbkVar.zzc();
        this.zzc = zzbkVar.zzd();
        this.zzd = zzbkVar.zze();
        this.zzi = zzbkVar.zzf();
        this.zzj = zzbkVar.zzg();
        this.zzk = zzbkVar.zzh();
        this.zzl = zzbkVar.zzi();
        this.zzm = zzbkVar.zzj();
        this.zzn = zzbkVar.zzk();
        this.zzo = zzbkVar.zzl();
        this.zzq = zzbkVar.zzm();
        this.zzt = zzbkVar.zzo();
        this.zzr = zzbkVar.zzn();
        this.zzu = zzbkVar.zzp();
        this.zzv = zzbkVar.zzq();
        this.zzw = zzbkVar.zzr();
        this.zzy = zzbkVar.zzs();
        this.zzB = zzbkVar.zzt();
        this.zzz = zzbkVar.zzu();
        this.zzH = zzgze.zzc(zzbkVar.zzv());
        this.zzI = zzgzl.zzp(zzbkVar.zzw());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzbl zzblVar = (zzbl) obj;
            if (this.zza == zzblVar.zza && this.zzb == zzblVar.zzb && this.zzc == zzblVar.zzc && this.zzd == zzblVar.zzd && this.zzl == zzblVar.zzl && this.zzi == zzblVar.zzi && this.zzj == zzblVar.zzj && this.zzk == zzblVar.zzk && this.zzm.equals(zzblVar.zzm) && this.zzn.equals(zzblVar.zzn) && this.zzo.equals(zzblVar.zzo) && this.zzq.equals(zzblVar.zzq) && this.zzt == zzblVar.zzt && this.zzr.equals(zzblVar.zzr) && this.zzu == zzblVar.zzu && this.zzv.equals(zzblVar.zzv) && this.zzw.equals(zzblVar.zzw) && this.zzz.equals(zzblVar.zzz) && this.zzy.equals(zzblVar.zzy) && this.zzB == zzblVar.zzB && this.zzH.equals(zzblVar.zzH) && this.zzI.equals(zzblVar.zzI)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = ((((((this.zza + 31) * 31) + this.zzb) * 31) + this.zzc) * 31) + this.zzd;
        zzgzb zzgzbVar = this.zzm;
        int hashCode = zzgzbVar.hashCode() + (((((((((i * 28629151) + (this.zzl ? 1 : 0)) * 31) + this.zzi) * 31) + this.zzj) * 31) + (this.zzk ? 1 : 0)) * 31);
        int hashCode2 = this.zzn.hashCode() + (hashCode * 31);
        int hashCode3 = this.zzo.hashCode() + (hashCode2 * 31);
        int hashCode4 = this.zzq.hashCode() + (hashCode3 * 961);
        zzgzb zzgzbVar2 = this.zzr;
        int hashCode5 = zzgzbVar2.hashCode() + (((hashCode4 * 961) + this.zzt) * 31);
        zzgzb zzgzbVar3 = this.zzv;
        int hashCode6 = (zzgzbVar3.hashCode() + (((hashCode5 * 31) + this.zzu) * 31)) * 31;
        int hashCode7 = this.zzy.hashCode() + ((hashCode6 + 29791) * 961);
        zzgzb zzgzbVar4 = this.zzz;
        int hashCode8 = zzgzbVar4.hashCode() + (((hashCode7 * 961) + (this.zzB ? 1 : 0)) * 31);
        int hashCode9 = this.zzH.hashCode() + (hashCode8 * 887503681);
        return this.zzI.hashCode() + (hashCode9 * 31);
    }
}

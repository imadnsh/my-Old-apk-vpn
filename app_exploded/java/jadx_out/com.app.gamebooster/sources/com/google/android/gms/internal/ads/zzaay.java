package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzaay extends zzaba implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;

    public zzaay(int i, zzbg zzbgVar, int i2, zzaaw zzaawVar, int i3, String str, String str2) {
        super(i, zzbgVar, i2);
        int i4;
        int i5 = 0;
        this.zzf = zznk.zzad(i3, false);
        int i6 = this.zzd.zze;
        int i7 = zzaawVar.zzC;
        this.zzg = 1 == (i6 & 1);
        this.zzh = (i6 & 2) != 0;
        zzgzb zzj = str2 != null ? zzgzb.zzj(str2) : zzaawVar.zzy.isEmpty() ? zzgzb.zzj("") : zzaawVar.zzy;
        int i8 = 0;
        while (true) {
            if (i8 >= zzj.size()) {
                i4 = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = zzabi.zzl(this.zzd, (String) zzj.get(i8), false);
                if (i4 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.zzi = i8;
        this.zzj = i4;
        int zzo = zzabi.zzo(this.zzd.zzf, str2 != null ? 1088 : 0);
        this.zzk = zzo;
        zzv zzvVar = this.zzd;
        this.zzn = (1088 & zzvVar.zzf) != 0;
        int zzp = zzabi.zzp(zzvVar, zzaawVar.zzz);
        this.zzl = zzp;
        int zzl = zzabi.zzl(this.zzd, str, zzabi.zzk(str) == null);
        this.zzm = zzl;
        boolean z = i4 > 0 || (zzaawVar.zzy.isEmpty() && zzo > 0) || ((zzaawVar.zzy.isEmpty() && zzp != Integer.MAX_VALUE) || this.zzg || (this.zzh && zzl > 0));
        if (zznk.zzad(i3, zzaawVar.zzV) && z) {
            i5 = 1;
        }
        this.zze = i5;
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzaay zzaayVar) {
        zzgyo zza = zzgyo.zzg().zzd(this.zzf, zzaayVar.zzf).zza(Integer.valueOf(this.zzi), Integer.valueOf(zzaayVar.zzi), zzhav.zzb().zza());
        int i = this.zzj;
        zzgyo zzb = zza.zzb(i, zzaayVar.zzj);
        int i2 = this.zzk;
        zzgyo zzb2 = zzb.zzb(i2, zzaayVar.zzk).zza(Integer.valueOf(this.zzl), Integer.valueOf(zzaayVar.zzl), zzhav.zzb().zza()).zzd(this.zzg, zzaayVar.zzg).zza(Boolean.valueOf(this.zzh), Boolean.valueOf(zzaayVar.zzh), i == 0 ? zzhav.zzb() : zzhav.zzb().zza()).zzb(this.zzm, zzaayVar.zzm);
        if (i2 == 0) {
            zzb2 = zzb2.zzc(this.zzn, zzaayVar.zzn);
        }
        return zzb2.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final /* bridge */ /* synthetic */ boolean zzc(zzaba zzabaVar) {
        return false;
    }
}

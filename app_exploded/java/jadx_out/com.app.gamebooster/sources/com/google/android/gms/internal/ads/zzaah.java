package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzaah extends zzaba implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final String zzg;
    private final zzaaw zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final int zzu;
    private final boolean zzv;
    private final boolean zzw;
    private final boolean zzx;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f7 A[LOOP:1: B:28:0x00f4->B:30:0x00f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013a A[EDGE_INSN: B:80:0x013a->B:48:0x013a BREAK  A[LOOP:3: B:40:0x011b->B:78:0x0137], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00af A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzaah(int r7, com.google.android.gms.internal.ads.zzbg r8, int r9, com.google.android.gms.internal.ads.zzaaw r10, int r11, boolean r12, com.google.android.gms.internal.ads.zzgwa r13, int r14) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaah.<init>(int, com.google.android.gms.internal.ads.zzbg, int, com.google.android.gms.internal.ads.zzaaw, int, boolean, com.google.android.gms.internal.ads.zzgwa, int):void");
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzaah zzaahVar) {
        zzhav zzhavVar;
        zzhav zza;
        boolean z = this.zzf;
        if (z && this.zzi) {
            zza = zzabi.zzc;
        } else {
            zzhavVar = zzabi.zzc;
            zza = zzhavVar.zza();
        }
        zzgyo zza2 = zzgyo.zzg().zzd(this.zzi, zzaahVar.zzi).zza(Integer.valueOf(this.zzk), Integer.valueOf(zzaahVar.zzk), zzhav.zzb().zza()).zzb(this.zzj, zzaahVar.zzj).zzb(this.zzl, zzaahVar.zzl).zza(Integer.valueOf(this.zzm), Integer.valueOf(zzaahVar.zzm), zzhav.zzb().zza()).zzd(this.zzq, zzaahVar.zzq).zzd(this.zzn, zzaahVar.zzn).zza(Integer.valueOf(this.zzo), Integer.valueOf(zzaahVar.zzo), zzhav.zzb().zza()).zzb(this.zzp, zzaahVar.zzp).zzd(z, zzaahVar.zzf).zza(Integer.valueOf(this.zzu), Integer.valueOf(zzaahVar.zzu), zzhav.zzb().zza());
        boolean z2 = this.zzh.zzF;
        zzgyo zza3 = zza2.zzd(this.zzv, zzaahVar.zzv).zzd(this.zzw, zzaahVar.zzw).zzd(this.zzx, zzaahVar.zzx).zza(Integer.valueOf(this.zzr), Integer.valueOf(zzaahVar.zzr), zza).zza(Integer.valueOf(this.zzs), Integer.valueOf(zzaahVar.zzs), zza);
        if (Objects.equals(this.zzg, zzaahVar.zzg)) {
            zza3 = zza3.zza(Integer.valueOf(this.zzt), Integer.valueOf(zzaahVar.zzt), zza);
        }
        return zza3.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaba
    public final /* bridge */ /* synthetic */ boolean zzc(zzaba zzabaVar) {
        String str;
        int i;
        zzaah zzaahVar = (zzaah) zzabaVar;
        boolean z = this.zzh.zzR;
        zzv zzvVar = this.zzd;
        int i2 = zzvVar.zzI;
        if (i2 == -1) {
            return false;
        }
        zzv zzvVar2 = zzaahVar.zzd;
        return i2 == zzvVar2.zzI && (str = zzvVar.zzp) != null && TextUtils.equals(str, zzvVar2.zzp) && (i = zzvVar.zzK) != -1 && i == zzvVar2.zzK && this.zzv == zzaahVar.zzv && this.zzw == zzaahVar.zzw;
    }
}

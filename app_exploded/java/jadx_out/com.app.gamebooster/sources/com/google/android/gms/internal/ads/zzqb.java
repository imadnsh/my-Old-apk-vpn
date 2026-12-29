package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzqb {
    final /* synthetic */ zzqc zza;
    private final String zzb;
    private int zzc;
    private long zzd;
    private zzxt zze;
    private boolean zzf;
    private boolean zzg;

    public zzqb(zzqc zzqcVar, String str, int i, zzxt zzxtVar) {
        Objects.requireNonNull(zzqcVar);
        this.zza = zzqcVar;
        this.zzb = str;
        this.zzc = i;
        this.zzd = zzxtVar == null ? -1L : zzxtVar.zzd;
        if (zzxtVar == null || !zzxtVar.zzb()) {
            return;
        }
        this.zze = zzxtVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r9.zza()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zza(com.google.android.gms.internal.ads.zzbf r8, com.google.android.gms.internal.ads.zzbf r9) {
        /*
            r7 = this;
            int r0 = r7.zzc
            int r1 = r8.zza()
            r2 = 0
            r3 = -1
            if (r0 < r1) goto L13
            int r8 = r9.zza()
            if (r0 >= r8) goto L11
            goto L44
        L11:
            r0 = r3
            goto L44
        L13:
            com.google.android.gms.internal.ads.zzqc r1 = r7.zza
            com.google.android.gms.internal.ads.zzbe r4 = r1.zzj()
            r5 = 0
            r8.zzb(r0, r4, r5)
            com.google.android.gms.internal.ads.zzbe r0 = r1.zzj()
            int r0 = r0.zzn
        L24:
            com.google.android.gms.internal.ads.zzbe r4 = r1.zzj()
            int r4 = r4.zzo
            if (r0 > r4) goto L11
            java.lang.Object r4 = r8.zzf(r0)
            int r4 = r9.zze(r4)
            if (r4 == r3) goto L41
            com.google.android.gms.internal.ads.zzbd r8 = r1.zzk()
            com.google.android.gms.internal.ads.zzbd r8 = r9.zzd(r4, r8, r2)
            int r0 = r8.zzc
            goto L44
        L41:
            int r0 = r0 + 1
            goto L24
        L44:
            r7.zzc = r0
            if (r0 != r3) goto L49
            return r2
        L49:
            com.google.android.gms.internal.ads.zzxt r8 = r7.zze
            r0 = 1
            if (r8 != 0) goto L4f
            return r0
        L4f:
            java.lang.Object r8 = r8.zza
            int r8 = r9.zze(r8)
            if (r8 == r3) goto L58
            return r0
        L58:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqb.zza(com.google.android.gms.internal.ads.zzbf, com.google.android.gms.internal.ads.zzbf):boolean");
    }

    public final boolean zzb(int i, zzxt zzxtVar) {
        if (zzxtVar != null) {
            long j = zzxtVar.zzd;
            if (j != -1) {
                zzxt zzxtVar2 = this.zze;
                return zzxtVar2 == null ? !zzxtVar.zzb() && j == this.zzd : j == zzxtVar2.zzd && zzxtVar.zzb == zzxtVar2.zzb && zzxtVar.zzc == zzxtVar2.zzc;
            }
        }
        return i == this.zzc;
    }

    public final void zzc(int i, zzxt zzxtVar) {
        if (this.zzd == -1 && i == this.zzc && zzxtVar != null) {
            zzqc zzqcVar = this.zza;
            long j = zzxtVar.zzd;
            if (j >= zzqcVar.zzi()) {
                this.zzd = j;
            }
        }
    }

    public final boolean zzd(zznv zznvVar) {
        zzxt zzxtVar = zznvVar.zzd;
        if (zzxtVar == null) {
            return this.zzc != zznvVar.zzc;
        }
        long j = this.zzd;
        if (j == -1) {
            return false;
        }
        long j2 = zzxtVar.zzd;
        if (j2 > j) {
            return true;
        }
        if (this.zze == null) {
            return false;
        }
        zzbf zzbfVar = zznvVar.zzb;
        int zze = zzbfVar.zze(zzxtVar.zza);
        int zze2 = zzbfVar.zze(this.zze.zza);
        zzxt zzxtVar2 = this.zze;
        if (j2 < zzxtVar2.zzd || zze < zze2) {
            return false;
        }
        if (zze > zze2) {
            return true;
        }
        if (!zzxtVar.zzb()) {
            int i = zzxtVar.zze;
            return i == -1 || i > zzxtVar2.zzb;
        }
        int i2 = zzxtVar.zzb;
        int i3 = zzxtVar.zzc;
        int i4 = zzxtVar2.zzb;
        if (i2 <= i4) {
            return i2 == i4 && i3 > zzxtVar2.zzc;
        }
        return true;
    }

    public final /* synthetic */ String zze() {
        return this.zzb;
    }

    public final /* synthetic */ int zzf() {
        return this.zzc;
    }

    public final /* synthetic */ long zzg() {
        return this.zzd;
    }

    public final /* synthetic */ zzxt zzh() {
        return this.zze;
    }

    public final /* synthetic */ boolean zzi() {
        return this.zzf;
    }

    public final /* synthetic */ void zzj(boolean z) {
        this.zzf = true;
    }

    public final /* synthetic */ boolean zzk() {
        return this.zzg;
    }

    public final /* synthetic */ void zzl(boolean z) {
        this.zzg = true;
    }
}

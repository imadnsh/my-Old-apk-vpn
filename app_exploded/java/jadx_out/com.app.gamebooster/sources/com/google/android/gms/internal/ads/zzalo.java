package com.google.android.gms.internal.ads;

import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzalo implements zzaln {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    private zzalo(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j;
        this.zzd = j3;
        this.zze = zzall.zza(j3 - j2, j);
    }

    public static zzalo zze(long j, long j2, zzahl zzahlVar, zzey zzeyVar) {
        int zzs;
        zzeyVar.zzk(6);
        int zzB = zzeyVar.zzB();
        long j3 = zzahlVar.zzc;
        long j4 = zzB;
        if (zzeyVar.zzB() <= 0) {
            return null;
        }
        long zzu = zzfq.zzu((r4 * zzahlVar.zzg) - 1, zzahlVar.zzd);
        int zzt = zzeyVar.zzt();
        int zzt2 = zzeyVar.zzt();
        int zzt3 = zzeyVar.zzt();
        zzeyVar.zzk(2);
        long[] jArr = new long[zzt];
        long[] jArr2 = new long[zzt];
        int i = 0;
        long j5 = j2 + zzahlVar.zzc;
        while (i < zzt) {
            long[] jArr3 = jArr2;
            int i2 = i;
            jArr[i2] = (i * zzu) / zzt;
            jArr3[i2] = j5;
            if (zzt3 == 1) {
                zzs = zzeyVar.zzs();
            } else if (zzt3 == 2) {
                zzs = zzeyVar.zzt();
            } else if (zzt3 == 3) {
                zzs = zzeyVar.zzx();
            } else {
                if (zzt3 != 4) {
                    return null;
                }
                zzs = zzeyVar.zzH();
            }
            j5 += zzs * zzt2;
            i = i2 + 1;
            jArr2 = jArr3;
        }
        long[] jArr4 = jArr2;
        long j6 = j2 + j3;
        long j7 = j4 + j6;
        if (j != -1 && j != j7) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 27 + String.valueOf(j7).length());
            AbstractC0804Lz.m4607x(sb, "VBRI data size mismatch: ", j, ", ");
            sb.append(j7);
            zzeh.zzc("VbriSeeker", sb.toString());
        }
        if (j7 != j5) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j5).length() + String.valueOf(j7).length() + 43 + 28);
            AbstractC0804Lz.m4607x(sb2, "VBRI bytes and ToC mismatch (using max): ", j7, ", ");
            sb2.append(j5);
            sb2.append("\nSeeking will be inaccurate.");
            zzeh.zzc("VbriSeeker", sb2.toString());
            j7 = Math.max(j7, j5);
        }
        return new zzalo(jArr, jArr4, zzu, j6, j7);
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        long[] jArr = this.zza;
        int zzo = zzfq.zzo(jArr, j, true, true);
        long j2 = jArr[zzo];
        long[] jArr2 = this.zzb;
        zzahs zzahsVar = new zzahs(j2, jArr2[zzo]);
        if (zzahsVar.zzb >= j || zzo == jArr.length - 1) {
            return new zzahp(zzahsVar, zzahsVar);
        }
        int i = zzo + 1;
        return new zzahp(zzahsVar, new zzahs(jArr[i], jArr2[i]));
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzi(long j) {
        return this.zza[zzfq.zzo(this.zzb, j, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzj() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final int zzk() {
        return this.zze;
    }
}

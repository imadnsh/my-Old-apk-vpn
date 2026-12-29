package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzzl implements zzaia {
    private zzv zzC;
    private boolean zzE;
    private boolean zzF;
    private long zzG;
    private int zzH;
    private final zzzg zza;
    private final zzux zzd;
    private final zzus zze;
    private zzzk zzf;
    private zzv zzg;
    private zzuq zzh;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzz;
    private final zzzh zzb = new zzzh();
    private int zzi = 1000;
    private long[] zzj = new long[1000];
    private long[] zzk = new long[1000];
    private long[] zzn = new long[1000];
    private int[] zzm = new int[1000];
    private int[] zzl = new int[1000];
    private zzahz[] zzo = new zzahz[1000];
    private final zzzs zzc = new zzzs(zzzi.zza);
    private long zzt = Long.MIN_VALUE;
    private long zzv = Long.MIN_VALUE;
    private long zzw = Long.MIN_VALUE;
    private boolean zzB = true;
    private boolean zzA = true;
    private boolean zzD = true;
    private long zzu = Long.MIN_VALUE;
    private int zzx = -1;
    private int zzy = -1;

    public zzzl(zzabv zzabvVar, zzux zzuxVar, zzus zzusVar) {
        this.zzd = zzuxVar;
        this.zze = zzusVar;
        this.zza = new zzzg(zzabvVar);
    }

    private final void zzE(int i, int i2) {
        if (i2 == 0) {
            zzzg zzzgVar = this.zza;
            zzzgVar.zzb(zzzgVar.zzg() - i);
        }
    }

    private final synchronized void zzF() {
        this.zzs = 0;
        this.zza.zzc();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
    
        if (r6.zzz != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        if (r2 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r8 = r6.zzC;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        if (r8 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        if (r9 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
    
        if (r8 == r6.zzg) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008b, code lost:
    
        zzO(r8, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x008f, code lost:
    
        return -5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final synchronized int zzG(com.google.android.gms.internal.ads.zzme r7, com.google.android.gms.internal.ads.zzjc r8, boolean r9, boolean r10, com.google.android.gms.internal.ads.zzzh r11) {
        /*
            r6 = this;
            monitor-enter(r6)
            int r0 = r6.zzq     // Catch: java.lang.Throwable -> L52
            int r1 = r6.zzs     // Catch: java.lang.Throwable -> L52
            int r0 = r0 + r1
            int r1 = r6.zzx     // Catch: java.lang.Throwable -> L52
            r2 = 0
            r3 = -1
            if (r1 == r3) goto Lf
            if (r0 < r1) goto Lf
            r2 = 1
        Lf:
            boolean r1 = r6.zzM()     // Catch: java.lang.Throwable -> L52
            r4 = -5
            r5 = -4
            if (r1 == 0) goto L78
            boolean r1 = r6.zzN()     // Catch: java.lang.Throwable -> L52
            if (r1 != 0) goto L78
            if (r2 == 0) goto L20
            goto L78
        L20:
            com.google.android.gms.internal.ads.zzzs r1 = r6.zzc     // Catch: java.lang.Throwable -> L52
            java.lang.Object r0 = r1.zza(r0)     // Catch: java.lang.Throwable -> L52
            com.google.android.gms.internal.ads.zzzj r0 = (com.google.android.gms.internal.ads.zzzj) r0     // Catch: java.lang.Throwable -> L52
            com.google.android.gms.internal.ads.zzv r0 = r0.zza     // Catch: java.lang.Throwable -> L52
            if (r9 != 0) goto L73
            com.google.android.gms.internal.ads.zzv r9 = r6.zzg     // Catch: java.lang.Throwable -> L52
            if (r0 == r9) goto L31
            goto L73
        L31:
            int r7 = r6.zzs     // Catch: java.lang.Throwable -> L52
            int r7 = r6.zzT(r7)     // Catch: java.lang.Throwable -> L52
            boolean r9 = r6.zzP(r7)     // Catch: java.lang.Throwable -> L52
            if (r9 == 0) goto L90
            int[] r9 = r6.zzm     // Catch: java.lang.Throwable -> L52
            r9 = r9[r7]     // Catch: java.lang.Throwable -> L52
            r8.zzg(r9)     // Catch: java.lang.Throwable -> L52
            int r9 = r6.zzs     // Catch: java.lang.Throwable -> L52
            int r0 = r6.zzp     // Catch: java.lang.Throwable -> L52
            int r0 = r0 + r3
            if (r9 != r0) goto L59
            if (r10 != 0) goto L54
            boolean r9 = r6.zzz     // Catch: java.lang.Throwable -> L52
            if (r9 == 0) goto L59
            goto L54
        L52:
            r7 = move-exception
            goto L9d
        L54:
            r9 = 536870912(0x20000000, float:1.0842022E-19)
            r8.zzh(r9)     // Catch: java.lang.Throwable -> L52
        L59:
            long[] r9 = r6.zzn     // Catch: java.lang.Throwable -> L52
            r0 = r9[r7]     // Catch: java.lang.Throwable -> L52
            r8.zzd = r0     // Catch: java.lang.Throwable -> L52
            int[] r8 = r6.zzl     // Catch: java.lang.Throwable -> L52
            r8 = r8[r7]     // Catch: java.lang.Throwable -> L52
            r11.zza = r8     // Catch: java.lang.Throwable -> L52
            long[] r8 = r6.zzk     // Catch: java.lang.Throwable -> L52
            r9 = r8[r7]     // Catch: java.lang.Throwable -> L52
            r11.zzb = r9     // Catch: java.lang.Throwable -> L52
            com.google.android.gms.internal.ads.zzahz[] r8 = r6.zzo     // Catch: java.lang.Throwable -> L52
            r7 = r8[r7]     // Catch: java.lang.Throwable -> L52
            r11.zzc = r7     // Catch: java.lang.Throwable -> L52
            monitor-exit(r6)
            return r5
        L73:
            r6.zzO(r0, r7)     // Catch: java.lang.Throwable -> L52
            monitor-exit(r6)
            return r4
        L78:
            if (r10 != 0) goto L93
            boolean r10 = r6.zzz     // Catch: java.lang.Throwable -> L52
            if (r10 != 0) goto L93
            if (r2 == 0) goto L81
            goto L93
        L81:
            com.google.android.gms.internal.ads.zzv r8 = r6.zzC     // Catch: java.lang.Throwable -> L52
            if (r8 == 0) goto L90
            if (r9 != 0) goto L8b
            com.google.android.gms.internal.ads.zzv r9 = r6.zzg     // Catch: java.lang.Throwable -> L52
            if (r8 == r9) goto L90
        L8b:
            r6.zzO(r8, r7)     // Catch: java.lang.Throwable -> L52
            monitor-exit(r6)
            return r4
        L90:
            monitor-exit(r6)
            r7 = -3
            return r7
        L93:
            r7 = 4
            r8.zzg(r7)     // Catch: java.lang.Throwable -> L52
            r9 = -9223372036854775808
            r8.zzd = r9     // Catch: java.lang.Throwable -> L52
            monitor-exit(r6)
            return r5
        L9d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L52
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzzl.zzG(com.google.android.gms.internal.ads.zzme, com.google.android.gms.internal.ads.zzjc, boolean, boolean, com.google.android.gms.internal.ads.zzzh):int");
    }

    private final synchronized boolean zzH(zzv zzvVar) {
        try {
            this.zzB = false;
            if (Objects.equals(zzvVar, this.zzC)) {
                return false;
            }
            zzzs zzzsVar = this.zzc;
            if (zzzsVar.zzg() || !((zzzj) zzzsVar.zzc()).zza.equals(zzvVar)) {
                this.zzC = zzvVar;
            } else {
                this.zzC = ((zzzj) zzzsVar.zzc()).zza;
            }
            boolean z = this.zzD;
            zzv zzvVar2 = this.zzC;
            String str = zzvVar2.zzp;
            this.zzD = z & (zzas.zzf(str) == 1 && zzas.zzd(str, zzvVar2.zzk));
            this.zzE = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized long zzI(long j, boolean z, boolean z2) {
        Throwable th;
        try {
            try {
                int i = this.zzp;
                if (i != 0) {
                    long[] jArr = this.zzn;
                    int i2 = this.zzr;
                    if (j >= jArr[i2]) {
                        if (z2) {
                            try {
                                int i3 = this.zzs;
                                if (i3 != i) {
                                    i = i3 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int zzQ = zzQ(i2, i, j, false);
                        if (zzQ != -1) {
                            return zzR(zzQ);
                        }
                        return -1L;
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private final synchronized long zzJ() {
        int i = this.zzp;
        if (i == 0) {
            return -1L;
        }
        return zzR(i);
    }

    private final void zzK() {
        if (this.zzh != null) {
            this.zzh = null;
            this.zzg = null;
        }
    }

    private final synchronized void zzL(long j, int i, long j2, int i2, zzahz zzahzVar) {
        int i3;
        try {
            int i4 = this.zzp;
            if (i4 > 0) {
                int zzT = zzT(i4 - 1);
                zzgvz.zza(this.zzk[zzT] + ((long) this.zzl[zzT]) <= j2);
            }
            int i5 = 536870912 & i;
            this.zzz = i5 != 0;
            this.zzw = Math.max(this.zzw, j);
            int i6 = this.zzq;
            int i7 = this.zzp;
            int i8 = i6 + i7;
            long j3 = this.zzu;
            if (j3 != Long.MIN_VALUE && this.zzx == -1) {
                if (j >= j3) {
                    int i9 = this.zzy;
                    if (i9 == -1) {
                        this.zzy = i8;
                        i9 = i8;
                    }
                    int i10 = (i8 - i9) + 1;
                    int i11 = i & 1;
                    zzv zzvVar = this.zzC;
                    int i12 = 16;
                    if (zzvVar != null && (i3 = zzvVar.zzr) != -1) {
                        i12 = i3;
                    }
                    if (i10 >= i12 + 1 || i11 != 0 || i5 != 0) {
                        this.zzx = i9;
                    }
                }
                this.zzy = -1;
            }
            int zzT2 = zzT(i7);
            this.zzn[zzT2] = j;
            this.zzk[zzT2] = j2;
            this.zzl[zzT2] = i2;
            this.zzm[zzT2] = i;
            this.zzo[zzT2] = zzahzVar;
            this.zzj[zzT2] = 0;
            zzzs zzzsVar = this.zzc;
            if (zzzsVar.zzg() || !((zzzj) zzzsVar.zzc()).zza.equals(this.zzC)) {
                zzv zzvVar2 = this.zzC;
                if (zzvVar2 == null) {
                    throw null;
                }
                zzzsVar.zzb(this.zzq + this.zzp, new zzzj(zzvVar2, zzuw.zzb, null));
            }
            int i13 = this.zzp + 1;
            this.zzp = i13;
            int i14 = this.zzi;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                zzahz[] zzahzVarArr = new zzahz[i15];
                int i16 = this.zzr;
                int i17 = i14 - i16;
                System.arraycopy(this.zzk, i16, jArr2, 0, i17);
                System.arraycopy(this.zzn, this.zzr, jArr3, 0, i17);
                System.arraycopy(this.zzm, this.zzr, iArr, 0, i17);
                System.arraycopy(this.zzl, this.zzr, iArr2, 0, i17);
                System.arraycopy(this.zzo, this.zzr, zzahzVarArr, 0, i17);
                System.arraycopy(this.zzj, this.zzr, jArr, 0, i17);
                int i18 = this.zzr;
                System.arraycopy(this.zzk, 0, jArr2, i17, i18);
                System.arraycopy(this.zzn, 0, jArr3, i17, i18);
                System.arraycopy(this.zzm, 0, iArr, i17, i18);
                System.arraycopy(this.zzl, 0, iArr2, i17, i18);
                System.arraycopy(this.zzo, 0, zzahzVarArr, i17, i18);
                System.arraycopy(this.zzj, 0, jArr, i17, i18);
                this.zzk = jArr2;
                this.zzn = jArr3;
                this.zzm = iArr;
                this.zzl = iArr2;
                this.zzo = zzahzVarArr;
                this.zzj = jArr;
                this.zzr = 0;
                this.zzi = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean zzM() {
        return this.zzs != this.zzp;
    }

    private final boolean zzN() {
        int i;
        return this.zzx == -1 && (i = this.zzy) != -1 && this.zzq + this.zzs >= i;
    }

    private final void zzO(zzv zzvVar, zzme zzmeVar) {
        zzv zzvVar2 = this.zzg;
        zzq zzqVar = zzvVar2 == null ? null : zzvVar2.zzt;
        this.zzg = zzvVar;
        zzq zzqVar2 = zzvVar.zzt;
        zzux zzuxVar = this.zzd;
        zzmeVar.zzb = zzvVar.zzb(zzuxVar.zzb(zzvVar));
        zzmeVar.zza = this.zzh;
        if (zzvVar2 == null || !Objects.equals(zzqVar, zzqVar2)) {
            zzuq zza = zzuxVar.zza(this.zze, zzvVar);
            this.zzh = zza;
            zzmeVar.zza = zza;
        }
    }

    private final boolean zzP(int i) {
        if (this.zzh == null) {
            return true;
        }
        int i2 = this.zzm[i];
        return false;
    }

    private final int zzQ(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.zzn[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.zzm[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.zzi) {
                i = 0;
            }
        }
        return i3;
    }

    private final long zzR(int i) {
        this.zzv = Math.max(this.zzv, zzS(i));
        this.zzp -= i;
        int i2 = this.zzq + i;
        this.zzq = i2;
        int i3 = this.zzr + i;
        this.zzr = i3;
        int i4 = this.zzi;
        if (i3 >= i4) {
            this.zzr = i3 - i4;
        }
        int i5 = this.zzs - i;
        this.zzs = i5;
        if (i5 < 0) {
            this.zzs = 0;
        }
        this.zzc.zzd(i2);
        if (this.zzp != 0) {
            return this.zzk[this.zzr];
        }
        int i6 = this.zzr;
        if (i6 == 0) {
            i6 = this.zzi;
        }
        return this.zzk[i6 - 1] + this.zzl[r6];
    }

    private final long zzS(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int zzT = zzT(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.zzn[zzT]);
            if ((this.zzm[zzT] & 1) != 0) {
                return j;
            }
            zzT--;
            if (zzT == -1) {
                zzT = this.zzi - 1;
            }
        }
        return j;
    }

    private final int zzT(int i) {
        int i2 = this.zzr + i;
        int i3 = this.zzi;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final void zzA(long j, boolean z, boolean z2) {
        this.zza.zzf(zzI(j, false, z2));
    }

    public final void zzB() {
        this.zza.zzf(zzJ());
    }

    public final void zzC(zzzk zzzkVar) {
        this.zzf = zzzkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzD(zzv zzvVar) {
        boolean zzH = zzH(zzvVar);
        zzzk zzzkVar = this.zzf;
        if (zzzkVar == null || !zzH) {
            return;
        }
        zzzkVar.zzz(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i, boolean z, int i2) throws IOException {
        return this.zza.zzh(zzjVar, i, z);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i, int i2) {
        this.zza.zzi(zzeyVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zze(long j, int i, int i2, int i3, zzahz zzahzVar) {
        if (this.zzF) {
            if (Math.abs(j - this.zzG) <= 1000) {
                int i4 = this.zzH;
                if (i4 > 1) {
                    this.zzH = i4 - 1;
                } else {
                    this.zzF = false;
                }
                zzE(i2, i3);
                return;
            }
            if ((i & 1) == 0 || j <= this.zzw + 1000) {
                zzE(i2, i3);
                return;
            }
            this.zzF = false;
        }
        int i5 = i & 1;
        if (this.zzA) {
            if (i5 == 0) {
                zzE(i2, i3);
                return;
            }
            this.zzA = false;
        }
        if (this.zzD) {
            if (j < this.zzt) {
                zzE(i2, i3);
                return;
            } else if (i5 == 0) {
                if (!this.zzE) {
                    zzeh.zzc("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.zzC)));
                    this.zzE = true;
                }
                i |= 1;
            }
        }
        zzL(j, i, (this.zza.zzg() - i2) - i3, i2, zzahzVar);
    }

    public final void zzf() {
        zzg(true);
        zzK();
    }

    public final void zzg(boolean z) {
        this.zza.zza();
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzx = -1;
        this.zzy = -1;
        this.zzA = true;
        this.zzt = Long.MIN_VALUE;
        this.zzv = Long.MIN_VALUE;
        this.zzw = Long.MIN_VALUE;
        this.zzz = false;
        this.zzF = false;
        this.zzc.zzf();
        if (z) {
            this.zzC = null;
            this.zzB = true;
            this.zzD = true;
        }
    }

    public final void zzh(long j) {
        this.zzt = j;
    }

    public final synchronized void zzi(long j) {
        if (this.zzu == Long.MIN_VALUE) {
            return;
        }
        this.zzu = Long.MIN_VALUE;
        this.zzx = -1;
        this.zzy = -1;
    }

    public final void zzj() {
        int i = this.zzp;
        int i2 = 0;
        if (i <= 0) {
            this.zzF = false;
            this.zzH = 0;
            return;
        }
        this.zzA = false;
        int i3 = i - 1;
        this.zzG = this.zzn[zzT(i3)];
        while (i3 >= 0) {
            if (Math.abs(this.zzn[zzT(i3)] - this.zzG) > 1000) {
                break;
            }
            i2++;
            i3--;
        }
        this.zzH = i2;
        this.zzF = true;
    }

    public final int zzk() {
        return this.zzq + this.zzp;
    }

    public final void zzl(long j) {
        int i;
        long j2;
        if (this.zzp == 0) {
            return;
        }
        zzgvz.zza(j > zzs());
        int i2 = this.zzp;
        int zzT = zzT(i2 - 1);
        while (true) {
            i = this.zzs;
            if (i2 <= i || this.zzn[zzT] < j) {
                break;
            }
            i2--;
            zzT--;
            if (zzT == -1) {
                zzT = this.zzi - 1;
            }
        }
        int i3 = this.zzq;
        int i4 = i2 + i3;
        zzzg zzzgVar = this.zza;
        int i5 = this.zzp;
        int i6 = (i3 + i5) - i4;
        zzgvz.zza(i6 >= 0 && i6 <= i5 - i);
        int i7 = this.zzp - i6;
        this.zzp = i7;
        this.zzw = Math.max(this.zzv, zzS(i7));
        this.zzz = i6 == 0 && this.zzz;
        int i8 = this.zzx;
        if (i8 != -1 && i4 < i8) {
            this.zzx = -1;
        }
        int i9 = this.zzy;
        if (i9 != -1 && i4 < i9) {
            this.zzy = -1;
        }
        this.zzc.zze(i4);
        int i10 = this.zzp;
        if (i10 != 0) {
            j2 = this.zzk[zzT(i10 - 1)] + this.zzl[r10];
        } else {
            j2 = 0;
        }
        zzzgVar.zzb(j2);
    }

    public final void zzm() {
        zzB();
        zzK();
    }

    public final void zzn() throws IOException {
        zzuq zzuqVar = this.zzh;
        if (zzuqVar != null) {
            throw zzuqVar.zza();
        }
    }

    public final int zzo() {
        return this.zzq;
    }

    public final int zzp() {
        return this.zzq + this.zzs;
    }

    public final synchronized zzv zzq() {
        if (this.zzB) {
            return null;
        }
        return this.zzC;
    }

    public final synchronized long zzr() {
        return this.zzw;
    }

    public final synchronized long zzs() {
        return Math.max(this.zzv, zzS(this.zzs));
    }

    public final synchronized boolean zzt() {
        return this.zzz;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if (r4.zzz != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
    
        r5 = r4.zzC;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
    
        if (r5 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r5 == r4.zzg) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004e, code lost:
    
        r3 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean zzu(boolean r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.zzq     // Catch: java.lang.Throwable -> L3a
            int r1 = r4.zzs     // Catch: java.lang.Throwable -> L3a
            int r0 = r0 + r1
            int r1 = r4.zzx     // Catch: java.lang.Throwable -> L3a
            r2 = -1
            r3 = 1
            if (r1 == r2) goto L11
            if (r0 >= r1) goto Lf
            goto L11
        Lf:
            monitor-exit(r4)
            return r3
        L11:
            boolean r1 = r4.zzM()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L3c
            boolean r1 = r4.zzN()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L1e
            goto L3c
        L1e:
            com.google.android.gms.internal.ads.zzzs r5 = r4.zzc     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r5 = r5.zza(r0)     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.internal.ads.zzzj r5 = (com.google.android.gms.internal.ads.zzzj) r5     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.internal.ads.zzv r5 = r5.zza     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.internal.ads.zzv r0 = r4.zzg     // Catch: java.lang.Throwable -> L3a
            if (r5 == r0) goto L2e
            monitor-exit(r4)
            return r3
        L2e:
            int r5 = r4.zzs     // Catch: java.lang.Throwable -> L3a
            int r5 = r4.zzT(r5)     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r4.zzP(r5)     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r4)
            return r5
        L3a:
            r5 = move-exception
            goto L51
        L3c:
            if (r5 != 0) goto L4f
            boolean r5 = r4.zzz     // Catch: java.lang.Throwable -> L3a
            if (r5 != 0) goto L4f
            com.google.android.gms.internal.ads.zzv r5 = r4.zzC     // Catch: java.lang.Throwable -> L3a
            r0 = 0
            if (r5 == 0) goto L4e
            com.google.android.gms.internal.ads.zzv r1 = r4.zzg     // Catch: java.lang.Throwable -> L3a
            if (r5 == r1) goto L4c
            goto L4f
        L4c:
            monitor-exit(r4)
            return r0
        L4e:
            r3 = r0
        L4f:
            monitor-exit(r4)
            return r3
        L51:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzzl.zzu(boolean):boolean");
    }

    public final int zzv(zzme zzmeVar, zzjc zzjcVar, int i, boolean z) {
        boolean z2 = (i & 2) != 0;
        zzzh zzzhVar = this.zzb;
        int zzG = zzG(zzmeVar, zzjcVar, z2, z, zzzhVar);
        if (zzG != -4) {
            return zzG;
        }
        if (!zzjcVar.zzb()) {
            int i2 = i & 1;
            if ((i & 4) == 0) {
                if (i2 != 0) {
                    this.zza.zze(zzjcVar, zzzhVar);
                    return -4;
                }
                this.zza.zzd(zzjcVar, zzzhVar);
            } else if (i2 != 0) {
                return -4;
            }
            this.zzs++;
        }
        return -4;
    }

    public final synchronized boolean zzw(int i) {
        int i2;
        int i3;
        zzF();
        int i4 = this.zzq;
        if (i >= i4 && i <= this.zzp + i4 && (((i2 = this.zzx) == -1 || i < i2) && ((i3 = this.zzy) == -1 || i < i3))) {
            this.zzt = Long.MIN_VALUE;
            this.zzs = i - i4;
            return true;
        }
        return false;
    }

    public final synchronized boolean zzx(long j, boolean z) {
        Throwable th;
        long min;
        zzzl zzzlVar;
        long j2;
        int zzQ;
        try {
            try {
                zzF();
                int zzT = zzT(this.zzs);
                long j3 = this.zzu;
                if (j3 != Long.MIN_VALUE) {
                    try {
                        min = Math.min(this.zzw, j3);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    min = this.zzw;
                }
                if (zzM() && j >= this.zzn[zzT]) {
                    if (j > min) {
                        if (z) {
                            z = true;
                        }
                    }
                    if (this.zzD) {
                        zzQ = this.zzp - this.zzs;
                        int i = 0;
                        while (true) {
                            if (i >= zzQ) {
                                zzzlVar = this;
                                j2 = j;
                                if (!z) {
                                    zzQ = -1;
                                }
                            } else {
                                if (this.zzn[zzT] >= j) {
                                    j2 = j;
                                    zzQ = i;
                                    zzzlVar = this;
                                    break;
                                }
                                zzT++;
                                if (zzT == this.zzi) {
                                    zzT = 0;
                                }
                                i++;
                            }
                        }
                    } else {
                        zzzlVar = this;
                        j2 = j;
                        zzQ = zzzlVar.zzQ(zzT, this.zzp - this.zzs, j2, true);
                    }
                    if (zzQ == -1) {
                        return false;
                    }
                    zzzlVar.zzt = j2;
                    zzzlVar.zzs += zzQ;
                    return true;
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final synchronized int zzy(long j, boolean z) {
        Throwable th;
        try {
            try {
                int i = this.zzs;
                int zzT = zzT(i);
                if (!zzM() || j < this.zzn[zzT]) {
                    return 0;
                }
                if (j <= this.zzw || !z) {
                    int zzQ = zzQ(zzT, this.zzp - i, j, true);
                    if (zzQ == -1) {
                        return 0;
                    }
                    return zzQ;
                }
                try {
                    return this.zzp - i;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final synchronized void zzz(int i) {
        boolean z = false;
        if (i >= 0) {
            try {
                if (this.zzs + i <= this.zzp) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzgvz.zza(z);
        this.zzs += i;
    }
}

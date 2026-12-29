package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaml implements zzago {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzv zzb;
    private long zzA;
    private long zzB;
    private zzamk zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzagr zzI;
    private zzaia[] zzJ;
    private zzaia[] zzK;
    private boolean zzL;
    private boolean zzM;
    private long zzN;
    private long zzO;
    private final zzaof zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzey zzg;
    private final zzey zzh;
    private final zzey zzi;
    private final byte[] zzj;
    private final zzey zzk;
    private final zzajt zzl;
    private final zzey zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzhg zzp;
    private final zzagd zzq;
    private zzgzb zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;
    private zzey zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        zzt zztVar = new zzt();
        zztVar.zzo(MimeTypes.APPLICATION_EMSG);
        zzb = zztVar.zzQ();
    }

    @Deprecated
    public zzaml() {
        this(zzaof.zza, 32, null, null, zzgzb.zzi(), null);
    }

    private final void zzi() {
        this.zzs = 0;
        this.zzv = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:384:0x07a1, code lost:
    
        zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x07a4, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0423  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzj(long r56) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 1957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaml.zzj(long):void");
    }

    private static int zzk(int i) throws zzat {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw zzat.zzb(sb.toString(), null);
    }

    private static void zzl(zzey zzeyVar, int i, zzang zzangVar) throws zzat {
        zzeyVar.zzh(i + 8);
        int zzB = zzeyVar.zzB();
        int i2 = zzamd.zza;
        if ((zzB & 1) != 0) {
            throw zzat.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (zzB & 2) != 0;
        int zzH = zzeyVar.zzH();
        if (zzH == 0) {
            Arrays.fill(zzangVar.zzl, 0, zzangVar.zze, false);
            return;
        }
        int i3 = zzangVar.zze;
        if (zzH != i3) {
            throw zzat.zzb(AbstractC9327Mm1.m4804k(zzH, i3, "Senc sample count ", " is different from fragment sample count", new StringBuilder(String.valueOf(zzH).length() + 58 + String.valueOf(i3).length())), null);
        }
        Arrays.fill(zzangVar.zzl, 0, zzH, z);
        zzangVar.zza(zzeyVar.zzd());
        zzey zzeyVar2 = zzangVar.zzn;
        zzeyVar.zzm(zzeyVar2.zzi(), 0, zzeyVar2.zze());
        zzeyVar2.zzh(0);
        zzangVar.zzo = false;
    }

    private static Pair zzm(zzey zzeyVar, long j) throws zzat {
        long zzJ;
        long zzJ2;
        zzey zzeyVar2 = zzeyVar;
        zzeyVar2.zzh(8);
        int zzB = zzeyVar2.zzB();
        int i = zzamd.zza;
        zzeyVar2.zzk(4);
        int i2 = (zzB >> 24) & 255;
        long zzz = zzeyVar2.zzz();
        if (i2 == 0) {
            zzJ = zzeyVar2.zzz();
            zzJ2 = zzeyVar2.zzz();
        } else {
            zzJ = zzeyVar2.zzJ();
            zzJ2 = zzeyVar2.zzJ();
        }
        long j2 = zzJ2 + j;
        long zzw = zzfq.zzw(zzJ, C1848C.MICROS_PER_SECOND, zzz, RoundingMode.DOWN);
        zzeyVar2.zzk(2);
        int zzt = zzeyVar2.zzt();
        int[] iArr = new int[zzt];
        long[] jArr = new long[zzt];
        long[] jArr2 = new long[zzt];
        long[] jArr3 = new long[zzt];
        long j3 = j2;
        long j4 = zzw;
        int i3 = 0;
        while (i3 < zzt) {
            int zzB2 = zzeyVar2.zzB();
            if ((Integer.MIN_VALUE & zzB2) != 0) {
                throw zzat.zzb("Unhandled indirect reference", null);
            }
            long zzz2 = zzeyVar2.zzz();
            iArr[i3] = zzB2 & Integer.MAX_VALUE;
            jArr[i3] = j3;
            jArr3[i3] = j4;
            zzJ += zzz2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long zzw2 = zzfq.zzw(zzJ, C1848C.MICROS_PER_SECOND, zzz, RoundingMode.DOWN);
            jArr4[i3] = zzw2 - jArr5[i3];
            zzeyVar2.zzk(4);
            j3 += iArr[i3];
            i3++;
            zzeyVar2 = zzeyVar;
            zzt = zzt;
            j4 = zzw2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(zzw), new zzagc(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.gms.internal.ads.zzq zzn(java.util.List r19) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaml.zzn(java.util.List):com.google.android.gms.internal.ads.zzq");
    }

    private final void zzo(zzahr zzahrVar, zzaho zzahoVar) {
        this.zzI.zzx(zzahrVar);
        this.zzL = true;
        zzahoVar.zza = this.zzO;
        zzi();
    }

    private static final zzame zzp(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzame) sparseArray.valueAt(0);
        }
        zzame zzameVar = (zzame) sparseArray.get(i);
        zzameVar.getClass();
        return zzameVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzahv zza2 = zzanc.zza(zzagpVar);
        this.zzr = zza2 != null ? zzgzb.zzj(zza2) : zzgzb.zzi();
        return zza2 == null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final /* synthetic */ List zzb() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        int i;
        int i2 = this.zzd;
        if ((i2 & 32) == 0) {
            zzagrVar = new zzaoi(zzagrVar, this.zzc);
        }
        this.zzI = zzagrVar;
        zzi();
        zzaia[] zzaiaVarArr = new zzaia[2];
        this.zzJ = zzaiaVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            zzaiaVarArr[0] = this.zzI.zzt(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        zzaia[] zzaiaVarArr2 = (zzaia[]) zzfq.zzb(this.zzJ, i);
        this.zzJ = zzaiaVarArr2;
        for (zzaia zzaiaVar : zzaiaVarArr2) {
            zzaiaVar.zzD(zzb);
        }
        List list = this.zze;
        this.zzK = new zzaia[list.size()];
        while (i4 < this.zzK.length) {
            zzaia zzt = this.zzI.zzt(i3, 3);
            zzt.zzD((zzv) list.get(i4));
            this.zzK[i4] = zzt;
            i4++;
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x087a, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzc("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x00b2, code lost:
    
        if (r43.zzs != 3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x00b4, code lost:
    
        r43.zzD = r3.zzf();
        r2 = r3.zzd.zza.zzg.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x00c8, code lost:
    
        if (java.util.Objects.equals(r2, "video/avc") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x00ce, code lost:
    
        if ((r43.zzd & 64) == 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x00d0, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x00e3, code lost:
    
        r43.zzG = !r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x00ea, code lost:
    
        if (r3.zzf >= r3.zzi) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x00ec, code lost:
    
        r44.zzf(r43.zzD);
        r1 = r3.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x00f5, code lost:
    
        if (r1 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x00f8, code lost:
    
        r2 = r3.zzb;
        r5 = r2.zzn;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x00fe, code lost:
    
        if (r1 == 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0100, code lost:
    
        r5.zzk(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x0109, code lost:
    
        if (r2.zzb(r3.zzf) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x010b, code lost:
    
        r5.zzk(r5.zzt() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0118, code lost:
    
        if (r3.zzh() != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x011a, code lost:
    
        r43.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x011c, code lost:
    
        r43.zzs = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x011e, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0125, code lost:
    
        if (r3.zzd.zza.zzh != 1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0127, code lost:
    
        r43.zzD -= 8;
        r44.zzf(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x013e, code lost:
    
        if (androidx.media3.common.MimeTypes.AUDIO_AC4.equals(r3.zzd.zza.zzg.zzp) == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x0140, code lost:
    
        r43.zzE = r3.zzi(r43.zzD, 7);
        r2 = r43.zzD;
        r8 = r43.zzk;
        com.google.android.gms.internal.ads.zzafr.zzc(r2, r8);
        r3.zza.zzc(r8, 7);
        r2 = r43.zzE + 7;
        r43.zzE = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x0163, code lost:
    
        r43.zzD += r2;
        r43.zzs = 4;
        r43.zzF = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x015b, code lost:
    
        r2 = r3.zzi(r43.zzD, 0);
        r43.zzE = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x00d2, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x00da, code lost:
    
        if (java.util.Objects.equals(r2, "video/hevc") == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x00e0, code lost:
    
        if ((r43.zzd & 128) == 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x016d, code lost:
    
        r2 = r3.zzd.zza;
        r8 = r3.zza;
        r9 = r3.zzd();
        r5 = r2.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0179, code lost:
    
        if (r5 == 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x017b, code lost:
    
        r11 = r43.zzh;
        r12 = r11.zzi();
        r12[0] = 0;
        r12[1] = 0;
        r12[r25] = 0;
        r13 = 4 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x018d, code lost:
    
        if (r43.zzE >= r43.zzD) goto L572;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x018f, code lost:
    
        r4 = r43.zzF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0191, code lost:
    
        if (r4 != 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0196, code lost:
    
        if (r43.zzK.length > 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x019a, code lost:
    
        if (r43.zzG != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x019d, code lost:
    
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x01af, code lost:
    
        r44.zzc(r12, r13, r5 + r4);
        r11.zzh(r7);
        r6 = r11.zzB();
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x01bb, code lost:
    
        if (r6 < 0) goto L573;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x01bd, code lost:
    
        r43.zzF = r6 - r4;
        r6 = r43.zzg;
        r6.zzh(r7);
        r8.zzc(r6, 4);
        r43.zzE += 4;
        r43.zzD += r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x01d6, code lost:
    
        if (r43.zzK.length <= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x01d8, code lost:
    
        if (r4 <= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x01e0, code lost:
    
        if (com.google.android.gms.internal.ads.zzgv.zzb(r2.zzg, r12, 4) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x01e2, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x01e5, code lost:
    
        r43.zzH = r6;
        r8.zzc(r11, r4);
        r43.zzE += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x01ef, code lost:
    
        if (r4 <= 0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x01f3, code lost:
    
        if (r43.zzG != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x01fc, code lost:
    
        if (com.google.android.gms.internal.ads.zzgv.zzd(r12, 4, r4, r2.zzg) == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x01fe, code lost:
    
        r43.zzG = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x01e4, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x020f, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzb("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x019f, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzgv.zzc(r2.zzg);
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x01ac, code lost:
    
        if ((r5 + r4) <= (r43.zzD - r43.zzE)) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0212, code lost:
    
        if (r43.zzH == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0214, code lost:
    
        r6 = r43.zzi;
        r6.zza(r4);
        r44.zzc(r6.zzi(), r7, r43.zzF);
        r8.zzc(r6, r43.zzF);
        r4 = r43.zzF;
        r14 = com.google.android.gms.internal.ads.zzgv.zza(r6.zzi(), r6.zze());
        r6.zzh(r7);
        r6.zzf(r14);
        r14 = r2.zzg.zzr;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0240, code lost:
    
        if (r14 != (-1)) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0242, code lost:
    
        r14 = r43.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0248, code lost:
    
        if (r14.zzb() == 0) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x024a, code lost:
    
        r14.zza(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x0259, code lost:
    
        r7 = r43.zzp;
        r7.zzc(r9, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x0266, code lost:
    
        if ((r3.zzg() & 4) == 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0268, code lost:
    
        r7.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x0271, code lost:
    
        r43.zzE += r4;
        r43.zzF -= r4;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x024e, code lost:
    
        r15 = r43.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0254, code lost:
    
        if (r15.zzb() == r14) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0256, code lost:
    
        r15.zza(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x026c, code lost:
    
        r4 = r8.zza(r44, r4, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x02c7, code lost:
    
        r1 = r3.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x02cd, code lost:
    
        if (r43.zzG != false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x02cf, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x02d2, code lost:
    
        r11 = r1;
        r1 = r3.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x02d7, code lost:
    
        if (r1 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x02d9, code lost:
    
        r14 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x02de, code lost:
    
        r8.zze(r9, r11, r43.zzD, 0, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x02e4, code lost:
    
        r1 = r43.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x02ea, code lost:
    
        if (r1.isEmpty() != false) goto L577;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x02ec, code lost:
    
        r1 = (com.google.android.gms.internal.ads.zzami) r1.removeFirst();
        r2 = r43.zzy;
        r15 = r1.zzc;
        r43.zzy = r2 - r15;
        r4 = r1.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x02fd, code lost:
    
        if (r1.zzb == false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x02ff, code lost:
    
        r4 = r4 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0300, code lost:
    
        r12 = r4;
        r1 = r43.zzJ;
        r2 = r1.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x0305, code lost:
    
        if (r4 >= r2) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:551:0x0307, code lost:
    
        r1[r4].zze(r12, 1, r15, r43.zzy, null);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x031a, code lost:
    
        if (r3.zzh() != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x031c, code lost:
    
        r43.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x031f, code lost:
    
        r43.zzs = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x0323, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x02dd, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x027f, code lost:
    
        r4 = r3.zzk();
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0283, code lost:
    
        if (r4 != null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x028e, code lost:
    
        if (com.google.android.gms.internal.ads.zzagn.zza(r2.zzg.zzp) == false) goto L582;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x0290, code lost:
    
        r3.zzn(com.google.android.gms.internal.ads.zzagn.zzi(r44, r43.zzD, r3.zzm()));
        r2 = r3.zzm().zza();
        r2.zzs(r4.zzt);
        r8.zzD(r2.zzQ());
        r3.zzl(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x02b5, code lost:
    
        r2 = r43.zzE;
        r4 = r43.zzD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x02b9, code lost:
    
        if (r2 >= r4) goto L581;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x02bb, code lost:
    
        r43.zzE += r8.zza(r44, r4 - r2, false);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzago
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(com.google.android.gms.internal.ads.zzagp r44, com.google.android.gms.internal.ads.zzaho r45) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaml.zzd(com.google.android.gms.internal.ads.zzagp, com.google.android.gms.internal.ads.zzaho):int");
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((zzamk) sparseArray.valueAt(i)).zzc();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzd();
        this.zzz = j2;
        this.zzn.clear();
        this.zzO = -1L;
        zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public final /* synthetic */ void zzh(long j, zzey zzeyVar) {
        zzagb.zza(j, zzeyVar, this.zzK);
    }

    public zzaml(zzaof zzaofVar, int i, zzfn zzfnVar, zzane zzaneVar, List list, zzaia zzaiaVar) {
        this.zzc = zzaofVar;
        this.zzd = i;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzajt();
        this.zzm = new zzey(16);
        this.zzg = new zzey(zzgv.zza);
        this.zzh = new zzey(6);
        this.zzi = new zzey();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzey(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzgzb.zzi();
        this.zzA = C1848C.TIME_UNSET;
        this.zzz = C1848C.TIME_UNSET;
        this.zzB = C1848C.TIME_UNSET;
        this.zzI = zzagr.zza;
        this.zzJ = new zzaia[0];
        this.zzK = new zzaia[0];
        this.zzp = new zzhg(new zzhf() { // from class: com.google.android.gms.internal.ads.zzamh
            @Override // com.google.android.gms.internal.ads.zzhf
            public final /* synthetic */ void zza(long j, zzey zzeyVar) {
                zzaml.this.zzh(j, zzeyVar);
            }
        });
        this.zzq = new zzagd();
        this.zzN = -1L;
        this.zzO = -1L;
    }
}

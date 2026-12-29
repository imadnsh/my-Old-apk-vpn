package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C1848C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzmc implements Handler.Callback, zzxq, zzabq, zzmy, zzjo, zznc, zzcc, zzaeh {
    private static final long zza = zzfq.zzs(10000);
    private boolean zzA;
    private zznq zzB;
    private boolean zzD;
    private boolean zzE;
    private zzmb zzF;
    private int zzG;
    private zzna zzH;
    private zzlz zzI;
    private boolean zzJ;
    private boolean zzL;
    private boolean zzM;
    private boolean zzO;
    private boolean zzR;
    private int zzS;
    private zzmb zzT;
    private long zzU;
    private long zzV;
    private int zzW;
    private boolean zzX;
    private zzjr zzY;
    private zzkb zzaa;
    private boolean zzac;
    private final zzjk zzae;
    private final zznm[] zzb;
    private final zznk[] zzc;
    private final boolean[] zzd;
    private final zzabr zze;
    private final zzabs zzf;
    private final zzmg zzg;
    private final zzea zzh;
    private final zznb zzi;
    private final Looper zzj;
    private final zzbe zzk;
    private final zzbd zzl;
    private final long zzm;
    private final zzjp zzn;
    private final ArrayList zzo;
    private final zzdp zzp;
    private final zzma zzq;
    private final zzmn zzr;
    private final zzmz zzs;
    private final long zzt;
    private final zzqn zzu;
    private final boolean zzv;
    private final zznu zzw;
    private final zzea zzx;
    private final boolean zzy;
    private final zzcd zzz;
    private long zzab = C1848C.TIME_UNSET;
    private int zzP = 0;
    private boolean zzQ = false;
    private boolean zzK = false;
    private float zzad = 1.0f;
    private zznp zzC = zznp.zza;
    private long zzZ = C1848C.TIME_UNSET;
    private long zzN = C1848C.TIME_UNSET;

    public zzmc(Context context, zzni[] zzniVarArr, zzni[] zzniVarArr2, zzabr zzabrVar, zzabs zzabsVar, zzmg zzmgVar, zzaca zzacaVar, int i, boolean z, zznu zznuVar, zznq zznqVar, zzjk zzjkVar, long j, boolean z2, boolean z3, boolean z4, Looper looper, zzdp zzdpVar, zzma zzmaVar, zzqn zzqnVar, zznb zznbVar, zzkb zzkbVar, final zzaeh zzaehVar, boolean z5) {
        this.zzq = zzmaVar;
        this.zze = zzabrVar;
        this.zzf = zzabsVar;
        this.zzg = zzmgVar;
        this.zzB = zznqVar;
        this.zzae = zzjkVar;
        this.zzt = j;
        this.zzv = z3;
        this.zzp = zzdpVar;
        this.zzu = zzqnVar;
        this.zzaa = zzkbVar;
        this.zzw = zznuVar;
        this.zzA = z5;
        this.zzm = zzmgVar.zzf(zzqnVar);
        zzmgVar.zzg(zzqnVar);
        zzbf zzbfVar = zzbf.zza;
        zzna zza2 = zzna.zza(zzabsVar);
        this.zzH = zza2;
        this.zzI = new zzlz(zza2);
        int length = zzniVarArr.length;
        this.zzc = new zznk[2];
        this.zzd = new boolean[2];
        zznj zzi = zzabrVar.zzi();
        this.zzb = new zznm[2];
        boolean z6 = false;
        for (int i2 = 0; i2 < 2; i2++) {
            zzniVarArr[i2].zzc(i2, zzqnVar, zzdpVar);
            this.zzc[i2] = zzniVarArr[i2].zzb();
            this.zzc[i2].zzv(zzi);
            zzni zzniVar = zzniVarArr2[i2];
            if (zzniVar != null) {
                zzniVar.zzc(i2, zzqnVar, zzdpVar);
                z6 = true;
            }
            this.zzb[i2] = new zznm(zzniVarArr[i2], zzniVarArr2[i2], i2);
        }
        this.zzy = z6;
        this.zzn = new zzjp(this, zzdpVar);
        this.zzo = new ArrayList();
        this.zzk = new zzbe();
        this.zzl = new zzbd();
        zzabrVar.zzb(this, zzacaVar);
        this.zzX = true;
        zzea zzd = zzdpVar.zzd(looper, null);
        this.zzx = zzd;
        this.zzr = new zzmn(zznuVar, zzd, new zzlv(this), zzkbVar, 2);
        this.zzs = new zzmz(this, zznuVar, zzd, zzqnVar, zzacaVar);
        zznb zznbVar2 = new zznb(null);
        this.zzi = zznbVar2;
        Looper zza3 = zznbVar2.zza();
        this.zzj = zza3;
        zzea zzd2 = zzdpVar.zzd(zza3, this);
        this.zzh = zzd2;
        this.zzz = new zzcd(context, zza3, this);
        zzd2.zzd(35, new zzaeh() { // from class: com.google.android.gms.internal.ads.zzlq
            @Override // com.google.android.gms.internal.ads.zzaeh
            public final /* synthetic */ void zzcT(long j2, long j3, zzv zzvVar, MediaFormat mediaFormat) {
                zzmc.this.zzcT(j2, j3, zzvVar, mediaFormat);
            }
        }).zza();
        zzd2.zzd(39, new zzva(this) { // from class: com.google.android.gms.internal.ads.zzlr
        }).zza();
    }

    public static final /* synthetic */ void zzA(zzne zzneVar) {
        try {
            zzaG(zzneVar);
        } catch (zzjr e) {
            zzeh.zzf("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    private final void zzB(IOException iOException, int i) {
        zzmn zzmnVar = this.zzr;
        zzjr zza2 = zzjr.zza(iOException, i);
        zzmk zzm = zzmnVar.zzm();
        if (zzm != null) {
            zza2 = zza2.zzd(zzm.zzg.zza);
        }
        zzeh.zzf("ExoPlayerImplInternal", "Playback error", zza2);
        zzX(false, false);
        this.zzH = this.zzH.zzf(zza2);
    }

    private final void zzC(int i) {
        zzna zznaVar = this.zzH;
        if (zznaVar.zze != i) {
            if (i != 2) {
                this.zzZ = C1848C.TIME_UNSET;
            }
            this.zzH = zznaVar.zze(i);
        }
    }

    private final void zzD(int i) {
        this.zzI.zzb(this.zzH);
        if (this.zzI.zzd()) {
            if (!this.zzH.zza.zzg()) {
                zzna zznaVar = this.zzH;
                boolean z = zznaVar.zza.zze(zznaVar.zzb.zza) != -1;
                Locale locale = Locale.US;
                zzna zznaVar2 = this.zzH;
                zzgvz.zzi(z, String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", zznaVar2.zzb.zza, zznaVar2.zza.getClass().getName(), Integer.valueOf(this.zzH.zza.zza()), Integer.valueOf(i)));
            }
            this.zzq.zza(this.zzI);
            this.zzI = new zzlz(this.zzH);
        }
    }

    private final void zzE(float f) throws zzjr {
        this.zzad = f;
        float zza2 = this.zzz.zza() * f;
        int i = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zznmVarArr[i].zzL(zza2);
            i++;
        }
    }

    private final void zzF(boolean z, int i, boolean z2, int i2) throws zzjr {
        this.zzI.zza(z2 ? 1 : 0);
        zzH(z, i, i2);
    }

    private final void zzG() throws zzjr {
        zzna zznaVar = this.zzH;
        zzH(zznaVar.zzl, zznaVar.zzn, zznaVar.zzm);
    }

    private final void zzH(boolean z, int i, int i2) throws zzjr {
        zzI(z, this.zzz.zzc(z, this.zzH.zze), i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzI(boolean r5, int r6, int r7, int r8) throws com.google.android.gms.internal.ads.zzjr {
        /*
            r4 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r5 == 0) goto La
            if (r6 == r0) goto L9
            r5 = r1
            goto Lb
        L9:
            r6 = r0
        La:
            r5 = r2
        Lb:
            r3 = 2
            if (r6 != r0) goto L10
            r8 = r3
            goto L13
        L10:
            if (r8 != r3) goto L13
            r8 = r1
        L13:
            boolean r0 = r4.zzD
            if (r6 != 0) goto L19
            r7 = r1
            goto L20
        L19:
            if (r7 != r1) goto L20
            if (r0 == 0) goto L1f
            r7 = 4
            goto L20
        L1f:
            r7 = r2
        L20:
            com.google.android.gms.internal.ads.zzna r6 = r4.zzH
            boolean r0 = r6.zzl
            if (r0 != r5) goto L2e
            int r0 = r6.zzn
            if (r0 != r7) goto L2e
            int r0 = r6.zzm
            if (r0 == r8) goto L85
        L2e:
            com.google.android.gms.internal.ads.zzna r5 = r6.zzi(r5, r8, r7)
            r4.zzH = r5
            r4.zzaE(r2, r2)
            com.google.android.gms.internal.ads.zzmn r5 = r4.zzr
            com.google.android.gms.internal.ads.zzmk r6 = r5.zzm()
        L3d:
            if (r6 == 0) goto L53
            com.google.android.gms.internal.ads.zzabs r7 = r6.zzr()
            com.google.android.gms.internal.ads.zzabk[] r7 = r7.zzc
            int r8 = r7.length
            r0 = r2
        L47:
            if (r0 >= r8) goto L4e
            r1 = r7[r0]
            int r0 = r0 + 1
            goto L47
        L4e:
            com.google.android.gms.internal.ads.zzmk r6 = r6.zzp()
            goto L3d
        L53:
            boolean r6 = r4.zzaz()
            if (r6 != 0) goto L69
            r4.zzL()
            r4.zzM()
            com.google.android.gms.internal.ads.zzna r6 = r4.zzH
            boolean r6 = r6.zzp
            long r6 = r4.zzU
            r5.zzf(r6)
            return
        L69:
            com.google.android.gms.internal.ads.zzna r5 = r4.zzH
            int r5 = r5.zze
            r6 = 3
            if (r5 != r6) goto L7e
            com.google.android.gms.internal.ads.zzjp r5 = r4.zzn
            r5.zza()
            r4.zzK()
            com.google.android.gms.internal.ads.zzea r5 = r4.zzh
            r5.zzh(r3)
            return
        L7e:
            if (r5 != r3) goto L85
            com.google.android.gms.internal.ads.zzea r5 = r4.zzh
            r5.zzh(r3)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzI(boolean, int, int, int):void");
    }

    private final void zzJ(boolean z) throws zzjr {
        zzxt zzxtVar = this.zzr.zzm().zzg.zza;
        long zzU = zzU(zzxtVar, this.zzH.zzt, true, false);
        if (zzU != this.zzH.zzt) {
            zzna zznaVar = this.zzH;
            this.zzH = zzaq(zzxtVar, zzU, zznaVar.zzc, zznaVar.zzd, z, 5);
        }
    }

    private final void zzK() throws zzjr {
        zzmk zzm = this.zzr.zzm();
        if (zzm == null) {
            return;
        }
        zzabs zzr = zzm.zzr();
        int i = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            if (zzr.zza(i)) {
                zznmVarArr[i].zzv();
            }
            i++;
        }
    }

    private final void zzL() throws zzjr {
        this.zzn.zzb();
        int i = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zznmVarArr[i].zzw();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a7, code lost:
    
        r13 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzM() throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzM():void");
    }

    private final void zzN(zzav zzavVar) {
        this.zzh.zzk(16);
        this.zzn.zzi(zzavVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:215:0x0583, code lost:
    
        if (r3 != false) goto L306;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03be A[EDGE_INSN: B:133:0x03be->B:134:0x03be BREAK  A[LOOP:4: B:119:0x039b->B:129:0x03bb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0664 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02d3 A[LOOP:1: B:76:0x02d1->B:77:0x02d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f1  */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzO() throws com.google.android.gms.internal.ads.zzjr, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzO():void");
    }

    private final void zzP(final int i, final boolean z) {
        boolean[] zArr = this.zzd;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.zzx.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzls
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzmc.this.zzv(i, z);
                }
            });
        }
    }

    private final long zzQ(zzbf zzbfVar, Object obj, long j) {
        int i = zzbfVar.zzo(obj, this.zzl).zzc;
        zzbe zzbeVar = this.zzk;
        zzbfVar.zzb(i, zzbeVar, 0L);
        if (zzbeVar.zzf == C1848C.TIME_UNSET || !zzbeVar.zzb() || !zzbeVar.zzi) {
            return C1848C.TIME_UNSET;
        }
        long j2 = zzbeVar.zzg;
        String str = zzfq.zza;
        return zzfq.zzt((j2 == C1848C.TIME_UNSET ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - zzbeVar.zzf) - j;
    }

    private final boolean zzR(zzbf zzbfVar, zzxt zzxtVar) {
        if (!zzxtVar.zzb() && !zzbfVar.zzg()) {
            int i = zzbfVar.zzo(zzxtVar.zza, this.zzl).zzc;
            zzbe zzbeVar = this.zzk;
            zzbfVar.zzb(i, zzbeVar, 0L);
            if (zzbeVar.zzb() && zzbeVar.zzi && zzbeVar.zzf != C1848C.TIME_UNSET) {
                return true;
            }
        }
        return false;
    }

    private final void zzS(long j) {
        long j2;
        boolean z = false;
        if (zzx()) {
            r3 = this.zzH.zze != 3 ? zza : 1000L;
            zznm[] zznmVarArr = this.zzb;
            for (int i = 0; i < 2; i++) {
                r3 = Math.min(r3, zzfq.zzs(zznmVarArr[i].zzk(this.zzU, this.zzV)));
            }
            if (this.zzH.zzm()) {
                zzmn zzmnVar = this.zzr;
                if ((zzmnVar.zzm() != null ? zzmnVar.zzm().zzp() : null) != null) {
                    if (this.zzU + (zzfq.zzt(r3) * this.zzH.zzo.zzb) >= r1.zzc()) {
                        r3 = Math.min(r3, zza);
                    }
                }
            }
        } else if (this.zzH.zze != 3 || zzaz()) {
            r3 = zza;
        }
        if (zzaz() && r3 > zza) {
            z = true;
        }
        zzna zznaVar = this.zzH;
        if (zznaVar.zzq != z) {
            j2 = r3;
            this.zzH = new zzna(zznaVar.zza, zznaVar.zzb, zznaVar.zzc, zznaVar.zzd, zznaVar.zze, zznaVar.zzf, zznaVar.zzg, zznaVar.zzh, zznaVar.zzi, zznaVar.zzj, zznaVar.zzk, zznaVar.zzl, zznaVar.zzm, zznaVar.zzn, zznaVar.zzo, zznaVar.zzr, zznaVar.zzs, zznaVar.zzt, zznaVar.zzu, false, z);
        } else {
            j2 = r3;
        }
        this.zzh.zzj(2, j + j2);
    }

    private final void zzT(zzmb zzmbVar) throws zzjr {
        long j;
        zzxt zzB;
        boolean z;
        long j2;
        long j3;
        boolean z2;
        long j4;
        long j5;
        long j6;
        zzna zznaVar;
        int i;
        boolean z3;
        long j7;
        long j8;
        long zzU;
        boolean z4;
        zzna zznaVar2;
        zzxt zzxtVar;
        zzbf zzbfVar;
        long j9;
        if (this.zzE) {
            if (this.zzF != null) {
                this.zzG++;
                this.zzI.zza(1);
            }
            this.zzF = zzmbVar;
            return;
        }
        this.zzI.zza(1);
        zzbf zzbfVar2 = this.zzH.zza;
        int i2 = this.zzP;
        boolean z5 = this.zzQ;
        zzbe zzbeVar = this.zzk;
        zzbd zzbdVar = this.zzl;
        Pair zzaF = zzaF(zzbfVar2, zzmbVar, true, i2, z5, zzbeVar, zzbdVar);
        long j10 = C1848C.TIME_UNSET;
        if (zzaF == null) {
            Pair zzZ = zzZ(this.zzH.zza);
            zzxt zzxtVar2 = (zzxt) zzZ.first;
            j2 = ((Long) zzZ.second).longValue();
            z = !this.zzH.zza.zzg();
            zzB = zzxtVar2;
            j = -9223372036854775807L;
        } else {
            Object obj = zzaF.first;
            long longValue = ((Long) zzaF.second).longValue();
            long j11 = zzmbVar.zzc;
            long j12 = j11 == C1848C.TIME_UNSET ? -9223372036854775807L : longValue;
            zzmn zzmnVar = this.zzr;
            j = -9223372036854775807L;
            zzna zznaVar3 = this.zzH;
            zzB = zzmnVar.zzB(zznaVar3, zznaVar3.zza, obj, longValue, true, false);
            if (zzB.zzb()) {
                this.zzH.zza.zzo(zzB.zza, zzbdVar);
                int i3 = zzB.zzb;
                if (zzbdVar.zzd(i3) == zzB.zzc) {
                    zzbdVar.zzi();
                }
                long j13 = zzbdVar.zzg.zza(i3).zza;
                z = true;
                j10 = Math.max(j12, 0L);
                j2 = 0;
            } else {
                z = j11 == C1848C.TIME_UNSET;
                j10 = j12;
                j2 = longValue;
            }
        }
        try {
            if (this.zzH.zza.zzg()) {
                this.zzT = zzmbVar;
            } else if (zzaF == null) {
                if (this.zzH.zze != 1) {
                    zzC(4);
                }
                zzY(false, true, false, true);
            } else {
                try {
                    try {
                        try {
                            if (zzB.equals(this.zzH.zzb)) {
                                try {
                                    zzmk zzm = this.zzr.zzm();
                                    if (zzm == null || !zzm.zze || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        zzxr zzxrVar = zzm.zza;
                                        long j14 = zzbeVar.zzm;
                                        if (this.zzD && j14 != j) {
                                            Double d = this.zzC.zzc;
                                        }
                                        j6 = zzxrVar.zzv(j2, this.zzB);
                                    }
                                    j5 = j10;
                                    try {
                                        if (zzfq.zzs(j6) == zzfq.zzs(this.zzH.zzt) && ((i = (zznaVar = this.zzH).zze) == 2 || i == 3)) {
                                            j2 = zznaVar.zzt;
                                            z3 = z;
                                            j7 = j2;
                                            j8 = j5;
                                            this.zzH = zzaq(zzB, j7, j8, j7, z3, 2);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j3 = j5;
                                        z2 = z;
                                        j4 = j2;
                                        this.zzH = zzaq(zzB, j4, j3, j4, z2, 2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j5 = j10;
                                    j3 = j5;
                                    z2 = z;
                                    j4 = j2;
                                    this.zzH = zzaq(zzB, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                j5 = j10;
                                j6 = j2;
                            }
                            zzah(zzbfVar, zzxtVar, zzbfVar, zznaVar2.zzb, j9, true);
                            zzB = zzxtVar;
                            j8 = j9;
                            j7 = zzU;
                            z3 = z4;
                            this.zzH = zzaq(zzB, j7, j8, j7, z3, 2);
                        } catch (Throwable th3) {
                            th = th3;
                            zzB = zzxtVar;
                            j3 = j9;
                            j4 = zzU;
                            z2 = z4;
                            this.zzH = zzaq(zzB, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        zzbfVar = zznaVar2.zza;
                        z = true;
                        j9 = j5;
                    } catch (Throwable th4) {
                        th = th4;
                        zzB = zzxtVar;
                        j3 = j5;
                        j4 = zzU;
                        z2 = z4;
                        this.zzH = zzaq(zzB, j4, j3, j4, z2, 2);
                        throw th;
                    }
                    zznaVar2 = this.zzH;
                    zzxtVar = zzB;
                } catch (Throwable th5) {
                    th = th5;
                }
                zzU = zzU(zzB, j6, zzak(), this.zzH.zze == 4);
                z4 = (j2 != zzU) | z;
            }
            z3 = z;
            j8 = j10;
            j7 = j2;
            this.zzH = zzaq(zzB, j7, j8, j7, z3, 2);
        } catch (Throwable th6) {
            th = th6;
            j3 = j10;
        }
    }

    private final long zzU(zzxt zzxtVar, long j, boolean z, boolean z2) throws zzjr {
        zzL();
        boolean z3 = true;
        zzaE(false, true);
        if (z2 || this.zzH.zze == 3) {
            zzC(2);
        }
        zzmn zzmnVar = this.zzr;
        zzmk zzm = zzmnVar.zzm();
        zzmk zzmkVar = zzm;
        while (zzmkVar != null && !zzxtVar.equals(zzmkVar.zzg.zza)) {
            zzmkVar = zzmkVar.zzp();
        }
        if (z || zzm != zzmkVar || (zzmkVar != null && zzmkVar.zza() + j < 0)) {
            zzab();
            if (zzmkVar != null) {
                while (zzmnVar.zzm() != zzmkVar) {
                    zzmnVar.zzu();
                }
                zzmnVar.zzv(zzmkVar);
                zzmkVar.zzb(1000000000000L);
                zzar();
                zzaJ(zzmkVar);
            }
        }
        zzac();
        if (this.zzD) {
            zznm[] zznmVarArr = this.zzb;
            int i = 0;
            while (true) {
                if (i >= 2) {
                    break;
                }
                zznm zznmVar = zznmVarArr[i];
                if (zznmVar.zzN()) {
                    if (zznmVar.zze() == 2) {
                        this.zzE = true;
                        break;
                    }
                    zznmVar.zze();
                }
                i++;
            }
        }
        if (zzmkVar != null) {
            zzmnVar.zzv(zzmkVar);
            if (!zzmkVar.zze) {
                zzmkVar.zzg = zzmkVar.zzg.zza(j, C1848C.TIME_UNSET);
            } else if (zzmkVar.zzf) {
                if (this.zzD) {
                    boolean z4 = this.zzC.zzi;
                    if (!this.zzH.zza.zzg() && zzmkVar.zzg.zza.equals(this.zzH.zzb)) {
                        long zza2 = zzmkVar.zza() + j;
                        zznm[] zznmVarArr2 = this.zzb;
                        boolean z5 = true;
                        for (int i2 = 0; i2 < 2; i2++) {
                            zznm zznmVar2 = zznmVarArr2[i2];
                            if (zznmVar2.zzN()) {
                                z5 &= zznmVar2.zzF(zzmkVar, zza2);
                            }
                        }
                        if (z5) {
                            zzxr zzxrVar = zzmkVar.zza;
                            long j2 = this.zzH.zzt;
                            zznq zznqVar = zznq.zzb;
                            if (zzxrVar.zzv(j2, zznqVar) == zzxrVar.zzv(j, zznqVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                zzxr zzxrVar2 = zzmkVar.zza;
                j = zzxrVar2.zzu(j);
                zzxrVar2.zzp(j - this.zzm, false);
            }
            zzV(j, z3);
            zzao();
        } else {
            zzmnVar.zzy();
            zzV(j, true);
        }
        zzau(false);
        this.zzh.zzh(2);
        return j;
    }

    private final void zzV(long j, boolean z) throws zzjr {
        zzmk zzm = this.zzr.zzm();
        long zza2 = j + (zzm == null ? 1000000000000L : zzm.zza());
        this.zzU = zza2;
        this.zzn.zzc(zza2);
        zznm[] zznmVarArr = this.zzb;
        for (int i = 0; i < 2; i++) {
            zznmVarArr[i].zzE(zzm, this.zzU, z);
        }
        for (zzmk zzm2 = r0.zzm(); zzm2 != null; zzm2 = zzm2.zzp()) {
            for (zzabk zzabkVar : zzm2.zzr().zzc) {
            }
        }
    }

    private final void zzW() throws zzjr {
        int i = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zznmVarArr[i].zzz(this.zzD ? this.zzC : null);
            i++;
        }
    }

    private final void zzX(boolean z, boolean z2) {
        zzY(!this.zzR, false, true, false);
        this.zzI.zza(z2 ? 1 : 0);
        this.zzg.zzc(this.zzu);
        this.zzz.zzc(this.zzH.zzl, 1);
        zzC(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
    
        if (r0 == false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzY(boolean r36, boolean r37, boolean r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzY(boolean, boolean, boolean, boolean):void");
    }

    private final Pair zzZ(zzbf zzbfVar) {
        long j = 0;
        if (zzbfVar.zzg()) {
            return Pair.create(zzna.zzb(), 0L);
        }
        int zzk = zzbfVar.zzk(this.zzQ);
        zzbe zzbeVar = this.zzk;
        zzbd zzbdVar = this.zzl;
        Pair zzm = zzbfVar.zzm(zzbeVar, zzbdVar, zzk, C1848C.TIME_UNSET);
        zzxt zzB = this.zzr.zzB(this.zzH, zzbfVar, zzm.first, 0L, true, false);
        long longValue = ((Long) zzm.second).longValue();
        if (zzB.zzb()) {
            zzbfVar.zzo(zzB.zza, zzbdVar);
            if (zzB.zzc == zzbdVar.zzd(zzB.zzb)) {
                zzbdVar.zzi();
            }
        } else {
            j = longValue;
        }
        return Pair.create(zzB, Long.valueOf(j));
    }

    private final void zzaA(int i) throws IOException, zzjr {
        zznm zznmVar = this.zzb[i];
        try {
            zzmk zzm = this.zzr.zzm();
            if (zzm == null) {
                throw null;
            }
            zznmVar.zzu(zzm);
        } catch (IOException e) {
            e = e;
            zznmVar.zze();
            throw e;
        } catch (RuntimeException e2) {
            e = e2;
            zznmVar.zze();
            throw e;
        }
    }

    private final boolean zzaB() {
        if (!this.zzy) {
            return false;
        }
        zznm[] zznmVarArr = this.zzb;
        for (int i = 0; i < 2; i++) {
            if (zznmVarArr[i].zzc()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzaC, reason: merged with bridge method [inline-methods] */
    public final boolean zzx() {
        if (!this.zzv) {
            if (!this.zzD) {
                return false;
            }
            boolean z = this.zzC.zzg;
        }
        return true;
    }

    private static boolean zzaD(zzna zznaVar, zzbd zzbdVar) {
        zzxt zzxtVar = zznaVar.zzb;
        zzbf zzbfVar = zznaVar.zza;
        return zzbfVar.zzg() || zzbfVar.zzo(zzxtVar.zza, zzbdVar).zzf;
    }

    private final void zzaE(boolean z, boolean z2) {
        this.zzM = z;
        long j = C1848C.TIME_UNSET;
        if (z && !z2) {
            j = SystemClock.elapsedRealtime();
        }
        this.zzN = j;
    }

    private static Pair zzaF(zzbf zzbfVar, zzmb zzmbVar, boolean z, int i, boolean z2, zzbe zzbeVar, zzbd zzbdVar) {
        Pair zzm;
        zzbf zzbfVar2;
        zzbf zzbfVar3 = zzmbVar.zza;
        if (zzbfVar.zzg()) {
            return null;
        }
        if (true == zzbfVar3.zzg()) {
            zzbfVar3 = zzbfVar;
        }
        try {
            zzm = zzbfVar3.zzm(zzbeVar, zzbdVar, zzmbVar.zzb, zzmbVar.zzc);
            zzbfVar2 = zzbfVar3;
        } catch (IndexOutOfBoundsException unused) {
        }
        if (zzbfVar.equals(zzbfVar2)) {
            return zzm;
        }
        if (zzbfVar.zze(zzm.first) != -1) {
            return (zzbfVar2.zzo(zzm.first, zzbdVar).zzf && zzbfVar2.zzb(zzbdVar.zzc, zzbeVar, 0L).zzn == zzbfVar2.zze(zzm.first)) ? zzbfVar.zzm(zzbeVar, zzbdVar, zzbfVar.zzo(zzm.first, zzbdVar).zzc, zzmbVar.zzc) : zzm;
        }
        int zzs = zzs(zzbeVar, zzbdVar, i, z2, zzm.first, zzbfVar2, zzbfVar);
        if (zzs != -1) {
            return zzbfVar.zzm(zzbeVar, zzbdVar, zzs, C1848C.TIME_UNSET);
        }
        return null;
    }

    private static final void zzaG(zzne zzneVar) throws zzjr {
        zzneVar.zzh();
        try {
            zzneVar.zza().zzx(zzneVar.zzc(), zzneVar.zze());
        } finally {
            zzneVar.zzi(true);
        }
    }

    private static final boolean zzaH(zzmk zzmkVar) {
        if (zzmkVar != null) {
            try {
                if (zzmkVar.zze) {
                    zzzm[] zzzmVarArr = zzmkVar.zzc;
                    for (int i = 0; i < 2; i++) {
                        zzzm zzzmVar = zzzmVarArr[i];
                        if (zzzmVar != null) {
                            zzzmVar.zzd();
                        }
                    }
                } else {
                    zzmkVar.zza.zzm();
                }
                if (zzmkVar.zzg() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private static final boolean zzaI(zzmk zzmkVar) {
        for (int i = 0; i < 2; i++) {
            if (!zzmkVar.zzu(i)) {
                return false;
            }
        }
        return true;
    }

    private static final void zzaJ(zzmk zzmkVar) {
        for (int i = 0; i < 2; i++) {
            zzmkVar.zzt(i);
        }
    }

    private final void zzaa(zzbf zzbfVar, zzbf zzbfVar2) {
        if (zzbfVar.zzg() && zzbfVar2.zzg()) {
            return;
        }
        ArrayList arrayList = this.zzo;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((zzly) arrayList.get(size)).zzb;
            String str = zzfq.zza;
            throw null;
        }
    }

    private final void zzab() throws zzjr {
        int i = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i >= 2) {
                this.zzab = C1848C.TIME_UNSET;
                return;
            }
            int zzd = zznmVarArr[i].zzd();
            zznmVarArr[i].zzA(this.zzn);
            zzP(i, false);
            this.zzS -= zzd;
            i++;
        }
    }

    private final void zzac() {
        if (this.zzy && zzaB()) {
            zznm[] zznmVarArr = this.zzb;
            for (int i = 0; i < 2; i++) {
                zznm zznmVar = zznmVarArr[i];
                int zzd = zznmVar.zzd();
                zznmVar.zzC(this.zzn);
                this.zzS -= zzd - zznmVar.zzd();
            }
            this.zzab = C1848C.TIME_UNSET;
        }
    }

    private final void zzad() throws zzjr {
        zzae();
        zzJ(true);
    }

    private final void zzae() throws zzjr {
        zzmc zzmcVar;
        int i;
        boolean z;
        zzjp zzjpVar = this.zzn;
        float f = zzjpVar.zzj().zzb;
        zzmn zzmnVar = this.zzr;
        zzmk zzm = zzmnVar.zzm();
        zzmk zzp = zzmnVar.zzp();
        zzabs zzabsVar = null;
        boolean z2 = true;
        while (zzm != null && zzm.zze) {
            zzna zznaVar = this.zzH;
            zzabs zzk = zzm.zzk(f, zznaVar.zza, zznaVar.zzl);
            zzabs zzabsVar2 = zzm == zzmnVar.zzm() ? zzk : zzabsVar;
            zzabs zzr = zzm.zzr();
            boolean z3 = false;
            if (zzr != null) {
                zzabk[] zzabkVarArr = zzk.zzc;
                if (zzr.zzc.length == zzabkVarArr.length) {
                    for (int i2 = 0; i2 < zzabkVarArr.length; i2++) {
                        if (zzk.zzb(zzr, i2)) {
                        }
                    }
                    if (zzm != zzp) {
                        z3 = true;
                    }
                    z2 &= z3;
                    zzm = zzm.zzp();
                    zzabsVar = zzabsVar2;
                }
            }
            if (z2) {
                zzmk zzm2 = zzmnVar.zzm();
                int zzv = zzmnVar.zzv(zzm2) & 1;
                zznm[] zznmVarArr = this.zzb;
                boolean[] zArr = new boolean[2];
                zzabsVar2.getClass();
                long zzm3 = zzm2.zzm(zzabsVar2, this.zzH.zzt, 1 == zzv, zArr);
                zzna zznaVar2 = this.zzH;
                if (zznaVar2.zze == 4 || zzm3 == zznaVar2.zzt) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                zzna zznaVar3 = this.zzH;
                boolean z4 = z;
                i = 2;
                zzmcVar = this;
                zzmcVar.zzH = zzaq(zznaVar3.zzb, zzm3, zznaVar3.zzc, zznaVar3.zzd, z3, 5);
                if (z3) {
                    zzmcVar.zzV(zzm3, true);
                }
                zzmcVar.zzac();
                boolean[] zArr2 = new boolean[2];
                for (int i3 = z4; i3 < 2; i3++) {
                    int zzd = zznmVarArr[i3].zzd();
                    zArr2[i3] = zznmVarArr[i3].zzN();
                    zznmVarArr[i3].zzD(zzm2.zzc[i3], zzjpVar, zzmcVar.zzU, zArr[i3]);
                    if (zzd - zznmVarArr[i3].zzd() > 0) {
                        zzmcVar.zzP(i3, z4);
                    }
                    zzmcVar.zzS -= zzd - zznmVarArr[i3].zzd();
                }
                zzmcVar.zzas(zArr2, zzmcVar.zzU);
                zzaJ(zzm2);
            } else {
                zzmcVar = this;
                i = 2;
                zzmnVar.zzv(zzm);
                if (zzm.zze) {
                    long max = Math.max(zzm.zzg.zzb, zzmcVar.zzU - zzm.zza());
                    if (zzmcVar.zzy) {
                        int i4 = 0;
                        while (true) {
                            zznm[] zznmVarArr2 = zzmcVar.zzb;
                            if (i4 >= 2) {
                                break;
                            }
                            if (Objects.equals(zzmnVar.zzq(i4), zzm) && zznmVarArr2[i4].zzq(zzm)) {
                                zzmcVar.zzac();
                                break;
                            }
                            i4++;
                        }
                    }
                    zzm.zzl(zzk, max, false);
                }
            }
            zzmcVar.zzau(true);
            if (zzmcVar.zzH.zze != 4) {
                zzmcVar.zzao();
                zzmcVar.zzM();
                zzmcVar.zzh.zzh(i);
                return;
            }
            return;
        }
    }

    private final boolean zzaf() {
        zzmk zzm = this.zzr.zzm();
        long j = zzm.zzg.zze;
        if (zzm.zze) {
            return j == C1848C.TIME_UNSET || this.zzH.zzt < j || !zzaz();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:254:0x01ff, code lost:
    
        if (r9 != androidx.media3.common.C1848C.TIME_UNSET) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03f1  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzag(com.google.android.gms.internal.ads.zzbf r37, boolean r38) throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzag(com.google.android.gms.internal.ads.zzbf, boolean):void");
    }

    private final void zzah(zzbf zzbfVar, zzxt zzxtVar, zzbf zzbfVar2, zzxt zzxtVar2, long j, boolean z) throws zzjr {
        if (!zzR(zzbfVar, zzxtVar)) {
            zzav zzavVar = zzxtVar.zzb() ? zzav.zza : this.zzH.zzo;
            if (this.zzn.zzj().equals(zzavVar)) {
                return;
            }
            zzN(zzavVar);
            zzan(this.zzH.zzo, zzavVar.zzb, false, false);
            return;
        }
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zzl;
        int i = zzbfVar.zzo(obj, zzbdVar).zzc;
        zzbe zzbeVar = this.zzk;
        zzbfVar.zzb(i, zzbeVar, 0L);
        zzjk zzjkVar = this.zzae;
        zzaf zzafVar = zzbeVar.zzj;
        String str = zzfq.zza;
        zzjkVar.zza(zzafVar);
        if (j != C1848C.TIME_UNSET) {
            zzjkVar.zzb(zzQ(zzbfVar, obj, j));
            return;
        }
        if (!Objects.equals(!zzbfVar2.zzg() ? zzbfVar2.zzb(zzbfVar2.zzo(zzxtVar2.zza, zzbdVar).zzc, zzbeVar, 0L).zzb : null, zzbeVar.zzb) || z) {
            zzjkVar.zzb(C1848C.TIME_UNSET);
        }
    }

    private final long zzai(zzmk zzmkVar, int i) {
        if (zzmkVar == null) {
            return 0L;
        }
        if (zzmkVar.zze) {
            zznm[] zznmVarArr = this.zzb;
            if (zznmVarArr[i].zzp(zzmkVar)) {
                return zznmVarArr[i].zzf(zzmkVar);
            }
        }
        return zzmkVar.zza();
    }

    private final void zzaj() {
        zzmn zzmnVar = this.zzr;
        zzmnVar.zzw();
        zzmk zzl = zzmnVar.zzl();
        if (zzl != null) {
            if (!zzl.zzd || zzl.zze) {
                zzxr zzxrVar = zzl.zza;
                if (zzxrVar.zze()) {
                    return;
                }
                if (this.zzg.zzj(this.zzu, this.zzH.zza, zzl.zzg.zza, zzl.zze ? zzxrVar.zzb() : 0L)) {
                    if (!zzl.zzd) {
                        zzl.zzs(this, zzl.zzg.zzb);
                        return;
                    }
                    zzmh zzmhVar = new zzmh();
                    zzmhVar.zza(this.zzU - zzl.zza());
                    zzmhVar.zzb(this.zzn.zzj().zzb);
                    zzmhVar.zzc(this.zzN);
                    zzl.zzj(new zzmi(zzmhVar, null));
                }
            }
        }
    }

    private final boolean zzak() {
        for (int i = 0; i < 2; i++) {
            zzmn zzmnVar = this.zzr;
            if (!Objects.equals(zzmnVar.zzm(), zzmnVar.zzn(i))) {
                return true;
            }
        }
        return false;
    }

    private final void zzal() {
        zzmk zzm = this.zzr.zzm();
        boolean z = false;
        if (zzm != null && zzm.zzg.zzh && this.zzK) {
            z = true;
        }
        this.zzL = z;
    }

    private final void zzam(zzav zzavVar, boolean z) throws zzjr {
        zzan(zzavVar, zzavVar.zzb, true, z);
    }

    private final void zzan(zzav zzavVar, float f, boolean z, boolean z2) throws zzjr {
        int i;
        if (z) {
            if (z2) {
                this.zzI.zza(1);
            }
            zzna zznaVar = this.zzH;
            if (zznaVar.zzq) {
                this.zzH = zznaVar.zzj(SystemClock.elapsedRealtime());
            }
            zzna zznaVar2 = this.zzH;
            this.zzH = new zzna(zznaVar2.zza, zznaVar2.zzb, zznaVar2.zzc, zznaVar2.zzd, zznaVar2.zze, zznaVar2.zzf, zznaVar2.zzg, zznaVar2.zzh, zznaVar2.zzi, zznaVar2.zzj, zznaVar2.zzk, zznaVar2.zzl, zznaVar2.zzm, zznaVar2.zzn, zzavVar, zznaVar2.zzr, zznaVar2.zzs, zznaVar2.zzt, zznaVar2.zzu, false, zznaVar2.zzq);
        }
        float f2 = zzavVar.zzb;
        zzmk zzm = this.zzr.zzm();
        while (true) {
            i = 0;
            if (zzm == null) {
                break;
            }
            zzabk[] zzabkVarArr = zzm.zzr().zzc;
            int length = zzabkVarArr.length;
            while (i < length) {
                zzabk zzabkVar = zzabkVarArr[i];
                i++;
            }
            zzm = zzm.zzp();
        }
        zznm[] zznmVarArr = this.zzb;
        while (i < 2) {
            zznmVarArr[i].zzm(f, f2);
            i++;
        }
    }

    private final void zzao() {
        long zza2;
        long j;
        zzmn zzmnVar = this.zzr;
        boolean z = false;
        if (zzaH(zzmnVar.zzk())) {
            zzmk zzk = zzmnVar.zzk();
            long zzaw = zzaw(zzk.zzg());
            if (zzk == zzmnVar.zzm()) {
                zza2 = this.zzU;
                j = zzk.zza();
            } else {
                zza2 = this.zzU - zzk.zza();
                j = zzk.zzg.zzb;
            }
            zzmf zzmfVar = new zzmf(this.zzu, this.zzH.zza, zzk.zzg.zza, zza2 - j, zzaw, this.zzn.zzj().zzb, this.zzH.zzl, this.zzM, zzR(this.zzH.zza, zzk.zzg.zza) ? this.zzae.zze() : C1848C.TIME_UNSET, this.zzN);
            zzmg zzmgVar = this.zzg;
            boolean zzh = zzmgVar.zzh(zzmfVar);
            zzmk zzm = zzmnVar.zzm();
            if (zzh || !zzm.zze || zzaw >= 500000 || this.zzm <= 0) {
                z = zzh;
            } else {
                zzm.zza.zzp(this.zzH.zzt, false);
                z = zzmgVar.zzh(zzmfVar);
            }
        }
        this.zzO = z;
        if (z) {
            zzmk zzk2 = zzmnVar.zzk();
            zzk2.getClass();
            zzmh zzmhVar = new zzmh();
            zzmhVar.zza(this.zzU - zzk2.zza());
            zzmhVar.zzb(this.zzn.zzj().zzb);
            zzmhVar.zzc(this.zzN);
            zzk2.zzj(new zzmi(zzmhVar, null));
        }
        zzap();
    }

    private final void zzap() {
        zzmk zzk = this.zzr.zzk();
        boolean z = true;
        if (!this.zzO && (zzk == null || !zzk.zza.zze())) {
            z = false;
        }
        zzna zznaVar = this.zzH;
        if (z != zznaVar.zzg) {
            this.zzH = zznaVar.zzg(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9 A[EDGE_INSN: B:51:0x00c9->B:52:0x00c9 BREAK  A[LOOP:1: B:39:0x00aa->B:47:0x00c6], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.internal.ads.zzna zzaq(com.google.android.gms.internal.ads.zzxt r17, long r18, long r20, long r22, boolean r24, int r25) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzaq(com.google.android.gms.internal.ads.zzxt, long, long, long, boolean, int):com.google.android.gms.internal.ads.zzna");
    }

    private final void zzar() throws zzjr {
        zzgvz.zzh(!zzak());
        zzas(new boolean[2], this.zzr.zzo().zzc());
    }

    private final void zzas(boolean[] zArr, long j) throws zzjr {
        zznm[] zznmVarArr;
        long j2;
        zzgvz.zzh(!zzak());
        zzmk zzo = this.zzr.zzo();
        zzabs zzr = zzo.zzr();
        int i = 0;
        while (true) {
            zznmVarArr = this.zzb;
            if (i >= 2) {
                break;
            }
            if (!zzr.zza(i)) {
                zznmVarArr[i].zzG();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < 2) {
            if (!zzr.zza(i2) || zznmVarArr[i2].zzp(zzo)) {
                j2 = j;
            } else {
                j2 = j;
                zzat(zzo, i2, zArr[i2], j2);
            }
            i2++;
            j = j2;
        }
    }

    private final void zzat(zzmk zzmkVar, int i, boolean z, long j) throws zzjr {
        zznm zznmVar = this.zzb[i];
        if (zznmVar.zzN()) {
            return;
        }
        boolean z2 = zzmkVar == this.zzr.zzm();
        zzabs zzr = zzmkVar.zzr();
        zznl zznlVar = zzr.zzb[i];
        zzabk zzabkVar = zzr.zzc[i];
        boolean z3 = zzaz() && this.zzH.zze == 3;
        boolean z4 = !z && z3;
        this.zzS++;
        zznmVar.zzx(zznlVar, zzabkVar, zzmkVar.zzc[i], this.zzU, z4, z2, j, zzmkVar.zza(), zzmkVar.zzg.zza, this.zzn);
        zznmVar.zzy(11, new zzlp(this), zzmkVar);
        if (z3 && z2) {
            zznmVar.zzv();
        }
    }

    private final void zzau(boolean z) {
        zzmk zzk = this.zzr.zzk();
        zzxt zzxtVar = zzk == null ? this.zzH.zzb : zzk.zzg.zza;
        boolean equals = this.zzH.zzk.equals(zzxtVar);
        if (!equals) {
            this.zzH = this.zzH.zzh(zzxtVar);
        }
        zzna zznaVar = this.zzH;
        zznaVar.zzr = zzk == null ? zznaVar.zzt : zzk.zzf();
        this.zzH.zzs = zzav();
        if ((!equals || z) && zzk != null && zzk.zze) {
            zzay(zzk.zzg.zza, zzk.zzq(), zzk.zzr());
        }
    }

    private final long zzav() {
        return zzaw(this.zzH.zzr);
    }

    private final long zzaw(long j) {
        zzmk zzk = this.zzr.zzk();
        if (zzk == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.zzU - zzk.zza()));
    }

    private final long zzax(zzmk zzmkVar) {
        zzgvz.zzh(zzmkVar.zze);
        return (long) ((zzmkVar.zzc() - this.zzU) / this.zzn.zzj().zzb);
    }

    private final void zzay(zzxt zzxtVar, zzzx zzzxVar, zzabs zzabsVar) {
        long zza2;
        long j;
        zzmn zzmnVar = this.zzr;
        zzmk zzk = zzmnVar.zzk();
        zzk.getClass();
        if (zzk == zzmnVar.zzm()) {
            zza2 = this.zzU;
            j = zzk.zza();
        } else {
            zza2 = this.zzU - zzk.zza();
            j = zzk.zzg.zzb;
        }
        this.zzg.zzb(new zzmf(this.zzu, this.zzH.zza, zzxtVar, zza2 - j, zzaw(zzk.zzf()), this.zzn.zzj().zzb, this.zzH.zzl, this.zzM, zzR(this.zzH.zza, zzk.zzg.zza) ? this.zzae.zze() : C1848C.TIME_UNSET, this.zzN), zzzxVar, zzabsVar.zzc);
    }

    private final boolean zzaz() {
        zzna zznaVar = this.zzH;
        return zznaVar.zzl && zznaVar.zzn == 0;
    }

    public static int zzs(zzbe zzbeVar, zzbd zzbdVar, int i, boolean z, Object obj, zzbf zzbfVar, zzbf zzbfVar2) {
        zzbe zzbeVar2 = zzbeVar;
        zzbf zzbfVar3 = zzbfVar;
        Object obj2 = zzbfVar3.zzb(zzbfVar3.zzo(obj, zzbdVar).zzc, zzbeVar, 0L).zzb;
        for (int i2 = 0; i2 < zzbfVar2.zza(); i2++) {
            if (zzbfVar2.zzb(i2, zzbeVar, 0L).zzb.equals(obj2)) {
                return i2;
            }
        }
        int zze = zzbfVar3.zze(obj);
        int zzc = zzbfVar3.zzc();
        int i3 = -1;
        int i4 = 0;
        while (true) {
            if (i4 >= zzc || i3 != -1) {
                break;
            }
            zzbf zzbfVar4 = zzbfVar3;
            int zzl = zzbfVar4.zzl(zze, zzbdVar, zzbeVar2, i, z);
            if (zzl == -1) {
                i3 = -1;
                break;
            }
            i3 = zzbfVar2.zze(zzbfVar4.zzf(zzl));
            i4++;
            zzbfVar3 = zzbfVar4;
            zze = zzl;
            zzbeVar2 = zzbeVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return zzbfVar2.zzd(i3, zzbdVar, false).zzc;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean z;
        int i;
        zzxt zzxtVar;
        zzd zzdVar;
        try {
            zzdVar = null;
        } catch (zzat e) {
            e = e;
            z = true;
        } catch (zzhx e2) {
            e = e2;
            z = true;
        } catch (zzjr e3) {
            e = e3;
            z = true;
        } catch (zzup e4) {
            e = e4;
            z = true;
        } catch (zzwu e5) {
            e = e5;
            z = true;
        } catch (IOException e6) {
            e = e6;
            z = true;
        } catch (RuntimeException e7) {
            e = e7;
            z = true;
        }
        try {
        } catch (zzat e8) {
            e = e8;
            zzB(e, e.zzb == 1 ? true != e.zza ? 3003 : 3001 : 1000);
            zzD(message.what);
            return z;
        } catch (zzhx e9) {
            e = e9;
            zzB(e, e.zza);
            zzD(message.what);
            return z;
        } catch (zzjr e10) {
            e = e10;
            if (e.zzc == 1 && e.zzh == null) {
                zznm[] zznmVarArr = this.zzb;
                int i2 = e.zze;
                zzmn zzmnVar = this.zzr;
                zznm zznmVar = zznmVarArr[i2];
                zzmk zzm = zzmnVar.zzm();
                while (zzm != null && !zznmVar.zzp(zzm)) {
                    zzm = zzm.zzp();
                }
                if (zzm == null) {
                    zzm = zzmnVar.zzo();
                }
                if (zzm != null) {
                    e = e.zzd(zzm.zzg.zza);
                }
            }
            if (e.zzc == 1 && (zzxtVar = e.zzh) != null) {
                int i3 = e.zze;
                zzmn zzmnVar2 = this.zzr;
                if (zzmnVar2.zzq(i3) != null && zzmnVar2.zzq(i3).zzg.zza.equals(zzxtVar) && this.zzb[i3].zzq(zzmnVar2.zzq(i3))) {
                    this.zzac = true;
                    zzac();
                    zzmk zzq = zzmnVar2.zzq(i3);
                    zzmk zzm2 = zzmnVar2.zzm();
                    if (zzmnVar2.zzm() != zzq) {
                        while (zzm2 != null && zzm2.zzp() != zzq) {
                            zzm2 = zzm2.zzp();
                        }
                    }
                    zzmnVar2.zzv(zzm2);
                    if (this.zzH.zze != 4) {
                        zzao();
                        this.zzh.zzh(2);
                    }
                    zzD(message.what);
                    return z;
                }
            }
            zzjr zzjrVar = this.zzY;
            if (zzjrVar != null) {
                zzjrVar.addSuppressed(e);
                e = this.zzY;
            }
            if (e.zzc == 1) {
                zzmn zzmnVar3 = this.zzr;
                if (zzmnVar3.zzm() != zzmnVar3.zzp()) {
                    zzmk zzm3 = zzmnVar3.zzm();
                    while (zzm3 != null && !Objects.equals(zzm3.zzg.zza, e.zzh)) {
                        zzm3 = zzm3.zzp();
                    }
                    if (zzm3 == null) {
                        zzm3 = zzmnVar3.zzo();
                    }
                    while (!Objects.equals(zzmnVar3.zzm(), zzm3)) {
                        zzmnVar3.zzu();
                    }
                    zzmk zzm4 = zzmnVar3.zzm();
                    zzm4.getClass();
                    zzD(message.what);
                    zzml zzmlVar = zzm4.zzg;
                    zzxt zzxtVar2 = zzmlVar.zza;
                    long j = zzmlVar.zzb;
                    this.zzH = zzaq(zzxtVar2, j, zzmlVar.zzd, j, true, 0);
                }
            }
            if (e.zzi && (this.zzY == null || (i = e.zza) == 5004 || i == 5003)) {
                zzeh.zzd("ExoPlayerImplInternal", "Recoverable renderer error", e);
                if (this.zzY == null) {
                    this.zzY = e;
                }
                zzea zzeaVar = this.zzh;
                zzeaVar.zzg(zzeaVar.zzd(25, e));
            } else {
                zzeh.zzf("ExoPlayerImplInternal", "Playback error", e);
                zzY(true, false, true, false);
                this.zzI.zza(0);
                this.zzg.zzc(this.zzu);
                this.zzz.zzc(this.zzH.zzl, 1);
                zzC(1);
                this.zzH = this.zzH.zzf(e);
            }
            zzD(message.what);
            return z;
        } catch (zzup e11) {
            e = e11;
            zzB(e, e.zza);
            zzD(message.what);
            return z;
        } catch (zzwu e12) {
            e = e12;
            zzB(e, 1002);
            zzD(message.what);
            return z;
        } catch (IOException e13) {
            e = e13;
            zzB(e, 2000);
            zzD(message.what);
            return z;
        } catch (RuntimeException e14) {
            e = e14;
            int i4 = 1004;
            if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                i4 = 1000;
            }
            zzjr zzc = zzjr.zzc(e, i4);
            zzeh.zzf("ExoPlayerImplInternal", "Playback error", zzc);
            zzY(true, false, true, false);
            this.zzI.zza(0);
            this.zzg.zzc(this.zzu);
            this.zzz.zzc(this.zzH.zzl, 1);
            zzC(1);
            this.zzH = this.zzH.zzf(zzc);
            zzD(message.what);
            return z;
        }
        switch (message.what) {
            case 1:
                z = true;
                boolean z2 = message.arg1 != 0;
                int i5 = message.arg2;
                zzF(z2, i5 >> 4, true, i5 & 15);
                zzD(message.what);
                return z;
            case 2:
                z = true;
                zzO();
                zzD(message.what);
                return z;
            case 3:
                z = true;
                zzT((zzmb) message.obj);
                zzD(message.what);
                return z;
            case 4:
                z = true;
                zzN((zzav) message.obj);
                zzam(this.zzn.zzj(), true);
                zzD(message.what);
                return z;
            case 5:
                z = true;
                this.zzB = (zznq) message.obj;
                zzD(message.what);
                return z;
            case 6:
                z = true;
                zzX(false, true);
                zzD(message.what);
                return z;
            case 7:
                zzdt zzdtVar = (zzdt) message.obj;
                try {
                    zzY(true, false, true, false);
                    int i6 = 0;
                    while (true) {
                        zznm[] zznmVarArr2 = this.zzb;
                        if (i6 >= 2) {
                            this.zzg.zzd(this.zzu);
                            this.zzz.zzd();
                            this.zze.zzd();
                            zzC(1);
                            this.zzh.zzl(null);
                            this.zzi.zzb();
                            zzdtVar.zza();
                            return true;
                        }
                        this.zzc[i6].zzw();
                        zznmVarArr2[i6].zzI();
                        i6++;
                    }
                } finally {
                    this.zzh.zzl(null);
                    this.zzi.zzb();
                    zzdtVar.zza();
                }
            case 8:
                zzxr zzxrVar = (zzxr) message.obj;
                zzmn zzmnVar4 = this.zzr;
                if (zzmnVar4.zzd(zzxrVar)) {
                    zzmk zzk = zzmnVar4.zzk();
                    if (zzk == null) {
                        throw null;
                    }
                    if (!zzk.zze) {
                        float f = this.zzn.zzj().zzb;
                        zzna zznaVar = this.zzH;
                        zzk.zzh(f, zznaVar.zza, zznaVar.zzl);
                    }
                    zzay(zzk.zzg.zza, zzk.zzq(), zzk.zzr());
                    if (zzk == zzmnVar4.zzm()) {
                        zzV(zzk.zzg.zzb, true);
                        zzar();
                        zzaJ(zzk);
                        zzna zznaVar2 = this.zzH;
                        zzxt zzxtVar3 = zznaVar2.zzb;
                        long j2 = zzk.zzg.zzb;
                        z = true;
                        this.zzH = zzaq(zzxtVar3, j2, zznaVar2.zzc, j2, false, 5);
                    } else {
                        z = true;
                    }
                    zzao();
                } else {
                    z = true;
                    zzmk zzx = zzmnVar4.zzx(zzxrVar);
                    if (zzx != null) {
                        zzgvz.zzh(!zzx.zze);
                        float f2 = this.zzn.zzj().zzb;
                        zzna zznaVar3 = this.zzH;
                        zzx.zzh(f2, zznaVar3.zza, zznaVar3.zzl);
                        if (zzmnVar4.zze(zzxrVar)) {
                            zzaj();
                        }
                    }
                }
                zzD(message.what);
                return z;
            case 9:
                zzxr zzxrVar2 = (zzxr) message.obj;
                zzmn zzmnVar5 = this.zzr;
                if (zzmnVar5.zzd(zzxrVar2)) {
                    zzmnVar5.zzf(this.zzU);
                    zzao();
                } else if (zzmnVar5.zze(zzxrVar2)) {
                    zzaj();
                }
                z = true;
                zzD(message.what);
                return z;
            case 10:
                this.zze.zzc((zzbl) message.obj);
                zzae();
                z = true;
                zzD(message.what);
                return z;
            case 11:
                int i7 = message.arg1;
                this.zzP = i7;
                int zza2 = this.zzr.zza(this.zzH.zza, i7);
                if ((zza2 & 1) != 0) {
                    zzJ(true);
                } else if ((zza2 & 2) != 0) {
                    zzac();
                }
                zzau(false);
                z = true;
                zzD(message.what);
                return z;
            case 12:
                boolean z3 = message.arg1 != 0;
                this.zzQ = z3;
                int zzb = this.zzr.zzb(this.zzH.zza, z3);
                if ((zzb & 1) != 0) {
                    zzJ(true);
                } else if ((zzb & 2) != 0) {
                    zzac();
                }
                zzau(false);
                z = true;
                zzD(message.what);
                return z;
            case 13:
                boolean z4 = message.arg1 != 0;
                zzdt zzdtVar2 = (zzdt) message.obj;
                if (this.zzR != z4) {
                    this.zzR = z4;
                    if (!z4) {
                        zznm[] zznmVarArr3 = this.zzb;
                        for (int i8 = 0; i8 < 2; i8++) {
                            zznmVarArr3[i8].zzG();
                        }
                    }
                }
                if (zzdtVar2 != null) {
                    zzdtVar2.zza();
                }
                z = true;
                zzD(message.what);
                return z;
            case 14:
                zzne zzneVar = (zzne) message.obj;
                if (zzneVar.zzf() == this.zzj) {
                    zzaG(zzneVar);
                    int i9 = this.zzH.zze;
                    if (i9 == 3 || i9 == 2) {
                        this.zzh.zzh(2);
                    }
                } else {
                    this.zzh.zzd(15, zzneVar).zza();
                }
                z = true;
                zzD(message.what);
                return z;
            case 15:
                final zzne zzneVar2 = (zzne) message.obj;
                Looper zzf = zzneVar2.zzf();
                if (zzf.getThread().isAlive()) {
                    this.zzp.zzd(zzf, null).zzm(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzlu
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzmc.zzA(zzneVar2);
                        }
                    });
                } else {
                    zzeh.zzc("TAG", "Trying to send message on a dead thread.");
                    zzneVar2.zzi(false);
                }
                z = true;
                zzD(message.what);
                return z;
            case 16:
                zzam((zzav) message.obj, false);
                z = true;
                zzD(message.what);
                return z;
            case 17:
                zzlw zzlwVar = (zzlw) message.obj;
                this.zzI.zza(1);
                if (zzlwVar.zzb() != -1) {
                    this.zzT = new zzmb(new zzng(zzlwVar.zza(), zzlwVar.zzd()), zzlwVar.zzb(), zzlwVar.zzc());
                }
                zzag(this.zzs.zzl(zzlwVar.zza(), zzlwVar.zzd()), false);
                z = true;
                zzD(message.what);
                return z;
            case 18:
                zzlw zzlwVar2 = (zzlw) message.obj;
                int i10 = message.arg1;
                this.zzI.zza(1);
                zzmz zzmzVar = this.zzs;
                if (i10 == -1) {
                    i10 = zzmzVar.zzc();
                }
                zzag(zzmzVar.zzm(i10, zzlwVar2.zza(), zzlwVar2.zzd()), false);
                z = true;
                zzD(message.what);
                return z;
            case 19:
                zzlx zzlxVar = (zzlx) message.obj;
                this.zzI.zza(1);
                zzmz zzmzVar2 = this.zzs;
                int i11 = zzlxVar.zza;
                zzag(zzmzVar2.zzo(0, 0, 0, null), false);
                z = true;
                zzD(message.what);
                return z;
            case 20:
                int i12 = message.arg1;
                int i13 = message.arg2;
                zzzp zzzpVar = (zzzp) message.obj;
                this.zzI.zza(1);
                zzag(this.zzs.zzn(i12, i13, zzzpVar), false);
                z = true;
                zzD(message.what);
                return z;
            case 21:
                zzzp zzzpVar2 = (zzzp) message.obj;
                this.zzI.zza(1);
                zzag(this.zzs.zzp(zzzpVar2), false);
                z = true;
                zzD(message.what);
                return z;
            case 22:
                zzag(this.zzs.zzh(), true);
                z = true;
                zzD(message.what);
                return z;
            case 23:
                this.zzK = message.arg1 != 0;
                zzal();
                if (this.zzL && zzak()) {
                    zzJ(true);
                    zzau(false);
                }
                z = true;
                zzD(message.what);
                return z;
            case 24:
                this.zzA = message.arg1 != 0;
                z = true;
                zzD(message.what);
                return z;
            case 25:
                zzad();
                z = true;
                zzD(message.what);
                return z;
            case 26:
                zzad();
                z = true;
                zzD(message.what);
                return z;
            case 27:
                int i14 = message.arg1;
                int i15 = message.arg2;
                List list = (List) message.obj;
                this.zzI.zza(1);
                zzag(this.zzs.zza(i14, i15, list), false);
                z = true;
                zzD(message.what);
                return z;
            case 28:
                zzkb zzkbVar = (zzkb) message.obj;
                this.zzaa = zzkbVar;
                this.zzr.zzc(this.zzH.zza, zzkbVar);
                z = true;
                zzD(message.what);
                return z;
            case 29:
                this.zzI.zza(1);
                zzY(false, false, false, true);
                this.zzg.zza(this.zzu);
                zzC(true != this.zzH.zza.zzg() ? 2 : 4);
                zzG();
                this.zzs.zzd();
                this.zzh.zzh(2);
                z = true;
                zzD(message.what);
                return z;
            case 30:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                zzdt zzdtVar3 = (zzdt) pair.second;
                zznm[] zznmVarArr4 = this.zzb;
                for (int i16 = 0; i16 < 2; i16++) {
                    zznmVarArr4[i16].zzJ(obj);
                }
                int i17 = this.zzH.zze;
                if (i17 == 3 || i17 == 2) {
                    this.zzh.zzh(2);
                }
                if (zzdtVar3 != null) {
                    zzdtVar3.zza();
                }
                z = true;
                zzD(message.what);
                return z;
            case 31:
                zzd zzdVar2 = (zzd) message.obj;
                int i18 = message.arg1;
                this.zze.zzg(zzdVar2);
                zzcd zzcdVar = this.zzz;
                if (i18 != 0) {
                    zzdVar = zzdVar2;
                }
                zzcdVar.zzb(zzdVar);
                zzG();
                z = true;
                zzD(message.what);
                return z;
            case 32:
                zzE(((Float) message.obj).floatValue());
                z = true;
                zzD(message.what);
                return z;
            case 33:
                int i19 = message.arg1;
                zzna zznaVar4 = this.zzH;
                zzI(zznaVar4.zzl, i19, zznaVar4.zzn, zznaVar4.zzm);
                z = true;
                zzD(message.what);
                return z;
            case 34:
                zzE(this.zzad);
                z = true;
                zzD(message.what);
                return z;
            case 35:
                zzaeh zzaehVar = (zzaeh) message.obj;
                zznm[] zznmVarArr5 = this.zzb;
                for (int i20 = 0; i20 < 2; i20++) {
                    zznmVarArr5[i20].zzK(zzaehVar);
                }
                z = true;
                zzD(message.what);
                return z;
            case 36:
                boolean booleanValue = ((Boolean) message.obj).booleanValue();
                if (!booleanValue) {
                    if (this.zzF != null && this.zzE && !this.zzh.zzb(37)) {
                        this.zzG++;
                    }
                    final int i21 = this.zzG;
                    if (i21 > 0) {
                        this.zzx.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzlt
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzmc.this.zzw(i21);
                            }
                        });
                    }
                    this.zzG = 0;
                    this.zzE = false;
                    this.zzh.zzk(37);
                    zzmb zzmbVar = this.zzF;
                    if (zzmbVar != null) {
                        zzT(zzmbVar);
                        this.zzF = null;
                        this.zzE = false;
                    }
                }
                this.zzD = booleanValue;
                zzW();
                z = true;
                zzD(message.what);
                return z;
            case 37:
                this.zzE = false;
                zzmb zzmbVar2 = this.zzF;
                if (zzmbVar2 != null) {
                    zzT(zzmbVar2);
                    this.zzF = null;
                }
                z = true;
                zzD(message.what);
                return z;
            case 38:
                this.zzC = (zznp) message.obj;
                zzW();
                z = true;
                zzD(message.what);
                return z;
            case 39:
                zznm[] zznmVarArr6 = this.zzb;
                for (int i22 = 0; i22 < 2; i22++) {
                    zznmVarArr6[i22].zze();
                }
                z = true;
                zzD(message.what);
                return z;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                int i23 = message.arg1;
                zznm[] zznmVarArr7 = this.zzb;
                for (int i24 = 0; i24 < 2; i24++) {
                    zznmVarArr7[i24].zzM(i23);
                }
                z = true;
                zzD(message.what);
                return z;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zza(float f) {
        this.zzh.zzh(34);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zzb(int i) {
        this.zzh.zze(33, i, 0).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzjo
    public final void zzc(zzav zzavVar) {
        this.zzh.zzd(16, zzavVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzaeh
    public final void zzcT(long j, long j2, zzv zzvVar, MediaFormat mediaFormat) {
        if (this.zzE) {
            this.zzh.zzc(37).zza();
        }
    }

    public final void zzd() {
        this.zzh.zzc(29).zza();
    }

    public final void zze(boolean z, int i, int i2) {
        this.zzh.zze(1, z ? 1 : 0, (i2 << 4) | 1).zza();
    }

    public final void zzf(zzbf zzbfVar, int i, long j) {
        this.zzh.zzd(3, new zzmb(zzbfVar, i, j)).zza();
    }

    public final void zzg(zznp zznpVar) {
        this.zzh.zzd(38, zznpVar).zza();
    }

    public final void zzh() {
        this.zzh.zzc(6).zza();
    }

    public final void zzi(zzd zzdVar, boolean z) {
        this.zzh.zzf(31, 0, 0, zzdVar).zza();
    }

    public final void zzj(float f) {
        this.zzh.zzd(32, Float.valueOf(f)).zza();
    }

    public final void zzk(int i, boolean z) {
        zzea zzeaVar = this.zzh;
        zzdz zze = zzeaVar.zze(40, i, 0);
        if (z) {
            zzeaVar.zzg(zze);
        } else {
            zze.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zznc
    public final void zzl(zzne zzneVar) {
        if (!this.zzJ && this.zzj.getThread().isAlive()) {
            this.zzh.zzd(14, zzneVar).zza();
        } else {
            zzeh.zzc("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            zzneVar.zzi(false);
        }
    }

    public final boolean zzm(Object obj, long j) {
        if (this.zzJ || !this.zzj.getThread().isAlive()) {
            return true;
        }
        zzdt zzdtVar = new zzdt(this.zzp);
        this.zzh.zzd(30, new Pair(obj, zzdtVar)).zza();
        if (j != C1848C.TIME_UNSET) {
            return zzdtVar.zze(j);
        }
        return true;
    }

    public final boolean zzn() {
        if (this.zzJ || !this.zzj.getThread().isAlive()) {
            return true;
        }
        this.zzJ = true;
        zzdt zzdtVar = new zzdt(this.zzp);
        this.zzh.zzd(7, zzdtVar).zza();
        return zzdtVar.zze(this.zzt);
    }

    public final Looper zzo() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzmy
    public final void zzp() {
        zzea zzeaVar = this.zzh;
        zzeaVar.zzk(2);
        zzeaVar.zzh(22);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void zzq(zzxr zzxrVar) {
        this.zzh.zzd(8, zzxrVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzabq
    public final void zzr(zzbl zzblVar) {
        this.zzh.zzd(10, zzblVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final /* bridge */ /* synthetic */ void zzt(zzzo zzzoVar) {
        this.zzh.zzd(9, (zzxr) zzzoVar).zza();
    }

    public final /* synthetic */ zzmk zzu(zzml zzmlVar, long j) {
        zzabv zze = this.zzg.zze(this.zzu);
        long j2 = this.zzaa.zzb;
        zzabs zzabsVar = this.zzf;
        zzmz zzmzVar = this.zzs;
        return new zzmk(this.zzc, j, this.zze, zze, zzmzVar, zzmlVar, zzabsVar, C1848C.TIME_UNSET, false);
    }

    public final /* synthetic */ void zzv(int i, boolean z) {
        this.zzw.zzB(i, this.zzb[i].zze(), z);
    }

    public final /* synthetic */ void zzw(int i) {
        this.zzw.zzW(i);
    }

    public final /* synthetic */ zzea zzy() {
        return this.zzh;
    }

    public final void zzz(List list, int i, long j, zzzp zzzpVar) {
        this.zzh.zzd(17, new zzlw(list, zzzpVar, i, j, null)).zza();
    }
}

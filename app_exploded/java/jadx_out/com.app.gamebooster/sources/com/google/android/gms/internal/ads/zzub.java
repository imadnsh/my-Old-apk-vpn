package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import com.unity3d.services.UnityAdsConstants;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzub implements zzsm {
    private long zzA;
    private int zzB;
    private int zzC;
    private long zzD;
    private boolean zzE;
    private boolean zzF;
    private long zzG;
    private long zzH;
    private float zzI;
    private ByteBuffer zzJ;
    private int zzK;
    private ByteBuffer zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private int zzQ;
    private boolean zzR;
    private zze zzS;
    private AudioDeviceInfo zzT;
    private int zzU;
    private long zzV;
    private boolean zzW;
    private boolean zzX;
    private long zzY;
    private long zzZ;
    private final Context zza;
    private Handler zzaa;
    private final zztw zzab;
    private final zztq zzb;
    private final zzun zzc;
    private final zzcw zzd;
    private final zzum zze;
    private final zzgzb zzf;
    private final ArrayDeque zzg;
    private zzts zzh;
    private final zzua zzi;
    private final zzua zzj;
    private zzqn zzk;
    private zzsj zzl;
    private zztv zzm;
    private zztv zzn;
    private zzck zzo;
    private final zzrn zzp;
    private zzrk zzq;
    private zzrd zzr;
    private zzd zzs;
    private zztz zzt;
    private zztz zzu;
    private zzav zzv;
    private boolean zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public /* synthetic */ zzub(zztu zztuVar, byte[] bArr) {
        int deviceId;
        this.zza = zztuVar.zzb() == null ? null : zztuVar.zzb().getApplicationContext();
        this.zzs = zzd.zza;
        this.zzab = zztuVar.zzd();
        this.zzp = zztuVar.zzc();
        zztq zztqVar = new zztq();
        this.zzb = zztqVar;
        zzun zzunVar = new zzun();
        this.zzc = zzunVar;
        this.zzd = new zzcw();
        this.zze = new zzum();
        this.zzf = zzgzb.zzk(zzunVar, zztqVar);
        this.zzI = 1.0f;
        this.zzQ = 0;
        this.zzS = new zze(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        zzav zzavVar = zzav.zza;
        this.zzu = new zztz(zzavVar, 0L, 0L, null);
        this.zzv = zzavVar;
        this.zzw = false;
        this.zzg = new ArrayDeque();
        this.zzi = new zzua(this);
        this.zzj = new zzua(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && zztuVar.zzb() != null) {
            deviceId = zztuVar.zzb().getDeviceId();
            i = zzah(deviceId);
        }
        this.zzU = i;
    }

    public static int zzF(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        int i5;
        if (i == 20) {
            return zzhc.zzb(byteBuffer);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int zzb = zzahm.zzb(zzfq.zzO(byteBuffer, byteBuffer.position()));
                    if (zzb != -1) {
                        return zzb;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int position = byteBuffer.position();
                            int limit = byteBuffer.limit() - 10;
                            int i6 = position;
                            while (true) {
                                if (i6 > limit) {
                                    i5 = -1;
                                } else if ((zzfq.zzO(byteBuffer, i6 + 4) & (-2)) == -126718022) {
                                    i5 = i6 - position;
                                } else {
                                    i6++;
                                }
                            }
                            if (i5 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i5) + ((byteBuffer.get((byteBuffer.position() + i5) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int position2 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(position2);
                            return zzafr.zzb(new zzet(bArr, 16)).zzc;
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException(AbstractC13186t92.m34591i(i, "Unexpected audio encoding: ", new StringBuilder(String.valueOf(i).length() + 27)));
                    }
            }
            return zzafo.zze(byteBuffer);
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int position3 = byteBuffer.position();
        byte b2 = byteBuffer.get(position3);
        if (b2 != -2) {
            if (b2 == -1) {
                i3 = (byteBuffer.get(position3 + 4) & 7) << 4;
                b = byteBuffer.get(position3 + 7);
            } else if (b2 != 31) {
                i3 = (byteBuffer.get(position3 + 4) & 1) << 6;
                i4 = byteBuffer.get(position3 + 5) & 252;
                i2 = (i4 >> 2) | i3;
            } else {
                i3 = (byteBuffer.get(position3 + 5) & 7) << 4;
                b = byteBuffer.get(position3 + 6);
            }
            i4 = b & 60;
            i2 = (i4 >> 2) | i3;
        } else {
            i2 = ((byteBuffer.get(position3 + 5) & 1) << 6) | ((byteBuffer.get(position3 + 4) & 252) >> 2);
        }
        return (i2 + 1) * 32;
    }

    private final void zzR(long j) {
        long j2;
        this.zzo = this.zzn.zzk();
        if (j == C1848C.TIME_UNSET) {
            j2 = 0;
        } else {
            j2 = j - this.zzH;
            if (this.zzn.zzl() != zzbf.zza && this.zzn.zzm() != null) {
                this.zzn.zzl().zzo(this.zzn.zzm(), new zzbd());
            }
        }
        zzck zzckVar = this.zzo;
        zzcm zzcmVar = new zzcm();
        zzcmVar.zzb(this.zzn.zzl());
        zzcmVar.zzc(this.zzn.zzm());
        zzcmVar.zza(j2);
        zzckVar.zzb(zzcmVar.zzd());
    }

    private final zzrd zzS(zzrm zzrmVar) throws zzsi {
        try {
            return ((zztn) this.zzp).zzf(zzrmVar);
        } catch (zzrj e) {
            zzsi zzsiVar = new zzsi(0, zzrmVar.zzb, zzrmVar.zzc, zzrmVar.zza, zzrmVar.zze, this.zzn.zzf(), false, e);
            zzsj zzsjVar = this.zzl;
            if (zzsjVar == null) {
                throw zzsiVar;
            }
            zzsjVar.zza(zzsiVar);
            throw zzsiVar;
        }
    }

    private final void zzT(long j) throws zzsl {
        zzW(j);
        if (this.zzL != null) {
            return;
        }
        if (!this.zzo.zzc()) {
            ByteBuffer byteBuffer = this.zzJ;
            if (byteBuffer != null) {
                zzV(byteBuffer);
                zzW(j);
                return;
            }
            return;
        }
        while (!this.zzo.zzg()) {
            do {
                ByteBuffer zze = this.zzo.zze();
                if (zze.hasRemaining()) {
                    zzV(zze);
                    zzW(j);
                } else {
                    ByteBuffer byteBuffer2 = this.zzJ;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.zzo.zzd(this.zzJ);
                    }
                }
            } while (this.zzL == null);
            return;
        }
    }

    private final boolean zzU() throws zzsl {
        if (!this.zzo.zzc()) {
            zzW(Long.MIN_VALUE);
            return this.zzL == null;
        }
        this.zzo.zzf();
        zzT(Long.MIN_VALUE);
        if (!this.zzo.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer = this.zzL;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0191, code lost:
    
        if (r11 < com.unity3d.services.UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        if (r14 < com.google.firebase.remoteconfig.FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b1, code lost:
    
        r14 = (-r14) * (-2.147483648E9d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00b7, code lost:
    
        r14 = r14 * 2.147483647E9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00d9, code lost:
    
        if (r11 < com.unity3d.services.UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00db, code lost:
    
        r11 = (-r11) * (-2.14748365E9f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00e1, code lost:
    
        r11 = r11 * 2.14748365E9f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00f2, code lost:
    
        if (r14 < com.google.firebase.remoteconfig.FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzV(java.nio.ByteBuffer r33) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzub.zzV(java.nio.ByteBuffer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzW(long r12) throws com.google.android.gms.internal.ads.zzsl {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzub.zzW(long):void");
    }

    private final void zzX() {
        this.zzn.zzj();
    }

    private final void zzY() {
        if (zzad()) {
            this.zzr.zzf(this.zzI);
        }
    }

    private final void zzZ() {
        if (this.zzn != null) {
            zztv zztvVar = this.zzm;
            if (zztvVar != null) {
                this.zzn = zztvVar;
                this.zzm = null;
            }
            try {
                this.zzn = this.zzn.zza(this.zzp.zzb(zzaf(this.zzn.zzg(), -1)));
            } catch (zzre e) {
                throw new IllegalStateException(new zzsh(e, this.zzn.zzf()));
            }
        }
        zzC();
    }

    private final void zzaa(zzav zzavVar) {
        zztz zztzVar = new zztz(zzavVar, C1848C.TIME_UNSET, C1848C.TIME_UNSET, null);
        if (zzad()) {
            this.zzt = zztzVar;
        } else {
            this.zzu = zztzVar;
        }
    }

    private final void zzab(long j) {
        zzav zzavVar;
        boolean z;
        if (zzac()) {
            zztw zztwVar = this.zzab;
            zzavVar = this.zzv;
            zztwVar.zzb(zzavVar);
        } else {
            zzavVar = zzav.zza;
        }
        zzav zzavVar2 = zzavVar;
        this.zzv = zzavVar2;
        if (zzac()) {
            zztw zztwVar2 = this.zzab;
            z = this.zzw;
            zztwVar2.zzc(z);
        } else {
            z = false;
        }
        this.zzw = z;
        this.zzg.add(new zztz(zzavVar2, Math.max(0L, j), this.zzn.zzc(zzae()), null));
        zzR(j);
        zzsj zzsjVar = this.zzl;
        if (zzsjVar != null) {
            ((zzug) zzsjVar).zza.zzaB().zzh(this.zzw);
        }
    }

    private final boolean zzac() {
        if (!this.zzn.zze()) {
            return false;
        }
        int i = this.zzn.zzf().zzL;
        return true;
    }

    private final boolean zzad() {
        return this.zzr != null;
    }

    private final long zzae() {
        if (!this.zzn.zze()) {
            return this.zzA;
        }
        long j = this.zzz;
        long zzi = this.zzn.zzi();
        String str = zzfq.zza;
        return ((j + zzi) - 1) / zzi;
    }

    private final zzrg zzaf(zzv zzvVar, int i) {
        zzrf zzrfVar = new zzrf(zzvVar);
        zzrfVar.zza(this.zzs);
        zzrfVar.zzb(this.zzT);
        zzrfVar.zzc(this.zzQ);
        zzrfVar.zze(-1);
        zzrfVar.zzd(this.zzU);
        return new zzrg(zzrfVar, null);
    }

    private final void zzag() {
        if (this.zzN) {
            return;
        }
        this.zzN = true;
        if (this.zzr.zzg()) {
            this.zzO = false;
        }
        this.zzr.zzd();
    }

    private static int zzah(int i) {
        if (i == 0 || i == -1) {
            return -1;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzA(float f) {
        if (this.zzI != f) {
            this.zzI = f;
            zzY();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzB() {
        this.zzP = false;
        if (zzad()) {
            this.zzr.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzC() {
        if (zzad()) {
            this.zzx = 0L;
            this.zzy = 0L;
            this.zzz = 0L;
            this.zzA = 0L;
            this.zzX = false;
            this.zzB = 0;
            this.zzC = 0;
            this.zzD = 0L;
            this.zzu = new zztz(this.zzv, 0L, 0L, null);
            this.zzG = 0L;
            this.zzt = null;
            this.zzg.clear();
            this.zzJ = null;
            this.zzK = 0;
            this.zzL = null;
            this.zzN = false;
            this.zzM = false;
            this.zzO = false;
            this.zzc.zzr();
            zzR(C1848C.TIME_UNSET);
            this.zzh = null;
            zztv zztvVar = this.zzm;
            if (zztvVar != null) {
                this.zzn = zztvVar;
                this.zzm = null;
            }
            this.zzr.zze();
            this.zzr = null;
        }
        this.zzj.zzc();
        this.zzi.zzc();
        this.zzY = 0L;
        this.zzZ = 0L;
        Handler handler = this.zzaa;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzD() {
        zzC();
        zzgzb zzgzbVar = this.zzf;
        int size = zzgzbVar.size();
        for (int i = 0; i < size; i++) {
            ((zzcp) zzgzbVar.get(i)).zzj();
        }
        this.zzd.zzj();
        this.zze.zzj();
        zzck zzckVar = this.zzo;
        if (zzckVar != null) {
            zzckVar.zzh();
        }
        this.zzP = false;
        this.zzW = false;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzE() {
        this.zzp.zze();
    }

    public final /* synthetic */ void zzG() {
        if (this.zzZ >= 300000) {
            ((zzug) this.zzl).zza.zzaD(true);
            this.zzZ = 0L;
        }
    }

    public final /* synthetic */ void zzH() {
        zzsj zzsjVar = this.zzl;
        if (zzsjVar != null) {
            ((zzug) zzsjVar).zza.zzU();
        }
    }

    public final /* synthetic */ zzts zzI() {
        return this.zzh;
    }

    public final /* synthetic */ zzsj zzJ() {
        return this.zzl;
    }

    public final /* synthetic */ zztv zzK() {
        return this.zzn;
    }

    public final /* synthetic */ zzrd zzL() {
        return this.zzr;
    }

    public final /* synthetic */ boolean zzM() {
        return this.zzN;
    }

    public final /* synthetic */ void zzN(boolean z) {
        this.zzO = true;
    }

    public final /* synthetic */ boolean zzO() {
        return this.zzP;
    }

    public final /* synthetic */ long zzP() {
        return this.zzV;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zza(zzsj zzsjVar) {
        this.zzl = zzsjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzb(zzqn zzqnVar) {
        this.zzk = zzqnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzc(zzdp zzdpVar) {
        this.zzp.zzd(zzdpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzd(zzv zzvVar) {
        return zze(zzvVar) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final int zze(zzv zzvVar) {
        boolean z;
        int i = zzvVar.zzL;
        if (!zzfq.zzE(i) || i == 2) {
            z = false;
        } else {
            zzt zza = zzvVar.zza();
            zza.zzK(2);
            zzvVar = zza.zzQ();
            z = true;
        }
        int i2 = this.zzp.zza(zzaf(zzvVar, -1)).zzd;
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 2) {
            return 0;
        }
        return z ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final zzra zzf(zzv zzvVar) {
        if (this.zzW) {
            return zzra.zza;
        }
        zzri zza = this.zzp.zza(zzaf(zzvVar, -1));
        zzqz zzqzVar = new zzqz();
        zzqzVar.zza(zza.zza);
        zzqzVar.zzb(zza.zzb);
        zzqzVar.zzc(zza.zzc);
        return zzqzVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final long zzg(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        if (!zzad() || this.zzF) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.zzr.zzk(), this.zzn.zzc(zzae()));
        while (true) {
            arrayDeque = this.zzg;
            if (arrayDeque.isEmpty() || min < ((zztz) arrayDeque.getFirst()).zzc) {
                break;
            }
            this.zzu = (zztz) arrayDeque.remove();
        }
        zztz zztzVar = this.zzu;
        long j2 = min - zztzVar.zzc;
        long zzy = zzfq.zzy(j2, zztzVar.zza.zzb);
        if (arrayDeque.isEmpty()) {
            long zzd = this.zzab.zzd(j2);
            zztz zztzVar2 = this.zzu;
            j = zztzVar2.zzb + zzd;
            zztzVar2.zzd = zzd - zzy;
        } else {
            zztz zztzVar3 = this.zzu;
            j = zztzVar3.zzb + zzy + zztzVar3.zzd;
        }
        long zze = this.zzab.zze();
        long zzc = j + this.zzn.zzc(zze);
        long j3 = this.zzY;
        if (zze > j3) {
            long zzc2 = this.zzn.zzc(zze - j3);
            this.zzY = zze;
            this.zzZ += zzc2;
            if (this.zzaa == null) {
                this.zzaa = new Handler(Looper.myLooper());
            }
            this.zzaa.removeCallbacksAndMessages(null);
            this.zzaa.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzty
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzub.this.zzG();
                }
            }, 100L);
        }
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzh(zzsf zzsfVar) throws zzsh {
        int i;
        zzv zzvVar;
        zzck zzckVar;
        int i2;
        if (this.zzq == null && this.zza != null) {
            zzrk zzrkVar = new zzrk() { // from class: com.google.android.gms.internal.ads.zztx
                @Override // com.google.android.gms.internal.ads.zzrk
                public final /* synthetic */ void zza() {
                    zzub.this.zzH();
                }
            };
            this.zzq = zzrkVar;
            this.zzp.zzc(zzrkVar);
        }
        zzv zzvVar2 = zzsfVar.zza;
        if (MimeTypes.AUDIO_RAW.equals(zzvVar2.zzp)) {
            int i3 = zzvVar2.zzL;
            zzgvz.zza(zzfq.zzE(i3));
            int i4 = zzvVar2.zzI;
            int zzI = zzfq.zzI(i3) * i4;
            zzgyy zzgyyVar = new zzgyy();
            zzgyyVar.zzh(this.zzf);
            zzgyyVar.zzf(this.zzd);
            zzgyyVar.zzg(this.zzab.zza());
            zzck zzckVar2 = new zzck(zzgyyVar.zzi());
            if (zzckVar2.equals(this.zzo)) {
                zzckVar2 = this.zzo;
            }
            this.zzc.zzq(zzvVar2.zzM, zzvVar2.zzN);
            this.zzb.zzq(zzsfVar.zzc);
            try {
                zzcl zza = zzckVar2.zza(new zzcl(zzvVar2.zzK, i4, i3));
                zzt zza2 = zzvVar2.zza();
                int i5 = zza.zzd;
                zza2.zzK(i5);
                zza2.zzJ(zza.zzb);
                int i6 = zza.zzc;
                zza2.zzH(i6);
                zza2.zzI(i6 == zzvVar2.zzI ? zzvVar2.zzJ : -1);
                zzv zzQ = zza2.zzQ();
                zzckVar = zzckVar2;
                i2 = zzfq.zzI(i5) * i6;
                i = zzI;
                zzvVar = zzQ;
            } catch (zzco e) {
                throw new zzsh(e, zzvVar2);
            }
        } else {
            i = -1;
            zzvVar = zzvVar2;
            zzckVar = new zzck(zzgzb.zzi());
            i2 = -1;
        }
        zzrg zzaf = zzaf(zzvVar, -1);
        try {
            zzrm zzb = this.zzp.zzb(zzaf);
            if (zzb.zza == 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(false).length() + 36);
                sb.append("Invalid output encoding (isOffload=false)");
                throw new zzsh(sb.toString(), zzaf.zza);
            }
            if (zzb.zzc == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(false).length() + 42);
                sb2.append("Invalid output channel config (isOffload=false)");
                throw new zzsh(sb2.toString(), zzaf.zza);
            }
            this.zzW = false;
            zzbf zzbfVar = zzsfVar.zzd;
            zzxt zzxtVar = zzsfVar.zze;
            zztv zztvVar = new zztv(zzvVar2, zzvVar, i, i2, zzb, zzckVar, zzbfVar, zzxtVar != null ? zzxtVar.zza : null, null);
            if (zzad()) {
                this.zzm = zztvVar;
            } else {
                this.zzn = zztvVar;
            }
        } catch (zzre e2) {
            throw new zzsh(e2, zzvVar2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzi() {
        this.zzP = true;
        if (zzad()) {
            this.zzr.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzj() {
        this.zzE = true;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzk(ByteBuffer byteBuffer, long j, int i) throws zzsi, zzsl {
        int zzf;
        zzrd zzrdVar;
        long j2;
        long j3;
        ByteBuffer byteBuffer2 = this.zzJ;
        zzgvz.zza(byteBuffer2 == null || byteBuffer == byteBuffer2);
        byte[] bArr = null;
        if (this.zzm != null) {
            if (!zzU()) {
                return false;
            }
            if (this.zzr != null) {
                zzrm zzj = this.zzn.zzj();
                zzaf(this.zzm.zzg(), -1);
                if (!this.zzm.zzj().equals(zzj)) {
                    zzag();
                    if (zzn()) {
                        return false;
                    }
                    zzC();
                    zzab(j);
                }
            }
            this.zzn = this.zzm;
            this.zzm = null;
            zzrd zzrdVar2 = this.zzr;
            if (zzrdVar2 != null && zzrdVar2.zzg()) {
                this.zzn.zzj();
            }
            zzab(j);
        }
        if (!zzad()) {
            try {
                if (this.zzi.zzb()) {
                    return false;
                }
                try {
                    zzrdVar = zzS(this.zzn.zzj());
                } catch (zzsi e) {
                    int i2 = this.zzn.zzj().zze;
                    if (zzfq.zzE(this.zzn.zzj().zza)) {
                        zzf = this.zzn.zzj().zzb * this.zzn.zzi();
                    } else if (this.zzn.zzf().zzj != -1) {
                        zzf = this.zzn.zzf().zzj / 8;
                    } else {
                        zzf = zzags.zzf(this.zzn.zzj().zza);
                        if (zzf == -2147483647) {
                            zzf = PlaybackException.CUSTOM_ERROR_CODE_BASE;
                        }
                    }
                    int max = Math.max(zzf, AudioTrack.getMinBufferSize(this.zzn.zzj().zzb, this.zzn.zzj().zzc, this.zzn.zzj().zza));
                    int zzi = this.zzn.zzi() != -1 ? this.zzn.zzi() : 1;
                    while (i2 > max) {
                        int max2 = Math.max(max, i2 / 2);
                        int i3 = max2 % zzi;
                        int i4 = i3 != 0 ? (zzi - i3) + max2 : max2;
                        zzrl zzrlVar = new zzrl(this.zzn.zzj(), null);
                        zzrlVar.zze(i4);
                        zzrm zzrmVar = new zzrm(zzrlVar, null);
                        try {
                            zzrd zzS = zzS(zzrmVar);
                            this.zzn = this.zzn.zza(zzrmVar);
                            zzrdVar = zzS;
                        } catch (zzsi e2) {
                            e.addSuppressed(e2);
                            i2 = i4;
                        }
                    }
                    zzX();
                    throw e;
                }
                this.zzr = zzrdVar;
                zzts zztsVar = new zzts(this, this.zzn.zzj(), bArr);
                this.zzh = zztsVar;
                this.zzr.zzm(zztsVar);
                if (this.zzr.zzg()) {
                    this.zzn.zzj();
                }
                zzqn zzqnVar = this.zzk;
                if (zzqnVar != null) {
                    this.zzr.zzn(zzqnVar);
                }
                zzY();
                int i5 = this.zzS.zza;
                AudioDeviceInfo audioDeviceInfo = this.zzT;
                if (audioDeviceInfo != null) {
                    this.zzr.zzo(audioDeviceInfo);
                }
                this.zzF = true;
                int zzh = this.zzr.zzh();
                int i6 = this.zzQ;
                this.zzQ = zzh;
                zzsj zzsjVar = this.zzl;
                if (zzsjVar != null) {
                    ((zzug) zzsjVar).zza.zzaB().zzk(this.zzn.zzd());
                    if (zzh != i6) {
                        this.zzR = true;
                        zztv zztvVar = this.zzn;
                        zzrl zzrlVar2 = new zzrl(zztvVar.zzj(), null);
                        zzrlVar2.zzg(this.zzQ);
                        this.zzn = zztvVar.zza(new zzrm(zzrlVar2, null));
                        zztv zztvVar2 = this.zzm;
                        if (zztvVar2 != null) {
                            zzrl zzrlVar3 = new zzrl(zztvVar2.zzj(), null);
                            zzrlVar3.zzg(this.zzQ);
                            this.zzm = zztvVar2.zza(new zzrm(zzrlVar3, null));
                        }
                        zzsj zzsjVar2 = this.zzl;
                        int i7 = this.zzQ;
                        if (Build.VERSION.SDK_INT >= 35) {
                            zzuh zzuhVar = ((zzug) zzsjVar2).zza;
                            if (zzuhVar.zzaC() != null) {
                                zzuhVar.zzaC().zza(i7);
                            }
                        }
                        ((zzug) zzsjVar2).zza.zzaB().zzm(i7);
                    }
                }
            } catch (zzsi e3) {
                this.zzi.zza(e3);
                return false;
            }
        }
        this.zzi.zzc();
        if (this.zzF) {
            this.zzG = Math.max(0L, j);
            this.zzE = false;
            this.zzF = false;
            zzab(j);
            if (this.zzP) {
                zzi();
            }
        }
        if (this.zzJ == null) {
            zzgvz.zza(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.zzn.zze() && this.zzB == 0) {
                int zzF = zzF(this.zzn.zzj().zza, byteBuffer);
                this.zzB = zzF;
                if (zzF == 0) {
                    return true;
                }
            }
            if (this.zzt != null) {
                if (!zzU()) {
                    return false;
                }
                zzab(j);
                this.zzt = null;
            }
            long j4 = this.zzG;
            zztv zztvVar3 = this.zzn;
            if (zztvVar3.zze()) {
                j2 = 0;
                j3 = this.zzx / this.zzn.zzh();
            } else {
                j2 = 0;
                j3 = this.zzy;
            }
            long zzb = j4 + zztvVar3.zzb(j3 - this.zzc.zzs());
            if (!this.zzE && Math.abs(zzb - j) > 200000) {
                zzsj zzsjVar3 = this.zzl;
                if (zzsjVar3 != null) {
                    zzsjVar3.zza(new zzsk(j, zzb));
                }
                this.zzE = true;
            }
            if (this.zzE) {
                if (!zzU()) {
                    return false;
                }
                long j5 = j - zzb;
                this.zzG += j5;
                this.zzE = false;
                zzab(j);
                zzsj zzsjVar4 = this.zzl;
                if (zzsjVar4 != null && j5 != j2) {
                    ((zzug) zzsjVar4).zza.zzar();
                }
            }
            if (this.zzn.zze()) {
                this.zzx += byteBuffer.remaining();
            } else {
                this.zzy = (this.zzB * i) + this.zzy;
            }
            this.zzJ = byteBuffer;
            this.zzK = i;
            this.zzC = byteBuffer.remaining();
            this.zzD = j2;
        }
        zzT(j);
        if (!this.zzJ.hasRemaining()) {
            this.zzJ = null;
            this.zzK = 0;
            return true;
        }
        if (!this.zzr.zzl()) {
            return false;
        }
        zzeh.zzc("DefaultAudioSink", "Resetting stalled audio output");
        zzC();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzl() throws zzsl {
        if (!this.zzM && zzad() && zzU()) {
            zzag();
            this.zzM = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzm() {
        if (zzad()) {
            return this.zzM && !zzn();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzn() {
        if (!zzad()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.zzr.zzg() && this.zzO) {
            return false;
        }
        long zzae = zzae();
        long zzk = this.zzr.zzk();
        zzrd zzrdVar = this.zzr;
        zzrdVar.getClass();
        return zzae > zzfq.zzv(zzk, zzrdVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzo(zzav zzavVar) {
        float f = zzavVar.zzb;
        String str = zzfq.zza;
        zzav zzavVar2 = new zzav(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(zzavVar.zzc, 8.0f)));
        this.zzv = zzavVar2;
        zzaa(zzavVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final zzav zzp() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzq(boolean z) {
        this.zzw = z;
        zzaa(this.zzv);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzr(zzd zzdVar) {
        if (this.zzs.equals(zzdVar)) {
            return;
        }
        this.zzs = zzdVar;
        zzZ();
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final zzqp zzs() {
        zzrn zzrnVar = this.zzp;
        if (zzrnVar instanceof zztn) {
            return ((zztn) zzrnVar).zzg();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzt(int i) {
        if (this.zzR) {
            if (this.zzQ != i) {
                return;
            } else {
                this.zzR = false;
            }
        }
        if (this.zzQ != i) {
            this.zzQ = i;
            zzZ();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzu(zze zzeVar) {
        if (this.zzS.equals(zzeVar)) {
            return;
        }
        if (this.zzr != null) {
            int i = this.zzS.zza;
        }
        this.zzS = zzeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzv(AudioDeviceInfo audioDeviceInfo) {
        this.zzT = audioDeviceInfo;
        zzrd zzrdVar = this.zzr;
        if (zzrdVar != null) {
            zzrdVar.zzo(audioDeviceInfo);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzw(int i) {
        int i2 = this.zzU;
        int zzah = zzah(i);
        if (i2 == zzah) {
            return;
        }
        this.zzU = zzah;
        zzZ();
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzx(long j) {
        this.zzH = j;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final long zzy() {
        if (!zzad()) {
            return C1848C.TIME_UNSET;
        }
        if (this.zzn.zze()) {
            return this.zzn.zzc(this.zzr.zzj());
        }
        long zzj = this.zzr.zzj();
        int zzf = zzags.zzf(this.zzn.zzj().zza);
        zzgvz.zzh(zzf != -2147483647);
        return zzfq.zzw(zzj, C1848C.MICROS_PER_SECOND, zzf, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzz(int i, int i2) {
        zzrd zzrdVar = this.zzr;
        if (zzrdVar != null) {
            zzrdVar.zzg();
        }
    }
}

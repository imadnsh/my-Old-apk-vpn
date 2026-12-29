package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import org.apache.commons.net.nntp.NNTPReply;
import p000.AbstractC9327Mm1;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzadu extends zzwf implements zzaej {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, NNTPReply.AUTHENTICATION_REQUIRED};
    private static boolean zzc;
    private static boolean zzd;
    private zzez zzA;
    private boolean zzB;
    private int zzC;
    private int zzD;
    private long zzE;
    private int zzF;
    private int zzG;
    private int zzH;
    private zznp zzI;
    private long zzJ;
    private boolean zzK;
    private long zzL;
    private int zzM;
    private zzbv zzN;
    private zzbv zzO;
    private int zzP;
    private int zzQ;
    private zzaeh zzR;
    private long zzS;
    private boolean zzT;
    private int zzU;
    private final Context zze;
    private final boolean zzf;
    private final zzafe zzg;
    private final boolean zzh;
    private final zzaek zzi;
    private final zzaei zzj;
    private final zzadl zzk;
    private final zzacz zzl;
    private final long zzm;
    private final zzael zzn;
    private final PriorityQueue zzo;
    private zzads zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private zzafk zzu;
    private boolean zzv;
    private int zzw;
    private List zzx;
    private Surface zzy;
    private zzadw zzz;

    public zzadu(zzadr zzadrVar) {
        super(zzadrVar.zze().getApplicationContext(), 2, zzadrVar.zzg(), zzadrVar.zzf(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Context applicationContext = zzadrVar.zze().getApplicationContext();
        this.zze = applicationContext;
        this.zzu = null;
        this.zzg = new zzafe(zzadrVar.zzh(), zzadrVar.zzi());
        this.zzf = this.zzu == null;
        zzaek zzaekVar = new zzaek(applicationContext, this, 0L, true);
        this.zzi = zzaekVar;
        zzaekVar.zza(50000L);
        this.zzj = new zzaei();
        this.zzk = new zzadl(new zzadj() { // from class: com.google.android.gms.internal.ads.zzadt
            @Override // com.google.android.gms.internal.ads.zzadj
            public final /* synthetic */ void zza(float f) {
                zzadu.this.zzbq(f);
            }
        });
        int i = zzal.zza;
        this.zzh = "NVIDIA".equals(Build.MANUFACTURER);
        this.zzA = zzez.zza;
        this.zzC = 1;
        this.zzD = 0;
        this.zzN = zzbv.zza;
        this.zzQ = 0;
        this.zzO = null;
        this.zzP = -1000;
        this.zzS = C1848C.TIME_UNSET;
        this.zzl = new zzacz();
        this.zzo = new PriorityQueue();
        this.zzm = -15000L;
        this.zzn = new zzael(1.0f);
        this.zzI = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007c, code lost:
    
        if (r3.equals("video/av01") != false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int zzay(com.google.android.gms.internal.ads.zzvy r11, com.google.android.gms.internal.ads.zzv r12) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadu.zzay(com.google.android.gms.internal.ads.zzvy, com.google.android.gms.internal.ads.zzv):int");
    }

    private final boolean zzbA(zzvy zzvyVar) {
        if (this.zzu != null) {
            return true;
        }
        Surface surface = this.zzy;
        return (surface != null && surface.isValid()) || zzbu(zzvyVar) || zzaE(zzvyVar);
    }

    private final Surface zzbB(zzvy zzvyVar) {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            return zzafkVar.zzk();
        }
        Surface surface = this.zzy;
        if (surface != null) {
            return surface;
        }
        if (zzbu(zzvyVar)) {
            return null;
        }
        zzgvz.zzh(zzaE(zzvyVar));
        zzadw zzadwVar = this.zzz;
        if (zzadwVar != null) {
            if (zzadwVar.zza != zzvyVar.zzf) {
                zzbC();
            }
        }
        if (this.zzz == null) {
            this.zzz = zzadw.zzb(this.zze, zzvyVar.zzf);
        }
        return this.zzz;
    }

    private final void zzbC() {
        zzadw zzadwVar = this.zzz;
        if (zzadwVar != null) {
            zzadwVar.release();
            this.zzz = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzbD, reason: merged with bridge method [inline-methods] */
    public final void zzbr() {
        this.zzg.zzg(this.zzy);
        this.zzB = true;
    }

    private final void zzbE() {
        zzbv zzbvVar = this.zzO;
        if (zzbvVar != null) {
            this.zzg.zzf(zzbvVar);
        }
    }

    public static int zzbo(zzvy zzvyVar, zzv zzvVar) {
        int i = zzvVar.zzq;
        if (i == -1) {
            return zzay(zzvyVar, zzvVar);
        }
        List list = zzvVar.zzs;
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) list.get(i3)).length;
        }
        return i + i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean zzbt(String str) {
        boolean z;
        boolean z2 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (zzadu.class) {
            if (!zzc) {
                int i = zzal.zza;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 <= 28) {
                    String str2 = Build.DEVICE;
                    switch (str2.hashCode()) {
                        case -1339091551:
                            if (str2.equals("dangal")) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        case -1220081023:
                            if (str2.equals("dangalFHD")) {
                                z = 3;
                                break;
                            }
                            z = -1;
                            break;
                        case -1220066608:
                            if (str2.equals("dangalUHD")) {
                                z = 2;
                                break;
                            }
                            z = -1;
                            break;
                        case -1012436106:
                            if (str2.equals("oneday")) {
                                z = 7;
                                break;
                            }
                            z = -1;
                            break;
                        case -760312546:
                            if (str2.equals("aquaman")) {
                                z = false;
                                break;
                            }
                            z = -1;
                            break;
                        case -64886864:
                            if (str2.equals("magnolia")) {
                                z = 4;
                                break;
                            }
                            z = -1;
                            break;
                        case 3415681:
                            if (str2.equals("once")) {
                                z = 6;
                                break;
                            }
                            z = -1;
                            break;
                        case 825323514:
                            if (str2.equals("machuca")) {
                                z = 5;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        case false:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                            z2 = true;
                            break;
                    }
                    zzd = z2;
                    zzc = true;
                }
                if (i2 > 27 || !"HWEML".equals(Build.DEVICE)) {
                    switch (Build.MODEL) {
                    }
                    zzd = z2;
                    zzc = true;
                }
                z2 = true;
                zzd = z2;
                zzc = true;
            }
        }
        return zzd;
    }

    public static final boolean zzbu(zzvy zzvyVar) {
        return Build.VERSION.SDK_INT >= 35 && zzvyVar.zzh;
    }

    private static List zzbv(Context context, zzwh zzwhVar, zzv zzvVar, boolean z, boolean z2) throws zzwj {
        String str = zzvVar.zzp;
        if (str == null) {
            return zzgzb.zzi();
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && !zzadq.zza(context)) {
            List zzd2 = zzwp.zzd(zzwhVar, zzvVar, z, z2);
            if (!zzd2.isEmpty()) {
                return zzd2;
            }
        }
        return zzwp.zzc(zzwhVar, zzvVar, z, z2);
    }

    private final void zzbw(Object obj) throws zzjr {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.zzy == surface) {
            if (surface != null) {
                zzbE();
                Surface surface2 = this.zzy;
                if (surface2 == null || !this.zzB) {
                    return;
                }
                this.zzg.zzg(surface2);
                return;
            }
            return;
        }
        this.zzy = surface;
        if (this.zzu == null) {
            this.zzi.zze(surface);
        }
        boolean z = false;
        this.zzB = false;
        int zze = zze();
        zzvu zzaK = zzaK();
        if (zzaK != null) {
            if (this.zzu == null) {
                zzvy zzaN = zzaN();
                zzaN.getClass();
                if (!zzbA(zzaN) || this.zzq) {
                    zzaO();
                    zzaG();
                } else {
                    Surface zzbB = zzbB(zzaN);
                    if (zzbB != null) {
                        zzaK.zzn(zzbB);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            throw new IllegalStateException();
                        }
                        zzaK.zzo();
                    }
                }
            }
            z = true;
        }
        if (surface != null) {
            zzbE();
        } else {
            this.zzO = null;
            zzafk zzafkVar = this.zzu;
            if (zzafkVar != null) {
                zzafkVar.zzq();
            }
        }
        if (zze == 2) {
            zzafk zzafkVar2 = this.zzu;
            if (zzafkVar2 != null) {
                zzafkVar2.zzw(z);
            } else {
                this.zzi.zzk(z);
            }
        }
    }

    private final boolean zzbx(zzjc zzjcVar) {
        if (zzcX() || zzjcVar.zzd() || zzP() == C1848C.TIME_UNSET) {
            return true;
        }
        return zzP() - (zzjcVar.zzd - zzbi()) <= 100000;
    }

    private final boolean zzby(zzjc zzjcVar) {
        return zzjcVar.zzd < zzH();
    }

    private final void zzbz(long j, long j2, zzv zzvVar) {
        zzaeh zzaehVar = this.zzR;
        if (zzaehVar != null) {
            zzaehVar.zzcT(j, j2, zzvVar, zzaM());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzA(long j, boolean z, boolean z2) throws zzjr {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null && !z) {
            zzafkVar.zzg(true);
        }
        if (z2) {
            this.zzJ = j;
        }
        super.zzA(j, z, z2);
        if (this.zzu == null) {
            this.zzi.zzn();
        }
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
        if (z) {
            zzafk zzafkVar2 = this.zzu;
            if (zzafkVar2 != null) {
                zzafkVar2.zzw(false);
            } else {
                this.zzi.zzk(false);
            }
        }
        this.zzG = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzB() {
        this.zzF = 0;
        this.zzE = zzM().zzb();
        this.zzL = 0L;
        this.zzM = 0;
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zza();
        } else {
            this.zzi.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzC() {
        if (this.zzF > 0) {
            long zzb2 = zzM().zzb();
            this.zzg.zzd(this.zzF, zzb2 - this.zzE);
            this.zzF = 0;
            this.zzE = zzb2;
        }
        int i = this.zzM;
        if (i != 0) {
            this.zzg.zze(this.zzL, i);
            this.zzL = 0L;
            this.zzM = 0;
        }
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzb();
        } else {
            this.zzi.zzd();
        }
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzD() {
        this.zzO = null;
        this.zzB = false;
        this.zzK = zzaR();
        try {
            super.zzD();
        } finally {
            zzafe zzafeVar = this.zzg;
            zzafeVar.zzi(((zzwf) this).zza);
            zzafeVar.zzf(zzbv.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzE() {
        try {
            super.zzE();
        } finally {
            this.zzv = false;
            this.zzS = C1848C.TIME_UNSET;
            this.zzt = false;
            zzbC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzF() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null || !this.zzf) {
            return;
        }
        zzafkVar.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzni, com.google.android.gms.internal.ads.zznk
    public final String zzV() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final boolean zzX(long j) {
        if (zzbh() == C1848C.TIME_UNSET || j < this.zzJ) {
            return false;
        }
        long zzba = zzba();
        return zzba == C1848C.TIME_UNSET || j > zzba;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final void zzY(float f, float f2) throws zzjr {
        super.zzY(f, f2);
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzm(f);
        } else {
            this.zzi.zzp(f);
        }
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzc(f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzZ() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null) {
            this.zzi.zzi();
            return;
        }
        int i = this.zzw;
        if (i == 0 || i == 1) {
            this.zzw = 0;
        } else {
            zzafkVar.zzt();
        }
    }

    public final void zzaA(zzvu zzvuVar, int i, long j) {
        Trace.beginSection("dropVideoBuffer");
        zzvuVar.zzc(i, false);
        Trace.endSection();
        zzaB(0, 1);
    }

    public final void zzaB(int i, int i2) {
        zzji zzjiVar = ((zzwf) this).zza;
        zzjiVar.zzh += i;
        int i3 = i + i2;
        zzjiVar.zzg += i3;
        this.zzF += i3;
        int i4 = this.zzG + i3;
        this.zzG = i4;
        zzjiVar.zzi = Math.max(i4, zzjiVar.zzi);
    }

    public final void zzaC(long j) {
        zzji zzjiVar = ((zzwf) this).zza;
        zzjiVar.zzk += j;
        zzjiVar.zzl++;
        this.zzL += j;
        this.zzM++;
    }

    public final void zzaD(zzvu zzvuVar, int i, long j, long j2) {
        Trace.beginSection("releaseOutputBuffer");
        zzvuVar.zzd(i, j2);
        Trace.endSection();
        ((zzwf) this).zza.zze++;
        this.zzG = 0;
        if (this.zzu == null) {
            zzbv zzbvVar = this.zzN;
            if (!zzbvVar.equals(zzbv.zza) && !zzbvVar.equals(this.zzO)) {
                this.zzO = zzbvVar;
                this.zzg.zzf(zzbvVar);
            }
            if (!this.zzi.zzg() || this.zzy == null) {
                return;
            }
            zzbr();
        }
    }

    public final boolean zzaE(zzvy zzvyVar) {
        if (zzbt(zzvyVar.zza)) {
            return false;
        }
        return !zzvyVar.zzf || zzadw.zza(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaI(zzvy zzvyVar) {
        return zzbA(zzvyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaQ() {
        zzvy zzaN = zzaN();
        if (this.zzu != null && zzaN != null) {
            String str = zzaN.zza;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.zzaQ();
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaR() {
        boolean z;
        if (!super.zzaR()) {
            return false;
        }
        zzv zzaL = zzaL();
        long zzP = zzP();
        if (zzP != C1848C.TIME_UNSET) {
            if (zzaS() + 1 + zzP <= Long.MAX_VALUE - (zzbi() + zzP)) {
                z = false;
                return this.zzI != null || this.zzK || (zzaL != null && zzaL.zzr > 0) || z || zzbg() != C1848C.TIME_UNSET;
            }
        }
        z = true;
        if (this.zzI != null) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaT() {
        super.zzaT();
        this.zzo.clear();
        this.zzH = 0;
        this.zzU = 0;
        this.zzK = false;
        zzacz zzaczVar = this.zzl;
        if (zzaczVar != null) {
            zzaczVar.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzvw zzaV(Throwable th, zzvy zzvyVar) {
        return new zzadn(th, zzvyVar, this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaW(zzv zzvVar) throws zzjr {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null || zzafkVar.zze()) {
            return true;
        }
        try {
            zzafkVar.zzd(zzvVar);
            return true;
        } catch (zzafj e) {
            throw zzQ(e, zzvVar, false, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r4 != false) goto L28;
     */
    @Override // com.google.android.gms.internal.ads.zzwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzaX(com.google.android.gms.internal.ads.zzjc r8) throws com.google.android.gms.internal.ads.zzjr {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzvy r0 = r7.zzaN()
            r0.getClass()
            java.lang.String r0 = r0.zzb
            java.nio.ByteBuffer r1 = r8.zzc
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L65
            java.lang.String r4 = "video/av01"
            boolean r4 = r0.equals(r4)
            boolean r5 = r1.isReadOnly()
            if (r5 != 0) goto L56
            com.google.android.gms.internal.ads.zzv r5 = r7.zzaL()
            if (r5 == 0) goto L2d
            com.google.android.gms.internal.ads.zzi r5 = r5.zzG
            if (r5 == 0) goto L2d
            int r5 = r5.zzf
            r6 = 8
            if (r5 <= r6) goto L2d
            r5 = r2
            goto L2e
        L2d:
            r5 = r3
        L2e:
            java.lang.String r6 = "video/hevc"
            boolean r0 = r0.equals(r6)
            boolean r6 = r7.zzt
            if (r6 == 0) goto L44
            if (r4 == 0) goto L3e
            com.google.android.gms.internal.ads.zzacy.zza(r1)
            goto L58
        L3e:
            if (r0 == 0) goto L65
            com.google.android.gms.internal.ads.zzadm.zzb(r1)
            goto L65
        L44:
            if (r5 == 0) goto L56
            boolean r5 = r7.zzr
            if (r5 == 0) goto L56
            if (r4 == 0) goto L50
            com.google.android.gms.internal.ads.zzacy.zzb(r1)
            goto L58
        L50:
            if (r0 == 0) goto L65
            com.google.android.gms.internal.ads.zzadm.zza(r1)
            goto L65
        L56:
            if (r4 == 0) goto L65
        L58:
            com.google.android.gms.internal.ads.zzacz r0 = r7.zzl
            if (r0 == 0) goto L65
            boolean r4 = r8.zzc()
            if (r4 == 0) goto L65
            r0.zzb(r1)
        L65:
            r7.zzU = r3
            int r8 = r7.zzaY(r8)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L77
            r8 = r8 & 32
            if (r8 != 0) goto L76
            goto L77
        L76:
            return
        L77:
            int r8 = r7.zzH
            int r8 = r8 + r2
            r7.zzH = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadu.zzaX(com.google.android.gms.internal.ads.zzjc):void");
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final int zzaY(zzjc zzjcVar) {
        return (Build.VERSION.SDK_INT < 34 || this.zzI == null || !zzby(zzjcVar) || zzbx(zzjcVar)) ? 0 : 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    @Override // com.google.android.gms.internal.ads.zzwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzaZ(com.google.android.gms.internal.ads.zzjc r9) {
        /*
            r8 = this;
            boolean r0 = r8.zzbx(r9)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r8.zzby(r9)
            com.google.android.gms.internal.ads.zzael r2 = r8.zzn
            r3 = 1
            if (r2 == 0) goto L28
            long r4 = r9.zzd
            long r4 = r2.zzb(r4)
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L28
            long r6 = r8.zzm
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L28
            r2 = r3
            goto L29
        L28:
            r2 = r1
        L29:
            if (r0 != 0) goto L2e
            if (r2 != 0) goto L2e
            return r1
        L2e:
            boolean r2 = r9.zze()
            if (r2 == 0) goto L35
            return r1
        L35:
            boolean r2 = r9.zzf()
            if (r2 == 0) goto L40
            r9.zza()
        L3e:
            r1 = r3
            goto L96
        L40:
            com.google.android.gms.internal.ads.zzacz r2 = r8.zzl
            if (r2 == 0) goto L96
            com.google.android.gms.internal.ads.zzvy r4 = r8.zzaN()
            r4.getClass()
            java.lang.String r4 = r4.zzb
            java.lang.String r5 = "video/av01"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L96
            java.nio.ByteBuffer r4 = r9.zzc
            if (r4 == 0) goto L96
            if (r0 != 0) goto L5f
            int r5 = r8.zzU
            if (r5 > 0) goto L61
        L5f:
            r5 = r3
            goto L62
        L61:
            r5 = r1
        L62:
            java.nio.ByteBuffer r4 = r4.asReadOnlyBuffer()
            r4.flip()
            int r2 = r2.zza(r4, r5)
            if (r2 != 0) goto L73
            r9.zza()
            goto L3e
        L73:
            int r5 = r4.limit()
            if (r2 == r5) goto L96
            com.google.android.gms.internal.ads.zzads r5 = r8.zzp
            r5.getClass()
            int r5 = r5.zzc
            int r5 = r5 + r2
            int r4 = r4.capacity()
            if (r5 >= r4) goto L96
            boolean r4 = r9.zzl()
            if (r4 != 0) goto L96
            java.nio.ByteBuffer r1 = r9.zzc
            r1.getClass()
            r1.position(r2)
            goto L3e
        L96:
            if (r1 == 0) goto Laa
            if (r0 != 0) goto L9f
            int r0 = r8.zzU
            int r0 = r0 + r3
            r8.zzU = r0
        L9f:
            java.util.PriorityQueue r0 = r8.zzo
            long r2 = r9.zzd
            java.lang.Long r9 = java.lang.Long.valueOf(r2)
            r0.add(r9)
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadu.zzaZ(com.google.android.gms.internal.ads.zzjc):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final void zzaa(long j, long j2) throws zzjr {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            try {
                zzafkVar.zzv(j, j2);
            } catch (zzafj e) {
                throw zzQ(e, e.zza, false, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED);
            }
        }
        super.zzaa(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzab() {
        boolean zzbc = zzbc();
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            return zzafkVar.zzh(zzbc);
        }
        if (zzbc && zzaK() == null) {
            return true;
        }
        return this.zzi.zzj(zzbc);
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzac() {
        if (!super.zzac()) {
            return false;
        }
        zzafk zzafkVar = this.zzu;
        return zzafkVar == null || zzafkVar.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final int zzaf(zzwh zzwhVar, zzv zzvVar) throws zzwj {
        boolean z;
        String str = zzvVar.zzp;
        if (!zzas.zzb(str)) {
            return 128;
        }
        Context context = this.zze;
        int i = 0;
        boolean z2 = zzvVar.zzt != null;
        List zzbv = zzbv(context, zzwhVar, zzvVar, z2, false);
        if (z2 && zzbv.isEmpty()) {
            zzbv = zzbv(context, zzwhVar, zzvVar, false, false);
        }
        if (zzbv.isEmpty()) {
            return Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
        }
        if (!zzwf.zzbl(zzvVar)) {
            return Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
        }
        zzvy zzvyVar = (zzvy) zzbv.get(0);
        boolean zzc2 = zzvyVar.zzc(context, zzvVar);
        if (!zzc2) {
            for (int i2 = 1; i2 < zzbv.size(); i2++) {
                zzvy zzvyVar2 = (zzvy) zzbv.get(i2);
                if (zzvyVar2.zzc(context, zzvVar)) {
                    zzc2 = true;
                    z = false;
                    zzvyVar = zzvyVar2;
                    break;
                }
            }
        }
        z = true;
        int i3 = true != zzc2 ? 3 : 4;
        int i4 = true != zzvyVar.zze(zzvVar) ? 8 : 16;
        int i5 = true != zzvyVar.zzg ? 0 : 64;
        int i6 = true != z ? 0 : 128;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && !zzadq.zza(context)) {
            i6 = 256;
        }
        if (zzc2) {
            List zzbv2 = zzbv(context, zzwhVar, zzvVar, z2, true);
            if (!zzbv2.isEmpty()) {
                zzvy zzvyVar3 = (zzvy) zzwp.zze(context, zzbv2, zzvVar).get(0);
                if (zzvyVar3.zzc(context, zzvVar) && zzvyVar3.zze(zzvVar)) {
                    i = 32;
                }
            }
        }
        return i3 | i4 | i | i5 | i6;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final List zzag(zzwh zzwhVar, zzv zzvVar, boolean z) throws zzwj {
        Context context = this.zze;
        return zzwp.zze(context, zzbv(context, zzwhVar, zzvVar, false, false), zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzvr zzai(zzvy zzvyVar, zzv zzvVar, MediaCrypto mediaCrypto, float f) {
        zzads zzadsVar;
        Point point;
        int i;
        int i2;
        int i3;
        boolean z;
        zzv[] zzvVarArr;
        char c;
        boolean z2;
        Pair zze;
        int zzay;
        zzv[] zzJ = zzJ();
        int length = zzJ.length;
        int zzbo = zzbo(zzvyVar, zzvVar);
        int i4 = zzvVar.zzx;
        int i5 = zzvVar.zzw;
        if (length == 1) {
            if (zzbo != -1 && (zzay = zzay(zzvyVar, zzvVar)) != -1) {
                zzbo = Math.min((int) (zzbo * 1.5f), zzay);
            }
            zzadsVar = new zzads(i5, i4, zzbo);
        } else {
            int i6 = i4;
            int i7 = i5;
            int i8 = 0;
            boolean z3 = false;
            while (i8 < length) {
                zzv zzvVar2 = zzJ[i8];
                zzi zziVar = zzvVar.zzG;
                if (zziVar != null && zzvVar2.zzG == null) {
                    zzt zza = zzvVar2.zza();
                    zza.zzF(zziVar);
                    zzvVar2 = zza.zzQ();
                }
                if (zzvyVar.zzf(zzvVar, zzvVar2).zzd != 0) {
                    int i9 = zzvVar2.zzw;
                    c = 65535;
                    if (i9 != -1) {
                        zzvVarArr = zzJ;
                        if (zzvVar2.zzx != -1) {
                            z2 = false;
                            z3 |= z2;
                            i7 = Math.max(i7, i9);
                            i6 = Math.max(i6, zzvVar2.zzx);
                            zzbo = Math.max(zzbo, zzbo(zzvyVar, zzvVar2));
                        }
                    } else {
                        zzvVarArr = zzJ;
                    }
                    z2 = true;
                    z3 |= z2;
                    i7 = Math.max(i7, i9);
                    i6 = Math.max(i6, zzvVar2.zzx);
                    zzbo = Math.max(zzbo, zzbo(zzvyVar, zzvVar2));
                } else {
                    zzvVarArr = zzJ;
                    c = 65535;
                }
                i8++;
                zzJ = zzvVarArr;
            }
            if (z3) {
                zzeh.zzc("MediaCodecVideoRenderer", AbstractC9327Mm1.m4804k(i7, i6, "Resolutions unknown. Codec max resolution: ", "x", new StringBuilder(String.valueOf(i7).length() + 44 + String.valueOf(i6).length())));
                boolean z4 = i4 > i5;
                int i10 = z4 ? i4 : i5;
                int i11 = true != z4 ? i4 : i5;
                int[] iArr = zzb;
                int i12 = 0;
                while (i12 < 9) {
                    float f2 = i11;
                    float f3 = i10;
                    int i13 = iArr[i12];
                    int i14 = i12;
                    float f4 = i13;
                    if (i13 <= i10 || (i = (int) (f4 * (f2 / f3))) <= i11) {
                        break;
                    }
                    int i15 = i10;
                    if (true != z4) {
                        i2 = i11;
                        i3 = i13;
                    } else {
                        i2 = i11;
                        i3 = i;
                    }
                    if (true != z4) {
                        i13 = i;
                    }
                    point = zzvyVar.zzi(i3, i13);
                    float f5 = zzvVar.zzA;
                    if (point != null) {
                        z = z4;
                        if (zzvyVar.zzg(point.x, point.y, f5)) {
                            break;
                        }
                    } else {
                        z = z4;
                    }
                    i12 = i14 + 1;
                    i10 = i15;
                    i11 = i2;
                    z4 = z;
                }
                point = null;
                if (point != null) {
                    i7 = Math.max(i7, point.x);
                    i6 = Math.max(i6, point.y);
                    zzt zza2 = zzvVar.zza();
                    zza2.zzv(i7);
                    zza2.zzw(i6);
                    zzbo = Math.max(zzbo, zzay(zzvyVar, zza2.zzQ()));
                    zzeh.zzc("MediaCodecVideoRenderer", AbstractC9327Mm1.m4804k(i7, i6, "Codec max resolution adjusted to: ", "x", new StringBuilder(MA2.m4652a(i7, 35) + String.valueOf(i6).length())));
                }
            }
            zzadsVar = new zzads(i7, i6, zzbo);
        }
        String str = zzvyVar.zzc;
        this.zzp = zzadsVar;
        boolean z5 = this.zzh;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i5);
        mediaFormat.setInteger("height", i4);
        zzek.zza(mediaFormat, zzvVar.zzs);
        float f6 = zzvVar.zzA;
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
        zzek.zzb(mediaFormat, "rotation-degrees", zzvVar.zzB);
        zzi zziVar2 = zzvVar.zzG;
        if (zziVar2 != null) {
            zzek.zzb(mediaFormat, "color-transfer", zziVar2.zzd);
            zzek.zzb(mediaFormat, "color-standard", zziVar2.zzb);
            zzek.zzb(mediaFormat, "color-range", zziVar2.zzc);
            byte[] bArr = zziVar2.zze;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(zzvVar.zzp) && (zze = zzdr.zze(zzvVar)) != null) {
            zzek.zzb(mediaFormat, "profile", ((Integer) zze.first).intValue());
        }
        mediaFormat.setInteger("max-width", zzadsVar.zza);
        mediaFormat.setInteger("max-height", zzadsVar.zzb);
        zzek.zzb(mediaFormat, "max-input-size", zzadsVar.zzc);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z5) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzP));
        }
        zzbk(mediaFormat);
        Surface zzbB = zzbB(zzvyVar);
        if (this.zzu != null && !zzfq.zzV(this.zze)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return zzvr.zzb(zzvyVar, mediaFormat, zzvVar, zzbB, null);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzjj zzaj(zzvy zzvyVar, zzv zzvVar, zzv zzvVar2, boolean z) {
        int i;
        int i2;
        int i3;
        zzjj zzf = zzvyVar.zzf(zzvVar, zzvVar2);
        int i4 = zzf.zze;
        zzads zzadsVar = this.zzp;
        zzadsVar.getClass();
        if (zzvVar2.zzw > zzadsVar.zza || zzvVar2.zzx > zzadsVar.zzb) {
            i4 |= 256;
        }
        if (zzbo(zzvyVar, zzvVar2) > zzadsVar.zzc) {
            i4 |= 64;
        }
        if (this.zzD != Integer.MIN_VALUE && (i3 = Build.VERSION.SDK_INT) < 31 && (i3 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f = zzvVar.zzA;
            if (f != -1.0f) {
                float f2 = zzvVar2.zzA;
                if (f2 != -1.0f && (!zzvyVar.zzf || !z)) {
                    if (Math.abs((Math.max(f2, f) / Math.min(f2, f)) - Math.round(r12)) > 0.01f) {
                        i4 |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                }
            }
        }
        String str = zzvyVar.zza;
        if (i4 != 0) {
            i2 = 0;
            i = i4;
        } else {
            i = 0;
            i2 = zzf.zzd;
        }
        return new zzjj(str, zzvVar, zzvVar2, i2, i);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final float zzal(float f, zzv zzvVar, zzv[] zzvVarArr) {
        zzvy zzaN;
        float f2 = -1.0f;
        for (zzv zzvVar2 : zzvVarArr) {
            float f3 = zzvVar2.zzA;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f && zzaK() != null) {
            if (this.zzk.zzc() != C1848C.TIME_UNSET) {
                f2 = 1.0E9f / r10.zzc();
            }
        }
        float f4 = f2 == -1.0f ? -1.0f : f2 * f;
        if (this.zzI == null || (zzaN = zzaN()) == null) {
            return f4;
        }
        float zzh = zzaN.zzh(zzvVar.zzw, zzvVar.zzx);
        return f4 != -1.0f ? Math.max(f4, zzh) : zzh;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        if (r2.zzb.equals("video/hevc") != false) goto L21;
     */
    @Override // com.google.android.gms.internal.ads.zzwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzam(java.lang.String r2, com.google.android.gms.internal.ads.zzvr r3, long r4, long r6) {
        /*
            r1 = this;
            r3 = r2
            com.google.android.gms.internal.ads.zzafe r2 = r1.zzg
            r2.zzb(r3, r4, r6)
            boolean r2 = zzbt(r3)
            r1.zzq = r2
            com.google.android.gms.internal.ads.zzvy r2 = r1.zzaN()
            r2.getClass()
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            r5 = 1
            r6 = 0
            if (r3 < r4) goto L3a
            java.lang.String r3 = r2.zzb
            java.lang.String r4 = "video/x-vnd.on2.vp9"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L3a
            android.media.MediaCodecInfo$CodecProfileLevel[] r2 = r2.zzb()
            int r3 = r2.length
            r4 = r6
        L2b:
            if (r4 >= r3) goto L3a
            r7 = r2[r4]
            int r7 = r7.profile
            r0 = 16384(0x4000, float:2.2959E-41)
            if (r7 != r0) goto L37
            r2 = r5
            goto L3b
        L37:
            int r4 = r4 + 1
            goto L2b
        L3a:
            r2 = r6
        L3b:
            r1.zzs = r2
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 37
            if (r2 >= r3) goto L66
            com.google.android.gms.internal.ads.zzvy r2 = r1.zzaN()
            r2.getClass()
            java.lang.String r2 = r2.zzb
            java.lang.String r3 = "video/av01"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L67
            com.google.android.gms.internal.ads.zzvy r2 = r1.zzaN()
            r2.getClass()
            java.lang.String r2 = r2.zzb
            java.lang.String r3 = "video/hevc"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L66
            goto L67
        L66:
            r5 = r6
        L67:
            r1.zzr = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadu.zzam(java.lang.String, com.google.android.gms.internal.ads.zzvr, long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzan(String str) {
        this.zzg.zzh(str);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzao(Exception exc) {
        zzeh.zzf("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzj(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzjj zzap(zzme zzmeVar) throws zzjr {
        zzjj zzap = super.zzap(zzmeVar);
        this.zzt = false;
        zzv zzvVar = zzmeVar.zzb;
        zzvVar.getClass();
        this.zzg.zzc(zzvVar, zzap);
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
        return zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaq(zzv zzvVar, MediaFormat mediaFormat) {
        zzvu zzaK = zzaK();
        if (zzaK != null) {
            zzaK.zzq(this.zzC);
        }
        mediaFormat.getClass();
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f = zzvVar.zzD;
        int i = zzvVar.zzB;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.zzN = new zzbv(integer, integer2, f);
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null || !this.zzT) {
            this.zzk.zza(zzvVar.zzA);
        } else {
            if (integer <= 0 || integer2 <= 0) {
                return;
            }
            zzt zza = zzvVar.zza();
            zza.zzv(integer);
            zza.zzw(integer2);
            zza.zzC(f);
            zzv zzQ = zza.zzQ();
            int i3 = this.zzw;
            List list = this.zzx;
            if (list == null) {
                list = zzgzb.zzi();
            }
            zzafkVar.zzs(1, zzQ, zzbj(), i3, list);
            this.zzw = 2;
        }
        this.zzT = false;
    }

    @Override // com.google.android.gms.internal.ads.zzaej
    public final boolean zzar(long j, long j2, long j3, boolean z, boolean z2) throws zzjr {
        int zzS;
        if (this.zzu != null && this.zzf) {
            j2 -= -this.zzS;
        }
        if (j >= -500000 || z || (zzS = zzS(j2)) == 0) {
            return false;
        }
        this.zzJ = j2;
        zzaek zzaekVar = this.zzi;
        PriorityQueue priorityQueue = this.zzo;
        boolean zzl = zzaekVar.zzl();
        Iterator it = priorityQueue.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() < zzH() || zzl) {
                i2++;
            } else {
                i++;
            }
        }
        priorityQueue.clear();
        if (z2) {
            zzji zzjiVar = ((zzwf) this).zza;
            int i3 = zzjiVar.zzd + zzS;
            zzjiVar.zzf += this.zzH;
            zzjiVar.zzd = i3 + i + i2;
        } else {
            ((zzwf) this).zza.zzj++;
            zzaB(zzS + i, this.zzH);
            ((zzwf) this).zza.zzd += i2;
        }
        zzaP();
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzg(false);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzas() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzi();
            long j = this.zzS;
            if (j == C1848C.TIME_UNSET) {
                j = zzbj();
                this.zzS = j;
            }
            this.zzu.zzo(-j);
        } else {
            this.zzi.zzb(2);
        }
        this.zzT = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzat(long j, long j2, zzvu zzvuVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjr {
        zzvuVar.getClass();
        long zzbi = j3 - zzbi();
        zzaek zzaekVar = this.zzi;
        boolean zzl = zzaekVar.zzl();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.zzo;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            this.zzk.zzb(1000 * l.longValue());
            if (l.longValue() < zzH() || zzl) {
                i5++;
            } else {
                i4++;
            }
        }
        zzaB(i4, 0);
        ((zzwf) this).zza.zzd += i5;
        zzadl zzadlVar = this.zzk;
        zzadlVar.zzb(j3 * 1000);
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            if (!z || z2) {
                return zzafkVar.zzu(j3, new zzadp(this, zzvuVar, i, zzbi));
            }
            zzaz(zzvuVar, i, zzbi);
            return true;
        }
        long zzbj = zzbj();
        long zzc2 = zzadlVar.zzc();
        long zzd2 = zzadlVar.zzd();
        zzaei zzaeiVar = this.zzj;
        int zzm = zzaekVar.zzm(j3, j, j2, zzbj, z, z2, zzc2, zzd2, zzaeiVar);
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            if (zzm != 5 && zzm != 4) {
                zzaelVar.zza(j3, zzaeiVar.zza());
            }
            return false;
        }
        if (zzm == 0) {
            long zzc3 = zzM().zzc();
            zzbz(zzbi, zzc3, zzvVar);
            zzaD(zzvuVar, i, zzbi, zzc3);
            zzaC(zzaeiVar.zza());
            return true;
        }
        if (zzm == 1) {
            long zzb2 = zzaeiVar.zzb();
            long zza = zzaeiVar.zza();
            zzbz(zzbi, zzb2, zzvVar);
            zzaD(zzvuVar, i, zzbi, zzb2);
            zzaC(zza);
            return true;
        }
        if (zzm == 2) {
            zzaA(zzvuVar, i, zzbi);
            zzaC(zzaeiVar.zza());
            return true;
        }
        if (zzm == 3) {
            zzaz(zzvuVar, i, zzbi);
            zzaC(zzaeiVar.zza());
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzau(zzjg zzjgVar) {
        this.zzg.zzk(zzjgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzav() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzi();
        } else if (zzbg() != C1848C.TIME_UNSET) {
            zzbg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    @TargetApi(29)
    public final void zzax(zzjc zzjcVar) throws zzjr {
        ByteBuffer byteBuffer = zzjcVar.zze;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            byteBuffer.position(0);
            if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
                if (this.zzs) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    zzvu zzaK = zzaK();
                    zzaK.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    zzaK.zzp(bundle);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT < 37 || !zzdr.zzk(byteBuffer)) {
                return;
            }
            byteBuffer.position(5);
            int remaining = byteBuffer.remaining();
            byte[] bArr2 = new byte[remaining];
            byteBuffer.get(bArr2);
            byteBuffer.position(0);
            boolean z = remaining > 0;
            this.zzt = z;
            if (z) {
                Bundle bundle2 = new Bundle();
                bundle2.putByteArray("hdr-st2094-50-info", bArr2);
                zzvu zzaK2 = zzaK();
                zzaK2.getClass();
                zzaK2.zzp(bundle2);
            }
        }
    }

    public final void zzaz(zzvu zzvuVar, int i, long j) {
        Trace.beginSection("skipVideoBuffer");
        zzvuVar.zzc(i, false);
        Trace.endSection();
        ((zzwf) this).zza.zzf++;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzbb(long j) {
        super.zzbb(j);
        this.zzH--;
    }

    public final /* synthetic */ void zzbq(float f) {
        this.zzi.zzf(f);
        zzbf();
    }

    public final /* synthetic */ Surface zzbs() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznd
    public final void zzx(int i, Object obj) throws zzjr {
        if (i == 1) {
            zzbw(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            zzaeh zzaehVar = (zzaeh) obj;
            this.zzR = zzaehVar;
            zzafk zzafkVar = this.zzu;
            if (zzafkVar != null) {
                zzafkVar.zzl(zzaehVar);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.zzQ != intValue) {
                this.zzQ = intValue;
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.zzC = intValue2;
            zzvu zzaK = zzaK();
            if (zzaK != null) {
                zzaK.zzq(intValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.zzD = intValue3;
            zzafk zzafkVar2 = this.zzu;
            if (zzafkVar2 != null) {
                zzafkVar2.zzr(intValue3);
                return;
            } else {
                this.zzi.zzo(intValue3);
                return;
            }
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(zzbr.zza)) {
                zzafk zzafkVar3 = this.zzu;
                if (zzafkVar3 == null || !zzafkVar3.zze()) {
                    return;
                }
                zzafkVar3.zzf();
                return;
            }
            this.zzx = list;
            zzafk zzafkVar4 = this.zzu;
            if (zzafkVar4 != null) {
                zzafkVar4.zzn(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            zzez zzezVar = (zzez) obj;
            if (zzezVar.zza() == 0 || zzezVar.zzb() == 0) {
                return;
            }
            this.zzA = zzezVar;
            zzafk zzafkVar5 = this.zzu;
            if (zzafkVar5 != null) {
                Surface surface = this.zzy;
                surface.getClass();
                zzafkVar5.zzp(surface, zzezVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.zzP = ((Integer) obj).intValue();
                zzvu zzaK2 = zzaK();
                if (zzaK2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.zzP));
                    zzaK2.zzp(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.zzy;
                zzbw(null);
                obj.getClass();
                ((zzadu) obj).zzx(1, surface2);
                break;
            case 18:
                boolean z = this.zzI != null;
                zznp zznpVar = (zznp) obj;
                this.zzI = zznpVar;
                if (z != (zznpVar != null)) {
                    zzbf();
                    break;
                }
                break;
            default:
                super.zzx(i, obj);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzy(boolean z, boolean z2) throws zzjr {
        super.zzy(z, z2);
        zzK();
        this.zzg.zza(((zzwf) this).zza);
        if (!this.zzv) {
            if (this.zzx != null && this.zzu == null) {
                zzady zzadyVar = new zzady(this.zze, this.zzi);
                zzadyVar.zza(true);
                zzadyVar.zzc(-this.zzm);
                zzadyVar.zzb(zzM());
                zzaeg zzd2 = zzadyVar.zzd();
                zzd2.zza(1);
                this.zzu = zzd2.zzb(0);
            }
            this.zzv = true;
        }
        int i = !z2 ? 1 : 0;
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null) {
            zzaek zzaekVar = this.zzi;
            zzaekVar.zzh(zzM());
            zzaekVar.zzb(i);
            return;
        }
        zzafkVar.zzc(new zzado(this), zzhey.zza());
        zzaeh zzaehVar = this.zzR;
        if (zzaehVar != null) {
            this.zzu.zzl(zzaehVar);
        }
        if (this.zzy != null && !this.zzA.equals(zzez.zza)) {
            this.zzu.zzp(this.zzy, this.zzA);
        }
        this.zzu.zzr(this.zzD);
        this.zzu.zzm(zzbd());
        List list = this.zzx;
        if (list != null) {
            this.zzu.zzn(list);
        }
        this.zzw = i;
        zzaF();
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzz(zzv[] zzvVarArr, long j, long j2, zzxt zzxtVar) throws zzjr {
        super.zzz(zzvVarArr, j, j2, zzxtVar);
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
    }
}

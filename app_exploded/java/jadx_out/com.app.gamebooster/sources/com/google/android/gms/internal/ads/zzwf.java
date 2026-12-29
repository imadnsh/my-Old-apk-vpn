package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzwf extends zzje {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private float zzA;
    private ArrayDeque zzB;
    private zzwb zzC;
    private zzvy zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    private boolean zzI;
    private long zzJ;
    private boolean zzK;
    private long zzL;
    private int zzM;
    private int zzN;
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private boolean zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private boolean zzX;
    private boolean zzY;
    private boolean zzZ;
    protected zzji zza;
    private long zzaa;
    private long zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private zzwe zzaf;
    private long zzag;
    private boolean zzah;
    private boolean zzai;
    private boolean zzaj;
    private long zzak;
    private zzjg zzal;
    private zzjg zzam;
    private zzgzl zzan;
    private final Context zzc;
    private final zzvs zzd;
    private final zzwh zze;
    private final zzjc zzf;
    private final zzjc zzg;
    private final zzjc zzh;
    private final zzvl zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzui zzl;
    private final AtomicInteger zzm;
    private zzv zzn;
    private zzv zzo;
    private zzuq zzp;
    private zzuq zzq;
    private zznh zzr;
    private MediaCrypto zzs;
    private long zzt;
    private float zzu;
    private float zzv;
    private zzvu zzw;
    private zzv zzx;
    private MediaFormat zzy;
    private boolean zzz;

    public zzwf(Context context, int i, zzvs zzvsVar, zzwh zzwhVar, boolean z, float f) {
        super(i);
        zzwe zzweVar;
        this.zzc = context.getApplicationContext();
        this.zzd = zzvsVar;
        zzwhVar.getClass();
        this.zze = zzwhVar;
        this.zzm = new AtomicInteger();
        this.zzf = new zzjc(0, 0);
        this.zzg = new zzjc(0, 0);
        this.zzh = new zzjc(2, 0);
        zzvl zzvlVar = new zzvl();
        this.zzi = zzvlVar;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzu = 1.0f;
        this.zzv = 1.0f;
        this.zzt = C1848C.TIME_UNSET;
        this.zzk = new ArrayDeque();
        zzweVar = zzwe.zza;
        this.zzaf = zzweVar;
        zzvlVar.zzk(0);
        zzvlVar.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzui();
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzU = 0;
        this.zzM = -1;
        this.zzN = -1;
        this.zzL = C1848C.TIME_UNSET;
        this.zzaa = C1848C.TIME_UNSET;
        this.zzab = C1848C.TIME_UNSET;
        this.zzag = C1848C.TIME_UNSET;
        this.zzJ = C1848C.TIME_UNSET;
        this.zzV = 0;
        this.zzW = 0;
        this.zza = new zzji();
        this.zzaj = false;
        this.zzak = 0L;
        this.zzan = zzgzl.zzh();
        zzjg zzjgVar = zzjg.zza;
        this.zzal = zzjgVar;
        this.zzam = zzjgVar;
    }

    private final void zzaA() {
        try {
            zzvu zzvuVar = this.zzw;
            if (zzvuVar == null) {
                throw null;
            }
            zzvuVar.zzk();
        } finally {
            zzaT();
        }
    }

    private final void zzaB() {
        this.zzaa = C1848C.TIME_UNSET;
        this.zzab = C1848C.TIME_UNSET;
        zzbw().zzm(C1848C.TIME_UNSET);
        this.zzag = C1848C.TIME_UNSET;
    }

    private final boolean zzaC(int i) throws zzjr {
        zzme zzI = zzI();
        zzjc zzjcVar = this.zzf;
        zzjcVar.zza();
        int zzR = zzR(zzI, zzjcVar, i | 4);
        if (zzR == -5) {
            zzap(zzI);
            return true;
        }
        if (zzR != -4 || !zzjcVar.zzb()) {
            return false;
        }
        this.zzac = true;
        zzbu();
        return false;
    }

    private final boolean zzaD(long j) {
        return this.zzt == C1848C.TIME_UNSET || zzM().zzb() - j < this.zzt;
    }

    private final boolean zzaE() {
        return this.zzN >= 0;
    }

    private final void zzar() {
        this.zzQ = false;
        zzay();
    }

    private final void zzay() {
        zzaB();
        this.zzS = false;
        this.zzi.zza();
        this.zzh.zza();
        this.zzR = false;
        this.zzl.zzb();
    }

    private final boolean zzaz() {
        if (this.zzw == null) {
            return false;
        }
        if (zzaQ()) {
            zzaO();
            return true;
        }
        if (zzaR()) {
            zzaA();
            return false;
        }
        if (!this.zzX) {
            return false;
        }
        this.zzaj = true;
        return false;
    }

    public static boolean zzbl(zzv zzvVar) {
        return zzvVar.zzQ == 0;
    }

    private final void zzbo() {
        this.zzM = -1;
        this.zzg.zzc = null;
    }

    private final void zzbp() {
        this.zzN = -1;
        this.zzO = null;
    }

    private final long zzbq() {
        return zzbw().zza() ? this.zzab : this.zzaa;
    }

    private final void zzbr(zzv zzvVar) {
        if (this.zzw == null || this.zzW == 3 || zze() == 0) {
            return;
        }
        float f = this.zzv;
        zzvVar.getClass();
        float zzal = zzal(f, zzvVar, zzJ());
        float f2 = this.zzA;
        if (f2 == zzal || zzal == -1.0f) {
            return;
        }
        if (f2 != -1.0f || zzal > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", zzal);
            zzvu zzvuVar = this.zzw;
            zzvuVar.getClass();
            zzvuVar.zzp(bundle);
            this.zzA = zzal;
        }
    }

    private final boolean zzbs() throws zzjr {
        if (this.zzX) {
            this.zzV = 1;
            if (zzaQ()) {
                this.zzW = 3;
                return false;
            }
            this.zzW = 2;
        } else {
            zzbx();
        }
        return true;
    }

    private final void zzbt() throws zzjr {
        if (this.zzX) {
            this.zzV = 1;
            this.zzW = 3;
        } else {
            zzaO();
            zzaG();
        }
    }

    private final void zzbu() throws zzjr {
        int i = this.zzW;
        if (i == 1) {
            zzaA();
            return;
        }
        if (i == 2) {
            zzaA();
            zzbx();
        } else if (i != 3) {
            this.zzad = true;
            zzav();
        } else {
            zzaO();
            zzaG();
        }
    }

    private final void zzbv(zzwe zzweVar) {
        this.zzaf = zzweVar;
        if (zzweVar.zze() != C1848C.TIME_UNSET) {
            this.zzah = true;
            zzaw(zzweVar.zze());
        }
    }

    private final zzwe zzbw() {
        ArrayDeque arrayDeque = this.zzk;
        return !arrayDeque.isEmpty() ? (zzwe) arrayDeque.getLast() : this.zzaf;
    }

    private final void zzbx() throws zzjr {
        zzuq zzuqVar = this.zzq;
        zzuqVar.getClass();
        this.zzp = zzuqVar;
        this.zzV = 0;
        this.zzW = 0;
    }

    private final boolean zzby(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zzv zzvVar = this.zzo;
        return (zzvVar != null && Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_OPUS) && zzhc.zzf(j, j2)) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzA(long j, boolean z, boolean z2) throws zzjr {
        ArrayDeque arrayDeque = this.zzk;
        if (!arrayDeque.isEmpty()) {
            this.zzaf = (zzwe) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.zzac = false;
            this.zzad = false;
            if (this.zzQ) {
                zzay();
            } else {
                zzaP();
            }
            if (this.zzaf.zzf().zzc() > 0) {
                this.zzae = true;
            }
            this.zzaf.zzf().zzb();
            this.zzaf.zzk(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzD() {
        zzwe zzweVar;
        this.zzn = null;
        zzweVar = zzwe.zza;
        zzbv(zzweVar);
        this.zzk.clear();
        if (this.zzQ) {
            zzar();
        } else {
            zzaz();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzE() {
        try {
            zzar();
            zzaO();
        } finally {
            this.zzq = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzG(zzbf zzbfVar) {
        zzbw().zzh(zzP());
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final long zzW(long j, long j2) {
        return zzak(j, j2, this.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public void zzY(float f, float f2) throws zzjr {
        this.zzu = f;
        this.zzv = f2;
        zzbr(this.zzx);
    }

    public final void zzaF() {
        this.zzai = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0266 A[Catch: zzwb -> 0x0084, TryCatch #5 {zzwb -> 0x0084, blocks: (B:25:0x0057, B:27:0x005e, B:152:0x0062, B:154:0x0078, B:155:0x0089, B:29:0x0095, B:31:0x009d, B:33:0x00a1, B:35:0x00a5, B:37:0x00ae, B:119:0x024d, B:121:0x0266, B:122:0x026f, B:127:0x0276, B:128:0x0278, B:129:0x0269, B:143:0x027a, B:145:0x027b, B:148:0x0280, B:149:0x0281, B:150:0x028b, B:159:0x008c, B:160:0x0094, B:162:0x028e), top: B:24:0x0057, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0269 A[Catch: zzwb -> 0x0084, TryCatch #5 {zzwb -> 0x0084, blocks: (B:25:0x0057, B:27:0x005e, B:152:0x0062, B:154:0x0078, B:155:0x0089, B:29:0x0095, B:31:0x009d, B:33:0x00a1, B:35:0x00a5, B:37:0x00ae, B:119:0x024d, B:121:0x0266, B:122:0x026f, B:127:0x0276, B:128:0x0278, B:129:0x0269, B:143:0x027a, B:145:0x027b, B:148:0x0280, B:149:0x0281, B:150:0x028b, B:159:0x008c, B:160:0x0094, B:162:0x028e), top: B:24:0x0057, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014a A[Catch: Exception -> 0x0105, TryCatch #2 {Exception -> 0x0105, blocks: (B:48:0x00dc, B:50:0x00e6, B:52:0x00f7, B:55:0x0137, B:57:0x014a, B:58:0x0178, B:60:0x0185, B:63:0x0191, B:65:0x0197, B:67:0x019f, B:69:0x01a7, B:71:0x01af, B:73:0x01b7, B:75:0x01bf, B:79:0x01e5, B:81:0x01eb, B:83:0x01f2, B:84:0x0200, B:86:0x020e, B:88:0x0216, B:90:0x021a, B:92:0x022c, B:103:0x01cb, B:105:0x01d5, B:107:0x01df), top: B:47:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0197 A[Catch: Exception -> 0x0105, TryCatch #2 {Exception -> 0x0105, blocks: (B:48:0x00dc, B:50:0x00e6, B:52:0x00f7, B:55:0x0137, B:57:0x014a, B:58:0x0178, B:60:0x0185, B:63:0x0191, B:65:0x0197, B:67:0x019f, B:69:0x01a7, B:71:0x01af, B:73:0x01b7, B:75:0x01bf, B:79:0x01e5, B:81:0x01eb, B:83:0x01f2, B:84:0x0200, B:86:0x020e, B:88:0x0216, B:90:0x021a, B:92:0x022c, B:103:0x01cb, B:105:0x01d5, B:107:0x01df), top: B:47:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01eb A[Catch: Exception -> 0x0105, TryCatch #2 {Exception -> 0x0105, blocks: (B:48:0x00dc, B:50:0x00e6, B:52:0x00f7, B:55:0x0137, B:57:0x014a, B:58:0x0178, B:60:0x0185, B:63:0x0191, B:65:0x0197, B:67:0x019f, B:69:0x01a7, B:71:0x01af, B:73:0x01b7, B:75:0x01bf, B:79:0x01e5, B:81:0x01eb, B:83:0x01f2, B:84:0x0200, B:86:0x020e, B:88:0x0216, B:90:0x021a, B:92:0x022c, B:103:0x01cb, B:105:0x01d5, B:107:0x01df), top: B:47:0x00dc }] */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.google.android.gms.internal.ads.zzvs] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.google.android.gms.internal.ads.zzvr] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zzwf] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzaG() throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwf.zzaG():void");
    }

    public final boolean zzaH(zzv zzvVar) {
        return this.zzq == null && zzah(zzvVar);
    }

    public boolean zzaI(zzvy zzvyVar) {
        return true;
    }

    public final boolean zzaJ() {
        return this.zzQ;
    }

    public final zzvu zzaK() {
        return this.zzw;
    }

    public final zzv zzaL() {
        return this.zzx;
    }

    public final MediaFormat zzaM() {
        return this.zzy;
    }

    public final zzvy zzaN() {
        return this.zzD;
    }

    public final void zzaO() {
        try {
            zzvu zzvuVar = this.zzw;
            if (zzvuVar != null) {
                zzvuVar.zzl();
                this.zza.zzb++;
                zzvy zzvyVar = this.zzD;
                if (zzvyVar == null) {
                    throw null;
                }
                zzan(zzvyVar.zza);
            }
            this.zzw = null;
            this.zzs = null;
            this.zzp = null;
            zzaU();
        } catch (Throwable th) {
            this.zzw = null;
            this.zzs = null;
            this.zzp = null;
            zzaU();
            throw th;
        }
    }

    public final boolean zzaP() throws zzjr {
        boolean zzaz = zzaz();
        if (zzaz) {
            zzaG();
        }
        return zzaz;
    }

    public boolean zzaQ() {
        int i = this.zzW;
        if (i == 3 || (this.zzF && !this.zzZ)) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            zzbx();
            return false;
        } catch (zzjr e) {
            zzeh.zzd("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public boolean zzaR() {
        return this.zzX;
    }

    public final long zzaS() {
        return this.zzak;
    }

    public void zzaT() {
        zzbo();
        zzbp();
        zzaB();
        this.zzL = C1848C.TIME_UNSET;
        this.zzY = false;
        this.zzJ = C1848C.TIME_UNSET;
        this.zzX = false;
        this.zzG = false;
        this.zzH = false;
        this.zzP = false;
        this.zzV = 0;
        this.zzW = 0;
        this.zzU = this.zzT ? 1 : 0;
        this.zzaj = false;
        this.zzak = 0L;
    }

    public final void zzaU() {
        zzaT();
        this.zzB = null;
        this.zzD = null;
        this.zzx = null;
        this.zzy = null;
        this.zzz = false;
        this.zzZ = false;
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzF = false;
        this.zzI = false;
        this.zzK = false;
        this.zzT = false;
        this.zzU = 0;
    }

    public zzvw zzaV(Throwable th, zzvy zzvyVar) {
        return new zzvw(th, zzvyVar);
    }

    public boolean zzaW(zzv zzvVar) throws zzjr {
        return true;
    }

    public void zzaX(zzjc zzjcVar) throws zzjr {
    }

    public int zzaY(zzjc zzjcVar) {
        return 0;
    }

    public boolean zzaZ(zzjc zzjcVar) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x046d, code lost:
    
        if (r31.zzI != false) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x046f, code lost:
    
        r31.zzY = true;
        r0.zza(r31.zzM, 0, 0, 0, 4);
        zzbo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0489, code lost:
    
        r31.zzV = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x02e8, code lost:
    
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0353, code lost:
    
        if (r31.zzo != null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0676, code lost:
    
        android.os.Trace.endSection();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0425 A[LOOP:0: B:21:0x0200->B:41:0x0425, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.MediaFormat, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zzwf] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.google.android.gms.internal.ads.zzni
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void zzaa(long r32, long r34) throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instructions count: 1781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwf.zzaa(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public boolean zzab() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public boolean zzac() {
        return this.zzad;
    }

    @Override // com.google.android.gms.internal.ads.zznk
    public final int zzae(zzv zzvVar) throws zzjr {
        try {
            return zzaf(this.zze, zzvVar);
        } catch (zzwj e) {
            throw zzQ(e, zzvVar, false, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    public abstract int zzaf(zzwh zzwhVar, zzv zzvVar) throws zzwj;

    public abstract List zzag(zzwh zzwhVar, zzv zzvVar, boolean z) throws zzwj;

    public boolean zzah(zzv zzvVar) {
        return false;
    }

    public abstract zzvr zzai(zzvy zzvyVar, zzv zzvVar, MediaCrypto mediaCrypto, float f);

    public zzjj zzaj(zzvy zzvyVar, zzv zzvVar, zzv zzvVar2, boolean z) {
        throw null;
    }

    public long zzak(long j, long j2, boolean z) {
        return super.zzW(j, j2);
    }

    public float zzal(float f, zzv zzvVar, zzv[] zzvVarArr) {
        throw null;
    }

    public void zzam(String str, zzvr zzvrVar, long j, long j2) {
        throw null;
    }

    public void zzan(String str) {
        throw null;
    }

    public void zzao(Exception exc) {
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        if (java.util.Objects.equals(r2, "video/av01") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cd, code lost:
    
        if (zzbs() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f8, code lost:
    
        if (zzbs() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0106, code lost:
    
        if (zzbs() == false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.gms.internal.ads.zzjj zzap(com.google.android.gms.internal.ads.zzme r14) throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwf.zzap(com.google.android.gms.internal.ads.zzme):com.google.android.gms.internal.ads.zzjj");
    }

    public void zzaq(zzv zzvVar, MediaFormat mediaFormat) throws zzjr {
        throw null;
    }

    public void zzas() {
    }

    public abstract boolean zzat(long j, long j2, zzvu zzvuVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjr;

    public abstract void zzau(zzjg zzjgVar);

    public void zzav() throws zzjr {
        throw null;
    }

    public void zzaw(long j) {
    }

    public void zzax(zzjc zzjcVar) throws zzjr {
        throw null;
    }

    public final long zzba() {
        return this.zzag;
    }

    public void zzbb(long j) {
        this.zzag = Math.max(j, this.zzag);
        while (true) {
            ArrayDeque arrayDeque = this.zzk;
            if (arrayDeque.isEmpty() || j < ((zzwe) arrayDeque.peek()).zzc()) {
                return;
            }
            zzwe zzweVar = (zzwe) arrayDeque.poll();
            zzweVar.getClass();
            zzbv(zzweVar);
            zzas();
        }
    }

    public final boolean zzbc() {
        if (this.zzn == null) {
            return false;
        }
        if (zzT() || zzaE()) {
            return true;
        }
        return this.zzL != C1848C.TIME_UNSET && zzM().zzb() < this.zzL;
    }

    public final float zzbd() {
        return this.zzu;
    }

    public final zznh zzbe() {
        return this.zzr;
    }

    public final void zzbf() {
        zzbr(this.zzx);
    }

    public final long zzbg() {
        return this.zzaf.zzl();
    }

    public final long zzbh() {
        return this.zzaa;
    }

    public final long zzbi() {
        return this.zzaf.zze();
    }

    public final long zzbj() {
        return this.zzaf.zzd();
    }

    public final void zzbk(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.zzal.zzb(mediaFormat);
        }
    }

    public final /* synthetic */ void zzbm(zzme zzmeVar) {
        this.zzm.set(zzR(zzmeVar, this.zzg, 0));
    }

    public final /* synthetic */ zznh zzbn() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznk
    public final int zzu() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznd
    public void zzx(int i, Object obj) throws zzjr {
        if (i != 11) {
            return;
        }
        zznh zznhVar = (zznh) obj;
        zznhVar.getClass();
        this.zzr = zznhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzy(boolean z, boolean z2) throws zzjr {
        this.zza = new zzji();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // com.google.android.gms.internal.ads.zzje
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void zzz(com.google.android.gms.internal.ads.zzv[] r14, long r15, long r17, com.google.android.gms.internal.ads.zzxt r19) throws com.google.android.gms.internal.ads.zzjr {
        /*
            r13 = this;
            long r7 = r13.zzP()
            com.google.android.gms.internal.ads.zzzm r14 = r13.zzcW()
            r14.getClass()
            int r9 = r14.zzg()
            com.google.android.gms.internal.ads.zzwe r14 = r13.zzaf
            long r0 = r14.zze()
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r14 != 0) goto L37
            com.google.android.gms.internal.ads.zzwe r0 = new com.google.android.gms.internal.ads.zzwe
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9, r10)
            r13.zzbv(r0)
            boolean r14 = r13.zzai
            if (r14 == 0) goto L6d
            r13.zzas()
            return
        L37:
            java.util.ArrayDeque r14 = r13.zzk
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L6e
            long r0 = r13.zzaa
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 == 0) goto L4f
            long r2 = r13.zzag
            int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r4 == 0) goto L6e
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L6e
        L4f:
            com.google.android.gms.internal.ads.zzwe r0 = new com.google.android.gms.internal.ads.zzwe
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9, r10)
            r13.zzbv(r0)
            com.google.android.gms.internal.ads.zzwe r14 = r13.zzaf
            long r0 = r14.zze()
            int r14 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r14 == 0) goto L6d
            r13.zzas()
        L6d:
            return
        L6e:
            com.google.android.gms.internal.ads.zzwe r0 = new com.google.android.gms.internal.ads.zzwe
            long r1 = r13.zzaa
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9, r10)
            r14.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwf.zzz(com.google.android.gms.internal.ads.zzv[], long, long, com.google.android.gms.internal.ads.zzxt):void");
    }
}

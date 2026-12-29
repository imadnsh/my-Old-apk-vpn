package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzamx implements zzago {
    public static final /* synthetic */ int zza = 0;
    private boolean zzA;
    private int zzB;
    private int zzC;
    private long zzD;
    private zzagr zzE;
    private zzamw[] zzF;
    private long[][] zzG;
    private int zzH;
    private final zzaof zzb;
    private final int zzc;
    private final zzey zzd;
    private final zzey zze;
    private final zzey zzf;
    private final zzey zzg;
    private final ArrayDeque zzh;
    private final zzanb zzi;
    private final List zzj;
    private final List zzk;
    private final List zzl;
    private zzgzb zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private int zzq;
    private zzey zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;
    private boolean zzw;
    private boolean zzx;
    private boolean zzy;
    private long zzz;

    @Deprecated
    public zzamx() {
        this(zzaof.zza, 16);
    }

    public static /* synthetic */ long zzh(zzanh zzanhVar, long j, long j2) {
        int zzl = zzl(zzanhVar, j);
        return zzl == -1 ? j2 : Math.min(zzanhVar.zzc[zzl], j2);
    }

    private final void zzj() {
        this.zzn = 0;
        this.zzq = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x044a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0002 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzk(long r44) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instructions count: 1145
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamx.zzk(long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzl(zzanh zzanhVar, long j) {
        int zzb = zzanhVar.zzb(j);
        return zzb == -1 ? zzanhVar.zzc(j) : zzb;
    }

    private static int zzm(int i) {
        return i != 1903435808 ? 0 : 1;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzahv zzb = zzanc.zzb(zzagpVar);
        this.zzm = zzb != null ? zzgzb.zzj(zzb) : zzgzb.zzi();
        return zzb == null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final /* synthetic */ List zzb() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        if ((this.zzc & 16) == 0) {
            zzagrVar = new zzaoi(zzagrVar, this.zzb);
        }
        this.zzE = zzagrVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x01bf, code lost:
    
        if (r8 < r30) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x052e, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzc("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x048d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x02f5 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzago
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzd(com.google.android.gms.internal.ads.zzagp r42, com.google.android.gms.internal.ads.zzaho r43) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamx.zzd(com.google.android.gms.internal.ads.zzagp, com.google.android.gms.internal.ads.zzaho):int");
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzh.clear();
        this.zzq = 0;
        this.zzs = -1;
        this.zzt = 0;
        this.zzu = 0;
        this.zzv = 0;
        this.zzw = false;
        this.zzB = 0;
        this.zzC = 0;
        this.zzk.clear();
        this.zzl.clear();
        if (j == 0) {
            if (this.zzn != 3) {
                zzj();
                return;
            } else {
                this.zzi.zza();
                this.zzj.clear();
                return;
            }
        }
        for (zzamw zzamwVar : this.zzF) {
            zzanh zzanhVar = zzamwVar.zzb;
            int zzb = zzanhVar.zzb(j2);
            if (zzb == -1) {
                zzb = zzanhVar.zzc(j2);
            }
            zzamwVar.zze = zzb;
            zzaib zzaibVar = zzamwVar.zzd;
            if (zzaibVar != null) {
                zzaibVar.zza();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public zzamx(zzaof zzaofVar, int i) {
        this.zzb = zzaofVar;
        this.zzc = i;
        this.zzm = zzgzb.zzi();
        this.zzn = (i & 4) != 0 ? 3 : 0;
        this.zzi = new zzanb();
        this.zzj = new ArrayList();
        this.zzg = new zzey(16);
        this.zzh = new ArrayDeque();
        this.zzd = new zzey(zzgv.zza);
        this.zze = new zzey(6);
        this.zzf = new zzey();
        this.zzs = -1;
        this.zzE = zzagr.zza;
        this.zzF = new zzamw[0];
        this.zzk = new ArrayList();
        this.zzl = new ArrayList();
    }
}

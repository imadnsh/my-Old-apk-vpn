package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zznm {
    private final zzni zza;
    private final int zzb;
    private final zzni zzc;
    private int zzd = 0;
    private boolean zze = false;
    private boolean zzf = false;

    public zznm(zzni zzniVar, zzni zzniVar2, int i) {
        this.zza = zzniVar;
        this.zzb = i;
        this.zzc = zzniVar2;
    }

    private final boolean zzO() {
        int i = this.zzd;
        return i == 2 || i == 5;
    }

    private final boolean zzP() {
        int i = this.zzd;
        return i == 3 || i == 4;
    }

    private final boolean zzQ(zzmk zzmkVar, zzni zzniVar) {
        if (zzniVar == null) {
            return true;
        }
        zzzm[] zzzmVarArr = zzmkVar.zzc;
        int i = this.zzb;
        zzzm zzzmVar = zzzmVarArr[i];
        if (zzniVar.zzcW() != null) {
            if (zzniVar.zzcW() == zzzmVar) {
                if (zzzmVar != null && !zzniVar.zzcX()) {
                    zzmkVar.zzp();
                    boolean z = zzmkVar.zzg.zzf;
                }
            }
            for (zzmk zzp = zzmkVar.zzp(); zzp != null; zzp = zzp.zzp()) {
                if (Objects.equals(zzp.zzc[i], zzniVar.zzcW())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    private final void zzR(boolean z) throws zzjr {
        if (z) {
            zzni zzniVar = this.zzc;
            zzniVar.getClass();
            zzniVar.zzx(17, this.zza);
        } else {
            zzni zzniVar2 = this.zza;
            zzni zzniVar3 = this.zzc;
            zzniVar3.getClass();
            zzniVar2.zzx(17, zzniVar3);
        }
    }

    private final void zzS(zzni zzniVar, zzzm zzzmVar, zzjp zzjpVar, long j, boolean z) throws zzjr {
        if (zzX(zzniVar)) {
            if (zzzmVar != zzniVar.zzcW()) {
                zzT(zzniVar, zzjpVar);
            } else if (z) {
                zzniVar.zzp(j, true);
            }
        }
    }

    private final void zzT(zzni zzniVar, zzjp zzjpVar) {
        boolean z = true;
        if (this.zza != zzniVar && this.zzc != zzniVar) {
            z = false;
        }
        zzgvz.zzh(z);
        if (zzX(zzniVar)) {
            zzjpVar.zze(zzniVar);
            zzZ(zzniVar);
            zzniVar.zzr();
        }
    }

    private final void zzU(boolean z) {
        if (z) {
            if (this.zze) {
                this.zza.zzs();
                this.zze = false;
                return;
            }
            return;
        }
        if (this.zzf) {
            zzni zzniVar = this.zzc;
            zzniVar.getClass();
            zzniVar.zzs();
            this.zzf = false;
        }
    }

    private final int zzV(zzni zzniVar, zzmk zzmkVar, zzabs zzabsVar, zzjp zzjpVar) throws zzjr {
        if (zzniVar != null && zzX(zzniVar)) {
            zzni zzniVar2 = this.zza;
            boolean z = zzniVar != zzniVar2;
            if ((zzniVar != zzniVar2 || !zzO()) && (zzniVar != this.zzc || !zzP())) {
                zzzm zzcW = zzniVar.zzcW();
                zzzm[] zzzmVarArr = zzmkVar.zzc;
                int i = this.zzb;
                zzzm zzzmVar = zzzmVarArr[i];
                boolean zza = zzabsVar.zza(i);
                if (zza && zzcW == zzzmVar) {
                    return 1;
                }
                if (!zzniVar.zzm()) {
                    zzv[] zzW = zzW(zzabsVar.zzc[i]);
                    zzzm zzzmVar2 = zzzmVarArr[i];
                    zzzmVar2.getClass();
                    zzniVar.zzcV(zzW, zzzmVar2, zzmkVar.zzc(), zzmkVar.zza(), zzmkVar.zzg.zza);
                    return 3;
                }
                if (!zzniVar.zzac()) {
                    return 0;
                }
                zzT(zzniVar, zzjpVar);
                if (!zza || zzc()) {
                    zzU(!z);
                }
                return 1;
            }
        }
        return 1;
    }

    private static zzv[] zzW(zzabk zzabkVar) {
        int zze = zzabkVar != null ? zzabkVar.zze() : 0;
        zzv[] zzvVarArr = new zzv[zze];
        for (int i = 0; i < zze; i++) {
            zzabkVar.getClass();
            zzvVarArr[i] = zzabkVar.zzb(i);
        }
        return zzvVarArr;
    }

    private static boolean zzX(zzni zzniVar) {
        return zzniVar.zze() != 0;
    }

    private final zzni zzY(zzmk zzmkVar) {
        if (zzmkVar != null) {
            int i = this.zzb;
            zzzm[] zzzmVarArr = zzmkVar.zzc;
            if (zzzmVarArr[i] != null) {
                zzni zzniVar = this.zza;
                zzzm zzcW = zzniVar.zzcW();
                zzzm zzzmVar = zzzmVarArr[i];
                if (zzcW == zzzmVar) {
                    return zzniVar;
                }
                zzni zzniVar2 = this.zzc;
                if (zzniVar2 != null && zzniVar2.zzcW() == zzzmVar) {
                    return zzniVar2;
                }
            }
        }
        return null;
    }

    private static final void zzZ(zzni zzniVar) {
        if (zzniVar.zze() == 2) {
            zzniVar.zzq();
        }
    }

    private static final void zzaa(zzni zzniVar, long j) {
        zzniVar.zzl();
        if (zzniVar instanceof zzaab) {
            throw null;
        }
    }

    public final void zzA(zzjp zzjpVar) throws zzjr {
        zzT(this.zza, zzjpVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            int i = this.zzd;
            boolean z = i == 5 || i == 1 || i == 3;
            zzT(zzniVar, zzjpVar);
            zzU(false);
            if (z) {
                zzR(true);
            }
        }
        this.zzd = 0;
    }

    public final void zzB() throws zzjr {
        int i = this.zzd;
        if (i == 4 || i == 5) {
            zzR(i == 5);
            this.zzd = this.zzd == 5 ? 0 : 1;
        } else if (i == 2) {
            this.zzd = 0;
        } else if (i == 3) {
            this.zzd = 1;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:5|(2:7|(1:9)(10:10|(1:33)|14|15|(1:17)(2:26|(2:28|29))|18|19|20|21|22))|34|(1:12)|33|14|15|(0)(0)|18|19|20|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0037, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
    
        com.google.android.gms.internal.ads.zzeh.zzf("RendererHolder", "Reset prewarming failed.", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0022, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x002e, code lost:
    
        com.google.android.gms.internal.ads.zzeh.zzf("RendererHolder", "Disable prewarming failed.", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001f A[Catch: RuntimeException -> 0x0022, TRY_ENTER, TryCatch #1 {RuntimeException -> 0x0022, blocks: (B:17:0x001f, B:18:0x0028, B:26:0x0024, B:29:0x002d), top: B:15:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0024 A[Catch: RuntimeException -> 0x0022, TryCatch #1 {RuntimeException -> 0x0022, blocks: (B:17:0x001f, B:18:0x0028, B:26:0x0024, B:29:0x002d), top: B:15:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzC(com.google.android.gms.internal.ads.zzjp r6) {
        /*
            r5 = this;
            boolean r0 = r5.zzc()
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r5.zzd
            r1 = 0
            r2 = 5
            r3 = 1
            if (r0 == r2) goto L12
            r4 = 2
            if (r0 != r4) goto L14
            r0 = r4
        L12:
            r4 = r3
            goto L15
        L14:
            r4 = r1
        L15:
            if (r0 == r2) goto L1a
            r2 = 3
            if (r0 != r2) goto L1b
        L1a:
            r1 = r3
        L1b:
            java.lang.String r0 = "RendererHolder"
            if (r4 == 0) goto L24
            com.google.android.gms.internal.ads.zzni r2 = r5.zza     // Catch: java.lang.RuntimeException -> L22
            goto L28
        L22:
            r6 = move-exception
            goto L2e
        L24:
            com.google.android.gms.internal.ads.zzni r2 = r5.zzc     // Catch: java.lang.RuntimeException -> L22
            if (r2 == 0) goto L2c
        L28:
            r5.zzT(r2, r6)     // Catch: java.lang.RuntimeException -> L22
            goto L33
        L2c:
            r6 = 0
            throw r6     // Catch: java.lang.RuntimeException -> L22
        L2e:
            java.lang.String r2 = "Disable prewarming failed."
            com.google.android.gms.internal.ads.zzeh.zzf(r0, r2, r6)
        L33:
            r5.zzU(r4)     // Catch: java.lang.RuntimeException -> L37
            goto L3d
        L37:
            r6 = move-exception
            java.lang.String r2 = "Reset prewarming failed."
            com.google.android.gms.internal.ads.zzeh.zzf(r0, r2, r6)
        L3d:
            r5.zzd = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zznm.zzC(com.google.android.gms.internal.ads.zzjp):void");
    }

    public final void zzD(zzzm zzzmVar, zzjp zzjpVar, long j, boolean z) throws zzjr {
        zzS(this.zza, zzzmVar, zzjpVar, j, z);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzS(zzniVar, zzzmVar, zzjpVar, j, z);
        }
    }

    public final void zzE(zzmk zzmkVar, long j, boolean z) throws zzjr {
        zzni zzY = zzY(zzmkVar);
        if (zzY != null) {
            zzY.zzp(j, z);
        }
    }

    public final boolean zzF(zzmk zzmkVar, long j) {
        zzni zzY = zzY(zzmkVar);
        return zzY != null && zzY.zzX(j);
    }

    public final void zzG() {
        if (!zzX(this.zza)) {
            zzU(true);
        }
        zzni zzniVar = this.zzc;
        if (zzniVar == null || zzX(zzniVar)) {
            return;
        }
        zzU(false);
    }

    public final int zzH(zzmk zzmkVar, zzabs zzabsVar, zzjp zzjpVar) throws zzjr {
        int zzV = zzV(this.zza, zzmkVar, zzabsVar, zzjpVar);
        return zzV == 1 ? zzV(this.zzc, zzmkVar, zzabsVar, zzjpVar) : zzV;
    }

    public final void zzI() {
        this.zza.zzt();
        this.zze = false;
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzt();
            this.zzf = false;
        }
    }

    public final void zzJ(Object obj) throws zzjr {
        if (zze() != 2) {
            return;
        }
        int i = this.zzd;
        if (i != 5 && i != 3 && i != 1) {
            this.zza.zzx(1, obj);
            return;
        }
        zzni zzniVar = this.zzc;
        zzniVar.getClass();
        zzniVar.zzx(1, obj);
    }

    public final void zzK(zzaeh zzaehVar) throws zzjr {
        if (zze() != 2) {
            zze();
            return;
        }
        this.zza.zzx(7, zzaehVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzx(7, zzaehVar);
        }
    }

    public final void zzL(float f) throws zzjr {
        if (zze() != 1) {
            return;
        }
        zzni zzniVar = this.zza;
        Float valueOf = Float.valueOf(f);
        zzniVar.zzx(2, valueOf);
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 != null) {
            zzniVar2.zzx(2, valueOf);
        }
    }

    public final void zzM(int i) throws zzjr {
        if (zze() == 1 || zze() == 2) {
            zzni zzniVar = this.zza;
            Integer valueOf = Integer.valueOf(i);
            zzniVar.zzx(10, valueOf);
            zzni zzniVar2 = this.zzc;
            if (zzniVar2 != null) {
                zzniVar2.zzx(10, valueOf);
            }
        }
    }

    public final boolean zzN() {
        int i = this.zzd;
        if (i == 0 || i == 2 || i == 5) {
            return zzX(this.zza);
        }
        zzni zzniVar = this.zzc;
        zzniVar.getClass();
        return zzX(zzniVar);
    }

    public final boolean zza() {
        return this.zzc != null;
    }

    public final void zzb() {
        int i;
        zzgvz.zzh(!zzc());
        if (zzX(this.zza)) {
            i = 4;
        } else {
            zzni zzniVar = this.zzc;
            i = (zzniVar == null || !zzX(zzniVar)) ? this.zzd == 0 ? 2 : 3 : 5;
        }
        this.zzd = i;
    }

    public final boolean zzc() {
        return zzO() || zzP();
    }

    public final int zzd() {
        zzni zzniVar = this.zzc;
        boolean zzX = zzX(this.zza);
        int i = 0;
        if (zzniVar != null && zzX(zzniVar)) {
            i = 1;
        }
        return (zzX ? 1 : 0) + i;
    }

    public final int zze() {
        return this.zza.zza();
    }

    public final long zzf(zzmk zzmkVar) {
        zzni zzY = zzY(zzmkVar);
        Objects.requireNonNull(zzY);
        return zzY.zzk();
    }

    public final boolean zzg(zzmk zzmkVar) {
        zzni zzY = zzY(zzmkVar);
        zzY.getClass();
        return zzY.zzcX();
    }

    public final void zzh(zzmk zzmkVar, long j) {
        zzni zzY = zzY(zzmkVar);
        zzY.getClass();
        zzaa(zzY, j);
    }

    public final void zzi(zzabs zzabsVar, zzabs zzabsVar2, long j) {
        int i;
        int i2 = this.zzb;
        boolean zza = zzabsVar.zza(i2);
        boolean zza2 = zzabsVar2.zza(i2);
        zzni zzniVar = this.zzc;
        if (zzniVar == null || (i = this.zzd) == 4 || i == 3 || (i == 0 && zzX(this.zza))) {
            zzniVar = this.zza;
        }
        if (!zza || zzniVar.zzm()) {
            return;
        }
        zze();
        zznl zznlVar = zzabsVar.zzb[i2];
        zznl zznlVar2 = zzabsVar2.zzb[i2];
        if (zza2 && Objects.equals(zznlVar2, zznlVar) && !zzc()) {
            return;
        }
        zzaa(zzniVar, j);
    }

    public final void zzj(long j) {
        int i;
        int i2;
        zzni zzniVar = this.zza;
        if (zzX(zzniVar) && (i2 = this.zzd) != 5 && i2 != 2) {
            zzaa(zzniVar, j);
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2) || (i = this.zzd) == 4 || i == 3) {
            return;
        }
        zzaa(zzniVar2, j);
    }

    public final long zzk(long j, long j2) {
        zzni zzniVar = this.zza;
        long zzW = zzX(zzniVar) ? zzniVar.zzW(j, j2) : Long.MAX_VALUE;
        zzni zzniVar2 = this.zzc;
        return (zzniVar2 == null || !zzX(zzniVar2)) ? zzW : Math.min(zzW, zzniVar2.zzW(j, j2));
    }

    public final void zzl() {
        zzni zzniVar = this.zza;
        if (zzX(zzniVar)) {
            zzniVar.zzZ();
            return;
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2)) {
            return;
        }
        zzniVar2.zzZ();
    }

    public final void zzm(float f, float f2) throws zzjr {
        this.zza.zzY(f, f2);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzY(f, f2);
        }
    }

    public final void zzn(zzbf zzbfVar) {
        this.zza.zzo(zzbfVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzo(zzbfVar);
        }
    }

    public final boolean zzo() {
        zzni zzniVar = this.zza;
        boolean zzac = zzX(zzniVar) ? zzniVar.zzac() : true;
        zzni zzniVar2 = this.zzc;
        return (zzniVar2 == null || !zzX(zzniVar2)) ? zzac : zzac & zzniVar2.zzac();
    }

    public final boolean zzp(zzmk zzmkVar) {
        return zzY(zzmkVar) != null;
    }

    public final boolean zzq(zzmk zzmkVar) {
        return (zzO() && zzY(zzmkVar) == this.zza) || (zzP() && zzY(zzmkVar) == this.zzc);
    }

    public final boolean zzr(zzmk zzmkVar) {
        return zzQ(zzmkVar, this.zza) && zzQ(zzmkVar, this.zzc);
    }

    public final void zzs(long j, long j2) throws zzjr {
        zzni zzniVar = this.zza;
        if (zzX(zzniVar)) {
            zzniVar.zzaa(j, j2);
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2)) {
            return;
        }
        zzniVar2.zzaa(j, j2);
    }

    public final boolean zzt(zzmk zzmkVar) {
        zzni zzY = zzY(zzmkVar);
        return zzY == null || zzY.zzcX() || zzY.zzab() || zzY.zzac();
    }

    public final void zzu(zzmk zzmkVar) throws IOException {
        zzni zzY = zzY(zzmkVar);
        zzY.getClass();
        zzY.zzn();
    }

    public final void zzv() throws zzjr {
        zzni zzniVar = this.zza;
        if (zzniVar.zze() == 1 && this.zzd != 5) {
            zzniVar.zzcU();
            return;
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || zzniVar2.zze() != 1 || this.zzd == 4) {
            return;
        }
        zzniVar2.zzcU();
    }

    public final void zzw() {
        zzni zzniVar = this.zza;
        if (zzX(zzniVar)) {
            zzZ(zzniVar);
        }
        zzni zzniVar2 = this.zzc;
        if (zzniVar2 == null || !zzX(zzniVar2)) {
            return;
        }
        zzZ(zzniVar2);
    }

    public final void zzx(zznl zznlVar, zzabk zzabkVar, zzzm zzzmVar, long j, boolean z, boolean z2, long j2, long j3, zzxt zzxtVar, zzjp zzjpVar) throws zzjr {
        zzv[] zzW = zzW(zzabkVar);
        int i = this.zzd;
        if (i == 0 || i == 2 || i == 5) {
            this.zze = true;
            zzni zzniVar = this.zza;
            zzniVar.zzf(zznlVar, zzW, zzzmVar, j, z, z2, j2, j3, zzxtVar);
            zzjpVar.zzd(zzniVar);
            return;
        }
        this.zzf = true;
        zzni zzniVar2 = this.zzc;
        zzniVar2.getClass();
        zzniVar2.zzf(zznlVar, zzW, zzzmVar, j, z, z2, j2, j3, zzxtVar);
        zzjpVar.zzd(zzniVar2);
    }

    public final void zzy(int i, Object obj, zzmk zzmkVar) throws zzjr {
        zzni zzY = zzY(zzmkVar);
        zzY.getClass();
        zzY.zzx(11, obj);
    }

    public final void zzz(zznp zznpVar) throws zzjr {
        this.zza.zzx(18, zznpVar);
        zzni zzniVar = this.zzc;
        if (zzniVar != null) {
            zzniVar.zzx(18, zznpVar);
        }
    }
}

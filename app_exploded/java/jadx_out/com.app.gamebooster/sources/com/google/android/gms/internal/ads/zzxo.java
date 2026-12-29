package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzxo extends zzzz {
    private final boolean zzb;
    private final zzbe zzc;
    private final zzbd zzd;
    private zzxm zze;
    private zzxl zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zzxo(zzxv zzxvVar, boolean z) {
        super(zzxvVar);
        boolean z2;
        if (z) {
            zzxvVar.zzJ();
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzb = z2;
        this.zzc = new zzbe();
        this.zzd = new zzbd();
        zzxvVar.zzI();
        this.zze = zzxm.zzp(zzxvVar.zzK());
    }

    private final Object zzL(Object obj) {
        return (this.zze.zzs() == null || !obj.equals(zzxm.zzc)) ? obj : this.zze.zzs();
    }

    private final boolean zzM(long j) {
        zzxl zzxlVar = this.zzf;
        int zze = this.zze.zze(zzxlVar.zza.zza);
        if (zze == -1) {
            return false;
        }
        zzxm zzxmVar = this.zze;
        zzbd zzbdVar = this.zzd;
        zzxmVar.zzd(zze, zzbdVar, false);
        long j2 = zzbdVar.zzd;
        if (j2 != C1848C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zzxlVar.zzg(j);
        return true;
    }

    public final zzbf zzA() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzB(zzak zzakVar) {
        if (this.zzi) {
            zzxm zzxmVar = this.zze;
            this.zze = zzxmVar.zzr(zzzv.zzp(zzxmVar.zzb, zzakVar));
        } else {
            this.zze = zzxm.zzp(zzakVar);
        }
        ((zzzz) this).zza.zzB(zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzzz
    public final void zzC() {
        if (this.zzb) {
            return;
        }
        this.zzg = true;
        zzw(null, ((zzzz) this).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzzz, com.google.android.gms.internal.ads.zzxv
    /* renamed from: zzD, reason: merged with bridge method [inline-methods] */
    public final zzxl zzH(zzxt zzxtVar, zzabv zzabvVar, long j) {
        zzxl zzxlVar = new zzxl(zzxtVar, zzabvVar, j);
        zzxlVar.zzi(((zzzz) this).zza);
        if (this.zzh) {
            zzxlVar.zzj(zzxtVar.zza(zzL(zzxtVar.zza)));
            return zzxlVar;
        }
        this.zzf = zzxlVar;
        if (!this.zzg) {
            this.zzg = true;
            zzw(null, ((zzzz) this).zza);
        }
        return zzxlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzz, com.google.android.gms.internal.ads.zzxv
    public final void zzE(zzxr zzxrVar) {
        ((zzxl) zzxrVar).zzk();
        if (zzxrVar == this.zzf) {
            this.zzf = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if (r6 != 0) goto L20;
     */
    @Override // com.google.android.gms.internal.ads.zzzz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzF(com.google.android.gms.internal.ads.zzbf r12) {
        /*
            r11 = this;
            boolean r0 = r11.zzh
            r1 = 0
            if (r0 == 0) goto L1a
            com.google.android.gms.internal.ads.zzxm r0 = r11.zze
            com.google.android.gms.internal.ads.zzxm r12 = r0.zzr(r12)
            r11.zze = r12
            com.google.android.gms.internal.ads.zzxl r12 = r11.zzf
            if (r12 == 0) goto L97
            long r2 = r12.zzh()
            r11.zzM(r2)
            goto L97
        L1a:
            boolean r0 = r12.zzg()
            if (r0 == 0) goto L36
            boolean r0 = r11.zzi
            if (r0 == 0) goto L2b
            com.google.android.gms.internal.ads.zzxm r0 = r11.zze
            com.google.android.gms.internal.ads.zzxm r12 = r0.zzr(r12)
            goto L33
        L2b:
            java.lang.Object r0 = com.google.android.gms.internal.ads.zzbe.zza
            java.lang.Object r2 = com.google.android.gms.internal.ads.zzxm.zzc
            com.google.android.gms.internal.ads.zzxm r12 = com.google.android.gms.internal.ads.zzxm.zzq(r12, r0, r2)
        L33:
            r11.zze = r12
            goto L97
        L36:
            com.google.android.gms.internal.ads.zzbe r3 = r11.zzc
            r0 = 0
            r4 = 0
            r12.zzb(r0, r3, r4)
            java.lang.Object r8 = r3.zzb
            com.google.android.gms.internal.ads.zzxl r2 = r11.zzf
            if (r2 == 0) goto L5d
            long r6 = r2.zza()
            com.google.android.gms.internal.ads.zzxm r9 = r11.zze
            com.google.android.gms.internal.ads.zzbd r10 = r11.zzd
            com.google.android.gms.internal.ads.zzxt r2 = r2.zza
            java.lang.Object r2 = r2.zza
            r9.zzo(r2, r10)
            com.google.android.gms.internal.ads.zzxm r2 = r11.zze
            r2.zzb(r0, r3, r4)
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L5d
            goto L5e
        L5d:
            r6 = r4
        L5e:
            com.google.android.gms.internal.ads.zzbd r4 = r11.zzd
            r5 = 0
            r2 = r12
            android.util.Pair r12 = r2.zzm(r3, r4, r5, r6)
            java.lang.Object r0 = r12.first
            java.lang.Object r12 = r12.second
            java.lang.Long r12 = (java.lang.Long) r12
            long r3 = r12.longValue()
            boolean r12 = r11.zzi
            if (r12 == 0) goto L7b
            com.google.android.gms.internal.ads.zzxm r12 = r11.zze
            com.google.android.gms.internal.ads.zzxm r12 = r12.zzr(r2)
            goto L7f
        L7b:
            com.google.android.gms.internal.ads.zzxm r12 = com.google.android.gms.internal.ads.zzxm.zzq(r2, r8, r0)
        L7f:
            r11.zze = r12
            com.google.android.gms.internal.ads.zzxl r12 = r11.zzf
            if (r12 == 0) goto L97
            boolean r0 = r11.zzM(r3)
            if (r0 == 0) goto L97
            com.google.android.gms.internal.ads.zzxt r12 = r12.zza
            java.lang.Object r0 = r12.zza
            java.lang.Object r0 = r11.zzL(r0)
            com.google.android.gms.internal.ads.zzxt r1 = r12.zza(r0)
        L97:
            r12 = 1
            r11.zzi = r12
            r11.zzh = r12
            com.google.android.gms.internal.ads.zzxm r12 = r11.zze
            r11.zze(r12)
            if (r1 == 0) goto Lab
            com.google.android.gms.internal.ads.zzxl r12 = r11.zzf
            r12.getClass()
            r12.zzj(r1)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxo.zzF(com.google.android.gms.internal.ads.zzbf):void");
    }

    @Override // com.google.android.gms.internal.ads.zzzz
    public final zzxt zzG(zzxt zzxtVar) {
        Object zzs = this.zze.zzs();
        Object obj = zzxtVar.zza;
        if (zzs != null && this.zze.zzs().equals(obj)) {
            obj = zzxm.zzc;
        }
        return zzxtVar.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzxa, com.google.android.gms.internal.ads.zzwt
    public final void zzd() {
        this.zzh = false;
        this.zzg = false;
        super.zzd();
    }
}

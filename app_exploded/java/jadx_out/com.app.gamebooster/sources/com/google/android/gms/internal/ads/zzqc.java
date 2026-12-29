package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzqc implements zzql {
    public static final zzgwr zza = zzqa.zza;
    private static final Random zzb = new Random();
    private final zzbe zzc;
    private final zzbd zzd;
    private final HashMap zze;
    private zzqk zzf;
    private zzbf zzg;
    private String zzh;
    private long zzi;

    public zzqc() {
        throw null;
    }

    private final void zzl(zznv zznvVar) {
        if (zznvVar.zzb.zzg()) {
            String str = this.zzh;
            if (str != null) {
                zzqb zzqbVar = (zzqb) this.zze.get(str);
                zzqbVar.getClass();
                zzm(zzqbVar);
                return;
            }
            return;
        }
        zzqb zzqbVar2 = (zzqb) this.zze.get(this.zzh);
        int i = zznvVar.zzc;
        zzxt zzxtVar = zznvVar.zzd;
        this.zzh = zzo(i, zzxtVar).zze();
        zzc(zznvVar);
        if (zzxtVar == null || !zzxtVar.zzb()) {
            return;
        }
        if (zzqbVar2 != null) {
            if (zzqbVar2.zzg() == zzxtVar.zzd && zzqbVar2.zzh() != null) {
                zzxt zzh = zzqbVar2.zzh();
                if (zzh.zzb == zzxtVar.zzb) {
                    zzxt zzh2 = zzqbVar2.zzh();
                    if (zzh2.zzc == zzxtVar.zzc) {
                        return;
                    }
                }
            }
        }
        zzo(i, new zzxt(zzxtVar.zza, zzxtVar.zzd));
    }

    private final void zzm(zzqb zzqbVar) {
        if (zzqbVar.zzg() != -1 && zzqbVar.zzi()) {
            this.zzi = zzqbVar.zzg();
        }
        this.zzh = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final long zzi() {
        zzqb zzqbVar = (zzqb) this.zze.get(this.zzh);
        return (zzqbVar == null || zzqbVar.zzg() == -1) ? this.zzi + 1 : zzqbVar.zzg();
    }

    private final zzqb zzo(int i, zzxt zzxtVar) {
        HashMap hashMap = this.zze;
        long j = Long.MAX_VALUE;
        zzqb zzqbVar = null;
        for (zzqb zzqbVar2 : hashMap.values()) {
            zzqbVar2.zzc(i, zzxtVar);
            if (zzqbVar2.zzb(i, zzxtVar)) {
                long zzg = zzqbVar2.zzg();
                if (zzg == -1 || zzg < j) {
                    zzqbVar = zzqbVar2;
                    j = zzg;
                } else if (zzg == j) {
                    String str = zzfq.zza;
                    if (zzqbVar.zzh() != null && zzqbVar2.zzh() != null) {
                        zzqbVar = zzqbVar2;
                    }
                }
            }
        }
        if (zzqbVar != null) {
            return zzqbVar;
        }
        String zzp = zzp();
        zzqb zzqbVar3 = new zzqb(this, zzp, i, zzxtVar);
        hashMap.put(zzp, zzqbVar3);
        return zzqbVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzp() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzql
    public final void zza(zzqk zzqkVar) {
        this.zzf = zzqkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzql
    public final synchronized String zzb(zzbf zzbfVar, zzxt zzxtVar) {
        return zzo(zzbfVar.zzo(zzxtVar.zza, this.zzd).zzc, zzxtVar).zze();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if (r2.zzf() != r10.zzc) goto L43;
     */
    @Override // com.google.android.gms.internal.ads.zzql
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zzc(com.google.android.gms.internal.ads.zznv r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.zzqk r0 = r9.zzf     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto Lb5
            com.google.android.gms.internal.ads.zzbf r0 = r10.zzb     // Catch: java.lang.Throwable -> L24
            boolean r1 = r0.zzg()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto Lf
            goto Lb3
        Lf:
            com.google.android.gms.internal.ads.zzxt r1 = r10.zzd     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L43
            long r2 = r1.zzd     // Catch: java.lang.Throwable -> L24
            r4 = -1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L27
            long r6 = r9.zzi()     // Catch: java.lang.Throwable -> L24
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto Lb3
            goto L27
        L24:
            r10 = move-exception
            goto Lb7
        L27:
            java.util.HashMap r2 = r9.zze     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = r9.zzh     // Catch: java.lang.Throwable -> L24
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzqb r2 = (com.google.android.gms.internal.ads.zzqb) r2     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L43
            long r6 = r2.zzg()     // Catch: java.lang.Throwable -> L24
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 != 0) goto L43
            int r2 = r2.zzf()     // Catch: java.lang.Throwable -> L24
            int r3 = r10.zzc     // Catch: java.lang.Throwable -> L24
            if (r2 != r3) goto Lb3
        L43:
            int r2 = r10.zzc     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzqb r3 = r9.zzo(r2, r1)     // Catch: java.lang.Throwable -> L24
            java.lang.String r4 = r9.zzh     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L53
            java.lang.String r4 = r3.zze()     // Catch: java.lang.Throwable -> L24
            r9.zzh = r4     // Catch: java.lang.Throwable -> L24
        L53:
            r4 = 1
            if (r1 == 0) goto L8a
            boolean r5 = r1.zzb()     // Catch: java.lang.Throwable -> L24
            if (r5 == 0) goto L8a
            java.lang.Object r5 = r1.zza     // Catch: java.lang.Throwable -> L24
            long r6 = r1.zzd     // Catch: java.lang.Throwable -> L24
            int r1 = r1.zzb     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzxt r8 = new com.google.android.gms.internal.ads.zzxt     // Catch: java.lang.Throwable -> L24
            r8.<init>(r5, r6, r1)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzqb r2 = r9.zzo(r2, r8)     // Catch: java.lang.Throwable -> L24
            boolean r6 = r2.zzi()     // Catch: java.lang.Throwable -> L24
            if (r6 != 0) goto L8a
            r2.zzj(r4)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzbd r2 = r9.zzd     // Catch: java.lang.Throwable -> L24
            r0.zzo(r5, r2)     // Catch: java.lang.Throwable -> L24
            r2.zzc(r1)     // Catch: java.lang.Throwable -> L24
            r0 = 0
            long r5 = com.google.android.gms.internal.ads.zzfq.zzs(r0)     // Catch: java.lang.Throwable -> L24
            long r7 = com.google.android.gms.internal.ads.zzfq.zzs(r0)     // Catch: java.lang.Throwable -> L24
            long r5 = r5 + r7
            java.lang.Math.max(r0, r5)     // Catch: java.lang.Throwable -> L24
        L8a:
            boolean r0 = r3.zzi()     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto L93
            r3.zzj(r4)     // Catch: java.lang.Throwable -> L24
        L93:
            java.lang.String r0 = r3.zze()     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = r9.zzh     // Catch: java.lang.Throwable -> L24
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto Lb3
            boolean r0 = r3.zzk()     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto Lb3
            r3.zzl(r4)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzqk r0 = r9.zzf     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = r3.zze()     // Catch: java.lang.Throwable -> L24
            r0.zzc(r10, r1)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r9)
            return
        Lb3:
            monitor-exit(r9)
            return
        Lb5:
            r10 = 0
            throw r10     // Catch: java.lang.Throwable -> L24
        Lb7:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L24
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqc.zzc(com.google.android.gms.internal.ads.zznv):void");
    }

    @Override // com.google.android.gms.internal.ads.zzql
    public final synchronized void zzd(zznv zznvVar) {
        try {
            if (this.zzf == null) {
                throw null;
            }
            zzbf zzbfVar = this.zzg;
            this.zzg = zznvVar.zzb;
            Iterator it = this.zze.values().iterator();
            while (it.hasNext()) {
                zzqb zzqbVar = (zzqb) it.next();
                if (zzqbVar.zza(zzbfVar, this.zzg) && !zzqbVar.zzd(zznvVar)) {
                }
                it.remove();
                if (zzqbVar.zze().equals(this.zzh)) {
                    zzm(zzqbVar);
                }
                if (zzqbVar.zzi()) {
                    this.zzf.zzd(zznvVar, zzqbVar.zze(), false);
                }
            }
            zzl(zznvVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzql
    public final synchronized void zze(zznv zznvVar, int i) {
        try {
            if (this.zzf == null) {
                throw null;
            }
            Iterator it = this.zze.values().iterator();
            while (it.hasNext()) {
                zzqb zzqbVar = (zzqb) it.next();
                if (zzqbVar.zzd(zznvVar)) {
                    it.remove();
                    boolean equals = zzqbVar.zze().equals(this.zzh);
                    if (equals) {
                        zzm(zzqbVar);
                    }
                    if (zzqbVar.zzi()) {
                        boolean z = false;
                        if (i == 0 && equals && zzqbVar.zzk()) {
                            z = true;
                        }
                        this.zzf.zzd(zznvVar, zzqbVar.zze(), z);
                    }
                }
            }
            zzl(zznvVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzql
    public final synchronized String zzf() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzql
    public final synchronized void zzg(zznv zznvVar) {
        zzqk zzqkVar;
        try {
            String str = this.zzh;
            if (str != null) {
                zzqb zzqbVar = (zzqb) this.zze.get(str);
                if (zzqbVar == null) {
                    throw null;
                }
                zzm(zzqbVar);
            }
            Iterator it = this.zze.values().iterator();
            while (it.hasNext()) {
                zzqb zzqbVar2 = (zzqb) it.next();
                it.remove();
                if (zzqbVar2.zzi() && (zzqkVar = this.zzf) != null) {
                    zzqkVar.zzd(zznvVar, zzqbVar2.zze(), false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ zzbe zzj() {
        return this.zzc;
    }

    public final /* synthetic */ zzbd zzk() {
        return this.zzd;
    }

    public zzqc(zzgwr zzgwrVar) {
        this.zzc = new zzbe();
        this.zzd = new zzbd();
        this.zze = new HashMap();
        this.zzg = zzbf.zza;
        this.zzi = -1L;
    }
}

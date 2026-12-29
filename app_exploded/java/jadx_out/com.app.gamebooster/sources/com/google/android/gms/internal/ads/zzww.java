package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzww implements zzyn {
    private final zzagu zza;
    private zzago zzb;
    private zzagp zzc;

    public zzww(zzagu zzaguVar) {
        this.zza = zzaguVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r1.zzn() != r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if (r1.zzn() != r11) goto L23;
     */
    @Override // com.google.android.gms.internal.ads.zzyn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.internal.ads.zzj r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, com.google.android.gms.internal.ads.zzagr r15) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzagf r1 = new com.google.android.gms.internal.ads.zzagf
            r2 = r8
            r3 = r11
            r5 = r13
            r1.<init>(r2, r3, r5)
            r7.zzc = r1
            com.google.android.gms.internal.ads.zzago r8 = r7.zzb
            if (r8 == 0) goto Lf
            return
        Lf:
            com.google.android.gms.internal.ads.zzagu r8 = r7.zza
            com.google.android.gms.internal.ads.zzago[] r8 = r8.zzb(r9, r10)
            int r10 = r8.length
            com.google.android.gms.internal.ads.zzgyy r11 = com.google.android.gms.internal.ads.zzgzb.zzu(r10)
            r12 = 0
            r13 = 1
            if (r10 != r13) goto L23
            r8 = r8[r12]
            r7.zzb = r8
            goto L7f
        L23:
            r14 = r12
        L24:
            if (r14 >= r10) goto L7b
            r0 = r8[r14]
            boolean r2 = r0.zza(r1)     // Catch: java.lang.Throwable -> L37 java.io.EOFException -> L6b
            if (r2 == 0) goto L3a
            r7.zzb = r0     // Catch: java.lang.Throwable -> L37 java.io.EOFException -> L6b
            com.google.android.gms.internal.ads.zzgvz.zzh(r13)
            r1.zzl()
            goto L7b
        L37:
            r0 = move-exception
            r8 = r0
            goto L57
        L3a:
            java.util.List r0 = r0.zzb()     // Catch: java.lang.Throwable -> L37 java.io.EOFException -> L6b
            r11.zzh(r0)     // Catch: java.lang.Throwable -> L37 java.io.EOFException -> L6b
            com.google.android.gms.internal.ads.zzago r0 = r7.zzb
            if (r0 != 0) goto L4d
            long r5 = r1.zzn()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L4f
        L4d:
            r0 = r13
            goto L50
        L4f:
            r0 = r12
        L50:
            com.google.android.gms.internal.ads.zzgvz.zzh(r0)
            r1.zzl()
            goto L78
        L57:
            com.google.android.gms.internal.ads.zzago r9 = r7.zzb
            if (r9 != 0) goto L63
            long r9 = r1.zzn()
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 != 0) goto L64
        L63:
            r12 = r13
        L64:
            com.google.android.gms.internal.ads.zzgvz.zzh(r12)
            r1.zzl()
            throw r8
        L6b:
            com.google.android.gms.internal.ads.zzago r0 = r7.zzb
            if (r0 != 0) goto L4d
            long r5 = r1.zzn()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L4f
            goto L4d
        L78:
            int r14 = r14 + 1
            goto L24
        L7b:
            com.google.android.gms.internal.ads.zzago r10 = r7.zzb
            if (r10 == 0) goto L85
        L7f:
            com.google.android.gms.internal.ads.zzago r8 = r7.zzb
            r8.zzc(r15)
            return
        L85:
            com.google.android.gms.internal.ads.zzzy r10 = new com.google.android.gms.internal.ads.zzzy
            com.google.android.gms.internal.ads.zzgzb r8 = com.google.android.gms.internal.ads.zzgzb.zzq(r8)
            com.google.android.gms.internal.ads.zzwv r12 = com.google.android.gms.internal.ads.zzwv.zza
            java.util.List r8 = com.google.android.gms.internal.ads.zzhab.zzc(r8, r12)
            java.lang.String r12 = ", "
            java.lang.String r8 = com.google.android.gms.internal.ads.zzgvt.zzd(r8, r12)
            int r12 = r8.length()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            int r12 = r12 + 58
            r13.<init>(r12)
            java.lang.String r12 = "None of the available extractors ("
            java.lang.String r14 = ") could read the stream."
            java.lang.String r8 = p000.GD0.m2530l(r12, r8, r13, r14)
            com.google.android.gms.internal.ads.zzgzb r11 = r11.zzi()
            r10.<init>(r8, r9, r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzww.zza(com.google.android.gms.internal.ads.zzj, android.net.Uri, java.util.Map, long, long, com.google.android.gms.internal.ads.zzagr):void");
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final void zzb() {
        zzago zzagoVar = this.zzb;
        if (zzagoVar != null) {
            zzagoVar.zzf();
            this.zzb = null;
        }
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final void zzc() {
        zzago zzagoVar = this.zzb;
        if (zzagoVar != null && (zzagoVar instanceof zzali)) {
            ((zzali) zzagoVar).zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final long zzd() {
        zzagp zzagpVar = this.zzc;
        if (zzagpVar != null) {
            return zzagpVar.zzn();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final void zze(long j, long j2) {
        zzago zzagoVar = this.zzb;
        zzagoVar.getClass();
        zzagoVar.zze(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzyn
    public final int zzf(zzaho zzahoVar) throws IOException {
        zzagp zzagpVar;
        zzago zzagoVar = this.zzb;
        if (zzagoVar == null || (zzagpVar = this.zzc) == null) {
            throw null;
        }
        return zzagoVar.zzd(zzagpVar, zzahoVar);
    }
}

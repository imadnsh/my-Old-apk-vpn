package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzenq implements zzdoz {
    private final VersionInfoParcel zza;
    private final ListenableFuture zzb;
    private final zzflq zzc;
    private final zzcly zzd;
    private final zzfmj zze;
    private final zzbqv zzf;
    private final boolean zzg;
    private final zzemc zzh;
    private final zzeaw zzi;

    public zzenq(VersionInfoParcel versionInfoParcel, ListenableFuture listenableFuture, zzflq zzflqVar, zzcly zzclyVar, zzfmj zzfmjVar, boolean z, zzbqv zzbqvVar, zzemc zzemcVar, zzeaw zzeawVar) {
        this.zza = versionInfoParcel;
        this.zzb = listenableFuture;
        this.zzc = zzflqVar;
        this.zzd = zzclyVar;
        this.zze = zzfmjVar;
        this.zzg = z;
        this.zzf = zzbqvVar;
        this.zzh = zzemcVar;
        this.zzi = zzeawVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0039  */
    @Override // com.google.android.gms.internal.ads.zzdoz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(boolean r18, android.content.Context r19, com.google.android.gms.internal.ads.zzdep r20) {
        /*
            r17 = this;
            r0 = r17
            com.google.common.util.concurrent.ListenableFuture r1 = r0.zzb
            java.lang.Object r1 = com.google.android.gms.internal.ads.zzheh.zzu(r1)
            com.google.android.gms.internal.ads.zzcwb r1 = (com.google.android.gms.internal.ads.zzcwb) r1
            com.google.android.gms.internal.ads.zzcly r6 = r0.zzd
            r2 = 1
            r6.zzag(r2)
            com.google.android.gms.ads.internal.zzl r7 = new com.google.android.gms.ads.internal.zzl
            boolean r3 = r0.zzg
            if (r3 == 0) goto L1e
            com.google.android.gms.internal.ads.zzbqv r4 = r0.zzf
            boolean r4 = r4.zzc(r2)
            r8 = r4
            goto L1f
        L1e:
            r8 = r2
        L1f:
            r4 = 0
            if (r3 == 0) goto L2b
            com.google.android.gms.internal.ads.zzbqv r3 = r0.zzf
            boolean r3 = r3.zzd()
            if (r3 == 0) goto L2d
            r4 = r2
        L2b:
            r10 = r4
            goto L2f
        L2d:
            r10 = r4
            r4 = r2
        L2f:
            if (r4 == 0) goto L39
            com.google.android.gms.internal.ads.zzbqv r3 = r0.zzf
            float r3 = r3.zze()
        L37:
            r11 = r3
            goto L3b
        L39:
            r3 = 0
            goto L37
        L3b:
            com.google.android.gms.internal.ads.zzflq r3 = r0.zzc
            boolean r14 = r3.zzO
            r15 = 0
            r9 = 1
            r12 = -1
            r13 = r18
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            if (r20 == 0) goto L4c
            r20.zzb()
        L4c:
            com.google.android.gms.ads.internal.zzt.zzb()
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r4 = new com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel
            com.google.android.gms.internal.ads.zzdoo r1 = r1.zzj()
            int r5 = r3.zzQ
            r8 = -1
            if (r5 == r8) goto L5b
            goto L73
        L5b:
            com.google.android.gms.internal.ads.zzfmj r8 = r0.zze
            com.google.android.gms.ads.internal.client.zzx r8 = r8.zzk
            if (r8 == 0) goto L6c
            int r8 = r8.zza
            if (r8 != r2) goto L67
            r5 = 7
            goto L73
        L67:
            r9 = 2
            if (r8 != r9) goto L6c
            r5 = 6
            goto L73
        L6c:
            int r8 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r8 = "Error setting app open orientation; no targeting orientation available."
            com.google.android.gms.ads.internal.util.client.zzo.zzd(r8)
        L73:
            com.google.android.gms.ads.internal.util.client.VersionInfoParcel r8 = r0.zza
            java.lang.String r9 = r3.zzB
            com.google.android.gms.internal.ads.zzflv r10 = r3.zzs
            java.lang.String r11 = r10.zzb
            java.lang.String r12 = r10.zza
            com.google.android.gms.internal.ads.zzfmj r10 = r0.zze
            boolean r3 = r3.zzb()
            if (r3 == 0) goto L89
            com.google.android.gms.internal.ads.zzemc r3 = r0.zzh
        L87:
            r15 = r3
            goto L8b
        L89:
            r3 = 0
            goto L87
        L8b:
            java.lang.String r13 = r10.zzg
            java.lang.String r16 = r6.zzn()
            r3 = 0
            r10 = r7
            r7 = r5
            r5 = 0
            r14 = r4
            r4 = r1
            r1 = r2
            r2 = r14
            r14 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.google.android.gms.internal.ads.zzeaw r3 = r0.zzi
            r4 = r19
            com.google.android.gms.ads.internal.overlay.zzn.zza(r4, r2, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzenq.zza(boolean, android.content.Context, com.google.android.gms.internal.ads.zzdep):void");
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final zzflq zzb() {
        return this.zzc;
    }
}

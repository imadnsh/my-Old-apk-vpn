package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdyk {
    private final Map zza = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zza(java.lang.String r6, com.google.android.gms.internal.ads.zzfnh r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.Map r0 = r5.zza     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.containsKey(r6)     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto Lb
            monitor-exit(r5)
            return
        Lb:
            com.google.android.gms.internal.ads.zzdyj r0 = new com.google.android.gms.internal.ads.zzdyj     // Catch: java.lang.Throwable -> L17
            r1 = 0
            if (r7 != 0) goto L12
        L10:
            r2 = r1
            goto L19
        L12:
            com.google.android.gms.internal.ads.zzbyu r2 = r7.zzB()     // Catch: com.google.android.gms.internal.ads.zzfmq -> L10 java.lang.Throwable -> L17
            goto L19
        L17:
            r6 = move-exception
            goto L46
        L19:
            if (r7 != 0) goto L1c
            goto L20
        L1c:
            com.google.android.gms.internal.ads.zzbyu r1 = r7.zzC()     // Catch: java.lang.Throwable -> L17 com.google.android.gms.internal.ads.zzfmq -> L20
        L20:
            com.google.android.gms.internal.ads.zzbji r3 = com.google.android.gms.internal.ads.zzbjr.zzkZ     // Catch: java.lang.Throwable -> L17
            com.google.android.gms.internal.ads.zzbjp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L17
            java.lang.Object r3 = r4.zzd(r3)     // Catch: java.lang.Throwable -> L17
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L17
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L17
            r4 = 1
            if (r3 != 0) goto L34
            goto L3c
        L34:
            r3 = 0
            if (r7 != 0) goto L39
        L37:
            r4 = r3
            goto L3c
        L39:
            r7.zzn()     // Catch: java.lang.Throwable -> L17 com.google.android.gms.internal.ads.zzfmq -> L37
        L3c:
            r0.<init>(r6, r2, r1, r4)     // Catch: java.lang.Throwable -> L17
            java.util.Map r7 = r5.zza     // Catch: java.lang.Throwable -> L17
            r7.put(r6, r0)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r5)
            return
        L46:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L17
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdyk.zza(java.lang.String, com.google.android.gms.internal.ads.zzfnh):void");
    }

    public final synchronized void zzb(String str, zzbyf zzbyfVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdyj(str, zzbyfVar.zzf(), zzbyfVar.zzg(), true));
        } catch (Throwable unused) {
        }
    }

    public final synchronized zzdyj zzc(String str) {
        return (zzdyj) this.zza.get(str);
    }

    public final String zzd(String str) {
        zzbyu zzbyuVar;
        zzdyj zzc = zzc(str);
        return (zzc == null || (zzbyuVar = zzc.zzb) == null) ? "" : zzbyuVar.toString();
    }
}

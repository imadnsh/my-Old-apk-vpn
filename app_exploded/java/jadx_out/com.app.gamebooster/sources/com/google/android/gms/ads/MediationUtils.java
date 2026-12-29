package com.google.android.gms.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class MediationUtils {
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.ads.AdSize findClosestSize(android.content.Context r11, com.google.android.gms.ads.AdSize r12, java.util.List<com.google.android.gms.ads.AdSize> r13) {
        /*
            r0 = 0
            if (r13 == 0) goto Le7
            if (r12 != 0) goto L7
            goto Le7
        L7:
            boolean r1 = r12.zzc()
            if (r1 != 0) goto L36
            boolean r1 = r12.zzg()
            if (r1 != 0) goto L36
            android.content.res.Resources r1 = r11.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            int r2 = r12.getWidthInPixels(r11)
            float r2 = (float) r2
            float r2 = r2 / r1
            int r2 = java.lang.Math.round(r2)
            int r11 = r12.getHeightInPixels(r11)
            float r11 = (float) r11
            float r11 = r11 / r1
            int r11 = java.lang.Math.round(r11)
            com.google.android.gms.ads.AdSize r12 = new com.google.android.gms.ads.AdSize
            r12.<init>(r2, r11)
        L36:
            com.google.android.gms.internal.ads.zzbji r11 = com.google.android.gms.internal.ads.zzbjr.zzqv
            com.google.android.gms.internal.ads.zzbjp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r11 = r1.zzd(r11)
            java.lang.Float r11 = (java.lang.Float) r11
            float r11 = r11.floatValue()
            com.google.android.gms.internal.ads.zzbji r1 = com.google.android.gms.internal.ads.zzbjr.zzqw
            com.google.android.gms.internal.ads.zzbjp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzd(r1)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzjo
            com.google.android.gms.internal.ads.zzbjp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r3.zzd(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            com.google.android.gms.internal.ads.zzbji r3 = com.google.android.gms.internal.ads.zzbjr.zzjp
            com.google.android.gms.internal.ads.zzbjp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r3 = r4.zzd(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.util.Iterator r13 = r13.iterator()
        L7a:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto Le7
            java.lang.Object r4 = r13.next()
            com.google.android.gms.ads.AdSize r4 = (com.google.android.gms.ads.AdSize) r4
            if (r4 == 0) goto L7a
            int r5 = r12.getWidth()
            int r6 = r4.getWidth()
            int r7 = r12.getHeight()
            float r8 = (float) r5
            float r8 = r8 * r11
            float r9 = (float) r6
            int r10 = r4.getHeight()
            float r8 = r8 - r9
            r9 = 897988541(0x358637bd, float:1.0E-6)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 > 0) goto L7a
            if (r5 < r6) goto L7a
            boolean r5 = r12.zzg()
            if (r5 == 0) goto Lb6
            int r5 = r12.zzi()
            if (r2 > r6) goto L7a
            if (r3 > r10) goto L7a
            if (r5 < r10) goto L7a
            goto Lce
        Lb6:
            boolean r5 = r12.zzc()
            if (r5 == 0) goto Lc3
            int r5 = r12.zzf()
            if (r5 < r10) goto L7a
            goto Lce
        Lc3:
            float r5 = (float) r7
            float r5 = r5 * r1
            float r6 = (float) r10
            float r5 = r5 - r6
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 > 0) goto L7a
            if (r7 >= r10) goto Lce
            goto L7a
        Lce:
            if (r0 != 0) goto Ld1
            goto Le5
        Ld1:
            int r5 = r0.getWidth()
            int r6 = r0.getHeight()
            int r6 = r6 * r5
            int r5 = r4.getWidth()
            int r7 = r4.getHeight()
            int r7 = r7 * r5
            if (r6 > r7) goto L7a
        Le5:
            r0 = r4
            goto L7a
        Le7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.MediationUtils.findClosestSize(android.content.Context, com.google.android.gms.ads.AdSize, java.util.List):com.google.android.gms.ads.AdSize");
    }
}

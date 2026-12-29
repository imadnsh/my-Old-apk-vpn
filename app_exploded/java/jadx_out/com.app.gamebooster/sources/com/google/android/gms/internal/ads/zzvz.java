package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.List;
import p000.AbstractC14080yi0;
import p000.OX0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzvz {
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        List supportedPerformancePoints;
        Boolean bool;
        Boolean bool2;
        supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            int zzc = zzc(supportedPerformancePoints, OX0.m5242j(i, i2, (int) d));
            boolean z = true;
            if (zzc == 1) {
                bool = zzwa.zza;
                if (bool == null) {
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 < 37) {
                        int zzb = zzb(true);
                        if (i3 < 35) {
                            zzwa.zza = Boolean.valueOf(z);
                            bool2 = zzwa.zza;
                            if (bool2.booleanValue()) {
                            }
                        } else {
                            zzwa.zza = Boolean.valueOf(z);
                            bool2 = zzwa.zza;
                            if (bool2.booleanValue()) {
                            }
                        }
                    }
                    z = false;
                    zzwa.zza = Boolean.valueOf(z);
                    bool2 = zzwa.zza;
                    if (bool2.booleanValue()) {
                    }
                }
            }
            return zzc;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        r2 = r2.getSupportedPerformancePoints();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int zzb(boolean r4) {
        /*
            r0 = 0
            com.google.android.gms.internal.ads.zzt r1 = new com.google.android.gms.internal.ads.zzt     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            r1.<init>()     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            java.lang.String r2 = "video/avc"
            r1.zzo(r2)     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            com.google.android.gms.internal.ads.zzv r1 = r1.zzQ()     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            java.lang.String r2 = r1.zzp     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            if (r2 == 0) goto L53
            com.google.android.gms.internal.ads.zzwh r2 = com.google.android.gms.internal.ads.zzwh.zzb     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            java.util.List r4 = com.google.android.gms.internal.ads.zzwp.zzc(r2, r1, r4, r0)     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            r1 = r0
        L1a:
            int r2 = r4.size()     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            if (r1 >= r2) goto L53
            java.lang.Object r2 = r4.get(r1)     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            com.google.android.gms.internal.ads.zzvy r2 = (com.google.android.gms.internal.ads.zzvy) r2     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            android.media.MediaCodecInfo$CodecCapabilities r2 = r2.zzd     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            if (r2 == 0) goto L50
            java.lang.Object r2 = r4.get(r1)     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            com.google.android.gms.internal.ads.zzvy r2 = (com.google.android.gms.internal.ads.zzvy) r2     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            android.media.MediaCodecInfo$CodecCapabilities r2 = r2.zzd     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            android.media.MediaCodecInfo$VideoCapabilities r2 = r2.getVideoCapabilities()     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            if (r2 == 0) goto L50
            java.util.List r2 = p000.AbstractC14080yi0.m36180g(r2)     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            if (r2 == 0) goto L50
            boolean r3 = r2.isEmpty()     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            if (r3 != 0) goto L50
            p000.AbstractC14080yi0.m36181h()     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r4 = p000.AbstractC14080yi0.m36177d()     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            int r4 = zzc(r2, r4)     // Catch: com.google.android.gms.internal.ads.zzwj -> L53
            return r4
        L50:
            int r1 = r1 + 1
            goto L1a
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvz.zzb(boolean):int");
    }

    private static int zzc(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        boolean covers;
        for (int i = 0; i < list.size(); i++) {
            covers = AbstractC14080yi0.m36178e(list.get(i)).covers(performancePoint);
            if (covers) {
                return 2;
            }
        }
        return 1;
    }
}

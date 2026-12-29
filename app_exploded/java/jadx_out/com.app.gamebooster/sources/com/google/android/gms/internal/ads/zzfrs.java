package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfrs {
    public static boolean zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkp), str);
    }

    public static void zzb(ListenableFuture listenableFuture, zzfrj zzfrjVar) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzheh.zzs(zzhdy.zzw(listenableFuture), new zzfro(zzfrjVar), zzcgv.zzh);
        }
    }

    public static zzfpv zzc(final zzfrj zzfrjVar) {
        return new zzfpv() { // from class: com.google.android.gms.internal.ads.zzfrr
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final /* synthetic */ Object zza(Object obj) {
                if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
                    zzfrj.this.zza();
                }
                return obj;
            }
        };
    }

    public static void zzd(ListenableFuture listenableFuture, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        zzh(listenableFuture, zzfrtVar, zzfrjVar, false);
    }

    public static void zze(ListenableFuture listenableFuture, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        zzh(listenableFuture, zzfrtVar, zzfrjVar, true);
    }

    public static void zzf(ListenableFuture listenableFuture, zzfrt zzfrtVar, zzfrj zzfrjVar) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzheh.zzs(zzhdy.zzw(listenableFuture), new zzfrq(zzfrtVar, zzfrjVar), zzcgv.zzh);
        }
    }

    public static int zzg(zzfmj zzfmjVar) {
        int zzg = com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzg(zzfmjVar) - 1;
        return (zzg == 0 || zzg == 1) ? 7 : 23;
    }

    private static void zzh(ListenableFuture listenableFuture, zzfrt zzfrtVar, zzfrj zzfrjVar, boolean z) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzheh.zzs(zzhdy.zzw(listenableFuture), new zzfrp(zzfrtVar, zzfrjVar, z), zzcgv.zzh);
        }
    }
}

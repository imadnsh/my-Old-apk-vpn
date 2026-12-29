package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class zzcfe {
    static zzcfe zzi;

    public static synchronized zzcfe zzb(Context context) {
        synchronized (zzcfe.class) {
            try {
                zzcfe zzcfeVar = zzi;
                if (zzcfeVar != null) {
                    return zzcfeVar;
                }
                Context applicationContext = context.getApplicationContext();
                zzbjr.zza(applicationContext);
                com.google.android.gms.ads.internal.util.zzg zzp = com.google.android.gms.ads.internal.zzt.zzh().zzp();
                zzp.zza(applicationContext);
                zzcey zzceyVar = new zzcey(null);
                zzceyVar.zza(applicationContext);
                zzceyVar.zzb(com.google.android.gms.ads.internal.zzt.zzk());
                zzceyVar.zzc(zzp);
                zzceyVar.zzd(com.google.android.gms.ads.internal.zzt.zzD());
                zzcfe zze = zzceyVar.zze();
                zzi = zze;
                ((zzces) ((zzcez) zze).zzc.zzb()).zza();
                final zzcfj zzcfjVar = (zzcfj) ((zzcez) zzi).zzh.zzb();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbm)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zzc();
                    final Map zzx = com.google.android.gms.ads.internal.util.zzs.zzx((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbn));
                    Iterator it = zzx.keySet().iterator();
                    while (it.hasNext()) {
                        zzcfjVar.zzb((String) it.next());
                    }
                    zzcfjVar.zza(new zzcfh() { // from class: com.google.android.gms.internal.ads.zzcfi
                        @Override // com.google.android.gms.internal.ads.zzcfh
                        public final /* synthetic */ void zza(SharedPreferences sharedPreferences, String str, String str2) {
                            zzcfj.this.zzc(zzx, sharedPreferences, str, str2);
                        }
                    });
                }
                return zzi;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract zzcew zza();
}

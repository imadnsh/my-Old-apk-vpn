package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface zzfrj {
    static zzfrj zzn(Context context, int i) {
        boolean booleanValue;
        if (zzfrw.zza()) {
            int i2 = i - 2;
            if (i2 == 20 || i2 == 21) {
                booleanValue = ((Boolean) zzbll.zze.zze()).booleanValue();
            } else if (i2 != 110) {
                switch (i2) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        booleanValue = ((Boolean) zzbll.zzc.zze()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        booleanValue = ((Boolean) zzbll.zzd.zze()).booleanValue();
                        break;
                    case 5:
                        booleanValue = ((Boolean) zzbll.zzb.zze()).booleanValue();
                        break;
                }
            } else {
                booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkx)).booleanValue();
            }
            if (booleanValue) {
                return new zzfrl(context, i);
            }
        }
        return new zzfso();
    }

    static zzfrj zzo(Context context, int i, int i2, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        zzfrj zzn = zzn(context, i);
        if (zzn instanceof zzfrl) {
            zzn.zza();
            zzn.zzp(i2);
            zzn.zzf(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzd(zzmVar.zzm));
            String str = zzmVar.zzp;
            if (zzfrs.zza(str)) {
                zzn.zze(str);
            }
        }
        return zzn;
    }

    zzfrj zza();

    boolean zzb();

    zzfrj zzc();

    zzfrj zzd(boolean z);

    zzfrj zze(String str);

    zzfrj zzf(zzfry zzfryVar);

    zzfrj zzg(zzfma zzfmaVar);

    zzfrj zzh(com.google.android.gms.ads.internal.client.zze zzeVar);

    zzfrj zzi(String str);

    zzfrj zzj(Throwable th);

    zzfrj zzk(String str);

    boolean zzl();

    zzfrm zzm();

    zzfrj zzp(int i);
}

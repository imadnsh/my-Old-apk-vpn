package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziey extends zziek {
    public static final zziey zza = new zziey();

    private zziey() {
    }

    public final void zza(zzifc zzifcVar, zziee zzieeVar) throws IOException {
        if (zzieeVar == null || (zzieeVar instanceof zzief)) {
            zzifcVar.zzj();
            return;
        }
        if (zzieeVar instanceof zziei) {
            zziei zzg = zzieeVar.zzg();
            if (zzg.zzc()) {
                zzifcVar.zzi(zzg.zzh());
                return;
            } else if (zzg.zza()) {
                zzifcVar.zzh(zzg.zzb());
                return;
            } else {
                zzifcVar.zzg(zzg.zzd());
                return;
            }
        }
        if (zzieeVar instanceof zzied) {
            zzifcVar.zzb();
            Iterator it = zzieeVar.zzf().iterator();
            while (it.hasNext()) {
                zza(zzifcVar, (zziee) it.next());
            }
            zzifcVar.zzc();
            return;
        }
        if (!(zzieeVar instanceof zzieg)) {
            throw new IllegalArgumentException("Couldn't write ".concat(String.valueOf(zzieeVar.getClass())));
        }
        zzifcVar.zzd();
        for (Map.Entry entry : zzieeVar.zze().zzb()) {
            zzifcVar.zzf((String) entry.getKey());
            zza(zzifcVar, (zziee) entry.getValue());
        }
        zzifcVar.zze();
    }
}

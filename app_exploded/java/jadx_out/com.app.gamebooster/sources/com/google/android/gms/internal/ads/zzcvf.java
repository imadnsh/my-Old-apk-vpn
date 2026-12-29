package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzcvf implements zzbqs {
    final /* synthetic */ zzcvg zza;

    public zzcvf(zzcvg zzcvgVar) {
        Objects.requireNonNull(zzcvgVar);
        this.zza = zzcvgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        zzcvg zzcvgVar = this.zza;
        if (zzcvgVar.zze(map)) {
            zzcvgVar.zzf().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcve
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcvf.this.zza.zzg().zzm();
                }
            });
        }
    }
}

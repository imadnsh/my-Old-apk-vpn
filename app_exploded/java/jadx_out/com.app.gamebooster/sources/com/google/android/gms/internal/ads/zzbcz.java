package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbcz implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zzbda zza;

    public zzbcz(zzbda zzbdaVar) {
        Objects.requireNonNull(zzbdaVar);
        this.zza = zzbdaVar;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        if (z) {
            zzbda zzbdaVar = this.zza;
            zzbdaVar.zze(System.currentTimeMillis());
            zzbdaVar.zzh(true);
            return;
        }
        zzbda zzbdaVar2 = this.zza;
        long zzf = zzbdaVar2.zzf();
        long currentTimeMillis = System.currentTimeMillis();
        if (zzf > 0 && currentTimeMillis >= zzbdaVar2.zzf()) {
            zzbdaVar2.zzg(currentTimeMillis - zzbdaVar2.zzf());
        }
        zzbdaVar2.zzh(false);
    }
}

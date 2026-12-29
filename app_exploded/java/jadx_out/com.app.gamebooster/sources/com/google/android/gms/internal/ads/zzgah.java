package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgah {
    private final Context zza;
    private final Looper zzb;

    public zzgah(Context context, Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(String str) {
        zzgas zza = zzgau.zza();
        Context context = this.zza;
        zza.zza(context.getPackageName());
        zza.zzc(2);
        zzgaq zza2 = zzgar.zza();
        zza2.zzb(str);
        zza2.zza(zzgap.BLOCKED_REASON_BACKGROUND);
        zza.zzb(zza2);
        new zzgai(context, this.zzb, (zzgau) zza.zzbu()).zza();
    }
}

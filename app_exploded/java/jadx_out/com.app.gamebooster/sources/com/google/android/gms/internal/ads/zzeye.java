package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Strings;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzeye implements zzfdv {
    private final zzfip zza;

    public zzeye(zzfip zzfipVar) {
        this.zza = zzfipVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        zzfip zzfipVar = this.zza;
        if (zzfipVar == null) {
            return zzheh.zza(new zzeyd(null));
        }
        String zza = zzfipVar.zza();
        return Strings.isEmptyOrWhitespace(zza) ? zzheh.zza(new zzeyd(null)) : zzheh.zza(new zzeyd(zza));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 15;
    }
}

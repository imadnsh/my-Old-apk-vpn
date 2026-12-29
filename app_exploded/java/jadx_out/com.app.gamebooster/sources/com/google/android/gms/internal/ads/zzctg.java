package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import p000.C12934rg0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final /* synthetic */ class zzctg implements zzhdo {
    static final /* synthetic */ zzctg zza = new zzctg();

    private /* synthetic */ zzctg() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        Throwable th = (Throwable) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmi)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzj(th, "GetTopicsApiWithRecordObservationActionHandlerUnsampled");
        } else {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "GetTopicsApiWithRecordObservationActionHandler");
        }
        return zzheh.zza(new C12934rg0(zzgzb.zzi()));
    }
}

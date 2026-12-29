package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final /* synthetic */ class zzevz implements zzhdo {
    static final /* synthetic */ zzevz zza = new zzevz();

    private /* synthetic */ zzevz() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        return ((Throwable) obj) instanceof TimeoutException ? zzheh.zza(new zzewc(Integer.toString(17))) : zzheh.zza(new zzewc(null));
    }
}

package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final /* synthetic */ class zzexf implements zzhdo {
    static final /* synthetic */ zzexf zza = new zzexf();

    private /* synthetic */ zzexf() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return appSetIdInfo == null ? zzheh.zza(new zzexj(null, -1)) : zzheh.zza(new zzexj(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}

package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzffd implements zzhdo {
    static final /* synthetic */ zzffd zza = new zzffd();

    private /* synthetic */ zzffd() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return appSetIdInfo == null ? zzheh.zza(new zzfff(null, -1)) : zzheh.zza(new zzfff(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}

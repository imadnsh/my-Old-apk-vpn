package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import p000.C12934rg0;
import p000.C13902xc2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzfeo implements zzhdo {
    static final /* synthetic */ zzfeo zza = new zzfeo();

    private /* synthetic */ zzfeo() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final ListenableFuture zza(Object obj) {
        C12934rg0 c12934rg0 = (C12934rg0) obj;
        if (c12934rg0 == null) {
            return zzheh.zza(new zzfeq("", 1, null));
        }
        zziko zzc = zzikp.zzc();
        for (C13902xc2 c13902xc2 : c12934rg0.f56315a) {
            zzikm zzc2 = zzikn.zzc();
            zzc2.zza(c13902xc2.f60473c);
            zzc2.zzb(c13902xc2.f60472b);
            zzc2.zzc(c13902xc2.f60471a);
            zzc.zza((zzikn) zzc2.zzbu());
        }
        return zzheh.zza(new zzfeq(Base64.encodeToString(((zzikp) zzc.zzbu()).zzaN(), 1), 1, null));
    }
}

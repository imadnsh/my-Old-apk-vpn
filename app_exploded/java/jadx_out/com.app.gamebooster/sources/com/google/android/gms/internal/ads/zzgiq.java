package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final /* synthetic */ class zzgiq implements zzhdo {
    static final /* synthetic */ zzgiq zza = new zzgiq();

    private /* synthetic */ zzgiq() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        final zzgim zzgimVar = (zzgim) obj;
        return zzheh.zzk(zzgimVar.zzb(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgir
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                return zzgim.this;
            }
        }, zzhey.zza());
    }
}

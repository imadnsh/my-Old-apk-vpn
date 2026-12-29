package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.InterfaceC1218SG;
import p000.U20;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgea {
    public static final zzgdy zza(final ExecutorService executorService) {
        AbstractC10379bz0.m10865q(executorService, "executorService");
        return new zzgdy() { // from class: com.google.android.gms.internal.ads.zzgdz
            @Override // com.google.android.gms.internal.ads.zzgdy
            public final InterfaceC1218SG zza() {
                return AbstractC1676ZI.m8923b(new U20(executorService));
            }
        };
    }
}

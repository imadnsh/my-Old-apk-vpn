package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import p000.AbstractC12931rf0;
import p000.EnumC1490WT;
import p000.InterfaceC0245Di;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzvb extends zztf {
    private final zzafc zza;

    public zzvb(zzafc zzafcVar) {
        this.zza = zzafcVar;
    }

    @Override // com.google.android.gms.internal.measurement.zztf
    public final ListenableFuture zza(final IOException iOException, zztg zztgVar) {
        return !(iOException.getCause() instanceof zzaeh) ? AbstractC12931rf0.m33868c(iOException) : AbstractC12931rf0.m33866a(zztgVar.zza(AbstractC12931rf0.m33869d(this.zza)), IOException.class, new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzva
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                IOException iOException2 = iOException;
                iOException2.addSuppressed((IOException) obj);
                throw iOException2;
            }
        }, EnumC1490WT.f16950a);
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;
import p000.AbstractC12931rf0;
import p000.EnumC1490WT;
import p000.InterfaceC0245Di;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzus implements zzth {
    final /* synthetic */ zzut zza;

    public /* synthetic */ zzus(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzth
    public final ListenableFuture zza(final InterfaceC0245Di interfaceC0245Di, final Executor executor) {
        return zzuy.zza(AbstractC12931rf0.m33872g(AbstractC12931rf0.m33870e(this.zza.zzg().zza()), zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzur
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return zzus.this.zza.zzf().zzb(interfaceC0245Di, executor, null);
            }
        }), EnumC1490WT.f16950a));
    }
}

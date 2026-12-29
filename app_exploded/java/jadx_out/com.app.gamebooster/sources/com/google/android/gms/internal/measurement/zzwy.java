package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import p000.AbstractC10379bz0;
import p000.InterfaceC0245Di;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzwy implements InterfaceC0245Di {
    final /* synthetic */ zzws zza;
    final /* synthetic */ InterfaceC0245Di zzb;

    public zzwy(zzws zzwsVar, InterfaceC0245Di interfaceC0245Di) {
        this.zza = zzwsVar;
        this.zzb = interfaceC0245Di;
    }

    @Override // p000.InterfaceC0245Di
    public final ListenableFuture apply(Object obj) {
        zzws zzwsVar = this.zza;
        AbstractC10379bz0.m10862n(zzwsVar);
        zzws zzc = zzvy.zzc(zzvy.zzd(), zzwsVar);
        try {
            ListenableFuture apply = this.zzb.apply(obj);
            if (apply != null) {
                return apply;
            }
            throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
        } finally {
        }
    }

    public final String toString() {
        InterfaceC0245Di interfaceC0245Di = this.zzb;
        StringBuilder sb = new StringBuilder(interfaceC0245Di.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(interfaceC0245Di);
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }
}

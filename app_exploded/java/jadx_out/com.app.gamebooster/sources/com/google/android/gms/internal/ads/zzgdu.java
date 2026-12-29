package com.google.android.gms.internal.ads;

import android.content.Context;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.C0022AK;
import p000.InterfaceC13254te0;
import p000.W81;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgdu implements zzipf {
    private final zzipo zza;

    private zzgdu(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzgdu zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzgdu(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        final Context zza = ((zzcov) this.zza).zza();
        zzgdy zzc = zzcoz.zzc();
        AbstractC10379bz0.m10865q(zza, "context");
        AbstractC10379bz0.m10865q(zzc, "coroutineScopeProvider");
        C0022AK m7856k = W81.m7856k(zzgds.zza, null, null, zzc.zza(), new InterfaceC13254te0() { // from class: com.google.android.gms.internal.ads.zzgdt
            @Override // p000.InterfaceC13254te0
            public final /* synthetic */ Object invoke() {
                return AbstractC12586pY0.m33285m(zza, "ad_quality_data.pb");
            }
        }, 6);
        zzipn.zzb(m7856k);
        return m7856k;
    }
}

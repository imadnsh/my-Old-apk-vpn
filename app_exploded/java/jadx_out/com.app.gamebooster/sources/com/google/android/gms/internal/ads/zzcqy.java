package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqy implements zzeit {
    private final zzcqc zza;
    private Context zzb;

    public /* synthetic */ zzcqy(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeit
    public final zzeiu zza() {
        zzipn.zzc(this.zzb, Context.class);
        return new zzcqz(this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzeit
    public final /* bridge */ /* synthetic */ zzeit zzb(Context context) {
        this.zzb = context;
        return this;
    }
}

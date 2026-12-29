package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcql implements zzfif {
    private final zzcqc zza;
    private Context zzb;
    private String zzc;
    private com.google.android.gms.ads.internal.client.zzr zzd;

    public /* synthetic */ zzcql(zzcqc zzcqcVar, byte[] bArr) {
        this.zza = zzcqcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfif
    public final zzfig zza() {
        zzipn.zzc(this.zzb, Context.class);
        zzipn.zzc(this.zzc, String.class);
        zzipn.zzc(this.zzd, com.google.android.gms.ads.internal.client.zzr.class);
        return new zzcqm(this.zza, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzfif
    public final /* bridge */ /* synthetic */ zzfif zzb(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        zzrVar.getClass();
        this.zzd = zzrVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfif
    public final /* bridge */ /* synthetic */ zzfif zzc(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfif
    public final /* bridge */ /* synthetic */ zzfif zzd(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}

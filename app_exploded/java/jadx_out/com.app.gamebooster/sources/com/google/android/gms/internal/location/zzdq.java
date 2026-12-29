package com.google.android.gms.internal.location;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzdq extends zzdo {
    private final zzds zza;

    public zzdq(zzds zzdsVar, int i) {
        super(zzdsVar.size(), i);
        this.zza = zzdsVar;
    }

    @Override // com.google.android.gms.internal.location.zzdo
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}

package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfiz implements zzgvq {
    final /* synthetic */ zzfjd zza;

    public zzfiz(zzfjd zzfjdVar) {
        Objects.requireNonNull(zzfjdVar);
        this.zza = zzfjdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgvq
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzg("", (zzeic) obj);
        com.google.android.gms.ads.internal.util.zze.zza("Failed to get a cache key, reverting to legacy flow.");
        zzfjd zzfjdVar = this.zza;
        zzfjdVar.zzd(new zzfjb(null, zzfjdVar.zzb(), null));
        return zzfjdVar.zzc();
    }
}

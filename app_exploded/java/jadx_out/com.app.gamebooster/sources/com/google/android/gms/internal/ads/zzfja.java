package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfja implements zzgvq {
    final /* synthetic */ zzfjd zza;

    public zzfja(zzfjd zzfjdVar) {
        Objects.requireNonNull(zzfjdVar);
        this.zza = zzfjdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgvq
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzcch zzcchVar = (zzcch) obj;
        zzfjb zzfjbVar = new zzfjb(zzcchVar, new zzfok(zzcchVar.zzj), null);
        zzfjd zzfjdVar = this.zza;
        zzfjdVar.zzd(zzfjbVar);
        return zzfjdVar.zzc();
    }
}

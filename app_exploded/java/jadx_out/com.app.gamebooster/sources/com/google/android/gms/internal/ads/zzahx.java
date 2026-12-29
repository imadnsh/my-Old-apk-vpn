package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzahx extends zzahd {
    final /* synthetic */ zzahr zza;
    final /* synthetic */ zzahy zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzahx(zzahy zzahyVar, zzahr zzahrVar, zzahr zzahrVar2) {
        super(zzahrVar);
        this.zza = zzahrVar2;
        Objects.requireNonNull(zzahyVar);
        this.zzb = zzahyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzahd, com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        zzahp zzc = this.zza.zzc(j);
        zzahs zzahsVar = zzc.zza;
        long j2 = zzahsVar.zzb;
        zzahy zzahyVar = this.zzb;
        zzahs zzahsVar2 = new zzahs(j2, zzahyVar.zza() + zzahsVar.zzc);
        zzahs zzahsVar3 = zzc.zzb;
        return new zzahp(zzahsVar2, new zzahs(zzahsVar3.zzb, zzahyVar.zza() + zzahsVar3.zzc));
    }
}

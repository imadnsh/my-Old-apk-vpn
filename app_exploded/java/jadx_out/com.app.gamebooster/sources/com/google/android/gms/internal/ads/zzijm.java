package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzijm extends zzijk {
    public static final void zzi(zzijl zzijlVar, int i, long j) {
        zzijlVar.zzk(i << 3, Long.valueOf(j));
    }

    public static final zzijl zzj(Object obj) {
        zzihc zzihcVar = (zzihc) obj;
        zzijl zzijlVar = zzihcVar.zzt;
        if (zzijlVar != zzijl.zza()) {
            return zzijlVar;
        }
        zzijl zzb = zzijl.zzb();
        zzihcVar.zzt = zzb;
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zza(Object obj, int i, long j) {
        zzi((zzijl) obj, i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zzb(Object obj, int i, int i2) {
        ((zzijl) obj).zzk((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zzc(Object obj, int i, long j) {
        ((zzijl) obj).zzk((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* synthetic */ void zzd(Object obj, int i, zzifx zzifxVar) {
        ((zzijl) obj).zzk((i << 3) | 2, zzifxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i, Object obj2) {
        ((zzijl) obj).zzk((i << 3) | 3, (zzijl) obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* synthetic */ Object zzf() {
        return zzijl.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzijk
    public final /* synthetic */ Object zzg(Object obj) {
        zzijl zzijlVar = (zzijl) obj;
        zzijlVar.zzd();
        return zzijlVar;
    }
}

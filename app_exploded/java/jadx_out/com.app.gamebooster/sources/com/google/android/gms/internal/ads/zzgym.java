package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgym extends zzgyo {
    public zzgym() {
        super(null);
    }

    public static final zzgyo zzf(int i) {
        zzgyo zzgyoVar;
        zzgyo zzgyoVar2;
        zzgyo zzgyoVar3;
        if (i < 0) {
            zzgyoVar3 = zzgyo.zzb;
            return zzgyoVar3;
        }
        if (i > 0) {
            zzgyoVar2 = zzgyo.zzc;
            return zzgyoVar2;
        }
        zzgyoVar = zzgyo.zza;
        return zzgyoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zza(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zzb(int i, int i2) {
        return zzf(Integer.compare(i, i2));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zzc(boolean z, boolean z2) {
        return zzf(Boolean.compare(z2, z));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zzd(boolean z, boolean z2) {
        return zzf(Boolean.compare(z, z2));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final int zze() {
        return 0;
    }
}

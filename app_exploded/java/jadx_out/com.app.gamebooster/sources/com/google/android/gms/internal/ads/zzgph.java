package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgph {
    private final zzavu zza;
    private final long zzb;
    private final long zzc;
    private final String zzd;

    private zzgph(zzavu zzavuVar, long j, long j2, String str) {
        this.zza = zzavuVar;
        this.zzb = j;
        this.zzc = j2;
        this.zzd = str;
    }

    public static /* synthetic */ zzgph zza(zzavu zzavuVar, byte[] bArr, boolean z) {
        zzavuVar.zza();
        zzavuVar.zzb(bArr);
        List list = (List) zzavuVar.zzc(Optional.empty());
        long longValue = ((Long) list.get(0)).longValue();
        long longValue2 = ((Long) list.get(1)).longValue();
        long longValue3 = ((Long) list.get(2)).longValue();
        zzavuVar.zzd(longValue, Optional.empty());
        String zza = zzggv.zza(zzavx.zza(), false);
        int length = zza.length();
        String str = true != z ? "" : "-s";
        return new zzgph(zzavuVar, longValue2, longValue3, GD0.m2530l("3.960507516.", zza, new StringBuilder(str.length() + length + 12), str));
    }

    public final /* synthetic */ String zzb(Map map) {
        return zzggv.zza((byte[]) this.zza.zzd(this.zzb, Optional.of(map)), true);
    }

    public final /* synthetic */ void zzc(Map map) {
        this.zza.zzd(this.zzc, Optional.of(map));
    }

    public final /* synthetic */ String zzd() {
        return this.zzd;
    }
}

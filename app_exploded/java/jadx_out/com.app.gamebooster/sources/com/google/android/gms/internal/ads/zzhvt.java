package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhvt extends zzihc implements zziij {
    private static final zzhvt zzc;
    private int zza;
    private zziho zzb = zzihc.zzbN();

    static {
        zzhvt zzhvtVar = new zzhvt();
        zzc = zzhvtVar;
        zzihc.zzbv(zzhvt.class, zzhvtVar);
    }

    private zzhvt() {
    }

    public static zzhvq zza() {
        return (zzhvq) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(int i) {
        this.zza = i;
    }

    public final /* synthetic */ void zzc(zzhvs zzhvsVar) {
        Objects.requireNonNull(zzhvsVar);
        zziho zzihoVar = this.zzb;
        if (!zzihoVar.zza()) {
            this.zzb = zzihc.zzbO(zzihoVar);
        }
        this.zzb.add(zzhvsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", zzhvs.class});
        }
        if (ordinal == 3) {
            return new zzhvt();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvq(bArr);
    }
}

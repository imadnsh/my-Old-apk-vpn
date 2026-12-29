package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzilb extends zzihc implements zziij {
    private static final zzilb zzc;
    private int zza;
    private String zzb = "";

    static {
        zzilb zzilbVar = new zzilb();
        zzc = zzilbVar;
        zzihc.zzbv(zzilb.class, zzilbVar);
    }

    private zzilb() {
    }

    public static zzila zzc() {
        return (zzila) zzc.zzbn();
    }

    public final /* synthetic */ void zzd(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzilb();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzila(bArr);
    }
}

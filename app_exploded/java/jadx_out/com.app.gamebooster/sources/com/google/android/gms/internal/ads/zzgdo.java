package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgdo extends zzigw implements zziij {
    private zzgdo() {
        throw null;
    }

    public final zzgdo zza(String str) {
        Objects.requireNonNull(str);
        zzbg();
        ((zzgdp) this.zza).zze().remove(str);
        return this;
    }

    public final Map zzb() {
        return Collections.unmodifiableMap(((zzgdp) this.zza).zzb());
    }

    public final zzgdo zzc(String str, zzgdm zzgdmVar) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(zzgdmVar);
        zzbg();
        ((zzgdp) this.zza).zze().put(str, zzgdmVar);
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ zzgdo(byte[] r1) {
        /*
            r0 = this;
            com.google.android.gms.internal.ads.zzgdp r1 = com.google.android.gms.internal.ads.zzgdp.zzg()
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgdo.<init>(byte[]):void");
    }
}

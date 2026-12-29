package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgx {
    public final int zza;
    public final ByteBuffer zzb;

    private zzgx(int i, ByteBuffer byteBuffer) {
        this.zza = i;
        this.zzb = byteBuffer;
    }

    public static zzgx zza(zzgz zzgzVar) {
        int zzd;
        zzgvz.zza(zzgzVar.zza == 5);
        ByteBuffer asReadOnlyBuffer = zzgzVar.zzb.asReadOnlyBuffer();
        zzd = zzhb.zzd(asReadOnlyBuffer);
        return new zzgx(zzd, asReadOnlyBuffer);
    }
}

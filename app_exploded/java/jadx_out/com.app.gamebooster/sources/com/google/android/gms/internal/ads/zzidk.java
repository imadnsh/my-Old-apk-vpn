package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzidk implements zzhsw {
    public static zzhsw zzb(zzhsu zzhsuVar) throws GeneralSecurityException {
        zzhsw zzb = zzhta.zzb(zzhsuVar);
        try {
            return new zzidj(zzb, zzhtb.zzb(zzhsuVar), null);
        } catch (GeneralSecurityException unused) {
            return zzb;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhsw
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        throw null;
    }
}

package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzawc implements zzawb {
    @Override // com.google.android.gms.internal.ads.zzawb
    public final byte zza(zzawn zzawnVar, int i) {
        return zzawnVar.zzb(i);
    }

    @Override // com.google.android.gms.internal.ads.zzawb
    public final zzawn zzb(zzawn zzawnVar, int i, int i2) {
        byte[] bArr;
        int length;
        if (i < 0 || i > i2 || i2 > (length = (bArr = zzawnVar.zza).length) || i > i2 || i2 > length) {
            throw new IndexOutOfBoundsException();
        }
        return new zzawn(zzawn.zzh(bArr, i, i2 - i));
    }

    @Override // com.google.android.gms.internal.ads.zzawb
    public final zzawb zzc() {
        return new zzawc();
    }
}

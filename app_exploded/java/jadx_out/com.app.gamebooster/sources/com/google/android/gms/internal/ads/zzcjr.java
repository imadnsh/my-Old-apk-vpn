package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcjr extends zzavh {
    static final zzcjr zzb = new zzcjr();

    @Override // com.google.android.gms.internal.ads.zzavh
    public final zzavl zza(String str, byte[] bArr, String str2) {
        return "moov".equals(str) ? new zzavn() : "mvhd".equals(str) ? new zzavo() : new zzavp(str);
    }
}

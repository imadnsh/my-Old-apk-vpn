package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzghq implements zzghv {
    private final byte[] zza;

    public zzghq(byte[] bArr) {
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzghv
    public final /* synthetic */ void zza(Object obj, OutputStream outputStream) throws IOException {
        outputStream.write((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzghv
    public final /* bridge */ /* synthetic */ Object zzb(InputStream inputStream) {
        try {
            return zzhca.zza(inputStream);
        } catch (IOException e) {
            throw new zzghr("Cannot read bytes.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzghv
    public final /* synthetic */ Object zzc() {
        return this.zza;
    }
}

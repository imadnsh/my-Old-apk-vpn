package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.zip.DataFormatException;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzmr extends InputStream {
    final /* synthetic */ zzmu zza;

    public zzmr(zzmu zzmuVar) {
        Objects.requireNonNull(zzmuVar);
        this.zza = zzmuVar;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            zzmu zzmuVar = this.zza;
            int inflate = zzmuVar.zzd().inflate(bArr, i, i2);
            if (inflate > 0) {
                return inflate;
            }
            if (i2 == 0) {
                return 0;
            }
            if (zzmuVar.zzd().getRemaining() == 0) {
                return -1;
            }
            int remaining = this.zza.zzd().getRemaining();
            throw new IOException(AbstractC9327Mm1.m4804k(i2, remaining, "Read no bytes (requested up to ", ") but did not reach end of stream, had ", new StringBuilder(String.valueOf(i2).length() + 70 + String.valueOf(remaining).length())));
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }
}

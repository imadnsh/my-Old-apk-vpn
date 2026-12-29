package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
abstract class zzhml {
    int[] zza;
    private final int zzb;

    public zzhml(byte[] bArr, int i) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.zza = zzhmj.zzd(bArr);
        this.zzb = i;
    }

    public abstract int[] zza(int[] iArr, int i);

    public abstract int zzb();

    public final byte[] zzc(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
        if (bArr.length != zzb()) {
            int zzb = zzb();
            throw new GeneralSecurityException(AbstractC13186t92.m34591i(zzb, "The nonce length (in bytes) must be ", new StringBuilder(String.valueOf(zzb).length() + 36)));
        }
        int remaining = byteBuffer.remaining();
        int i = remaining / 64;
        for (int i2 = 0; i2 < i + 1; i2++) {
            ByteBuffer zzd = zzd(bArr, this.zzb + i2);
            if (i2 == i) {
                zzicj.zzc(allocate, byteBuffer, zzd, remaining % 64);
            } else {
                zzicj.zzc(allocate, byteBuffer, zzd, 64);
            }
        }
        return allocate.array();
    }

    public final ByteBuffer zzd(byte[] bArr, int i) {
        int[] zza = zza(zzhmj.zzd(bArr), i);
        int[] iArr = (int[]) zza.clone();
        zzhmj.zzb(iArr);
        for (int i2 = 0; i2 < 16; i2++) {
            zza[i2] = zza[i2] + iArr[i2];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(zza, 0, 16);
        return order;
    }
}

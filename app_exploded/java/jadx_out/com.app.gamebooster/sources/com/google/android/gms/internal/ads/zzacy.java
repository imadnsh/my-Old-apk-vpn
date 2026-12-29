package com.google.android.gms.internal.ads;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzacy {
    public static void zza(ByteBuffer byteBuffer) {
        zzc(byteBuffer, false);
    }

    public static void zzb(ByteBuffer byteBuffer) {
        zzc(byteBuffer, true);
    }

    private static void zzc(ByteBuffer byteBuffer, boolean z) {
        for (zzgz zzgzVar : zzhb.zza(byteBuffer.asReadOnlyBuffer())) {
            if (zzgzVar.zza == 5) {
                try {
                    zzgx zza = zzgx.zza(zzgzVar);
                    if (zza.zza == 4) {
                        if (z) {
                            ByteBuffer byteBuffer2 = zza.zzb;
                            int i = zzdr.zza;
                            if (!zzdr.zzi(byteBuffer2, byteBuffer2.position(), byteBuffer2.limit())) {
                            }
                        }
                        byteBuffer.put(zzgzVar.zzb.position(), (byte) 31);
                    }
                } catch (BufferUnderflowException unused) {
                }
            }
        }
    }
}

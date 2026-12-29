package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzacz {
    private final ByteBuffer zza = ByteBuffer.allocateDirect(500);
    private zzha zzb;

    private final void zzd(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (((zzgz) list.get(i)).zza == 1) {
                this.zzb = zzha.zza((zzgz) list.get(i));
            }
        }
    }

    private final void zze() {
        ByteBuffer byteBuffer = this.zza;
        byteBuffer.position(byteBuffer.limit());
    }

    public final int zza(ByteBuffer byteBuffer, boolean z) {
        ByteBuffer byteBuffer2 = this.zza;
        if (byteBuffer2.hasRemaining()) {
            zzd(zzhb.zza(byteBuffer2));
            zze();
        }
        List zza = zzhb.zza(byteBuffer);
        zzd(zza);
        int size = zza.size() - 1;
        int i = 0;
        while (size >= 0) {
            zzgz zzgzVar = (zzgz) zza.get(size);
            int i2 = zzgzVar.zza;
            if (i2 != 2 && i2 != 15) {
                if (i2 == 3) {
                    if (!z) {
                        break;
                    }
                    i2 = 3;
                }
                if (i2 != 6) {
                    if (i2 != 3) {
                        break;
                    }
                }
                zzha zzhaVar = this.zzb;
                if (zzhaVar == null) {
                    break;
                }
                zzgw zzb = zzgw.zzb(zzhaVar, zzgzVar);
                if (zzb == null) {
                    break;
                }
                if (zzb.zza()) {
                    break;
                }
            }
            if (((zzgz) zza.get(size)).zza == 6 || ((zzgz) zza.get(size)).zza == 3) {
                i++;
            }
            size--;
        }
        return (i > 1 || size + 1 >= 8) ? byteBuffer.limit() : size >= 0 ? ((zzgz) zza.get(size)).zzb.limit() : byteBuffer.position();
    }

    public final void zzb(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, position + 500));
        ByteBuffer byteBuffer2 = this.zza;
        byteBuffer2.clear();
        byteBuffer2.put(byteBuffer);
        byteBuffer2.flip();
        byteBuffer.position(position);
        byteBuffer.limit(limit);
    }

    public final void zzc() {
        this.zzb = null;
        zze();
    }
}

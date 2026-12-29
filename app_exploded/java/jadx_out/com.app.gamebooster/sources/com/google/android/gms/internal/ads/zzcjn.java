package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcjn {
    private long zza;

    public final long zza(ByteBuffer byteBuffer) {
        zzavo zzavoVar;
        zzavn zzavnVar;
        long j = this.zza;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.flip();
            Iterator it = new zzavj(new zzcjm(duplicate), zzcjr.zzb).zzc().iterator();
            while (true) {
                zzavoVar = null;
                if (!it.hasNext()) {
                    zzavnVar = null;
                    break;
                }
                zzavl zzavlVar = (zzavl) it.next();
                if (zzavlVar instanceof zzavn) {
                    zzavnVar = (zzavn) zzavlVar;
                    break;
                }
            }
            Iterator it2 = zzavnVar.zzc().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                zzavl zzavlVar2 = (zzavl) it2.next();
                if (zzavlVar2 instanceof zzavo) {
                    zzavoVar = (zzavo) zzavlVar2;
                    break;
                }
            }
            long zzd = (zzavoVar.zzd() * 1000) / zzavoVar.zzc();
            this.zza = zzd;
            return zzd;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}

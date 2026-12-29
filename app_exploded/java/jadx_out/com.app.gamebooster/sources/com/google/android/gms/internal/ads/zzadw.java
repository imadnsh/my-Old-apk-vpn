package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzadw extends Surface {
    private static int zzb;
    private static boolean zzc;
    public final boolean zza;
    private final zzadv zzd;
    private boolean zze;

    public /* synthetic */ zzadw(zzadv zzadvVar, SurfaceTexture surfaceTexture, boolean z, byte[] bArr) {
        super(surfaceTexture);
        this.zzd = zzadvVar;
        this.zza = z;
    }

    public static synchronized boolean zza(Context context) {
        int i;
        int i2;
        synchronized (zzadw.class) {
            if (!zzc) {
                try {
                } catch (zzdx e) {
                    zzeh.zze("PlaceholderSurface", "Failed to determine secure mode due to GL error: ".concat(String.valueOf(e.getMessage())));
                }
                if (zzdy.zza(context)) {
                    i = zzdy.zzb() ? 1 : 2;
                    zzb = i;
                    zzc = true;
                }
                i = 0;
                zzb = i;
                zzc = true;
            }
            i2 = zzb;
        }
        return i2 != 0;
    }

    public static zzadw zzb(Context context, boolean z) {
        boolean z2 = true;
        if (z && !zza(context)) {
            z2 = false;
        }
        zzgvz.zzh(z2);
        return new zzadv().zza(z ? zzb : 0);
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        zzadv zzadvVar = this.zzd;
        synchronized (zzadvVar) {
            try {
                if (!this.zze) {
                    zzadvVar.zzb();
                    this.zze = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

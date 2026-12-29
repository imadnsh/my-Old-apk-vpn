package com.google.android.gms.internal.measurement;

import java.io.InputStream;
import p000.AbstractC10379bz0;
import p000.AbstractC8978Ga2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzna implements zzrt {
    private final boolean zza;

    public zzna(boolean z) {
        this.zza = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzrt
    public final /* bridge */ /* synthetic */ Object zza(zzrs zzrsVar) {
        zznd zzb;
        AbstractC10379bz0.m10865q(zzrsVar, "openContext");
        InputStream zzc = zzst.zzc(zzrsVar);
        try {
            int i = 4096;
            if (this.zza) {
                if (zzc instanceof zzsf) {
                    long length = ((zzsf) zzc).zza().length();
                    if (length == 0) {
                        i = 512;
                    } else if (length < 4096) {
                        i = (int) length;
                    }
                }
                zzb = zznd.zzb(zzacv.zzM(zzc, i), true);
                AbstractC10379bz0.m10864p(zzb, "parseFrom(...)");
            } else {
                zzb = zznd.zzb(zzacv.zzM(zzc, 4096), false);
                AbstractC10379bz0.m10864p(zzb, "parseFrom(...)");
            }
            AbstractC8978Ga2.m2713q(zzc, null);
            return zzb;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8978Ga2.m2713q(zzc, th);
                throw th2;
            }
        }
    }
}

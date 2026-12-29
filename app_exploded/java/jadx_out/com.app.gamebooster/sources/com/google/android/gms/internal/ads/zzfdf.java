package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfdf implements zzfdv {
    private final zzcfd zza;
    private final zzher zzb;
    private final Context zzc;

    public zzfdf(zzcfd zzcfdVar, zzher zzherVar, Context context) {
        this.zza = zzcfdVar;
        this.zzb = zzherVar;
        this.zzc = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfde
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzfdf.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 34;
    }

    public final /* synthetic */ zzfdg zzc() {
        zzcfd zzcfdVar = this.zza;
        Context context = this.zzc;
        if (!zzcfdVar.zzb(context)) {
            return new zzfdg(null, null, null, null, null);
        }
        String zzi = zzcfdVar.zzi(context);
        String str = zzi == null ? "" : zzi;
        String zzj = zzcfdVar.zzj(context);
        String str2 = zzj == null ? "" : zzj;
        String zzk = zzcfdVar.zzk(context);
        String str3 = zzk == null ? "" : zzk;
        String str4 = true != zzcfdVar.zzb(context) ? null : "fa";
        return new zzfdg(str, str2, str3, str4 == null ? "" : str4, "TIME_OUT".equals(str2) ? (Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbc) : null);
    }
}

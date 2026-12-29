package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzevw implements zzfdv {
    private final zzher zza;
    private final zzfmj zzb;

    public zzevw(zzher zzherVar, zzfmj zzfmjVar, zzfmz zzfmzVar) {
        this.zza = zzherVar;
        this.zzb = zzfmjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzevv
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzevw.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 5;
    }

    public final /* synthetic */ zzevx zzc() {
        List asList;
        String str = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzil)).booleanValue()) {
            String zzc = com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(this.zzb.zzd);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzin)).booleanValue()) {
                asList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzio)).split(","));
            } else {
                asList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzim)).split(","));
            }
            if (asList.contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(zzc))) {
                str = zzfmz.zza();
            }
        }
        return new zzevx(str);
    }
}

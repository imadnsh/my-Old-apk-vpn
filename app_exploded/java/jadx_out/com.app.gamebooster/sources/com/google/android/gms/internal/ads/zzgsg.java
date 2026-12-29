package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgsg implements zzgrr, zzghy {
    private final Context zza;
    private final ExecutorService zzb;
    private NetworkCapabilities zzc = null;
    private Network zzd = null;

    public zzgsg(Context context, ExecutorService executorService) {
        this.zza = context;
        this.zzb = executorService;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final ListenableFuture zza() {
        return zzheh.zze(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgsg.this.zze();
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzb(Map map) {
        NetworkCapabilities networkCapabilities;
        long j;
        synchronized (this) {
            networkCapabilities = this.zzc;
        }
        map.put("ntc", networkCapabilities);
        synchronized (this) {
            try {
                NetworkCapabilities networkCapabilities2 = this.zzc;
                if (networkCapabilities2 != null) {
                    if (networkCapabilities2.hasTransport(4)) {
                        j = 2;
                    } else if (this.zzc.hasTransport(1)) {
                        j = 1;
                    } else if (this.zzc.hasTransport(0)) {
                        j = 0;
                    }
                }
                j = -1;
            } finally {
            }
        }
        map.put("nt", Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzc(Map map, Context context, View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzd(Map map) {
    }

    public final /* synthetic */ void zze() {
        zzgse zzgseVar = new zzgse(this);
        try {
            Object systemService = this.zza.getSystemService("connectivity");
            if (systemService == null) {
                throw null;
            }
            ((ConnectivityManager) systemService).registerDefaultNetworkCallback(zzgseVar);
        } catch (Throwable unused) {
        }
    }

    public final /* synthetic */ void zzf(NetworkCapabilities networkCapabilities) {
        this.zzc = networkCapabilities;
    }

    public final /* synthetic */ Network zzg() {
        return this.zzd;
    }

    public final /* synthetic */ void zzh(Network network) {
        this.zzd = network;
    }
}

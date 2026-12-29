package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzegg implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzegg(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzegg zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzegg(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        zzfqv zzfqvVar = (zzfqv) this.zza.zzb();
        final CookieManager zza = com.google.android.gms.ads.internal.zzt.zzf().zza((Context) this.zzb.zzb());
        zzfqp zzfqpVar = zzfqp.WEBVIEW_COOKIE;
        Objects.requireNonNull(zzfqvVar);
        return zzfqg.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzegb
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                CookieManager cookieManager = zza;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbH));
            }
        }, zzfqpVar, zzfqvVar).zzh(1L, TimeUnit.SECONDS).zzf(Exception.class, zzefy.zza).zzi();
    }
}

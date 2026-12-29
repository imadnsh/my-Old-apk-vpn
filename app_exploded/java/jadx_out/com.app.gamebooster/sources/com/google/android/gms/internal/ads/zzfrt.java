package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.AdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfrt implements Runnable {
    private final zzfrw zzb;
    private String zzc;
    private String zze;
    private zzfma zzf;
    private com.google.android.gms.ads.internal.client.zze zzg;
    private Future zzh;
    private final List zza = new ArrayList();
    private int zzi = 2;
    private zzfry zzd = zzfry.SCAR_REQUEST_TYPE_UNSPECIFIED;

    public zzfrt(zzfrw zzfrwVar) {
        this.zzb = zzfrwVar;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        zzh();
    }

    public final synchronized zzfrt zza(zzfrj zzfrjVar) {
        try {
            if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
                List list = this.zza;
                zzfrjVar.zzc();
                list.add(zzfrjVar);
                Future future = this.zzh;
                if (future != null) {
                    future.cancel(false);
                }
                this.zzh = zzcgv.zzd.schedule(this, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzko)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final synchronized zzfrt zzb(ArrayList arrayList) {
        try {
            if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
                if (!arrayList.contains("banner") && !arrayList.contains(AdFormat.BANNER.name())) {
                    if (!arrayList.contains("interstitial") && !arrayList.contains(AdFormat.INTERSTITIAL.name())) {
                        if (!arrayList.contains("native") && !arrayList.contains(AdFormat.NATIVE.name())) {
                            if (!arrayList.contains("rewarded") && !arrayList.contains(AdFormat.REWARDED.name())) {
                                if (arrayList.contains("app_open_ad")) {
                                    this.zzi = 7;
                                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains(AdFormat.REWARDED_INTERSTITIAL.name())) {
                                    this.zzi = 6;
                                }
                            }
                            this.zzi = 5;
                        }
                        this.zzi = 8;
                    }
                    this.zzi = 4;
                }
                this.zzi = 3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final synchronized zzfrt zzc(String str) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue() && zzfrs.zza(str)) {
            this.zzc = str;
        }
        return this;
    }

    public final synchronized zzfrt zzd(Bundle bundle) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            this.zzd = com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzd(bundle);
        }
        return this;
    }

    public final synchronized zzfrt zze(zzfma zzfmaVar) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            this.zzf = zzfmaVar;
        }
        return this;
    }

    public final synchronized zzfrt zzf(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            this.zzg = zzeVar;
        }
        return this;
    }

    public final synchronized zzfrt zzg(String str) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            this.zze = str;
        }
        return this;
    }

    public final synchronized void zzh() {
        try {
            if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
                Future future = this.zzh;
                if (future != null) {
                    future.cancel(false);
                }
                List<zzfrj> list = this.zza;
                for (zzfrj zzfrjVar : list) {
                    int i = this.zzi;
                    if (i != 2) {
                        zzfrjVar.zzp(i);
                    }
                    if (!TextUtils.isEmpty(this.zzc)) {
                        zzfrjVar.zze(this.zzc);
                    }
                    if (!TextUtils.isEmpty(this.zze) && !zzfrjVar.zzl()) {
                        zzfrjVar.zzi(this.zze);
                    }
                    zzfma zzfmaVar = this.zzf;
                    if (zzfmaVar != null) {
                        zzfrjVar.zzg(zzfmaVar);
                    } else {
                        com.google.android.gms.ads.internal.client.zze zzeVar = this.zzg;
                        if (zzeVar != null) {
                            zzfrjVar.zzh(zzeVar);
                        }
                    }
                    zzfrjVar.zzf(this.zzd);
                    this.zzb.zzb(zzfrjVar.zzm());
                }
                list.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized zzfrt zzi(int i) {
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            this.zzi = i;
        }
        return this;
    }
}

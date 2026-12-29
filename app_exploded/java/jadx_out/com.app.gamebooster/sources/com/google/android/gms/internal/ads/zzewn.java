package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzewn implements zzfdv {
    private final zzher zza;
    private final zzdyn zzb;
    private final zzedh zzc;
    private final zzewp zzd;

    public zzewn(zzher zzherVar, zzdyn zzdynVar, zzedh zzedhVar, zzewp zzewpVar) {
        this.zza = zzherVar;
        this.zzb = zzdynVar;
        this.zzc = zzedhVar;
        this.zzd = zzewpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        zzbji zzbjiVar = zzbjr.zzny;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            zzewp zzewpVar = this.zzd;
            if (zzewpVar.zzd() != null) {
                zzewo zzd = zzewpVar.zzd();
                zzd.getClass();
                return zzheh.zza(zzd);
            }
        }
        if (zzgwq.zzc((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzck)) || (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() && (this.zzd.zzb() || !this.zzc.zze()))) {
            return zzheh.zza(new zzewo(new Bundle()));
        }
        this.zzd.zza(true);
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzewm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzewn.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 1;
    }

    public final /* synthetic */ zzewo zzc() {
        List<String> asList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzck)).split(";"));
        Bundle bundle = new Bundle();
        for (String str : asList) {
            try {
                zzfnh zza = this.zzb.zza(str, new JSONObject());
                zza.zzn();
                boolean zze = this.zzc.zze();
                Bundle bundle2 = new Bundle();
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzny)).booleanValue() || zze) {
                    try {
                        zzbyu zzC = zza.zzC();
                        if (zzC != null) {
                            bundle2.putString("sdk_version", zzC.toString());
                        }
                    } catch (zzfmq unused) {
                    }
                }
                try {
                    zzbyu zzB = zza.zzB();
                    if (zzB != null) {
                        bundle2.putString("adapter_version", zzB.toString());
                    }
                } catch (zzfmq unused2) {
                }
                bundle.putBundle(str, bundle2);
            } catch (zzfmq unused3) {
            }
        }
        zzewo zzewoVar = new zzewo(bundle);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzny)).booleanValue()) {
            this.zzd.zzc(zzewoVar);
        }
        return zzewoVar;
    }
}

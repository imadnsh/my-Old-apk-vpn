package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.internal.ads.zzatw;
import com.google.android.gms.internal.ads.zzaua;
import com.google.android.gms.internal.ads.zzaud;
import com.google.android.gms.internal.ads.zzauj;
import com.google.android.gms.internal.ads.zzauo;
import com.google.android.gms.internal.ads.zzaup;
import com.google.android.gms.internal.ads.zzauw;
import com.google.android.gms.internal.ads.zzavb;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzbss;
import com.google.android.gms.internal.ads.zzgcc;
import java.io.File;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzay extends zzaup {
    private final Context zzb;

    private zzay(Context context, zzauo zzauoVar) {
        super(zzauoVar);
        this.zzb = context;
    }

    public static zzaud zzb(Context context) {
        zzaud zzaudVar = new zzaud(new zzauw(new File(zzgcc.zza().zza(context.getCacheDir(), "admob_volley")), 20971520), new zzay(context, new zzavb(null, null)), 4);
        zzaudVar.zza();
        return zzaudVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaup, com.google.android.gms.internal.ads.zzatt
    public final zzatw zza(zzaua zzauaVar) throws zzauj {
        if (zzauaVar.zza() == 0) {
            if (Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfG), zzauaVar.zzh())) {
                Context context = this.zzb;
                com.google.android.gms.ads.internal.client.zzay.zza();
                if (com.google.android.gms.ads.internal.util.client.zzf.zzz(context, 13400000)) {
                    zzatw zza = new zzbss(context).zza(zzauaVar);
                    if (zza != null) {
                        zze.zza("Got gmscore asset response: ".concat(String.valueOf(zzauaVar.zzh())));
                        return zza;
                    }
                    zze.zza("Failed to get gmscore asset response: ".concat(String.valueOf(zzauaVar.zzh())));
                }
            }
        }
        return super.zza(zzauaVar);
    }
}

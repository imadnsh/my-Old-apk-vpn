package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.JsonReader;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.internal.ads.zzcch;
import com.google.android.gms.internal.ads.zzegq;
import com.google.android.gms.internal.ads.zzeid;
import com.google.android.gms.internal.ads.zzhdo;
import com.google.android.gms.internal.ads.zzheh;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzba implements zzhdo {
    private final Executor zza;
    private final zzegq zzb;

    public zzba(Executor executor, zzegq zzegqVar) {
        this.zza = executor;
        this.zzb = zzegqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* bridge */ /* synthetic */ ListenableFuture zza(Object obj) throws Exception {
        final zzcch zzcchVar = (zzcch) obj;
        return zzheh.zzj(this.zzb.zza(zzcchVar), new zzhdo() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzaz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj2) {
                zzeid zzeidVar = (zzeid) obj2;
                zzbc zzbcVar = new zzbc(new JsonReader(new InputStreamReader(zzeidVar.zza())), zzeidVar.zzb());
                try {
                    zzbcVar.zzb = com.google.android.gms.ads.internal.client.zzay.zza().zzo(zzcch.this.zza).toString();
                } catch (JSONException unused) {
                    zzbcVar.zzb = JsonUtils.EMPTY_JSON;
                }
                return zzheh.zza(zzbcVar);
            }
        }, this.zza);
    }
}

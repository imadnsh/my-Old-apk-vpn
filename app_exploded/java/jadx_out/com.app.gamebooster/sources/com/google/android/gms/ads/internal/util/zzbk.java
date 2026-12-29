package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzatw;
import com.google.android.gms.internal.ads.zzaua;
import com.google.android.gms.internal.ads.zzaug;
import com.google.android.gms.internal.ads.zzaux;
import com.google.android.gms.internal.ads.zzcha;
import com.ironsource.C3335Cc;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzbk extends zzaua {
    private final zzcha zza;
    private final com.google.android.gms.ads.internal.util.client.zzl zzb;

    public zzbk(String str, Map map, zzcha zzchaVar) {
        super(0, str, new zzbj(zzchaVar));
        this.zza = zzchaVar;
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
        this.zzb = zzlVar;
        zzlVar.zzb(str, C3335Cc.f28222a, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    public final zzaug zzr(zzatw zzatwVar) {
        return zzaug.zza(zzatwVar, zzaux.zza(zzatwVar));
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    public final /* bridge */ /* synthetic */ void zzs(Object obj) {
        zzatw zzatwVar = (zzatw) obj;
        Map map = zzatwVar.zzc;
        int i = zzatwVar.zza;
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = this.zzb;
        zzlVar.zzd(map, i);
        byte[] bArr = zzatwVar.zzb;
        if (com.google.android.gms.ads.internal.util.client.zzl.zzj() && bArr != null) {
            zzlVar.zzf(bArr);
        }
        this.zza.zzc(zzatwVar);
    }
}

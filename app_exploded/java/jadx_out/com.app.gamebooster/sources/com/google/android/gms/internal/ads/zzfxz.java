package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfxz implements zzfxs {
    private static zzfxz zza;
    private float zzb = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    private zzfxn zzc;
    private zzfxr zzd;

    public zzfxz(zzfxo zzfxoVar, zzfxk zzfxkVar) {
    }

    public static zzfxz zza() {
        if (zza == null) {
            zza = new zzfxz(new zzfxo(), new zzfxk());
        }
        return zza;
    }

    public final void zzb(Context context) {
        this.zzc = new zzfxn(new Handler(), context, new zzfxj(), this);
    }

    public final void zzc() {
        zzfxq.zza().zzh(this);
        zzfxq.zza().zze();
        zzfzh.zzb().zzc();
        this.zzc.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzfxs
    public final void zzd(boolean z) {
        if (z) {
            zzfzh.zzb().zzc();
        } else {
            zzfzh.zzb().zze();
        }
    }

    public final void zze() {
        zzfzh.zzb().zzd();
        zzfxq.zza().zzf();
        this.zzc.zzb();
    }

    public final void zzf(float f) {
        this.zzb = f;
        if (this.zzd == null) {
            this.zzd = zzfxr.zza();
        }
        Iterator it = this.zzd.zzf().iterator();
        while (it.hasNext()) {
            ((zzfwk) it.next()).zzg().zzo(f);
        }
    }

    public final float zzg() {
        return this.zzb;
    }
}

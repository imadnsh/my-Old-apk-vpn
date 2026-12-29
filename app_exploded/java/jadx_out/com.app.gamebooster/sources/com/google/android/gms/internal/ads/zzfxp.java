package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Date;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfxp implements zzfxs {
    private static final zzfxp zza = new zzfxp(new zzfxt());
    private Date zzb;
    private boolean zzc;
    private final zzfxt zzd;
    private boolean zze;

    private zzfxp(zzfxt zzfxtVar) {
        this.zzd = zzfxtVar;
    }

    public static zzfxp zza() {
        return zza;
    }

    public final Date zzb() {
        Date date = this.zzb;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public final void zzc(Context context) {
        if (this.zzc) {
            return;
        }
        zzfxt zzfxtVar = this.zzd;
        zzfxtVar.zzd(context);
        zzfxtVar.zzh(this);
        zzfxtVar.zze();
        this.zze = zzfxtVar.zza;
        this.zzc = true;
    }

    @Override // com.google.android.gms.internal.ads.zzfxs
    public final void zzd(boolean z) {
        if (!this.zze && z) {
            Date date = new Date();
            Date date2 = this.zzb;
            if (date2 == null || date.after(date2)) {
                this.zzb = date;
                if (this.zzc) {
                    Iterator it = zzfxr.zza().zzf().iterator();
                    while (it.hasNext()) {
                        ((zzfwk) it.next()).zzg().zzn(zzb());
                    }
                }
            }
        }
        this.zze = z;
    }
}

package com.google.android.gms.internal.ads;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdd extends zzbee {
    public zzbdd(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2) {
        super(zzbcrVar, "FyVzDtLpepPODM8rHCqlpJ7mRF4hOLizoQ7m+OELl5heeUSWM0ddA07DvIt274Yp", "Ze5bQm636R9gguAR8HfthID2Ye3jtW2CtZF5SdDl7G4=", zzayjVar, i, 49);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzayj zzayjVar = this.zzd;
        zzayjVar.zzG(zzazv.ENUM_FAILURE);
        try {
            zzayjVar.zzG(((Boolean) this.zze.invoke(null, this.zza.zzb())).booleanValue() ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
        } catch (InvocationTargetException e) {
            if (!(e.getTargetException() instanceof Settings.SettingNotFoundException)) {
                throw e;
            }
        }
    }
}

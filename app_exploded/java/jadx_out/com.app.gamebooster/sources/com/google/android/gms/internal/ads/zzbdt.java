package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdt extends zzbee {
    public zzbdt(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2) {
        super(zzbcrVar, "jEkShiaVCdbWK5K8KFjNS1GKPCqZ+IFEh2TRJcT/Iu2xFgvEe75qCwilibBDhYE9", "KKcbzxEcE2MWwd1xH2pvw3sTr922MugNg6p/ZAuVV8s=", zzayjVar, i, 73);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        try {
            this.zzd.zzY(((Boolean) this.zze.invoke(null, this.zza.zzb())).booleanValue() ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
        } catch (InvocationTargetException unused) {
            this.zzd.zzY(zzazv.ENUM_FAILURE);
        }
    }
}

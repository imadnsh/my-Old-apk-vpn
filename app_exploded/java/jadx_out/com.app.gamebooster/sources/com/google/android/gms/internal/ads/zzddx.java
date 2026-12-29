package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzddx {
    public static final zzcer zza(Context context, VersionInfoParcel versionInfoParcel, zzflq zzflqVar, zzcen zzcenVar) {
        zzceo zzceoVar = zzflqVar.zzA;
        if (zzceoVar == null) {
            return null;
        }
        zzflv zzflvVar = zzflqVar.zzs;
        return new zzcem(context, versionInfoParcel, zzceoVar, zzflvVar != null ? zzflvVar.zzb : null, zzcenVar);
    }
}

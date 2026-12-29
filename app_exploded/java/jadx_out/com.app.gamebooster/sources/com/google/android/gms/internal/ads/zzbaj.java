package com.google.android.gms.internal.ads;

import android.content.p001pm.PackageManager$OnChecksumsReadyListener;
import android.content.pm.ApkChecksum;
import java.util.List;
import p000.AbstractC9277Lo1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbaj implements PackageManager$OnChecksumsReadyListener {
    final zzhfd zza = zzhfd.zze();

    public final void onChecksumsReady(List list) {
        int type;
        byte[] value;
        if (list == null) {
            this.zza.zza("");
            return;
        }
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ApkChecksum m4524e = AbstractC9277Lo1.m4524e(list.get(i));
                type = m4524e.getType();
                if (type == 8) {
                    zzhfd zzhfdVar = this.zza;
                    zzhbw zzi = zzhbw.zzn().zzi();
                    value = m4524e.getValue();
                    zzhfdVar.zza(zzi.zzj(value, 0, value.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.zza.zza("");
    }
}

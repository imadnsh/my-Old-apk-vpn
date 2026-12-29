package com.google.android.gms.measurement.internal;

import android.content.Intent;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzoy extends zzaz {
    final /* synthetic */ zzpg zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzoy(zzpg zzpgVar, zzjg zzjgVar) {
        super(zzjgVar);
        Objects.requireNonNull(zzpgVar);
        this.zza = zzpgVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaz
    public final void zza() {
        zzpg zzpgVar = this.zza;
        zzpgVar.zzaX().zzg();
        String str = (String) zzpgVar.zzaz().pollFirst();
        if (str != null) {
            zzpgVar.zzaA(zzpgVar.zzba().elapsedRealtime());
            zzpgVar.zzaW().zzk().zzb("Sending trigger URI notification to app", str);
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            zzpg.zzaR(zzpgVar.zzaZ(), intent);
        }
        zzpgVar.zzaw();
    }
}

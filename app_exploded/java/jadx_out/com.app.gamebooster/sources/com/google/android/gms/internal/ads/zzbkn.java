package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;
import p000.AbstractC8560zI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbkn extends AbstractC8560zI {
    final /* synthetic */ zzbkq zza;

    public zzbkn(zzbkq zzbkqVar) {
        Objects.requireNonNull(zzbkqVar);
        this.zza = zzbkqVar;
    }

    @Override // p000.AbstractC8560zI
    public final void onNavigationEvent(int i, Bundle bundle) {
        this.zza.zzc(i);
    }
}

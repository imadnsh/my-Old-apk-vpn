package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfct implements zzfdt {
    private final String zza;

    public zzfct(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        ((Bundle) obj).putString("request_id", this.zza);
    }
}

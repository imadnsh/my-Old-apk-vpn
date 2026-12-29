package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.List;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzzy extends zzat {
    public final zzgzb zzc;

    public zzzy(String str, Uri uri, List list) {
        super(str, null, false, 1);
        this.zzc = zzgzb.zzp(list);
    }

    @Override // com.google.android.gms.internal.ads.zzat, java.lang.Throwable
    public final String getMessage() {
        zzgzb zzgzbVar = this.zzc;
        String message = super.getMessage();
        if (zzgzbVar.isEmpty()) {
            return message;
        }
        int length = message.length();
        String valueOf = String.valueOf(zzgzbVar);
        return GD0.m2530l(message, "\nsniff failures: ", new StringBuilder(length + 17 + valueOf.length()), valueOf);
    }
}
